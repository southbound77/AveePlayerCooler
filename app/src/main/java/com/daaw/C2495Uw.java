package com.daaw;

import android.view.Choreographer;
import com.daaw.AbstractC4512fJ0;
import com.daaw.InterfaceC4684ft;
import com.daaw.InterfaceC5203hl0;

/* JADX INFO: renamed from: com.daaw.Uw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2495Uw implements InterfaceC5203hl0 {
    public static final C2495Uw B = new C2495Uw();
    public static final Choreographer C = (Choreographer) AbstractC8539th.e(C7850rC.c().m1(), new a(null));

    /* JADX INFO: renamed from: com.daaw.Uw$a */
    public static final class a extends SuspendLambda implements KFunction2 {
        public int F;

        public a(KContinuation kContinuation) {
            super(2, kContinuation);
        }

        @Override // com.daaw.BaseContinuationImpl
        public final KContinuation a(Object obj, KContinuation kContinuation) {
            return new a(kContinuation);
        }

        @Override // com.daaw.BaseContinuationImpl
        public final Object q(Object obj) throws Throwable {
            I10.c();
            if (this.F != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4801gJ0.b(obj);
            return Choreographer.getInstance();
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
            return ((a) a(interfaceC7484pt, kContinuation)).q(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Uw$b */
    public static final class b extends Lambda implements KFunction1 {
        public final /* synthetic */ Choreographer.FrameCallback B;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Choreographer.FrameCallback frameCallback) {
            super(1);
            this.B = frameCallback;
        }

        public final void a(Throwable th) {
            C2495Uw.C.removeFrameCallback(this.B);
        }

        @Override // com.daaw.KFunction1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Uw$c */
    public static final class c implements Choreographer.FrameCallback {
        public final /* synthetic */ InterfaceC3788cj B;
        public final /* synthetic */ KFunction1 C;

        public c(InterfaceC3788cj interfaceC3788cj, KFunction1 nq) {
            this.B = interfaceC3788cj;
            this.C = nq;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            Object objA;
            InterfaceC3788cj interfaceC3788cj = this.B;
            C2495Uw c2495Uw = C2495Uw.B;
            KFunction1 nq = this.C;
            try {
                AbstractC4512fJ0.a aVar = AbstractC4512fJ0.B;
                objA = AbstractC4512fJ0.a(nq.invoke(Long.valueOf(j)));
            } catch (Throwable th) {
                AbstractC4512fJ0.a aVar2 = AbstractC4512fJ0.B;
                objA = AbstractC4512fJ0.a(AbstractC4801gJ0.a(th));
            }
            interfaceC3788cj.x(objA);
        }
    }

    @Override // com.daaw.InterfaceC4684ft
    public InterfaceC4684ft Q0(InterfaceC4684ft.c cVar) {
        return InterfaceC5203hl0.a.c(this, cVar);
    }

    @Override // com.daaw.InterfaceC4684ft
    public InterfaceC4684ft U(InterfaceC4684ft interfaceC4684ft) {
        return InterfaceC5203hl0.a.d(this, interfaceC4684ft);
    }

    @Override // com.daaw.InterfaceC4684ft.b, com.daaw.InterfaceC4684ft
    public InterfaceC4684ft.b a(InterfaceC4684ft.c cVar) {
        return InterfaceC5203hl0.a.b(this, cVar);
    }

    @Override // com.daaw.InterfaceC4684ft
    public Object c1(Object obj, KFunction2 kFunction2) {
        return InterfaceC5203hl0.a.a(this, obj, kFunction2);
    }

    @Override // com.daaw.InterfaceC4684ft.b
    public /* synthetic */ InterfaceC4684ft.c getKey() {
        return AbstractC4924gl0.a(this);
    }

    @Override // com.daaw.InterfaceC5203hl0
    public Object p0(KFunction1 nq, KContinuation kContinuation) {
        C4067dj c4067dj = new C4067dj(H10.b(kContinuation), 1);
        c4067dj.y();
        c cVar = new c(c4067dj, nq);
        C.postFrameCallback(cVar);
        c4067dj.r(new b(cVar));
        Object objU = c4067dj.u();
        if (objU == I10.c()) {
            AbstractC7497pw.c(kContinuation);
        }
        return objU;
    }
}
