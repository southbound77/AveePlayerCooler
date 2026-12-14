package com.daaw;

import com.daaw.InterfaceC4943gp;

/* JADX INFO: loaded from: classes.dex */
public abstract class VY0 {

    public static final class a extends Lambda implements KFunction0 {
        public final /* synthetic */ KFunction0 B;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KFunction0 lq) {
            super(0);
            this.B = lq;
        }

        @Override // com.daaw.KFunction0
        public final Object invoke() {
            return this.B.invoke();
        }
    }

    public static final class b extends Lambda implements KFunction2 {
        public final /* synthetic */ InterfaceC1073Hk0 B;
        public final /* synthetic */ KFunction2 C;
        public final /* synthetic */ int D;
        public final /* synthetic */ int E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1073Hk0 interfaceC1073Hk0, KFunction2 kFunction2, int i, int i2) {
            super(2);
            this.B = interfaceC1073Hk0;
            this.C = kFunction2;
            this.D = i;
            this.E = i2;
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            VY0.a(this.B, this.C, interfaceC5781jp, this.D | 1, this.E);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final class c extends Lambda implements KFunction0 {
        public final /* synthetic */ WY0 B;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(WY0 wy0) {
            super(0);
            this.B = wy0;
        }

        @Override // com.daaw.KFunction0
        public /* bridge */ /* synthetic */ Object invoke() {
            m33invoke();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m33invoke() {
            this.B.e();
        }
    }

    public static final class d extends Lambda implements KFunction1 {
        public final /* synthetic */ InterfaceC6258lW0 B;

        public static final class a implements InterfaceC8973vC {
            public final /* synthetic */ InterfaceC6258lW0 a;

            public a(InterfaceC6258lW0 interfaceC6258lW0) {
                this.a = interfaceC6258lW0;
            }

            @Override // com.daaw.InterfaceC8973vC
            public void a() {
                ((WY0) this.a.getValue()).d();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC6258lW0 interfaceC6258lW0) {
            super(1);
            this.B = interfaceC6258lW0;
        }

        @Override // com.daaw.KFunction1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8973vC invoke(C9252wC c9252wC) {
            KotlinIntrinsics.g(c9252wC, "$this$DisposableEffect");
            return new a(this.B);
        }
    }

    public static final class e extends Lambda implements KFunction2 {
        public final /* synthetic */ WY0 B;
        public final /* synthetic */ InterfaceC1073Hk0 C;
        public final /* synthetic */ KFunction2 D;
        public final /* synthetic */ int E;
        public final /* synthetic */ int F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(WY0 wy0, InterfaceC1073Hk0 interfaceC1073Hk0, KFunction2 kFunction2, int i, int i2) {
            super(2);
            this.B = wy0;
            this.C = interfaceC1073Hk0;
            this.D = kFunction2;
            this.E = i;
            this.F = i2;
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            VY0.b(this.B, this.C, this.D, interfaceC5781jp, this.E | 1, this.F);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final void a(InterfaceC1073Hk0 interfaceC1073Hk0, KFunction2 kFunction2, InterfaceC5781jp interfaceC5781jp, int i, int i2) {
        int i3;
        KFunction2 kFunction22;
        KotlinIntrinsics.g(kFunction2, "measurePolicy");
        InterfaceC5781jp interfaceC5781jpQ = interfaceC5781jp.q(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (interfaceC5781jpQ.P(interfaceC1073Hk0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= interfaceC5781jpQ.P(kFunction2) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && interfaceC5781jpQ.t()) {
            interfaceC5781jpQ.B();
            kFunction22 = kFunction2;
        } else {
            if (i4 != 0) {
                interfaceC1073Hk0 = InterfaceC1073Hk0.m;
            }
            InterfaceC1073Hk0 interfaceC1073Hk02 = interfaceC1073Hk0;
            interfaceC5781jpQ.e(-492369756);
            Object objF = interfaceC5781jpQ.f();
            if (objF == InterfaceC5781jp.a.a()) {
                objF = new WY0();
                interfaceC5781jpQ.H(objF);
            }
            interfaceC5781jpQ.L();
            WY0 wy0 = (WY0) objF;
            int i5 = i3 << 3;
            kFunction22 = kFunction2;
            b(wy0, interfaceC1073Hk02, kFunction22, interfaceC5781jpQ, (i5 & 112) | 8 | (i5 & 896), 0);
            interfaceC1073Hk0 = interfaceC1073Hk02;
        }
        QN0 qn0Z = interfaceC5781jpQ.z();
        if (qn0Z == null) {
            return;
        }
        qn0Z.a(new b(interfaceC1073Hk0, kFunction22, i, i2));
    }

    public static final void b(WY0 wy0, InterfaceC1073Hk0 interfaceC1073Hk0, KFunction2 kFunction2, InterfaceC5781jp interfaceC5781jp, int i, int i2) {
        KotlinIntrinsics.g(wy0, "state");
        KotlinIntrinsics.g(kFunction2, "measurePolicy");
        InterfaceC5781jp interfaceC5781jpQ = interfaceC5781jp.q(-511989831);
        if ((i2 & 2) != 0) {
            interfaceC1073Hk0 = InterfaceC1073Hk0.m;
        }
        InterfaceC1073Hk0 interfaceC1073Hk02 = interfaceC1073Hk0;
        AbstractC1300Jp abstractC1300JpD = AbstractC3540bp.d(interfaceC5781jpQ, 0);
        InterfaceC1073Hk0 interfaceC1073Hk0B = AbstractC5500ip.b(interfaceC5781jpQ, interfaceC1073Hk02);
        InterfaceC4988gz interfaceC4988gz = (InterfaceC4988gz) interfaceC5781jpQ.O(AbstractC2259Sp.d());
        EnumC7560q90 enumC7560q90 = (EnumC7560q90) interfaceC5781jpQ.O(AbstractC2259Sp.g());
        InterfaceC2733Xd1 interfaceC2733Xd1 = (InterfaceC2733Xd1) interfaceC5781jpQ.O(AbstractC2259Sp.i());
        KFunction0 lqA = E90.u0.a();
        interfaceC5781jpQ.e(1886828752);
        if (!AbstractC2988Zp0.a(interfaceC5781jpQ.v())) {
            AbstractC3540bp.c();
        }
        interfaceC5781jpQ.A();
        if (interfaceC5781jpQ.n()) {
            interfaceC5781jpQ.E(new a(lqA));
        } else {
            interfaceC5781jpQ.G();
        }
        InterfaceC5781jp interfaceC5781jpA = AbstractC5987ka1.a(interfaceC5781jpQ);
        AbstractC5987ka1.b(interfaceC5781jpA, wy0, wy0.h());
        AbstractC5987ka1.b(interfaceC5781jpA, abstractC1300JpD, wy0.f());
        InterfaceC4943gp.a aVar = InterfaceC4943gp.d;
        AbstractC5987ka1.b(interfaceC5781jpA, interfaceC1073Hk0B, aVar.e());
        AbstractC5987ka1.b(interfaceC5781jpA, kFunction2, wy0.g());
        AbstractC5987ka1.b(interfaceC5781jpA, interfaceC4988gz, aVar.b());
        AbstractC5987ka1.b(interfaceC5781jpA, enumC7560q90, aVar.c());
        AbstractC5987ka1.b(interfaceC5781jpA, interfaceC2733Xd1, aVar.f());
        interfaceC5781jpQ.M();
        interfaceC5781jpQ.L();
        interfaceC5781jpQ.e(-607848778);
        if (!interfaceC5781jpQ.t()) {
            AbstractC8420tF.g(new c(wy0), interfaceC5781jpQ, 0);
        }
        interfaceC5781jpQ.L();
        InterfaceC6258lW0 interfaceC6258lW0I = AbstractC7923rU0.i(wy0, interfaceC5781jpQ, 8);
        Unit unit = Unit.a;
        interfaceC5781jpQ.e(1157296644);
        boolean zP = interfaceC5781jpQ.P(interfaceC6258lW0I);
        Object objF = interfaceC5781jpQ.f();
        if (zP || objF == InterfaceC5781jp.a.a()) {
            objF = new d(interfaceC6258lW0I);
            interfaceC5781jpQ.H(objF);
        }
        interfaceC5781jpQ.L();
        AbstractC8420tF.a(unit, (KFunction1) objF, interfaceC5781jpQ, 0);
        QN0 qn0Z = interfaceC5781jpQ.z();
        if (qn0Z == null) {
            return;
        }
        qn0Z.a(new e(wy0, interfaceC1073Hk02, kFunction2, i, i2));
    }
}
