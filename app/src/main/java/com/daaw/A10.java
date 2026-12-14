package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class A10 implements KFunction1 {
    public final B10 B;

    public A10(B10 b10) {
        this.B = b10;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return B10.k(this.B, (Q80) obj);
    }
}
