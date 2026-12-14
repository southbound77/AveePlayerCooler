package com.southbound.vizengine;

import android.net.Uri;
import com.daaw.avee.Common.Interpolate;
import com.daaw.avee.Common.Vec2f;
import com.daaw.avee.Design.AppDesign;
import com.daaw.avee.Design.HandheldMotion;
import com.daaw.avee.comp.AlbumArt.AlbumArtCore;
import com.daaw.avee.comp.AlbumArt.AlbumArtRequest;
import com.daaw.avee.comp.AlbumArt.AlbumArtRequest2;
import com.daaw.avee.comp.AlbumArt.ImageLoadedListener;
import com.daaw.avee.comp.Common.MeasureDefs;
import com.daaw.avee.comp.Common.MeterOutputData;
import com.daaw.avee.comp.Common.TrackDurationInfo;
import com.daaw.avee.comp.Visualizer.FrameStats;
import com.daaw.avee.comp.Visualizer.Graphic.IRenderState;
import com.daaw.avee.comp.Visualizer.InternalVisualizationDataProvider;
import com.daaw.avee.comp.playback.AudioFrameData;
import mdesl.graphics.Texture;
import java.util.Locale;
import java.util.Random;

/**
 * Feeds the Avee engine with live audio, track info and the measure values
 * (beat, shake, track position...) that template elements ask for.
 */
public class VizHost implements InternalVisualizationDataProvider {

    /** Supplies the newest mono samples (-1..1) that are being heard, [offsetMs] later/earlier. */
    public interface PcmSource {
        int sampleRate();
        void read(float[] out, int offsetMs);
    }

    private PcmSource pcm;
    private final AudioFrameData frameData = new AudioFrameData();
    private float[] mono = new float[0];

    private volatile String title = "";
    private volatile String artist = "";
    private volatile String album = "";
    private volatile String artPath = "";
    private volatile long durationMs = 0;
    private volatile long positionMs = 0;
    private volatile long positionStampMs = 0;
    private volatile boolean playing = false;

    private final Random random = new Random();
    private final Vec2f shakePoint = new Vec2f(0f, 0f);
    private final Vec2f shakePointSmooth = new Vec2f(0f, 0f);
    private final HandheldMotion handheldMotionSmooth = new HandheldMotion(HandheldMotion.Jarles_Presets_MoreMovement_Smoothest);
    private final HandheldMotion handheldMotionLotOfShake = new HandheldMotion(HandheldMotion.Jarles_Presets_LotsOshake);
    private float totalTimeWhenPlaying = 0f;
    private float totalTimeSec = 0f;
    private int latestFrameTimeMs = 16;
    private FrameStats latestStats;
    private int dpi = 160;

    public void setPcmSource(PcmSource source) { this.pcm = source; }

    private volatile boolean noAlbumArt = false;
    /** Template previews (chooser tiles): no album art and no track text, like 1.2's. */
    public void setNoAlbumArt(boolean on) { noAlbumArt = on; }

    public void setDensityDpi(int dpi) { this.dpi = Math.max(1, dpi); }

    public void setTrack(String title, String artist, String album, long durationMs, String artPath) {
        this.title = title != null ? title : "";
        this.artist = artist != null ? artist : "";
        this.album = album != null ? album : "";
        this.durationMs = Math.max(0, durationMs);
        this.artPath = artPath != null ? artPath : "";
    }

    public void setPlayback(boolean playing, long positionMs) {
        this.playing = playing;
        this.positionMs = positionMs;
        this.positionStampMs = System.currentTimeMillis();
    }

    public String getArtPath() { return artPath; }

    public long getPositionMs() {
        long p = positionMs;
        if (playing) p += System.currentTimeMillis() - positionStampMs;
        return durationMs > 0 ? Math.min(p, durationMs) : p;
    }

    public boolean isPlaying() { return playing; }

    /** Call once per frame on the GL thread before drawing. */
    public void tickFrame(float dtSec, FrameStats stats) {
        latestStats = stats;
        latestFrameTimeMs = Math.max(1, Math.round(dtSec * 1000f));
        totalTimeSec += dtSec;
        AppDesign.setTrackPositionMs(getPositionMs());
        if (playing) {
            totalTimeWhenPlaying += dtSec;
            if (shakePointSmooth.distance(shakePoint) < 0.1f) {
                shakePoint.x = random.nextFloat() * 2.0f - 1.0f;
                shakePoint.y = random.nextFloat() * 2.0f - 1.0f;
                shakePoint.normalize();
            }
            Interpolate.Lerp(shakePointSmooth, shakePointSmooth, shakePoint, 0.9);
        }
    }

