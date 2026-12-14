package com.daaw;

/* JADX INFO: renamed from: com.daaw.Ro, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2149Ro {
    public static final C2149Ro a = new C2149Ro();
    public static KFunction2 b = AbstractC1815Oo.c(954879418, false, a.B);
    public static KFunction2 c = AbstractC1815Oo.c(1918065384, false, b.B);

    /* JADX INFO: renamed from: com.daaw.Ro$a */
    public static final class a extends Lambda implements KFunction2 {
        public static final a B = new a();

        public a() {
            super(2);
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            if ((i & 11) == 2 && interfaceC5781jp.t()) {
                interfaceC5781jp.B();
            }
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Ro$b */
    public static final class b extends Lambda implements KFunction2 {
        public static final b B = new b();

        public b() {
            super(2);
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            if ((i & 11) == 2 && interfaceC5781jp.t()) {
                interfaceC5781jp.B();
            }
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public final KFunction2 a() {
        return b;
    }

    public final KFunction2 b() {
        return c;
    }
}
