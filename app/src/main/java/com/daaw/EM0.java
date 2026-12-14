package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public final class EM0 extends C {
    public final KFunction2 B;

    public EM0(KFunction2 kFunction2) {
        this.B = kFunction2;
    }

    @Override // com.daaw.C
    public Object e(InterfaceC7337pN interfaceC7337pN, KContinuation kContinuation) {
        Object objInvoke = this.B.invoke(interfaceC7337pN, kContinuation);
        return objInvoke == I10.c() ? objInvoke : Unit.a;
    }
}
