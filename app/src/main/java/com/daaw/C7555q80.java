package com.daaw;

/* JADX INFO: renamed from: com.daaw.q80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C7555q80 {
    public static final C7555q80 a = new C7555q80();

    public static final Object b(Class cls, InterfaceC4484fC0 interfaceC4484fC0, KFunction0 lq) {
        KotlinIntrinsics.g(cls, "clazz");
        return c().b(X40.e(cls), interfaceC4484fC0, lq);
    }

    public static final C4755g80 c() {
        return C8112s80.a.a().get();
    }

    public static final KLazy d(Class cls) {
        KotlinIntrinsics.g(cls, "clazz");
        return f(cls, null, null, 6, null);
    }

    public static final KLazy e(final Class cls, final InterfaceC4484fC0 interfaceC4484fC0, final KFunction0 lq) {
        KotlinIntrinsics.g(cls, "clazz");
        return LazyKt.b(LazyThreadSafetyMode.B, new KFunction0() { // from class: com.daaw.p80
            @Override // com.daaw.KFunction0
            public final Object invoke() {
                return C7555q80.g(cls, interfaceC4484fC0, lq);
            }
        });
    }

    public static /* synthetic */ KLazy f(Class cls, InterfaceC4484fC0 interfaceC4484fC0, KFunction0 lq, int i, Object obj) {
        if ((i & 2) != 0) {
            interfaceC4484fC0 = null;
        }
        if ((i & 4) != 0) {
            lq = null;
        }
        return e(cls, interfaceC4484fC0, lq);
    }

    public static final Object g(Class cls, InterfaceC4484fC0 interfaceC4484fC0, KFunction0 lq) {
        return b(cls, interfaceC4484fC0, lq);
    }
}
