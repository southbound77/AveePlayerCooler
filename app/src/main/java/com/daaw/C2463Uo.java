package com.daaw;

/* JADX INFO: renamed from: com.daaw.Uo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2463Uo {
    public static final C2463Uo a = new C2463Uo();
    public static KFunction2 b = AbstractC1815Oo.c(1600257891, false, a.B);

    /* JADX INFO: renamed from: com.daaw.Uo$a */
    public static final class a extends Lambda implements KFunction2 {
        public static final a B = new a();

        public a() {
            super(2);
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            if ((i & 11) == 2 && interfaceC5781jp.t()) {
                interfaceC5781jp.B();
                return;
            }
            if (AbstractC6348lp.O()) {
                AbstractC6348lp.Z(1600257891, i, -1, "com.daaw.avee.composables.dialogs.ComposableSingletons$MoreTemplatesDialogKt.lambda-1.<anonymous> (MoreTemplatesDialog.kt:190)");
            }
            IconKt.a(AbstractC0368As0.c(RDrawable.ic_close, interfaceC5781jp, 0), "Close", AT0.o(InterfaceC1073Hk0.m, C6460mD.l(20)), C2559Vm.b.d(), interfaceC5781jp, 3512, 0);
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

    public final KFunction2 a() {
        return b;
    }
}
