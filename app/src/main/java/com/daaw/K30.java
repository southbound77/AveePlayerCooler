package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class K30 implements KFunction0 {
    public final L30 B;
    public final Z71 C;
    public final B30 D;
    public final C71 E;
    public final L20 F;

    public K30(L30 l30, Z71 z71, B30 b30, C71 c71, L20 l20) {
        this.B = l30;
        this.C = z71;
        this.D = b30;
        this.E = c71;
        this.F = l20;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return L30.e(this.B, this.C, this.D, this.E, this.F);
    }
}