    // ---- audio ----

    @Override
    public AudioFrameData onRequestSoundVisualizationData(int outCount) {
        return onRequestSoundVisualizationData(outCount, 0);
    }

    @Override
    public AudioFrameData onRequestSoundVisualizationData(int outCount, int offsetMs) {
        int count = Math.max(256, outCount);
        PcmSource src = pcm;
        int rate = src != null ? src.sampleRate() : 44100;
        frameData.init(rate, 2, count, count, true);
        short[] dst = frameData.pcmBuffer;
        if (mono.length != count) mono = new float[count];
        if (src != null) {
            src.read(mono, -offsetMs);
        } else {
            java.util.Arrays.fill(mono, 0f);
        }
        // Same statistics as Avee 1.2.252's audio queue: signed min/max (max starts at 0),
        // RMS over the raw 16-bit sample values (not normalised).
        double sumSq = 0.0;
        short minS = Short.MAX_VALUE;
        short maxS = 0;
        for (int i = 0; i < count; i++) {
            float v = Math.max(-1f, Math.min(1f, mono[i]));
            short s = (short) Math.round(v * 32767f);
            dst[i * 2] = s;
            dst[i * 2 + 1] = s;
            sumSq += (double) s * s;
            if (s < minS) minS = s;
            if (s > maxS) maxS = s;
        }
        frameData.minPcmValue = minS;
        frameData.maxPcmValue = maxS;
        frameData.rms = (float) Math.sqrt(sumSq / count);
        frameData.capturedDataPositionUs = getPositionMs() * 1000L;
        frameData.newestAvailableBufferPositionUs = frameData.capturedDataPositionUs;
        frameData.valid = true;
        return frameData;
    }

    @Override public boolean isAudioPausedForFreeze() { return false; } // 1.2.252 has no pause-freeze

    // ---- text placeholders ----

    @Override
    public String onRequestsMeasureText(String str) {
        if (noAlbumArt) return ""; // 1.2's tile renderer gives text elements nothing to show
        if (str == null) return "";
        int len = str.length();
        StringBuilder out = new StringBuilder(Math.max(32, len));
        int braceStart = -1;
        for (int i = 0; i < len; i++) {
            char ch = str.charAt(i);
            if (ch == '{') {
                if (braceStart >= 0) out.append(str, braceStart, i);
                braceStart = i;
            } else if (ch == '}' && braceStart >= 0) {
                out.append(placeholder(str.substring(braceStart, i + 1)));
                braceStart = -1;
            } else if (braceStart < 0) {
                out.append(ch);
            }
        }
        if (braceStart >= 0) out.append(str, braceStart, len);
        return out.toString();
    }

    private String placeholder(String token) {
        boolean hasArtist = !artist.isEmpty();
        if (MeasureDefs.textTitle.equals(token)) return title;
        if (MeasureDefs.textArtist.equals(token)) return artist;
        if (MeasureDefs.textArtistOrTitle.equals(token)) return hasArtist ? artist : title;
        if (MeasureDefs.textArtistAndTitle.equals(token)) return hasArtist ? (artist + "\n" + title) : ("\n" + title);
        if (MeasureDefs.textMarkedArtistAndTitle.equals(token)) return hasArtist ? (artist + " - " + title) : title;
        if (MeasureDefs.textAlbum.equals(token)) return album;
        if (MeasureDefs.textTimeCurrent.equals(token)) return formatTime(getPositionMs());
        if (MeasureDefs.textTimeLength.equals(token)) return formatTime(durationMs);
        if (MeasureDefs.textTimeRemaining.equals(token)) return formatTime(Math.max(0L, durationMs - getPositionMs()));
        FrameStats st = latestStats;
        if (MeasureDefs.textFps.equals(token)) return st != null ? String.valueOf(st.getFps()) : "0";
        if (MeasureDefs.textFrameTime.equals(token)) return String.valueOf(latestFrameTimeMs);
        if (MeasureDefs.textStatFlush.equals(token)) return st != null ? String.valueOf(st.getStatFlushCount()) : "0";
        if (MeasureDefs.textWaitResLoad.equals(token)) return st != null ? String.valueOf(st.getFrameResourcesLoadingCount()) : "0";
        if (MeasureDefs.textResLoad.equals(token)) return st != null ? String.valueOf(st.getStatResourceLoadCount()) : "0";
        if (MeasureDefs.textGradualResLoad.equals(token)) return st != null ? String.valueOf(st.getStatGradualResourceLoadCount()) : "0";
        if (MeasureDefs.textRTSwitch.equals(token)) return st != null ? String.valueOf(st.getStatRTSwitchCount()) : "0";
        return token;
    }

