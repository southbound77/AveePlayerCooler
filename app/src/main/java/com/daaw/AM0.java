package com.daaw;

import com.daaw.InterfaceC4684ft;

/* JADX INFO: loaded from: classes4.dex */
public final class AM0 extends ContinuationImpl implements InterfaceC7337pN, InterfaceC8320st {
    public final InterfaceC7337pN E;
    public final InterfaceC4684ft F;
    public final int G;
    public InterfaceC4684ft H;
    public KContinuation I;

    public static final class a extends Lambda implements KFunction2 {
        public static final a B = new a();

        public a() {
            super(2);
        }

        public final Integer a(int i, InterfaceC4684ft.b bVar) {
            return Integer.valueOf(i + 1);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (InterfaceC4684ft.b) obj2);
        }
    }

    public AM0(InterfaceC7337pN interfaceC7337pN, InterfaceC4684ft interfaceC4684ft) {
        super(C5777jo0.B, EmptyCoroutineContext.B);
        this.E = interfaceC7337pN;
        this.F = interfaceC4684ft;
        this.G = ((Number) interfaceC4684ft.c1(0, a.B)).intValue();
    }

    @Override // com.daaw.InterfaceC7337pN
    public Object c(Object obj, KContinuation kContinuation) {
        try {
            Object objW = w(kContinuation, obj);
            if (objW == I10.c()) {
                AbstractC7497pw.c(kContinuation);
            }
            return objW == I10.c() ? objW : Unit.a;
        } catch (Throwable th) {
            this.H = new C6181lD(th, kContinuation.getContext());
            throw th;
        }
    }

    @Override // com.daaw.ContinuationImpl, com.daaw.KContinuation
    public InterfaceC4684ft getContext() {
        InterfaceC4684ft interfaceC4684ft = this.H;
        return interfaceC4684ft == null ? EmptyCoroutineContext.B : interfaceC4684ft;
    }

    @Override // com.daaw.BaseContinuationImpl, com.daaw.InterfaceC8320st
    public InterfaceC8320st h() {
        KContinuation kContinuation = this.I;
        if (kContinuation instanceof InterfaceC8320st) {
            return (InterfaceC8320st) kContinuation;
        }
        return null;
    }

    @Override // com.daaw.BaseContinuationImpl
    public StackTraceElement n() {
        return null;
    }

    @Override // com.daaw.BaseContinuationImpl
    public Object q(Object obj) {
        Throwable thB = AbstractC4512fJ0.b(obj);
        if (thB != null) {
            this.H = new C6181lD(thB, getContext());
        }
        KContinuation kContinuation = this.I;
        if (kContinuation != null) {
            kContinuation.x(obj);
        }
        return I10.c();
    }

    @Override // com.daaw.ContinuationImpl, com.daaw.BaseContinuationImpl
    public void s() {
        super.s();
    }

    public final void u(InterfaceC4684ft interfaceC4684ft, InterfaceC4684ft interfaceC4684ft2, Object obj) {
        if (interfaceC4684ft2 instanceof C6181lD) {
            z((C6181lD) interfaceC4684ft2, obj);
        }
        CM0.a(this, interfaceC4684ft);
    }

    public final Object w(KContinuation kContinuation, Object obj) {
        InterfaceC4684ft context = kContinuation.getContext();
        AbstractC3053a40.i(context);
        InterfaceC4684ft interfaceC4684ft = this.H;
        if (interfaceC4684ft != context) {
            u(context, interfaceC4684ft, obj);
            this.H = context;
        }
        this.I = kContinuation;
        InterfaceC3986dR interfaceC3986dR = BM0.a;
        InterfaceC7337pN interfaceC7337pN = this.E;
        KotlinIntrinsics.e(interfaceC7337pN, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        KotlinIntrinsics.e(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = interfaceC3986dR.invoke(interfaceC7337pN, obj, this);
        if (!KotlinIntrinsics.c(objInvoke, I10.c())) {
            this.I = null;
        }
        return objInvoke;
    }

    public final void z(C6181lD c6181lD, Object obj) {
        throw new IllegalStateException(AbstractC8497tY0.e("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + c6181lD.B + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }
}
