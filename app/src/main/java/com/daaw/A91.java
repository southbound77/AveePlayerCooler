package com.daaw;

import com.daaw.AbstractC4512fJ0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class A91 {
    public static final void a(KFunction2 kFunction2, Object obj, KContinuation kContinuation) {
        KContinuation kContinuationA = AbstractC7497pw.a(kContinuation);
        try {
            InterfaceC4684ft context = kContinuation.getContext();
            Object objC = AbstractC5010h31.c(context, null);
            try {
                Object objInvoke = ((KFunction2) V71.e(kFunction2, 2)).invoke(obj, kContinuationA);
                if (objInvoke != I10.c()) {
                    kContinuationA.x(AbstractC4512fJ0.a(objInvoke));
                }
            } finally {
                AbstractC5010h31.a(context, objC);
            }
        } catch (Throwable th) {
            AbstractC4512fJ0.a aVar = AbstractC4512fJ0.B;
            kContinuationA.x(AbstractC4512fJ0.a(AbstractC4801gJ0.a(th)));
        }
    }

    public static final Object b(ON0 on0, Object obj, KFunction2 kFunction2) {
        Object c2041Qn;
        try {
            c2041Qn = ((KFunction2) V71.e(kFunction2, 2)).invoke(obj, on0);
        } catch (Throwable th) {
            c2041Qn = new C2041Qn(th, false, 2, null);
        }
        if (c2041Qn == I10.c()) {
            return I10.c();
        }
        Object objK0 = on0.k0(c2041Qn);
        if (objK0 == AbstractC4167e40.b) {
            return I10.c();
        }
        if (objK0 instanceof C2041Qn) {
            throw ((C2041Qn) objK0).a;
        }
        return AbstractC4167e40.h(objK0);
    }

    public static final Object c(ON0 on0, Object obj, KFunction2 kFunction2) throws Throwable {
        Object c2041Qn;
        try {
            c2041Qn = ((KFunction2) V71.e(kFunction2, 2)).invoke(obj, on0);
        } catch (Throwable th) {
            c2041Qn = new C2041Qn(th, false, 2, null);
        }
        if (c2041Qn == I10.c()) {
            return I10.c();
        }
        Object objK0 = on0.k0(c2041Qn);
        if (objK0 == AbstractC4167e40.b) {
            return I10.c();
        }
        if (objK0 instanceof C2041Qn) {
            Throwable th2 = ((C2041Qn) objK0).a;
            if (!(th2 instanceof N31) || ((N31) th2).B != on0) {
                throw th2;
            }
            if (c2041Qn instanceof C2041Qn) {
                throw ((C2041Qn) c2041Qn).a;
            }
        } else {
            c2041Qn = AbstractC4167e40.h(objK0);
        }
        return c2041Qn;
    }
}
