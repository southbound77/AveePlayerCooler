package com.daaw;

import com.daaw.InterfaceC4684ft;

/* JADX INFO: renamed from: com.daaw.Ms, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {
    public final InterfaceC4684ft C;
    public transient KContinuation D;

    public ContinuationImpl(KContinuation kContinuation, InterfaceC4684ft interfaceC4684ft) {
        super(kContinuation);
        this.C = interfaceC4684ft;
    }

    @Override // com.daaw.KContinuation
    public InterfaceC4684ft getContext() {
        InterfaceC4684ft interfaceC4684ft = this.C;
        KotlinIntrinsics.d(interfaceC4684ft);
        return interfaceC4684ft;
    }

    @Override // com.daaw.BaseContinuationImpl
    public void s() {
        KContinuation kContinuation = this.D;
        if (kContinuation != null && kContinuation != this) {
            InterfaceC4684ft.b bVarA = getContext().a(InterfaceC1727Ns.e);
            KotlinIntrinsics.d(bVarA);
            ((InterfaceC1727Ns) bVarA).x0(kContinuation);
        }
        this.D = C1915Pn.B;
    }

    public final KContinuation t() {
        KContinuation kContinuationQ0 = this.D;
        if (kContinuationQ0 == null) {
            InterfaceC1727Ns interfaceC1727Ns = (InterfaceC1727Ns) getContext().a(InterfaceC1727Ns.e);
            if (interfaceC1727Ns == null || (kContinuationQ0 = interfaceC1727Ns.q0(this)) == null) {
                kContinuationQ0 = this;
            }
            this.D = kContinuationQ0;
        }
        return kContinuationQ0;
    }

    public ContinuationImpl(KContinuation kContinuation) {
        this(kContinuation, kContinuation != null ? kContinuation.getContext() : null);
    }
}
