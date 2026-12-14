package com.daaw;

/* JADX INFO: renamed from: com.daaw.Dw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class PlaybackPosition {
    public static final PlaybackPosition c = new PlaybackPosition(0, false);
    public final long positionMs;
    public final boolean valid;

    public PlaybackPosition(long j, boolean z) {
        this.positionMs = j;
        this.valid = z;
    }
}
