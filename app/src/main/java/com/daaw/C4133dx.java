package com.daaw;

/* JADX INFO: renamed from: com.daaw.dx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4133dx implements BD {
    public final KFunction1 a;
    public final InterfaceC9535xD b;
    public final C0769Em0 c;

    /* JADX INFO: renamed from: com.daaw.dx$a */
    public static final class a extends SuspendLambda implements KFunction2 {
        public int F;
        public final /* synthetic */ EnumC9130vm0 H;
        public final /* synthetic */ KFunction2 I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EnumC9130vm0 enumC9130vm0, KFunction2 kFunction2, KContinuation kContinuation) {
            super(2, kContinuation);
            this.H = enumC9130vm0;
            this.I = kFunction2;
        }

        @Override // com.daaw.BaseContinuationImpl
        public final KContinuation a(Object obj, KContinuation kContinuation) {
            return C4133dx.this.new a(this.H, this.I, kContinuation);
        }

        @Override // com.daaw.BaseContinuationImpl
        public final Object q(Object obj) throws Throwable {
            Object objC = I10.c();
            int i = this.F;
            if (i == 0) {
                AbstractC4801gJ0.b(obj);
                C0769Em0 c0769Em0 = C4133dx.this.c;
                InterfaceC9535xD interfaceC9535xD = C4133dx.this.b;
                EnumC9130vm0 enumC9130vm0 = this.H;
                KFunction2 kFunction2 = this.I;
                this.F = 1;
                if (c0769Em0.f(interfaceC9535xD, enumC9130vm0, kFunction2, this) == objC) {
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
        public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
            return ((a) a(interfaceC7484pt, kContinuation)).q(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.daaw.dx$b */
    public static final class b implements InterfaceC9535xD {
        public b() {
        }

        @Override // com.daaw.InterfaceC9535xD
        public void a(float f) {
            C4133dx.this.d().invoke(Float.valueOf(f));
        }
    }

    public C4133dx(KFunction1 nq) {
        KotlinIntrinsics.g(nq, "onDelta");
        this.a = nq;
        this.b = new b();
        this.c = new C0769Em0();
    }

    @Override // com.daaw.BD
    public Object a(EnumC9130vm0 enumC9130vm0, KFunction2 kFunction2, KContinuation kContinuation) {
        Object objE = AbstractC7763qt.e(new a(enumC9130vm0, kFunction2, null), kContinuation);
        return objE == I10.c() ? objE : Unit.a;
    }

    public final KFunction1 d() {
        return this.a;
    }
}
