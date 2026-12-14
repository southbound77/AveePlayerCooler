package com.daaw;

import com.daaw.AbstractC4512fJ0;

/* JADX INFO: renamed from: com.daaw.Os, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1831Os {
    public static final KContinuation a(KFunction2 kFunction2, Object obj, KContinuation kContinuation) {
        KotlinIntrinsics.g(kFunction2, "<this>");
        KotlinIntrinsics.g(kContinuation, "completion");
        return new DM0(H10.b(H10.a(kFunction2, obj, kContinuation)), I10.c());
    }

    public static final void b(KFunction2 kFunction2, Object obj, KContinuation kContinuation) {
        KotlinIntrinsics.g(kFunction2, "<this>");
        KotlinIntrinsics.g(kContinuation, "completion");
        KContinuation kContinuationB = H10.b(H10.a(kFunction2, obj, kContinuation));
        AbstractC4512fJ0.a aVar = AbstractC4512fJ0.B;
        kContinuationB.x(AbstractC4512fJ0.a(Unit.a));
    }
}
