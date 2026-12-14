package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class X90 implements KFunction0 {
    public final Z90 B;

    public X90(Z90 z90) {
        this.B = z90;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return Z90.s(this.B);
    }
}
