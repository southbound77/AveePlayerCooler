package com.daaw;

import com.daaw.AbstractC4512fJ0;

/* JADX INFO: renamed from: com.daaw.gj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4913gj {
    public static final void a(KContinuation kContinuation, Throwable th) throws Throwable {
        AbstractC4512fJ0.a aVar = AbstractC4512fJ0.B;
        kContinuation.x(AbstractC4512fJ0.a(AbstractC4801gJ0.a(th)));
        throw th;
    }

    public static final void b(KContinuation kContinuation, KContinuation kContinuation2) throws Throwable {
        try {
            KContinuation kContinuationB = H10.b(kContinuation);
            AbstractC4512fJ0.a aVar = AbstractC4512fJ0.B;
            AbstractC6456mC.c(kContinuationB, AbstractC4512fJ0.a(Unit.a), null, 2, null);
        } catch (Throwable th) {
            a(kContinuation2, th);
        }
    }

    public static final void c(KFunction2 kFunction2, Object obj, KContinuation kContinuation, KFunction1 nq) throws Throwable {
        try {
            KContinuation kContinuationB = H10.b(H10.a(kFunction2, obj, kContinuation));
            AbstractC4512fJ0.a aVar = AbstractC4512fJ0.B;
            AbstractC6456mC.b(kContinuationB, AbstractC4512fJ0.a(Unit.a), nq);
        } catch (Throwable th) {
            a(kContinuation, th);
        }
    }

    public static /* synthetic */ void d(KFunction2 kFunction2, Object obj, KContinuation kContinuation, KFunction1 nq, int i, Object obj2) throws Throwable {
        if ((i & 4) != 0) {
            nq = null;
        }
        c(kFunction2, obj, kContinuation, nq);
    }
}
