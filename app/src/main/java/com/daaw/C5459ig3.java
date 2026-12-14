package com.daaw;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.daaw.ig3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C5459ig3 implements Ae3 {
    public final InterfaceC1810Om2 a;
    public boolean b;
    public long c;
    public long d;
    public PlaybackParameters e = PlaybackParameters.d;

    public C5459ig3(InterfaceC1810Om2 interfaceC1810Om2) {
        this.a = interfaceC1810Om2;
    }

    public final void a(long j) {
        this.c = j;
        if (this.b) {
            this.d = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.b) {
            return;
        }
        this.d = SystemClock.elapsedRealtime();
        this.b = true;
    }

    public final void c() {
        if (this.b) {
            a(zza());
            this.b = false;
        }
    }

    @Override // com.daaw.Ae3
    public final void d(PlaybackParameters playbackParameters) {
        if (this.b) {
            a(zza());
        }
        this.e = playbackParameters;
    }

    @Override // com.daaw.Ae3
    public final long zza() {
        long j = this.c;
        if (!this.b) {
            return j;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
        PlaybackParameters playbackParameters = this.e;
        return j + (playbackParameters.a == 1.0f ? AbstractC9004vJ2.C(jElapsedRealtime) : playbackParameters.a(jElapsedRealtime));
    }

    @Override // com.daaw.Ae3
    public final PlaybackParameters zzc() {
        return this.e;
    }
}
