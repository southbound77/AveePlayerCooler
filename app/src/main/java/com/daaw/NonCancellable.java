package com.daaw;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.daaw.so0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class NonCancellable extends AbstractC9751y implements U30 {
    public static final NonCancellable C = new NonCancellable();

    public NonCancellable() {
        super(U30.k);
    }

    @Override // com.daaw.U30
    public InterfaceC9531xC E0(KFunction1 nq) {
        return NonDisposableHandle.B;
    }

    @Override // com.daaw.U30
    public CancellationException R() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // com.daaw.U30
    public InterfaceC9531xC Y(boolean z, boolean z2, KFunction1 nq) {
        return NonDisposableHandle.B;
    }

    @Override // com.daaw.U30
    public boolean d() {
        return true;
    }

    @Override // com.daaw.U30
    public U30 getParent() {
        return null;
    }

    @Override // com.daaw.U30
    public Object o0(KContinuation kContinuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // com.daaw.U30
    public InterfaceC1176Ik s0(InterfaceC1384Kk interfaceC1384Kk) {
        return NonDisposableHandle.B;
    }

    @Override // com.daaw.U30
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // com.daaw.U30, com.daaw.QE0
    public void j(CancellationException cancellationException) {
    }
}
