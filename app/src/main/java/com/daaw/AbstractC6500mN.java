package com.daaw;

import com.daaw.H3;
import com.daaw.InterfaceC1073Hk0;
import com.daaw.InterfaceC4943gp;

/* JADX INFO: renamed from: com.daaw.mN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6500mN {
    public static final float a = C6460mD.l(56);
    public static final float b = C6460mD.l(48);
    public static final float c = C6460mD.l(12);
    public static final float d = C6460mD.l(20);

    /* JADX INFO: renamed from: com.daaw.mN$a */
    public static final class a extends Lambda implements KFunction2 {
        public final /* synthetic */ KFunction2 B;
        public final /* synthetic */ int C;
        public final /* synthetic */ KFunction2 D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KFunction2 kFunction2, int i, KFunction2 kFunction22) {
            super(2);
            this.B = kFunction2;
            this.C = i;
            this.D = kFunction22;
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            if ((i & 11) == 2 && interfaceC5781jp.t()) {
                interfaceC5781jp.B();
                return;
            }
            if (AbstractC6348lp.O()) {
                AbstractC6348lp.Z(1418981691, i, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:165)");
            }
            float f = this.B == null ? AbstractC6500mN.d : AbstractC6500mN.c;
            InterfaceC1073Hk0.a aVar = InterfaceC1073Hk0.m;
            InterfaceC1073Hk0 interfaceC1073Hk0H = AbstractC6085ks0.h(aVar, f, 0.0f, AbstractC6500mN.d, 0.0f, 10, null);
            H3.c cVarD = H3.a.d();
            KFunction2 kFunction2 = this.B;
            int i2 = this.C;
            KFunction2 kFunction22 = this.D;
            interfaceC5781jp.e(693286680);
            InterfaceC0957Gh0 interfaceC0957Gh0A = AbstractC6768nK0.a(C1032Ha.a.c(), cVarD, interfaceC5781jp, 48);
            interfaceC5781jp.e(-1323940314);
            InterfaceC4988gz interfaceC4988gz = (InterfaceC4988gz) interfaceC5781jp.O(AbstractC2259Sp.d());
            EnumC7560q90 enumC7560q90 = (EnumC7560q90) interfaceC5781jp.O(AbstractC2259Sp.g());
            InterfaceC2733Xd1 interfaceC2733Xd1 = (InterfaceC2733Xd1) interfaceC5781jp.O(AbstractC2259Sp.i());
            InterfaceC4943gp.a aVar2 = InterfaceC4943gp.d;
            KFunction0 lqA = aVar2.a();
            InterfaceC3986dR interfaceC3986dRA = B90.a(interfaceC1073Hk0H);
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
            C7326pK0 c7326pK0 = C7326pK0.a;
            interfaceC5781jp.e(-388203689);
            interfaceC5781jp.e(-1435223762);
            if (kFunction2 != null) {
                kFunction2.invoke(interfaceC5781jp, Integer.valueOf((i2 >> 9) & 14));
                TU0.a(AT0.s(aVar, AbstractC6500mN.c), interfaceC5781jp, 6);
            }
            interfaceC5781jp.L();
            kFunction22.invoke(interfaceC5781jp, Integer.valueOf(i2 & 14));
            interfaceC5781jp.L();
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

    /* JADX INFO: renamed from: com.daaw.mN$b */
    public static final class b extends Lambda implements KFunction2 {
        public final /* synthetic */ KFunction2 B;
        public final /* synthetic */ KFunction0 C;
        public final /* synthetic */ InterfaceC1073Hk0 D;
        public final /* synthetic */ KFunction2 E;
        public final /* synthetic */ InterfaceC4650fm0 F;
        public final /* synthetic */ InterfaceC5391iR0 G;
        public final /* synthetic */ long H;
        public final /* synthetic */ long I;
        public final /* synthetic */ InterfaceC6221lN J;
        public final /* synthetic */ int K;
        public final /* synthetic */ int L;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(KFunction2 kFunction2, KFunction0 lq, InterfaceC1073Hk0 interfaceC1073Hk0, KFunction2 kFunction22, InterfaceC4650fm0 interfaceC4650fm0, InterfaceC5391iR0 interfaceC5391iR0, long j, long j2, InterfaceC6221lN interfaceC6221lN, int i, int i2) {
            super(2);
            this.B = kFunction2;
            this.C = lq;
            this.D = interfaceC1073Hk0;
            this.E = kFunction22;
            this.F = interfaceC4650fm0;
            this.G = interfaceC5391iR0;
            this.H = j;
            this.I = j2;
            this.J = interfaceC6221lN;
            this.K = i;
            this.L = i2;
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            AbstractC6500mN.a(this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, interfaceC5781jp, this.K | 1, this.L);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.daaw.mN$c */
    public static final class c extends Lambda implements KFunction2 {
        public final /* synthetic */ long B;
        public final /* synthetic */ KFunction2 C;
        public final /* synthetic */ int D;

        /* JADX INFO: renamed from: com.daaw.mN$c$a */
        public static final class a extends Lambda implements KFunction2 {
            public final /* synthetic */ KFunction2 B;
            public final /* synthetic */ int C;

            /* JADX INFO: renamed from: com.daaw.mN$c$a$a, reason: collision with other inner class name */
            public static final class C0212a extends Lambda implements KFunction2 {
                public final /* synthetic */ KFunction2 B;
                public final /* synthetic */ int C;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0212a(KFunction2 kFunction2, int i) {
                    super(2);
                    this.B = kFunction2;
                    this.C = i;
                }

                public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
                    if ((i & 11) == 2 && interfaceC5781jp.t()) {
                        interfaceC5781jp.B();
                        return;
                    }
                    if (AbstractC6348lp.O()) {
                        AbstractC6348lp.Z(-1567914264, i, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:98)");
                    }
                    InterfaceC1073Hk0 interfaceC1073Hk0G = AT0.g(InterfaceC1073Hk0.m, AbstractC6500mN.a, AbstractC6500mN.a);
                    H3 h3B = H3.a.b();
                    KFunction2 kFunction2 = this.B;
                    int i2 = this.C;
                    interfaceC5781jp.e(733328855);
                    InterfaceC0957Gh0 interfaceC0957Gh0H = AbstractC9378wg.h(h3B, false, interfaceC5781jp, 6);
                    interfaceC5781jp.e(-1323940314);
                    InterfaceC4988gz interfaceC4988gz = (InterfaceC4988gz) interfaceC5781jp.O(AbstractC2259Sp.d());
                    EnumC7560q90 enumC7560q90 = (EnumC7560q90) interfaceC5781jp.O(AbstractC2259Sp.g());
                    InterfaceC2733Xd1 interfaceC2733Xd1 = (InterfaceC2733Xd1) interfaceC5781jp.O(AbstractC2259Sp.i());
                    InterfaceC4943gp.a aVar = InterfaceC4943gp.d;
                    KFunction0 lqA = aVar.a();
                    InterfaceC3986dR interfaceC3986dRA = B90.a(interfaceC1073Hk0G);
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
                    AbstractC5987ka1.b(interfaceC5781jpA, interfaceC0957Gh0H, aVar.d());
                    AbstractC5987ka1.b(interfaceC5781jpA, interfaceC4988gz, aVar.b());
                    AbstractC5987ka1.b(interfaceC5781jpA, enumC7560q90, aVar.c());
                    AbstractC5987ka1.b(interfaceC5781jpA, interfaceC2733Xd1, aVar.f());
                    interfaceC5781jp.i();
                    interfaceC3986dRA.invoke(GT0.a(GT0.b(interfaceC5781jp)), interfaceC5781jp, 0);
                    interfaceC5781jp.e(2058660585);
                    interfaceC5781jp.e(-2137368960);
                    C9936yg c9936yg = C9936yg.a;
                    interfaceC5781jp.e(-1049034642);
                    kFunction2.invoke(interfaceC5781jp, Integer.valueOf((i2 >> 21) & 14));
                    interfaceC5781jp.L();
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
            public a(KFunction2 kFunction2, int i) {
                super(2);
                this.B = kFunction2;
                this.C = i;
            }

            public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
                if ((i & 11) == 2 && interfaceC5781jp.t()) {
                    interfaceC5781jp.B();
                    return;
                }
                if (AbstractC6348lp.O()) {
                    AbstractC6348lp.Z(1867794295, i, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:97)");
                }
                TextKt.a(C6309lh0.a.c(interfaceC5781jp, 6).c(), AbstractC1815Oo.b(interfaceC5781jp, -1567914264, true, new C0212a(this.B, this.C)), interfaceC5781jp, 48);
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
        public c(long j, KFunction2 kFunction2, int i) {
            super(2);
            this.B = j;
            this.C = kFunction2;
            this.D = i;
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            if ((i & 11) == 2 && interfaceC5781jp.t()) {
                interfaceC5781jp.B();
                return;
            }
            if (AbstractC6348lp.O()) {
                AbstractC6348lp.Z(1972871863, i, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:96)");
            }
            AbstractC2153Rp.a(new C7011oB0[]{AbstractC2579Vr.a().c(Float.valueOf(C2559Vm.p(this.B)))}, AbstractC1815Oo.b(interfaceC5781jp, 1867794295, true, new a(this.C, this.D)), interfaceC5781jp, 56);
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

    /* JADX INFO: renamed from: com.daaw.mN$d */
    public static final class d extends Lambda implements KFunction2 {
        public final /* synthetic */ KFunction0 B;
        public final /* synthetic */ InterfaceC1073Hk0 C;
        public final /* synthetic */ InterfaceC4650fm0 D;
        public final /* synthetic */ InterfaceC5391iR0 E;
        public final /* synthetic */ long F;
        public final /* synthetic */ long G;
        public final /* synthetic */ InterfaceC6221lN H;
        public final /* synthetic */ KFunction2 I;
        public final /* synthetic */ int J;
        public final /* synthetic */ int K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(KFunction0 lq, InterfaceC1073Hk0 interfaceC1073Hk0, InterfaceC4650fm0 interfaceC4650fm0, InterfaceC5391iR0 interfaceC5391iR0, long j, long j2, InterfaceC6221lN interfaceC6221lN, KFunction2 kFunction2, int i, int i2) {
            super(2);
            this.B = lq;
            this.C = interfaceC1073Hk0;
            this.D = interfaceC4650fm0;
            this.E = interfaceC5391iR0;
            this.F = j;
            this.G = j2;
            this.H = interfaceC6221lN;
            this.I = kFunction2;
            this.J = i;
            this.K = i2;
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            AbstractC6500mN.b(this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, interfaceC5781jp, this.J | 1, this.K);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.daaw.KFunction2 r26, com.daaw.KFunction0 r27, com.daaw.InterfaceC1073Hk0 r28, com.daaw.KFunction2 r29, com.daaw.InterfaceC4650fm0 r30, com.daaw.InterfaceC5391iR0 r31, long r32, long r34, com.daaw.InterfaceC6221lN r36, com.daaw.InterfaceC5781jp r37, int r38, int r39) {
        /*
            Method dump skipped, instruction units count: 690
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daaw.AbstractC6500mN.a(com.daaw.bR, com.daaw.LQ, com.daaw.Hk0, com.daaw.bR, com.daaw.fm0, com.daaw.iR0, long, long, com.daaw.lN, com.daaw.jp, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0248 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(com.daaw.KFunction0 r21, com.daaw.InterfaceC1073Hk0 r22, com.daaw.InterfaceC4650fm0 r23, com.daaw.InterfaceC5391iR0 r24, long r25, long r27, com.daaw.InterfaceC6221lN r29, com.daaw.KFunction2 r30, com.daaw.InterfaceC5781jp r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daaw.AbstractC6500mN.b(com.daaw.LQ, com.daaw.Hk0, com.daaw.fm0, com.daaw.iR0, long, long, com.daaw.lN, com.daaw.bR, com.daaw.jp, int, int):void");
    }
}
