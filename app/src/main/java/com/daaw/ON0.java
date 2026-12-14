package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class ON0 extends AbstractC9472x implements InterfaceC8320st {
    public final KContinuation E;

    public ON0(InterfaceC4684ft interfaceC4684ft, KContinuation kContinuation) {
        super(interfaceC4684ft, true, true);
        this.E = kContinuation;
    }

    @Override // com.daaw.AbstractC9472x
    public void R0(Object obj) {
        KContinuation kContinuation = this.E;
        kContinuation.x(AbstractC2459Un.a(obj, kContinuation));
    }

    @Override // com.daaw.C3889d40
    public final boolean f0() {
        return true;
    }

    @Override // com.daaw.InterfaceC8320st
    public final InterfaceC8320st h() {
        KContinuation kContinuation = this.E;
        if (kContinuation instanceof InterfaceC8320st) {
            return (InterfaceC8320st) kContinuation;
        }
        return null;
    }

    @Override // com.daaw.C3889d40
    public void q(Object obj) {
        AbstractC6456mC.c(H10.b(this.E), AbstractC2459Un.a(obj, this.E), null, 2, null);
    }
}
