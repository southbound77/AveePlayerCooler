package com.daaw;

/* JADX INFO: renamed from: com.daaw.dJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3955dJ0 extends BaseContinuationImpl {
    public AbstractC3955dJ0(KContinuation kContinuation) {
        super(kContinuation);
        if (kContinuation != null && kContinuation.getContext() != EmptyCoroutineContext.B) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // com.daaw.KContinuation
    public InterfaceC4684ft getContext() {
        return EmptyCoroutineContext.B;
    }
}
