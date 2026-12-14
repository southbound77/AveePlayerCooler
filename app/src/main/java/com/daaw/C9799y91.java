package com.daaw;

/* JADX INFO: renamed from: com.daaw.y91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C9799y91 implements InterfaceC7337pN {
    public final InterfaceC4684ft B;
    public final Object C;
    public final KFunction2 D;

    /* JADX INFO: renamed from: com.daaw.y91$a */
    public static final class a extends SuspendLambda implements KFunction2 {
        public int F;
        public /* synthetic */ Object G;
        public final /* synthetic */ InterfaceC7337pN H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC7337pN interfaceC7337pN, KContinuation kContinuation) {
            super(2, kContinuation);
            this.H = interfaceC7337pN;
        }

        @Override // com.daaw.BaseContinuationImpl
        public final KContinuation a(Object obj, KContinuation kContinuation) {
            a aVar = new a(this.H, kContinuation);
            aVar.G = obj;
            return aVar;
        }

        @Override // com.daaw.BaseContinuationImpl
        public final Object q(Object obj) throws Throwable {
            Object objC = I10.c();
            int i = this.F;
            if (i == 0) {
                AbstractC4801gJ0.b(obj);
                Object obj2 = this.G;
                InterfaceC7337pN interfaceC7337pN = this.H;
                this.F = 1;
                if (interfaceC7337pN.c(obj2, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4801gJ0.b(obj);
            }
            return Unit.a;
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, KContinuation kContinuation) {
            return ((a) a(obj, kContinuation)).q(Unit.a);
        }
    }

    public C9799y91(InterfaceC7337pN interfaceC7337pN, InterfaceC4684ft interfaceC4684ft) {
        this.B = interfaceC4684ft;
        this.C = AbstractC5010h31.b(interfaceC4684ft);
        this.D = new a(interfaceC7337pN, null);
    }

    @Override // com.daaw.InterfaceC7337pN
    public Object c(Object obj, KContinuation kContinuation) {
        Object objB = AbstractC4639fk.b(this.B, obj, this.C, this.D, kContinuation);
        return objB == I10.c() ? objB : Unit.a;
    }
}
