package com.daaw;

import com.daaw.C1032Ha;
import com.daaw.H3;
import com.daaw.InterfaceC1073Hk0;
import com.daaw.InterfaceC4943gp;
import org.conscrypt.PSKKeyManager;

/* JADX INFO: renamed from: com.daaw.Yh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class ButtonKt {

    /* JADX INFO: renamed from: com.daaw.Yh$a */
    public static final class a extends Lambda implements KFunction2 {
        public final /* synthetic */ InterfaceC6258lW0 B;
        public final /* synthetic */ InterfaceC6643ms0 C;
        public final /* synthetic */ InterfaceC3986dR D;
        public final /* synthetic */ int E;

        /* JADX INFO: renamed from: com.daaw.Yh$a$a, reason: collision with other inner class name */
        public static final class C0135a extends Lambda implements KFunction2 {
            public final /* synthetic */ InterfaceC6643ms0 B;
            public final /* synthetic */ InterfaceC3986dR C;
            public final /* synthetic */ int D;

            /* JADX INFO: renamed from: com.daaw.Yh$a$a$a, reason: collision with other inner class name */
            public static final class C0136a extends Lambda implements KFunction2 {
                public final /* synthetic */ InterfaceC6643ms0 B;
                public final /* synthetic */ InterfaceC3986dR C;
                public final /* synthetic */ int D;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0136a(InterfaceC6643ms0 interfaceC6643ms0, InterfaceC3986dR interfaceC3986dR, int i) {
                    super(2);
                    this.B = interfaceC6643ms0;
                    this.C = interfaceC3986dR;
                    this.D = i;
                }

                public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
                    if ((i & 11) == 2 && interfaceC5781jp.t()) {
                        interfaceC5781jp.B();
                        return;
                    }
                    if (AbstractC6348lp.O()) {
                        AbstractC6348lp.Z(-630330208, i, -1, "androidx.compose.material.Button.<anonymous>.<anonymous>.<anonymous> (Button.kt:117)");
                    }
                    InterfaceC1073Hk0.a aVar = InterfaceC1073Hk0.m;
                    C2643Wh c2643Wh = C2643Wh.a;
                    InterfaceC1073Hk0 interfaceC1073Hk0C = AbstractC6085ks0.c(AT0.g(aVar, c2643Wh.e(), c2643Wh.d()), this.B);
                    C1032Ha.e eVarA = C1032Ha.a.a();
                    H3.c cVarD = H3.a.d();
                    InterfaceC3986dR interfaceC3986dR = this.C;
                    int i2 = ((this.D >> 18) & 7168) | 432;
                    interfaceC5781jp.e(693286680);
                    InterfaceC0957Gh0 interfaceC0957Gh0A = AbstractC6768nK0.a(eVarA, cVarD, interfaceC5781jp, 54);
                    interfaceC5781jp.e(-1323940314);
                    InterfaceC4988gz interfaceC4988gz = (InterfaceC4988gz) interfaceC5781jp.O(AbstractC2259Sp.d());
                    EnumC7560q90 enumC7560q90 = (EnumC7560q90) interfaceC5781jp.O(AbstractC2259Sp.g());
                    InterfaceC2733Xd1 interfaceC2733Xd1 = (InterfaceC2733Xd1) interfaceC5781jp.O(AbstractC2259Sp.i());
                    InterfaceC4943gp.a aVar2 = InterfaceC4943gp.d;
                    KFunction0 lqA = aVar2.a();
                    InterfaceC3986dR interfaceC3986dRA = B90.a(interfaceC1073Hk0C);
                    if (!AbstractC2988Zp0.a(interfaceC5781jp.v())) {
                        AbstractC3540bp.c();
                    }
                    interfaceC5781jp.s();
                    if (interfaceC5781jp.n()) {
                        interfaceC5781jp.E(lqA);
                    } else {
                        interfaceC5781jp.G();
                    }
                    interfaceC5781jp.u();
                    InterfaceC5781jp interfaceC5781jpA = AbstractC5987ka1.a(interfaceC5781jp);
                    AbstractC5987ka1.b(interfaceC5781jpA, interfaceC0957Gh0A, aVar2.d());
                    AbstractC5987ka1.b(interfaceC5781jpA, interfaceC4988gz, aVar2.b());
                    AbstractC5987ka1.b(interfaceC5781jpA, enumC7560q90, aVar2.c());
                    AbstractC5987ka1.b(interfaceC5781jpA, interfaceC2733Xd1, aVar2.f());
                    interfaceC5781jp.i();
                    interfaceC3986dRA.invoke(GT0.a(GT0.b(interfaceC5781jp)), interfaceC5781jp, 0);
                    interfaceC5781jp.e(2058660585);
                    interfaceC5781jp.e(-678309503);
                    interfaceC3986dR.invoke(C7326pK0.a, interfaceC5781jp, Integer.valueOf(((i2 >> 6) & 112) | 6));
                    interfaceC5781jp.L();
                    interfaceC5781jp.L();
                    interfaceC5781jp.M();
                    interfaceC5781jp.L();
                    interfaceC5781jp.L();
                    if (AbstractC6348lp.O()) {
                        AbstractC6348lp.Y();
                    }
                }

                @Override // com.daaw.KFunction2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0135a(InterfaceC6643ms0 interfaceC6643ms0, InterfaceC3986dR interfaceC3986dR, int i) {
                super(2);
                this.B = interfaceC6643ms0;
                this.C = interfaceC3986dR;
                this.D = i;
            }

            public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
                if ((i & 11) == 2 && interfaceC5781jp.t()) {
                    interfaceC5781jp.B();
                    return;
                }
                if (AbstractC6348lp.O()) {
                    AbstractC6348lp.Z(-1699085201, i, -1, "androidx.compose.material.Button.<anonymous>.<anonymous> (Button.kt:114)");
                }
                TextKt.a(C6309lh0.a.c(interfaceC5781jp, 6).c(), AbstractC1815Oo.b(interfaceC5781jp, -630330208, true, new C0136a(this.B, this.C, this.D)), interfaceC5781jp, 48);
                if (AbstractC6348lp.O()) {
                    AbstractC6348lp.Y();
                }
            }

            @Override // com.daaw.KFunction2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC6258lW0 interfaceC6258lW0, InterfaceC6643ms0 interfaceC6643ms0, InterfaceC3986dR interfaceC3986dR, int i) {
            super(2);
            this.B = interfaceC6258lW0;
            this.C = interfaceC6643ms0;
            this.D = interfaceC3986dR;
            this.E = i;
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            if ((i & 11) == 2 && interfaceC5781jp.t()) {
                interfaceC5781jp.B();
                return;
            }
            if (AbstractC6348lp.O()) {
                AbstractC6348lp.Z(7524271, i, -1, "androidx.compose.material.Button.<anonymous> (Button.kt:113)");
            }
            AbstractC2153Rp.a(new C7011oB0[]{AbstractC2579Vr.a().c(Float.valueOf(C2559Vm.p(ButtonKt.b(this.B))))}, AbstractC1815Oo.b(interfaceC5781jp, -1699085201, true, new C0135a(this.C, this.D, this.E)), interfaceC5781jp, 56);
            if (AbstractC6348lp.O()) {
                AbstractC6348lp.Y();
            }
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Yh$b */
    public static final class b extends Lambda implements KFunction2 {
        public final /* synthetic */ KFunction0 B;
        public final /* synthetic */ InterfaceC1073Hk0 C;
        public final /* synthetic */ boolean D;
        public final /* synthetic */ InterfaceC4650fm0 E;
        public final /* synthetic */ InterfaceC2747Xh F;
        public final /* synthetic */ InterfaceC5391iR0 G;
        public final /* synthetic */ InterfaceC2539Vh H;
        public final /* synthetic */ InterfaceC6643ms0 I;
        public final /* synthetic */ InterfaceC3986dR J;
        public final /* synthetic */ int K;
        public final /* synthetic */ int L;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(KFunction0 lq, InterfaceC1073Hk0 interfaceC1073Hk0, boolean z, InterfaceC4650fm0 interfaceC4650fm0, InterfaceC2747Xh interfaceC2747Xh, InterfaceC5391iR0 interfaceC5391iR0, AbstractC7419pg abstractC7419pg, InterfaceC2539Vh interfaceC2539Vh, InterfaceC6643ms0 interfaceC6643ms0, InterfaceC3986dR interfaceC3986dR, int i, int i2) {
            super(2);
            this.B = lq;
            this.C = interfaceC1073Hk0;
            this.D = z;
            this.E = interfaceC4650fm0;
            this.F = interfaceC2747Xh;
            this.G = interfaceC5391iR0;
            this.H = interfaceC2539Vh;
            this.I = interfaceC6643ms0;
            this.J = interfaceC3986dR;
            this.K = i;
            this.L = i2;
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            ButtonKt.a(this.B, this.C, this.D, this.E, this.F, this.G, null, this.H, this.I, this.J, interfaceC5781jp, this.K | 1, this.L);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0310 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.daaw.KFunction0 r39, com.daaw.InterfaceC1073Hk0 r40, boolean r41, com.daaw.InterfaceC4650fm0 r42, com.daaw.InterfaceC2747Xh r43, com.daaw.InterfaceC5391iR0 r44, com.daaw.AbstractC7419pg r45, com.daaw.InterfaceC2539Vh r46, com.daaw.InterfaceC6643ms0 r47, com.daaw.InterfaceC3986dR r48, com.daaw.InterfaceC5781jp r49, int r50, int r51) {
        /*
            Method dump skipped, instruction units count: 801
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daaw.AbstractC2851Yh.a(com.daaw.LQ, com.daaw.Hk0, boolean, com.daaw.fm0, com.daaw.Xh, com.daaw.iR0, com.daaw.pg, com.daaw.Vh, com.daaw.ms0, com.daaw.dR, com.daaw.jp, int, int):void");
    }

    public static final long b(InterfaceC6258lW0 interfaceC6258lW0) {
        return ((C2559Vm) interfaceC6258lW0.getValue()).w();
    }

    public static final void c(KFunction0 lq, InterfaceC1073Hk0 interfaceC1073Hk0, boolean z, InterfaceC4650fm0 interfaceC4650fm0, InterfaceC2747Xh interfaceC2747Xh, InterfaceC5391iR0 interfaceC5391iR0, AbstractC7419pg abstractC7419pg, InterfaceC2539Vh interfaceC2539Vh, InterfaceC6643ms0 interfaceC6643ms0, InterfaceC3986dR interfaceC3986dR, InterfaceC5781jp interfaceC5781jp, int i, int i2) {
        InterfaceC4650fm0 interfaceC4650fm02;
        KotlinIntrinsics.g(lq, "onClick");
        KotlinIntrinsics.g(interfaceC3986dR, "content");
        interfaceC5781jp.e(288797557);
        InterfaceC1073Hk0 interfaceC1073Hk02 = (i2 & 2) != 0 ? InterfaceC1073Hk0.m : interfaceC1073Hk0;
        boolean z2 = (i2 & 4) != 0 ? true : z;
        if ((i2 & 8) != 0) {
            interfaceC5781jp.e(-492369756);
            Object objF = interfaceC5781jp.f();
            if (objF == InterfaceC5781jp.a.a()) {
                objF = AbstractC3038a10.a();
                interfaceC5781jp.H(objF);
            }
            interfaceC5781jp.L();
            interfaceC4650fm02 = (InterfaceC4650fm0) objF;
        } else {
            interfaceC4650fm02 = interfaceC4650fm0;
        }
        InterfaceC2747Xh interfaceC2747Xh2 = (i2 & 16) != 0 ? null : interfaceC2747Xh;
        InterfaceC5391iR0 interfaceC5391iR0B = (i2 & 32) != 0 ? C6309lh0.a.b(interfaceC5781jp, 6).b() : interfaceC5391iR0;
        AbstractC7419pg abstractC7419pg2 = (i2 & 64) != 0 ? null : abstractC7419pg;
        InterfaceC2539Vh interfaceC2539VhG = (i2 & 128) != 0 ? C2643Wh.a.g(0L, 0L, 0L, interfaceC5781jp, 3072, 7) : interfaceC2539Vh;
        InterfaceC6643ms0 interfaceC6643ms0F = (i2 & PSKKeyManager.MAX_KEY_LENGTH_BYTES) != 0 ? C2643Wh.a.f() : interfaceC6643ms0;
        if (AbstractC6348lp.O()) {
            AbstractC6348lp.Z(288797557, i, -1, "androidx.compose.material.TextButton (Button.kt:218)");
        }
        a(lq, interfaceC1073Hk02, z2, interfaceC4650fm02, interfaceC2747Xh2, interfaceC5391iR0B, abstractC7419pg2, interfaceC2539VhG, interfaceC6643ms0F, interfaceC3986dR, interfaceC5781jp, i & 2147483646, 0);
        if (AbstractC6348lp.O()) {
            AbstractC6348lp.Y();
        }
        interfaceC5781jp.L();
    }
}
