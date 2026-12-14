package com.daaw;

import android.os.Bundle;

/* JADX INFO: renamed from: com.daaw.vx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C9184vx2 implements InterfaceC1343Jz2 {
    public final long cldut;

    public C9184vx2(long j) {
        this.cldut = j;
    }

    @Override // com.daaw.InterfaceC1343Jz2
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        ((Bundle) obj).putLong("cldut", this.cldut);
    }
}
