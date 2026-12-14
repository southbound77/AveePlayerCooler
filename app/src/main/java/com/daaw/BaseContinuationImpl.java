package com.daaw;

import com.daaw.AbstractC4512fJ0;
import java.io.Serializable;

/* JADX INFO: renamed from: com.daaw.pe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseContinuationImpl implements KContinuation, InterfaceC8320st, Serializable {
    public final KContinuation B;

    public BaseContinuationImpl(KContinuation kContinuation) {
        this.B = kContinuation;
    }

    public KContinuation a(Object obj, KContinuation kContinuation) {
        KotlinIntrinsics.g(kContinuation, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public InterfaceC8320st h() {
        KContinuation kContinuation = this.B;
        if (kContinuation instanceof InterfaceC8320st) {
            return (InterfaceC8320st) kContinuation;
        }
        return null;
    }

    public final KContinuation l() {
        return this.B;
    }

    public StackTraceElement n() {
        return AbstractC7218ow.d(this);
    }

    public abstract Object q(Object obj);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object objN = n();
        if (objN == null) {
            objN = getClass().getName();
        }
        sb.append(objN);
        return sb.toString();
    }

    @Override // com.daaw.KContinuation
    public final void x(Object obj) {
        Object objQ;
        KContinuation kContinuation = this;
        while (true) {
            AbstractC7497pw.b(kContinuation);
            BaseContinuationImpl baseContinuationImpl = (BaseContinuationImpl) kContinuation;
            KContinuation kContinuation2 = baseContinuationImpl.B;
            KotlinIntrinsics.d(kContinuation2);
            try {
                objQ = baseContinuationImpl.q(obj);
            } catch (Throwable th) {
                AbstractC4512fJ0.a aVar = AbstractC4512fJ0.B;
                obj = AbstractC4512fJ0.a(AbstractC4801gJ0.a(th));
            }
            if (objQ == I10.c()) {
                return;
            }
            obj = AbstractC4512fJ0.a(objQ);
            baseContinuationImpl.s();
            if (!(kContinuation2 instanceof BaseContinuationImpl)) {
                kContinuation2.x(obj);
                return;
            }
            kContinuation = kContinuation2;
        }
    }

    public void s() {
    }
}
