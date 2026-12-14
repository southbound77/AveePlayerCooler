package com.daaw;

/* JADX INFO: renamed from: com.daaw.Gj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0966Gj1 {
    public static final Object a(KContinuation kContinuation) {
        Object objC;
        InterfaceC4684ft context = kContinuation.getContext();
        AbstractC3053a40.i(context);
        KContinuation kContinuationB = H10.b(kContinuation);
        C6177lC c6177lC = kContinuationB instanceof C6177lC ? (C6177lC) kContinuationB : null;
        if (c6177lC == null) {
            objC = Unit.a;
        } else {
            if (c6177lC.E.i1(context)) {
                c6177lC.k(context, Unit.a);
            } else {
                C0862Fj1 c0862Fj1 = new C0862Fj1();
                InterfaceC4684ft interfaceC4684ftU = context.U(c0862Fj1);
                Unit unit = Unit.a;
                c6177lC.k(interfaceC4684ftU, unit);
                objC = (!c0862Fj1.C || AbstractC6456mC.d(c6177lC)) ? I10.c() : unit;
            }
            objC = I10.c();
        }
        if (objC == I10.c()) {
            AbstractC7497pw.c(kContinuation);
        }
        return objC == I10.c() ? objC : Unit.a;
    }
}
