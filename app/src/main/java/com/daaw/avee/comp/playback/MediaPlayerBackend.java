package com.daaw.avee.comp.playback;

import android.view.SurfaceHolder;
import com.daaw.PlaybackPosition;
import com.daaw.MediaSourceRef;
import com.daaw.AudioBufferChunk;
import com.daaw.avee.comp.playback.AudioSampleBuffer;
import com.daaw.avee.comp.playback.AudioEffectsController;

/* JADX INFO: loaded from: classes.dex */
public interface MediaPlayerBackend {
    public static final MediaPlayerBackend NULL = new NullMediaPlayerBackend();

    public interface PlayerCallback {
        void a(boolean z, String str);

        void b();

        void c(PlayerCallback.C0153b c0153b);

        PlayerCallback.c d(String str);

        boolean e(String str);

        void f(boolean z);

        void g(boolean z);

        boolean h();

        void i(int i, int i2, float f);

        void j(boolean z, int i);

        void k(AudioBufferChunk ui);

        int l();

        void m(long j);

        SurfaceHolder n();

        void o();
    }

    void releaseAudioEffects();

    void b();

    void e(boolean z);

    boolean f();

    void seekTo(long j);

    PlaybackPosition getPlaybackPosition();

    com.daaw.avee.comp.playback.AudioSampleBuffer readAudioFrame(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, NullMediaPlayerBackend.g gVar);

    void j(boolean z, boolean z2, float f, long j);

    long getDuration();

    long getCurrentPosition();

    void m(SurfaceHolder surfaceHolder);

    void applyEqualizerSettings(PlayerCallback.c cVar);

    void o();

    PlayerCallback.C0153b getEqualizerState();

    void setCallback(PlayerCallback bVar);

    void setDataSource(MediaSourceRef mediaSourceRef);

    boolean isPrepared();

    void start();

    void stop();

    boolean t(float f, int i);

    void u(int i);

    void v();

    void x(float f);

    boolean isPlaying();

    public class NullMediaPlayerBackend implements MediaPlayerBackend {
        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void releaseAudioEffects() {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void b() {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void e(boolean z) {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public boolean f() {
            return false;
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void seekTo(long j) {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public PlaybackPosition getPlaybackPosition() {
            return null;
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public com.daaw.avee.comp.playback.AudioSampleBuffer readAudioFrame(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, NullMediaPlayerBackend.g gVar) {
            return null;
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void j(boolean z, boolean z2, float f, long j) {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public long getDuration() {
            return 0L;
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public long getCurrentPosition() {
            return 0L;
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void m(SurfaceHolder surfaceHolder) {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void applyEqualizerSettings(PlayerCallback.c cVar) {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void o() {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public PlayerCallback.C0153b getEqualizerState() {
            return null;
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void setCallback(PlayerCallback bVar) {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public boolean isPrepared() {
            return false;
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void start() {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void stop() {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public boolean t(float f, int i) {
            return false;
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void u(int i) {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void v() {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void x(float f) {
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public boolean isPlaying() {
            return false;
        }

        @Override // com.daaw.avee.comp.playback.MediaPlayerBackend
        public void setDataSource(MediaSourceRef mediaSourceRef) {
        }
    }
}
