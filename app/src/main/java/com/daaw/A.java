package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class A implements KFunction1 {
    public final B B;

    public A(B b) {
        this.B = b;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return B.f(this.B, (AP) obj);
    }
}
