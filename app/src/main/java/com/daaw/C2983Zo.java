package com.daaw;

/* JADX INFO: renamed from: com.daaw.Zo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2983Zo {
    public static final C2983Zo a = new C2983Zo();
    public static KFunction2 b = AbstractC1815Oo.c(-1741544742, false, a.B);

    /* JADX INFO: renamed from: com.daaw.Zo$a */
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

    public final KFunction2 a() {
        return b;
    }
}