    private static String formatTime(long ms) {
        long s = Math.max(0L, ms / 1000L);
        return String.format(Locale.US, "%d:%02d", s / 60, s % 60);
    }

    // ---- animated values ----

    @Override
    public Vec2f onRequestMeasureVec2f(String str, Vec2f arg, Vec2f last, MeterOutputData meterOut, IRenderState rs) {
        if (str == null || str.isEmpty()) return new Vec2f(arg.x, arg.y);
        Vec2f prev = last != null ? last : new Vec2f(0f, 0f);
        float frameTimeF = rs != null ? rs.getFrameTimeF() : 0.016f;
        float totalFrameTimeF = rs != null ? rs.getTotalFrameTimeF() : totalTimeSec;
        float rms = meterOut != null ? meterOut.frameDataRmsValue : 0f;
        boolean isPlaying = playing;

        if (MeasureDefs.Nothing.equals(str)) return new Vec2f(0f, 0f);
        if (MeasureDefs.Constant.equals(str)) return new Vec2f(arg.x, arg.y);
        if (MeasureDefs.isPlaying.equals(str)) return isPlaying ? new Vec2f(1f, 1f) : new Vec2f(0f, 0f);
        if (MeasureDefs.beat.equals(str)) return new Vec2f(rms * arg.x, rms * arg.y);
        if (MeasureDefs.totalTime.equals(str)) return new Vec2f((arg.x * totalFrameTimeF) % 1.0f, (arg.y * totalFrameTimeF) % 1.0f);
        if (MeasureDefs.totalTimeBackward.equals(str)) return new Vec2f(1f - ((arg.x * totalFrameTimeF) % 1.0f), 1f - ((arg.y * totalFrameTimeF) % 1.0f));
        if (MeasureDefs.totalTimeWhenPlaying.equals(str)) return new Vec2f((totalTimeWhenPlaying * arg.x) % 1.0f, (totalTimeWhenPlaying * arg.y) % 1.0f);
        if (MeasureDefs.totalTimeAndBeat.equals(str)) {
            float v = prev.x;
            if (isPlaying) v = v + (frameTimeF * arg.x) + (rms * arg.y * 0.1f);
            return new Vec2f(v, v);
        }
        if (MeasureDefs.trackPosition.equals(str)) {
            float p = durationMs > 0 ? Math.max(0f, Math.min(1f, (float) getPositionMs() / (float) durationMs)) : 0f;
            return new Vec2f(arg.x * p, arg.y * p);
        }
        if (MeasureDefs.beatRandomShake.equals(str)) {
            if (!isPlaying && last != null) return new Vec2f(last.x, last.y);
            float m = Math.max(0f, Math.min(1f, rms * 2.5f));
            float m3 = m * m * m;
            return new Vec2f(shakePointSmooth.x * m3 * arg.x * 0.025f, shakePointSmooth.y * m3 * arg.x * 0.025f);
        }
        if (MeasureDefs.beatCamShakeMore.equals(str) || MeasureDefs.beatCamShakeLess.equals(str)) {
            if (!isPlaying && last != null) return new Vec2f(last.x, last.y);
            HandheldMotion hm = MeasureDefs.beatCamShakeMore.equals(str) ? handheldMotionLotOfShake : handheldMotionSmooth;
            float max = Math.max(Math.min(rms * 2.5f, 1.0f), 0.0f);
            float f3 = max * max;
            Vec2f pos = hm.getPos((((totalFrameTimeF * 0.5f) * max) * arg.y) % 1.0f);
            pos.x = (pos.x - 0.5f) * arg.x * f3 * 0.06f;
            pos.y = (pos.y - 0.5f) * arg.x * f3 * 0.06f;
            Interpolate.Lerp(pos, prev, pos, 0.800000011920929d);
            return pos;
        }
        if (MeasureDefs.constantCamShakeMore.equals(str) || MeasureDefs.constantCamShakeLess.equals(str)) {
            HandheldMotion hm = MeasureDefs.constantCamShakeMore.equals(str) ? handheldMotionLotOfShake : handheldMotionSmooth;
            Vec2f pos = hm.getPos(((totalFrameTimeF * 0.5f) * arg.y) % 1.0f);
            pos.x = (pos.x - 0.5f) * arg.x * 0.06f;
            pos.y = (pos.y - 0.5f) * arg.x * 0.06f;
            Interpolate.Lerp(pos, prev, pos, 0.10000000149011612d);
            return pos;
        }
        if (MeasureDefs.constantCamShakeRotMore.equals(str) || MeasureDefs.constantCamShakeRotLess.equals(str)) {
            HandheldMotion hm = MeasureDefs.constantCamShakeRotMore.equals(str) ? handheldMotionLotOfShake : handheldMotionSmooth;
            double rot = hm.getRot(((totalFrameTimeF * 0.5f) * arg.y) % 1.0f);
            float lerp = Interpolate.Lerp(prev.x, ((float) (rot / 6.283185307179586d)) * arg.x * 0.5f, 0.10000000149011612d);
            return new Vec2f(lerp, lerp);
        }
        if (MeasureDefs.beatCamShakeRotMore.equals(str) || MeasureDefs.beatCamShakeRotLess.equals(str)) {
            if (!isPlaying && last != null) return new Vec2f(last.x, last.y);
            HandheldMotion hm = MeasureDefs.beatCamShakeRotMore.equals(str) ? handheldMotionLotOfShake : handheldMotionSmooth;
            float max = Math.max(Math.min(rms * 2.5f, 1.0f), 0.0f);
            double rot = hm.getRot(((totalFrameTimeF * 0.5f) * arg.y) % 1.0f);
            float lerp = Interpolate.Lerp(prev.x, ((float) (rot / 6.283185307179586d)) * arg.x * 0.5f * max * max, 0.800000011920929d);
            return new Vec2f(lerp, lerp);
        }
        if (MeasureDefs.peakBarIndex.equals(str) && meterOut != null) {
            float v = Interpolate.Lerp(meterOut.peakBarIndex, prev.x, arg.y);
            return new Vec2f(arg.x * v, arg.x * v);
        }
        if (MeasureDefs.beatTriggerAnim.equals(str)) {
            if (isPlaying && rms > arg.x && prev.y >= 1.9999999f) {
                prev.x = 0f;
                prev.y = 0f;
            }
            float f7 = prev.x + (arg.y * frameTimeF);
            float f2 = 0.5f, f = 0f;
            if (f7 >= 0.4999999f) f = prev.y + (frameTimeF * arg.y);
            else f2 = f7;
            return new Vec2f(f2, f);
        }
        return prev;
    }

