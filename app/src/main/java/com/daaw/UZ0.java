package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public abstract class UZ0 {
    public static final C4134dx0 a = new C4134dx0(AbstractC1599Mm.k());

    public static final class a extends Lambda implements KFunction1 {
        public final /* synthetic */ Object B;
        public final /* synthetic */ KFunction2 C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, KFunction2 kFunction2) {
            super(1);
            this.B = obj;
            this.C = kFunction2;
        }

        public final void a(AbstractC6120l00 abstractC6120l00) {
            KotlinIntrinsics.g(abstractC6120l00, "$this$null");
            throw null;
        }

        @Override // com.daaw.KFunction1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            AbstractC6314li0.a(obj);
            a(null);
            return Unit.a;
        }
    }

    public static final class b extends Lambda implements KFunction1 {
        public final /* synthetic */ Object B;
        public final /* synthetic */ Object C;
        public final /* synthetic */ KFunction2 D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, Object obj2, KFunction2 kFunction2) {
            super(1);
            this.B = obj;
            this.C = obj2;
            this.D = kFunction2;
        }

        public final void a(AbstractC6120l00 abstractC6120l00) {
            KotlinIntrinsics.g(abstractC6120l00, "$this$null");
            throw null;
        }

        @Override // com.daaw.KFunction1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            AbstractC6314li0.a(obj);
            a(null);
            return Unit.a;
        }
    }

    public static final class c extends Lambda implements KFunction1 {
        public final /* synthetic */ Object[] B;
        public final /* synthetic */ KFunction2 C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object[] objArr, KFunction2 kFunction2) {
            super(1);
            this.B = objArr;
            this.C = kFunction2;
        }

        public final void a(AbstractC6120l00 abstractC6120l00) {
            KotlinIntrinsics.g(abstractC6120l00, "$this$null");
            throw null;
        }

        @Override // com.daaw.KFunction1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            AbstractC6314li0.a(obj);
            a(null);
            return Unit.a;
        }
    }

    public static final class d extends Lambda implements InterfaceC3986dR {
        public final /* synthetic */ Object B;
        public final /* synthetic */ KFunction2 C;

        public static final class a extends SuspendLambda implements KFunction2 {
            public int F;
            public /* synthetic */ Object G;
            public final /* synthetic */ TZ0 H;
            public final /* synthetic */ KFunction2 I;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TZ0 tz0, KFunction2 kFunction2, KContinuation kContinuation) {
                super(2, kContinuation);
                this.H = tz0;
                this.I = kFunction2;
            }

            @Override // com.daaw.BaseContinuationImpl
            public final KContinuation a(Object obj, KContinuation kContinuation) {
                a aVar = new a(this.H, this.I, kContinuation);
                aVar.G = obj;
                return aVar;
            }

            @Override // com.daaw.BaseContinuationImpl
            public final Object q(Object obj) throws Throwable {
                Object objC = I10.c();
                int i = this.F;
                if (i == 0) {
                    AbstractC4801gJ0.b(obj);
                    this.H.t0((InterfaceC7484pt) this.G);
                    KFunction2 kFunction2 = this.I;
                    TZ0 tz0 = this.H;
                    this.F = 1;
                    if (kFunction2.invoke(tz0, this) == objC) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, KFunction2 kFunction2) {
            super(3);
            this.B = obj;
            this.C = kFunction2;
        }

        public final InterfaceC1073Hk0 a(InterfaceC1073Hk0 interfaceC1073Hk0, InterfaceC5781jp interfaceC5781jp, int i) {
            KotlinIntrinsics.g(interfaceC1073Hk0, "$this$composed");
            interfaceC5781jp.e(-906157935);
            InterfaceC4988gz interfaceC4988gz = (InterfaceC4988gz) interfaceC5781jp.O(AbstractC2259Sp.d());
            InterfaceC2733Xd1 interfaceC2733Xd1 = (InterfaceC2733Xd1) interfaceC5781jp.O(AbstractC2259Sp.i());
            interfaceC5781jp.e(1157296644);
            boolean zP = interfaceC5781jp.P(interfaceC4988gz);
            Object objF = interfaceC5781jp.f();
            if (zP || objF == InterfaceC5781jp.a.a()) {
                objF = new TZ0(interfaceC2733Xd1, interfaceC4988gz);
                interfaceC5781jp.H(objF);
            }
            interfaceC5781jp.L();
            TZ0 tz0 = (TZ0) objF;
            AbstractC8420tF.d(tz0, this.B, new a(tz0, this.C, null), interfaceC5781jp, 64);
            interfaceC5781jp.L();
            return tz0;
        }

        @Override // com.daaw.InterfaceC3986dR
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((InterfaceC1073Hk0) obj, (InterfaceC5781jp) obj2, ((Number) obj3).intValue());
        }
    }

    public static final class e extends Lambda implements InterfaceC3986dR {
        public final /* synthetic */ Object B;
        public final /* synthetic */ Object C;
        public final /* synthetic */ KFunction2 D;

        public static final class a extends SuspendLambda implements KFunction2 {
            public int F;
            public /* synthetic */ Object G;
            public final /* synthetic */ TZ0 H;
            public final /* synthetic */ KFunction2 I;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TZ0 tz0, KFunction2 kFunction2, KContinuation kContinuation) {
                super(2, kContinuation);
                this.H = tz0;
                this.I = kFunction2;
            }

            @Override // com.daaw.BaseContinuationImpl
            public final KContinuation a(Object obj, KContinuation kContinuation) {
                a aVar = new a(this.H, this.I, kContinuation);
                aVar.G = obj;
                return aVar;
            }

            @Override // com.daaw.BaseContinuationImpl
            public final Object q(Object obj) throws Throwable {
                Object objC = I10.c();
                int i = this.F;
                if (i == 0) {
                    AbstractC4801gJ0.b(obj);
                    this.H.t0((InterfaceC7484pt) this.G);
                    KFunction2 kFunction2 = this.I;
                    TZ0 tz0 = this.H;
                    this.F = 1;
                    if (kFunction2.invoke(tz0, this) == objC) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, Object obj2, KFunction2 kFunction2) {
            super(3);
            this.B = obj;
            this.C = obj2;
            this.D = kFunction2;
        }

        public final InterfaceC1073Hk0 a(InterfaceC1073Hk0 interfaceC1073Hk0, InterfaceC5781jp interfaceC5781jp, int i) {
            KotlinIntrinsics.g(interfaceC1073Hk0, "$this$composed");
            interfaceC5781jp.e(1175567217);
            InterfaceC4988gz interfaceC4988gz = (InterfaceC4988gz) interfaceC5781jp.O(AbstractC2259Sp.d());
            InterfaceC2733Xd1 interfaceC2733Xd1 = (InterfaceC2733Xd1) interfaceC5781jp.O(AbstractC2259Sp.i());
            interfaceC5781jp.e(1157296644);
            boolean zP = interfaceC5781jp.P(interfaceC4988gz);
            Object objF = interfaceC5781jp.f();
            if (zP || objF == InterfaceC5781jp.a.a()) {
                objF = new TZ0(interfaceC2733Xd1, interfaceC4988gz);
                interfaceC5781jp.H(objF);
            }
            interfaceC5781jp.L();
            TZ0 tz0 = (TZ0) objF;
            AbstractC8420tF.e(tz0, this.B, this.C, new a(tz0, this.D, null), interfaceC5781jp, 576);
            interfaceC5781jp.L();
            return tz0;
        }

        @Override // com.daaw.InterfaceC3986dR
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((InterfaceC1073Hk0) obj, (InterfaceC5781jp) obj2, ((Number) obj3).intValue());
        }
    }

    public static final class f extends Lambda implements InterfaceC3986dR {
        public final /* synthetic */ Object[] B;
        public final /* synthetic */ KFunction2 C;

        public static final class a extends SuspendLambda implements KFunction2 {
            public int F;
            public /* synthetic */ Object G;
            public final /* synthetic */ TZ0 H;
            public final /* synthetic */ KFunction2 I;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TZ0 tz0, KFunction2 kFunction2, KContinuation kContinuation) {
                super(2, kContinuation);
                this.H = tz0;
                this.I = kFunction2;
            }

            @Override // com.daaw.BaseContinuationImpl
            public final KContinuation a(Object obj, KContinuation kContinuation) {
                a aVar = new a(this.H, this.I, kContinuation);
                aVar.G = obj;
                return aVar;
            }

            @Override // com.daaw.BaseContinuationImpl
            public final Object q(Object obj) throws Throwable {
                Object objC = I10.c();
                int i = this.F;
                if (i == 0) {
                    AbstractC4801gJ0.b(obj);
                    this.H.t0((InterfaceC7484pt) this.G);
                    KFunction2 kFunction2 = this.I;
                    TZ0 tz0 = this.H;
                    this.F = 1;
                    if (kFunction2.invoke(tz0, this) == objC) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Object[] objArr, KFunction2 kFunction2) {
            super(3);
            this.B = objArr;
            this.C = kFunction2;
        }

        public final InterfaceC1073Hk0 a(InterfaceC1073Hk0 interfaceC1073Hk0, InterfaceC5781jp interfaceC5781jp, int i) {
            KotlinIntrinsics.g(interfaceC1073Hk0, "$this$composed");
            interfaceC5781jp.e(664422852);
            InterfaceC4988gz interfaceC4988gz = (InterfaceC4988gz) interfaceC5781jp.O(AbstractC2259Sp.d());
            InterfaceC2733Xd1 interfaceC2733Xd1 = (InterfaceC2733Xd1) interfaceC5781jp.O(AbstractC2259Sp.i());
            interfaceC5781jp.e(1157296644);
            boolean zP = interfaceC5781jp.P(interfaceC4988gz);
            Object objF = interfaceC5781jp.f();
            if (zP || objF == InterfaceC5781jp.a.a()) {
                objF = new TZ0(interfaceC2733Xd1, interfaceC4988gz);
                interfaceC5781jp.H(objF);
            }
            interfaceC5781jp.L();
            Object[] objArr = this.B;
            KFunction2 kFunction2 = this.C;
            TZ0 tz0 = (TZ0) objF;
            C9608xV0 c9608xV0 = new C9608xV0(2);
            c9608xV0.a(tz0);
            c9608xV0.b(objArr);
            AbstractC8420tF.f(c9608xV0.d(new Object[c9608xV0.c()]), new a(tz0, kFunction2, null), interfaceC5781jp, 8);
            interfaceC5781jp.L();
            return tz0;
        }

        @Override // com.daaw.InterfaceC3986dR
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((InterfaceC1073Hk0) obj, (InterfaceC5781jp) obj2, ((Number) obj3).intValue());
        }
    }

    public static final InterfaceC1073Hk0 b(InterfaceC1073Hk0 interfaceC1073Hk0, Object obj, KFunction2 kFunction2) {
        KotlinIntrinsics.g(interfaceC1073Hk0, "<this>");
        KotlinIntrinsics.g(kFunction2, "block");
        return AbstractC5500ip.a(interfaceC1073Hk0, AbstractC5550j00.c() ? new a(obj, kFunction2) : AbstractC5550j00.a(), new d(obj, kFunction2));
    }

    public static final InterfaceC1073Hk0 c(InterfaceC1073Hk0 interfaceC1073Hk0, Object obj, Object obj2, KFunction2 kFunction2) {
        KotlinIntrinsics.g(interfaceC1073Hk0, "<this>");
        KotlinIntrinsics.g(kFunction2, "block");
        return AbstractC5500ip.a(interfaceC1073Hk0, AbstractC5550j00.c() ? new b(obj, obj2, kFunction2) : AbstractC5550j00.a(), new e(obj, obj2, kFunction2));
    }

    public static final InterfaceC1073Hk0 d(InterfaceC1073Hk0 interfaceC1073Hk0, Object[] objArr, KFunction2 kFunction2) {
        KotlinIntrinsics.g(interfaceC1073Hk0, "<this>");
        KotlinIntrinsics.g(objArr, "keys");
        KotlinIntrinsics.g(kFunction2, "block");
        return AbstractC5500ip.a(interfaceC1073Hk0, AbstractC5550j00.c() ? new c(objArr, kFunction2) : AbstractC5550j00.a(), new f(objArr, kFunction2));
    }
}
