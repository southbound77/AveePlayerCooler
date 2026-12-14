package com.daaw;

/* JADX INFO: renamed from: com.daaw.Wi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C2648Wi0 implements KFunction0 {
    public final C3511bj0 B;
    public final boolean C;
    public final HA0 D;

    public C2648Wi0(C3511bj0 c3511bj0, boolean z, HA0 ha0) {
        this.B = c3511bj0;
        this.C = z;
        this.D = ha0;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return C3511bj0.n(this.B, this.C, this.D);
    }
}
