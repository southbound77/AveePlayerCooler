package com.daaw;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import com.daaw.avee.comp.playback.AudioSampleBuffer;

/** NativeMediaPlayerBackend.readAudioFrame, B() and o(): what the visualizer hears while the Native engine plays. */
public final class NativeAudio {
    private final Context context;
    private final Object lock = new Object();
    private C6051kn0 capture = null;
    private long usedAt = 0;
    /** NativeMediaPlayerBackend.b.a: published by the player for the drawing thread */
    public volatile boolean ready = false;
    public volatile boolean playing = false;
    public volatile int sessionId = 0;

    public NativeAudio(Context context) {
        this.context = context;
    }

    AudioSampleBuffer read(AudioSampleBuffer out, AudioSampleBuffer.g request) {
        if (out == null || !ready) {
            return null;
        }
        if (!playing) {
            return out;
        }
        // Vizee: 1.2 asks for this permission when it first opens; here it is asked for when Native is chosen
        if (context.checkSelfPermission("android.permission.RECORD_AUDIO") != PackageManager.PERMISSION_GRANTED) {
            return null;
        }
        synchronized (lock) {
            if (capture == null) {
                capture = new C6051kn0();
            }
            usedAt = SystemClock.elapsedRealtime();
            return capture.a(0L, request, out, sessionId, request.e || request.f);
        }
    }

    /** B(): lets go of the capture when nothing has asked for it in 8 seconds */
    public void releaseIfUnused() {
        synchronized (lock) {
            if (capture != null && SystemClock.elapsedRealtime() - usedAt > 8000) {
                capture.c();
                capture = null;
            }
        }
    }

    public void release() {
        synchronized (lock) {
            if (capture != null) {
                capture.c();
            }
            capture = null;
        }
    }
}
