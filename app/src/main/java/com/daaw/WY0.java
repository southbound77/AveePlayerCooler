package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public final class WY0 {
    public final YY0 a;
    public J90 b;
    public final KFunction2 c;
    public final KFunction2 d;
    public final KFunction2 e;

    public static final class a extends Lambda implements KFunction2 {
        public a() {
            super(2);
        }

        public final void a(E90 e90, AbstractC1300Jp abstractC1300Jp) {
            KotlinIntrinsics.g(e90, "$this$null");
            KotlinIntrinsics.g(abstractC1300Jp, "it");
            WY0.this.i().m(abstractC1300Jp);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((E90) obj, (AbstractC1300Jp) obj2);
            return Unit.a;
        }
    }

    public static final class b extends Lambda implements KFunction2 {
        public b() {
            super(2);
        }

        public final void a(E90 e90, KFunction2 kFunction2) {
            KotlinIntrinsics.g(e90, "$this$null");
            KotlinIntrinsics.g(kFunction2, "it");
            e90.e(WY0.this.i().d(kFunction2));
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((E90) obj, (KFunction2) obj2);
            return Unit.a;
        }
    }

    public static final class c extends Lambda implements KFunction2 {
        public c() {
            super(2);
        }

        public final void a(E90 e90, WY0 wy0) {
            KotlinIntrinsics.g(e90, "$this$null");
            KotlinIntrinsics.g(wy0, "it");
            WY0 wy02 = WY0.this;
            J90 j90N0 = e90.n0();
            if (j90N0 == null) {
                j90N0 = new J90(e90, WY0.this.a);
                e90.k1(j90N0);
            }
            wy02.b = j90N0;
            WY0.this.i().j();
            WY0.this.i().n(WY0.this.a);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((E90) obj, (WY0) obj2);
            return Unit.a;
        }
    }

    public WY0(YY0 yy0) {
        KotlinIntrinsics.g(yy0, "slotReusePolicy");
        this.a = yy0;
        this.c = new c();
        this.d = new a();
        this.e = new b();
    }

    public final void d() {
        i().f();
    }

    public final void e() {
        i().h();
    }

    public final KFunction2 f() {
        return this.d;
    }

    public final KFunction2 g() {
        return this.e;
    }

    public final KFunction2 h() {
        return this.c;
    }

    public final J90 i() {
        J90 j90 = this.b;
        if (j90 != null) {
            return j90;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    public WY0() {
        this(C6056ko0.a);
    }
}
