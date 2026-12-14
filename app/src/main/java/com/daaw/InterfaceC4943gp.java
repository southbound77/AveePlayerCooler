package com.daaw;

/* JADX INFO: renamed from: com.daaw.gp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4943gp {
    public static final a d = a.a;

    /* JADX INFO: renamed from: com.daaw.gp$a */
    public static final class a {
        public static final /* synthetic */ a a = new a();
        public static final KFunction0 b = E90.u0.a();
        public static final KFunction2 c = d.B;
        public static final KFunction2 d = C0181a.B;
        public static final KFunction2 e = c.B;
        public static final KFunction2 f = b.B;
        public static final KFunction2 g = e.B;

        /* JADX INFO: renamed from: com.daaw.gp$a$a, reason: collision with other inner class name */
        public static final class C0181a extends Lambda implements KFunction2 {
            public static final C0181a B = new C0181a();

            public C0181a() {
                super(2);
            }

            public final void a(InterfaceC4943gp interfaceC4943gp, InterfaceC4988gz interfaceC4988gz) {
                KotlinIntrinsics.g(interfaceC4943gp, "$this$null");
                KotlinIntrinsics.g(interfaceC4988gz, "it");
                interfaceC4943gp.f(interfaceC4988gz);
            }

            @Override // com.daaw.KFunction2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((InterfaceC4943gp) obj, (InterfaceC4988gz) obj2);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.daaw.gp$a$b */
        public static final class b extends Lambda implements KFunction2 {
            public static final b B = new b();

            public b() {
                super(2);
            }

            public final void a(InterfaceC4943gp interfaceC4943gp, EnumC7560q90 enumC7560q90) {
                KotlinIntrinsics.g(interfaceC4943gp, "$this$null");
                KotlinIntrinsics.g(enumC7560q90, "it");
                interfaceC4943gp.c(enumC7560q90);
            }

            @Override // com.daaw.KFunction2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((InterfaceC4943gp) obj, (EnumC7560q90) obj2);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.daaw.gp$a$c */
        public static final class c extends Lambda implements KFunction2 {
            public static final c B = new c();

            public c() {
                super(2);
            }

            public final void a(InterfaceC4943gp interfaceC4943gp, InterfaceC0957Gh0 interfaceC0957Gh0) {
                KotlinIntrinsics.g(interfaceC4943gp, "$this$null");
                KotlinIntrinsics.g(interfaceC0957Gh0, "it");
                interfaceC4943gp.e(interfaceC0957Gh0);
            }

            @Override // com.daaw.KFunction2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((InterfaceC4943gp) obj, (InterfaceC0957Gh0) obj2);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.daaw.gp$a$d */
        public static final class d extends Lambda implements KFunction2 {
            public static final d B = new d();

            public d() {
                super(2);
            }

            public final void a(InterfaceC4943gp interfaceC4943gp, InterfaceC1073Hk0 interfaceC1073Hk0) {
                KotlinIntrinsics.g(interfaceC4943gp, "$this$null");
                KotlinIntrinsics.g(interfaceC1073Hk0, "it");
                interfaceC4943gp.a(interfaceC1073Hk0);
            }

            @Override // com.daaw.KFunction2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((InterfaceC4943gp) obj, (InterfaceC1073Hk0) obj2);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.daaw.gp$a$e */
        public static final class e extends Lambda implements KFunction2 {
            public static final e B = new e();

            public e() {
                super(2);
            }

            public final void a(InterfaceC4943gp interfaceC4943gp, InterfaceC2733Xd1 interfaceC2733Xd1) {
                KotlinIntrinsics.g(interfaceC4943gp, "$this$null");
                KotlinIntrinsics.g(interfaceC2733Xd1, "it");
                interfaceC4943gp.h(interfaceC2733Xd1);
            }

            @Override // com.daaw.KFunction2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((InterfaceC4943gp) obj, (InterfaceC2733Xd1) obj2);
                return Unit.a;
            }
        }

        public final KFunction0 a() {
            return b;
        }

        public final KFunction2 b() {
            return d;
        }

        public final KFunction2 c() {
            return f;
        }

        public final KFunction2 d() {
            return e;
        }

        public final KFunction2 e() {
            return c;
        }

        public final KFunction2 f() {
            return g;
        }
    }

    void a(InterfaceC1073Hk0 interfaceC1073Hk0);

    void c(EnumC7560q90 enumC7560q90);

    void e(InterfaceC0957Gh0 interfaceC0957Gh0);

    void f(InterfaceC4988gz interfaceC4988gz);

    void h(InterfaceC2733Xd1 interfaceC2733Xd1);
}
