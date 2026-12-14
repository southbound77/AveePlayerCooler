package com.daaw;

/* JADX INFO: renamed from: com.daaw.v70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C8951v70 implements KFunction0 {
    public final C9230w70 B;
    public final int C;
    public final KLazy D;

    public C8951v70(C9230w70 c9230w70, int i, KLazy kLazy) {
        this.B = c9230w70;
        this.C = i;
        this.D = kLazy;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return C9230w70.t(this.B, this.C, this.D);
    }
}
