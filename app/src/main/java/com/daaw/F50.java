package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class F50 implements KFunction0 {
    public final InterfaceC1583Mi B;
    public final int C;

    public F50(InterfaceC1583Mi interfaceC1583Mi, int i) {
        this.B = interfaceC1583Mi;
        this.C = i;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return H50.u(this.B, this.C);
    }
}