    // ---- album art ----

    @Override
    public AlbumArtRequest onRequestsAlbumArtPath() {
        return new AlbumArtRequest(Uri.EMPTY, artPath, "", title);
    }

    @Override
    public void onRequestAlbumArtPathAndBitmap(ImageLoadedListener listener, AlbumArtRequest2 req) {
        if (req == null) return;
        if (noAlbumArt) { listener.onBitmapLoaded(null, "", "", ""); return; }
        AlbumArtCore.getInstance().loadAlbumArtLarge(
                false, req.videoThumbDataSource, req.path0, req.path1, req.genStr,
                req.fitCenter, listener, req.targetBoundsWidth, req.targetBoundsHeight,
                req.genBoundsWidth, req.genBoundsHeight,
                req.genHint, req.genHint2, true, req.imageColorKeyParams, null);
    }

    // ---- misc ----

    @Override public int onRequestAntiAliasingValue() { return 1; }
    @Override public int onRequestAudioProcessMultiThreadValue() { return 0; }
    @Override public int onRequestConvertDpToPx(int dp) { return Math.round(dp * dpi / 160f); }
    @Override public int onRequestOverrideAudioFrameSamplesInCount() { return 0; }

    @Override
    public TrackDurationInfo onRequestTrackDurationInfo() {
        TrackDurationInfo info = new TrackDurationInfo();
        long pos = getPositionMs();
        info.durationMs = (float) durationMs;
        info.trackPositionMs = (float) pos;
        info.progress = durationMs > 0 ? (float) pos / (float) durationMs : 0f;
        return info;
    }

    private volatile boolean highQualityBlur = false;

    /** Mipmapped blur needs OpenGL ES 3 for screen-sized buffers. */
    public void setHighQualityBlur(boolean on) { highQualityBlur = on; }

    @Override public boolean onRequestUseHighQualityBlur() { return highQualityBlur; }
    @Override public void onOffScreenContentRendered(Texture texture, boolean z, String str) {}
    @Override public void onThemeChanged() {}
}
