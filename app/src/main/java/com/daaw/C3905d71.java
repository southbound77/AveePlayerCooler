package com.daaw;

/* JADX INFO: renamed from: com.daaw.d71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3905d71 implements InterfaceC3626c71 {
    public final KFunction1 a;
    public final KFunction1 b;

    public C3905d71(KFunction1 nq, KFunction1 nq2) {
        KotlinIntrinsics.g(nq, "convertToVector");
        KotlinIntrinsics.g(nq2, "convertFromVector");
        this.a = nq;
        this.b = nq2;
    }

    @Override // com.daaw.InterfaceC3626c71
    public KFunction1 a() {
        return this.a;
    }

    @Override // com.daaw.InterfaceC3626c71
    public KFunction1 b() {
        return this.b;
    }
}
