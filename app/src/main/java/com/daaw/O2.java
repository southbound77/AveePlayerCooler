package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public abstract class O2 {
    public static final int a(Object obj) {
        return System.identityHashCode(obj);
    }

    public static final void b(InterfaceC5781jp interfaceC5781jp, KFunction2 kFunction2) {
        KotlinIntrinsics.g(interfaceC5781jp, "composer");
        KotlinIntrinsics.g(kFunction2, "composable");
        ((KFunction2) V71.e(kFunction2, 2)).invoke(interfaceC5781jp, 1);
    }

    public static final Object c(InterfaceC5781jp interfaceC5781jp, KFunction2 kFunction2) {
        KotlinIntrinsics.g(interfaceC5781jp, "composer");
        KotlinIntrinsics.g(kFunction2, "composable");
        return ((KFunction2) V71.e(kFunction2, 2)).invoke(interfaceC5781jp, 1);
    }
}
