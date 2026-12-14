package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class O00 implements KFunction0 {
    public final IntegerLiteralType B;

    public O00(IntegerLiteralType integerLiteralType) {
        this.B = integerLiteralType;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return IntegerLiteralType.m(this.B);
    }
}
