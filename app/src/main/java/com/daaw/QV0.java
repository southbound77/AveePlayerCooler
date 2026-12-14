package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public final class QV0 implements KContinuation, InterfaceC8320st {
    public final KContinuation B;
    public final InterfaceC4684ft C;

    public QV0(KContinuation kContinuation, InterfaceC4684ft interfaceC4684ft) {
        this.B = kContinuation;
        this.C = interfaceC4684ft;
    }

    @Override // com.daaw.KContinuation
    public InterfaceC4684ft getContext() {
        return this.C;
    }

    @Override // com.daaw.InterfaceC8320st
    public InterfaceC8320st h() {
        KContinuation kContinuation = this.B;
        if (kContinuation instanceof InterfaceC8320st) {
            return (InterfaceC8320st) kContinuation;
        }
        return null;
    }

    @Override // com.daaw.KContinuation
    public void x(Object obj) {
        this.B.x(obj);
    }
}
