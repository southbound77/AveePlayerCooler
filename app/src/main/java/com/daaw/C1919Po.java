package com.daaw;

/* JADX INFO: renamed from: com.daaw.Po, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1919Po {
    public static final C1919Po a = new C1919Po();
    public static KFunction2 b = AbstractC1815Oo.c(210148896, false, a.B);

    /* JADX INFO: renamed from: com.daaw.Po$a */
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
