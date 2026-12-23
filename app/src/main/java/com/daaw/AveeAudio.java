package com.daaw;

import java.nio.ByteBuffer;

/**
 * 1.2.252's path from the player's decoder to the visualizer engine, minus video export.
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
    }

    /** ExoPlayerBackend.a.c -> AudioFrameProvider.a */
    public static void onBuffer(ByteBuffer byteBuffer, long presentationTimeUs, int bufferIndex, int sampleRate, int channelCount, int bits) {
        if (!enabled) {
            return;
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

    /** AudioFrameProvider.f (export branch left out) with ExoPlayerBackend.readAudioFrame inlined. */
    public static com.daaw.avee.comp.playback.AudioSampleBuffer read(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, com.daaw.avee.comp.playback.AudioSampleBuffer.g gVar) {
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
