package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class C50 implements KFunction0 {
    public final H50 B;

    public C50(H50 h50) {
        this.B = h50;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return Boolean.valueOf(H50.W(this.B));
    }
}
