package com.daaw;

/* JADX INFO: loaded from: classes3.dex */
public abstract class H10 {

    public static final class a extends AbstractC3955dJ0 {
        public int C;
        public final /* synthetic */ KFunction2 D;
        public final /* synthetic */ Object E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KContinuation kContinuation, KFunction2 kFunction2, Object obj) {
            super(kContinuation);
            this.D = kFunction2;
            this.E = obj;
            KotlinIntrinsics.e(kContinuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // com.daaw.BaseContinuationImpl
        public Object q(Object obj) throws Throwable {
            int i = this.C;
            if (i == 0) {
                this.C = 1;
                AbstractC4801gJ0.b(obj);
                KotlinIntrinsics.e(this.D, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((KFunction2) V71.e(this.D, 2)).invoke(this.E, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.C = 2;
            AbstractC4801gJ0.b(obj);
            return obj;
        }
    }

    public static final class b extends ContinuationImpl {
        public int E;
        public final /* synthetic */ KFunction2 F;
        public final /* synthetic */ Object G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(KContinuation kContinuation, InterfaceC4684ft interfaceC4684ft, KFunction2 kFunction2, Object obj) {
            super(kContinuation, interfaceC4684ft);
            this.F = kFunction2;
            this.G = obj;
            KotlinIntrinsics.e(kContinuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // com.daaw.BaseContinuationImpl
        public Object q(Object obj) throws Throwable {
            int i = this.E;
            if (i == 0) {
                this.E = 1;
                AbstractC4801gJ0.b(obj);
                KotlinIntrinsics.e(this.F, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                return ((KFunction2) V71.e(this.F, 2)).invoke(this.G, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.E = 2;
            AbstractC4801gJ0.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static KContinuation a(KFunction2 kFunction2, Object obj, KContinuation kContinuation) {
        KotlinIntrinsics.g(kFunction2, "<this>");
        KotlinIntrinsics.g(kContinuation, "completion");
        KContinuation kContinuationA = AbstractC7497pw.a(kContinuation);
        if (kFunction2 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) kFunction2).a(obj, kContinuationA);
        }
        InterfaceC4684ft context = kContinuationA.getContext();
        return context == EmptyCoroutineContext.B ? new a(kContinuationA, kFunction2, obj) : new b(kContinuationA, context, kFunction2, obj);
    }

    public static KContinuation b(KContinuation kContinuation) {
        KContinuation kContinuationT;
        KotlinIntrinsics.g(kContinuation, "<this>");
        ContinuationImpl continuationImpl = kContinuation instanceof ContinuationImpl ? (ContinuationImpl) kContinuation : null;
        return (continuationImpl == null || (kContinuationT = continuationImpl.t()) == null) ? kContinuation : kContinuationT;
    }
}
