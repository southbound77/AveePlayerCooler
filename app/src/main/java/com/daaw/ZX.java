package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public final class ZX implements InterfaceC3578bx0, InterfaceC3299ax0 {
    public final BD a;
    public InterfaceC9535xD b;

    public static final class a extends SuspendLambda implements KFunction2 {
        public int F;
        public /* synthetic */ Object G;
        public final /* synthetic */ KFunction2 I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KFunction2 kFunction2, KContinuation kContinuation) {
            super(2, kContinuation);
            this.I = kFunction2;
        }

        @Override // com.daaw.BaseContinuationImpl
        public final KContinuation a(Object obj, KContinuation kContinuation) {
            a aVar = ZX.this.new a(this.I, kContinuation);
            aVar.G = obj;
            return aVar;
        }

        @Override // com.daaw.BaseContinuationImpl
        public final Object q(Object obj) throws Throwable {
            Object objC = I10.c();
            int i = this.F;
            if (i == 0) {
                AbstractC4801gJ0.b(obj);
                ZX.this.c((InterfaceC9535xD) this.G);
                KFunction2 kFunction2 = this.I;
                ZX zx = ZX.this;
                this.F = 1;
                if (kFunction2.invoke(zx, this) == objC) {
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
        public final Object invoke(InterfaceC9535xD interfaceC9535xD, KContinuation kContinuation) {
            return ((a) a(interfaceC9535xD, kContinuation)).q(Unit.a);
        }
    }

    public ZX(BD bd) {
        KotlinIntrinsics.g(bd, "origin");
        this.a = bd;
    }

    @Override // com.daaw.InterfaceC3578bx0
    public Object a(EnumC9130vm0 enumC9130vm0, KFunction2 kFunction2, KContinuation kContinuation) {
        Object objA = this.a.a(enumC9130vm0, new a(kFunction2, null), kContinuation);
        return objA == I10.c() ? objA : Unit.a;
    }

    @Override // com.daaw.InterfaceC3299ax0
    public void b(float f, long j) {
        InterfaceC9535xD interfaceC9535xD = this.b;
        if (interfaceC9535xD != null) {
            interfaceC9535xD.a(f);
        }
    }

    public final void c(InterfaceC9535xD interfaceC9535xD) {
        this.b = interfaceC9535xD;
    }
}
