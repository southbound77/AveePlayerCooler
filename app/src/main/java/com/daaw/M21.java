package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public final class M21 {
    public R11 a;
    public final long b;
    public KFunction1 c;
    public InterfaceC5383iP0 d;
    public InterfaceC7002o90 e;
    public A21 f;
    public long g;
    public long h;
    public final InterfaceC8007rm0 i;

    public static final class a extends Lambda implements KFunction1 {
        public static final a B = new a();

        public a() {
            super(1);
        }

        public final void a(A21 a21) {
            KotlinIntrinsics.g(a21, "it");
        }

        @Override // com.daaw.KFunction1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((A21) obj);
            return Unit.a;
        }
    }

    public M21(R11 r11, long j) {
        KotlinIntrinsics.g(r11, "textDelegate");
        this.a = r11;
        this.b = j;
        this.c = a.B;
        this.g = C9982yp0.b.c();
        this.h = C2559Vm.b.g();
        this.i = AbstractC7923rU0.d(Unit.a, AbstractC7923rU0.f());
    }

    public final Unit a() {
        this.i.getValue();
        return Unit.a;
    }

    public final InterfaceC7002o90 b() {
        return this.e;
    }

    public final A21 c() {
        return this.f;
    }

    public final KFunction1 d() {
        return this.c;
    }

    public final long e() {
        return this.g;
    }

    public final InterfaceC5383iP0 f() {
        return this.d;
    }

    public final long g() {
        return this.b;
    }

    public final R11 h() {
        return this.a;
    }

    public final void i(Unit unit) {
        this.i.setValue(unit);
    }

    public final void j(InterfaceC7002o90 interfaceC7002o90) {
        this.e = interfaceC7002o90;
    }

    public final void k(A21 a21) {
        i(Unit.a);
        this.f = a21;
    }

    public final void l(KFunction1 nq) {
        KotlinIntrinsics.g(nq, "<set-?>");
        this.c = nq;
    }

    public final void m(long j) {
        this.g = j;
    }

    public final void n(long j) {
        this.h = j;
    }

    public final void o(R11 r11) {
        KotlinIntrinsics.g(r11, "<set-?>");
        this.a = r11;
    }
}
