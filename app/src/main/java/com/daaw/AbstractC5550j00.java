package com.daaw;

/* JADX INFO: renamed from: com.daaw.j00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5550j00 {
    public static final KFunction1 a = a.B;
    public static boolean b;

    /* JADX INFO: renamed from: com.daaw.j00$a */
    public static final class a extends Lambda implements KFunction1 {
        public static final a B = new a();

        public a() {
            super(1);
        }

        public final void a(AbstractC6120l00 abstractC6120l00) {
            KotlinIntrinsics.g(abstractC6120l00, "$this$null");
        }

        @Override // com.daaw.KFunction1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            AbstractC6314li0.a(obj);
            a(null);
            return Unit.a;
        }
    }

    public static final KFunction1 a() {
        return a;
    }

    public static final InterfaceC1073Hk0 b(InterfaceC1073Hk0 interfaceC1073Hk0, KFunction1 nq, InterfaceC1073Hk0 interfaceC1073Hk02) {
        KotlinIntrinsics.g(interfaceC1073Hk0, "<this>");
        KotlinIntrinsics.g(nq, "inspectorInfo");
        KotlinIntrinsics.g(interfaceC1073Hk02, "wrapped");
        C5273i00 c5273i00 = new C5273i00(nq);
        return interfaceC1073Hk0.g(c5273i00).g(interfaceC1073Hk02).g(c5273i00.c());
    }

    public static final boolean c() {
        return b;
    }
}
