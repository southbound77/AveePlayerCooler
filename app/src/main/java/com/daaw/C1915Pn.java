package com.daaw;

/* JADX INFO: renamed from: com.daaw.Pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1915Pn implements KContinuation {
    public static final C1915Pn B = new C1915Pn();

    @Override // com.daaw.KContinuation
    public InterfaceC4684ft getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }

    @Override // com.daaw.KContinuation
    public void x(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }
}
