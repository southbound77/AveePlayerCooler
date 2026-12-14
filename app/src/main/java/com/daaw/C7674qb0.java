package com.daaw;

/* JADX INFO: renamed from: com.daaw.qb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7674qb0 implements InterfaceC6258lW0 {
    public final KLazy B;

    public C7674qb0(KFunction0 lq) {
        KotlinIntrinsics.g(lq, "valueProducer");
        this.B = LazyKt.lazy(lq);
    }

    public final Object e() {
        return this.B.getValue();
    }

    @Override // com.daaw.InterfaceC6258lW0
    public Object getValue() {
        return e();
    }
}
