package com.daaw;

import com.daaw.InterfaceC1073Hk0;

/* JADX INFO: renamed from: com.daaw.Ik0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1177Ik0 {
    public static boolean a(InterfaceC1073Hk0.b bVar, KFunction1 nq) {
        KotlinIntrinsics.g(nq, "predicate");
        return ((Boolean) nq.invoke(bVar)).booleanValue();
    }

    public static Object b(InterfaceC1073Hk0.b bVar, Object obj, KFunction2 kFunction2) {
        KotlinIntrinsics.g(kFunction2, "operation");
        return kFunction2.invoke(obj, bVar);
    }

    public static Object c(InterfaceC1073Hk0.b bVar, Object obj, KFunction2 kFunction2) {
        KotlinIntrinsics.g(kFunction2, "operation");
        return kFunction2.invoke(bVar, obj);
    }
}
