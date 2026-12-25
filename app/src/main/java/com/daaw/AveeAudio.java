package com.daaw;

import java.nio.ByteBuffer;

/**
 * 1.2.252's path from the player's decoder to the visualizer engine, and to video export.
 *
 * In 1.2.252: the audio renderer (com.daaw.Jm0.processOutputBuffer) hands every decoded PCM buffer with its
 * presentation time to ExoPlayerBackend's AudioDataListener (only while the renderer is enabled), which hands it to
 * AudioFrameProvider (com.daaw.Et0), which stores it in AudioSampleQueue (com.daaw.bJ). When the engine asks for
 * samples, VisualizerController.R builds the request, MediaPlaybackService/ExoPlayerBackend.readAudioFrame stamps it
 * with the player's position, and AudioFrameProvider.g reads the queue at that time.
 * Here the same classes are used; only the plumbing between them is direct calls instead of Avee's event bus.
 */
public final class AveeAudio {
    /** AudioFrameProvider.b */
    private static volatile AudioSampleQueue queue = null;
    /** ExoPlayerBackend.a.a: whether the renderer is enabled */
    private static volatile boolean enabled = false;
    private static final Object lock = new Object();
    /**
     * Player clock in ms, as ExoPlayerBackend.readAudioFrame reads it (N().o()). Here it is the audio renderer's clock,
     * in the same timebase as the buffer presentation times stored in the queue, so the two line up exactly.
     */
    private static volatile long positionMs = 0;
    private static volatile long positionAtRealtimeMs = 0;
    private static volatile boolean playing = false;

    /** set while the Native engine plays */
    public static volatile NativeAudio nativeAudio = null;

    private AveeAudio() {
    }

    /** ExoPlayerBackend.a.e */
    public static void setEnabled(boolean z) {
        enabled = z;
    }

    /** ExoPlayerBackend.a.b (+ AudioFrameProvider.b): a new song is opened (1.2: ExoPlayerBackend.x), forget the old one's audio */
    public static void reset() {
        AudioSampleQueue q = queue;
        if (q != null) {
            q.c();
        }
        exportJump();
    }

    // ---- video export: AudioFrameProvider.c, the whole song's sound as it is decoded, kept in a file

    private static volatile C0693Dt0 export = null;
    /** AudioFrameProvider.d.g */
    private static volatile int exportBits = 16;

    /** VisualizerVideoExporter.Q(true, ...) */
    public static void exportStart(long durationUs) {
        exportEnd();
        export = new C0693Dt0("tempexport", durationUs);
    }

    /** VisualizerVideoExporter.Q(false, ...) */
    public static void exportEnd() {
        C0693Dt0 e = export;
        export = null;
        if (e != null) {
            synchronized (e.b) {
                e.b();
            }
        }
    }

    /** The player goes on from somewhere else: what was kept of the old place no longer counts. */
    public static void exportJump() {
        C0693Dt0 e = export;
        if (e != null) {
            e.d();
        }
    }

    /** AudioFrameProvider.f, export branch */
    public static com.daaw.avee.comp.playback.AudioSampleBuffer readExport(com.daaw.avee.comp.playback.AudioSampleBuffer out, com.daaw.avee.comp.playback.AudioSampleBuffer.g request) {
        C0693Dt0 e = export;
        return e == null ? null : e.c(request.g, request, out, exportBits);
    }

    /** Vizee extra (AveeCraft's audio parts): a look at the same sound that leaves the place the video's sound has got to. */
    public static com.daaw.avee.comp.playback.AudioSampleBuffer readExportAside(com.daaw.avee.comp.playback.AudioSampleBuffer out, com.daaw.avee.comp.playback.AudioSampleBuffer.g request) {
        C0693Dt0 e = export;
        if (e == null) {
            return null;
        }
        int place = e.l;
        com.daaw.avee.comp.playback.AudioSampleBuffer read = readExport(out, request);
        e.l = place;
        return read;
    }

    /** ExoPlayerBackend.a.c -> AudioFrameProvider.a. Media3 counts time on from song to song; songTimeUs is from this one's start. */
    public static void onBuffer(ByteBuffer byteBuffer, long presentationTimeUs, int bufferIndex, int sampleRate, int channelCount, int bits, long songTimeUs) {
        if (!enabled) {
            return;
        }
        C0693Dt0 e = export;
        if (e != null) {
            exportBits = bits;
            e.e(byteBuffer, songTimeUs, bufferIndex, sampleRate, channelCount, bits);
        }
        AudioSampleQueue q = queue;
        if (q != null) {
            q.d(byteBuffer, presentationTimeUs, bufferIndex, sampleRate, channelCount, bits);
        }
    }

    /** The renderer reports the player clock so the engine can read it from its own thread. */
    public static void setPosition(long ms, boolean isPlaying) {
        positionMs = ms;
        positionAtRealtimeMs = android.os.SystemClock.elapsedRealtime();
        playing = isPlaying;
    }

    public static long positionMs() {
        long p = positionMs;
        if (playing) {
            p += android.os.SystemClock.elapsedRealtime() - positionAtRealtimeMs;
        }
        return p;
    }

    /** AudioFrameProvider.f with ExoPlayerBackend.readAudioFrame inlined. */
    public static com.daaw.avee.comp.playback.AudioSampleBuffer read(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, com.daaw.avee.comp.playback.AudioSampleBuffer.g gVar) {
        NativeAudio other = nativeAudio;
        if (other != null) {
            return other.read(aVar, gVar);
        }
        if (aVar == null) {
            return null;
        }
        long j = gVar.g;
        if (j < 0) {
            aVar.f(positionMs() * 1000);
        } else {
            aVar.f(j);
        }
        if (!aVar.r) {
            return aVar;
        }
        return g(aVar.s, aVar, gVar);
    }

    /** AudioFrameProvider.g */
    public static com.daaw.avee.comp.playback.AudioSampleBuffer g(long j, com.daaw.avee.comp.playback.AudioSampleBuffer aVar, com.daaw.avee.comp.playback.AudioSampleBuffer.g gVar) {
        com.daaw.avee.comp.playback.AudioSampleBuffer aVarB;
        if (aVar == null) {
            return null;
        }
        synchronized (lock) {
            AudioSampleQueue audioSampleQueue = queue;
            if (audioSampleQueue == null) {
                audioSampleQueue = new AudioSampleQueue();
            }
            long j2 = gVar.g;
            if (j2 < 0) {
                j2 = j;
            }
            aVarB = audioSampleQueue.b(j2, gVar, aVar, gVar.h);
            queue = audioSampleQueue;
        }
        return aVarB;
    }
}
