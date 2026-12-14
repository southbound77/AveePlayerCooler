package com.daaw;

/* JADX INFO: renamed from: com.daaw.s90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutId extends AbstractC6399m00 implements InterfaceC2272Ss0, InterfaceC8675u90 {
    public final Object C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutId(Object obj, KFunction1 nq) {
        super(nq);
        KotlinIntrinsics.g(obj, "layoutId");
        KotlinIntrinsics.g(nq, "inspectorInfo");
        this.C = obj;
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ boolean I(KFunction1 nq) {
        return AbstractC1177Ik0.a(this, nq);
    }

    @Override // com.daaw.InterfaceC2272Ss0
    public Object L(InterfaceC4988gz interfaceC4988gz, Object obj) {
        KotlinIntrinsics.g(interfaceC4988gz, "<this>");
        return this;
    }

    @Override // com.daaw.InterfaceC8675u90
    public Object a() {
        return this.C;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutId layoutId = obj instanceof LayoutId ? (LayoutId) obj : null;
        if (layoutId == null) {
            return false;
        }
        return KotlinIntrinsics.c(a(), layoutId.a());
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ Object f(Object obj, KFunction2 kFunction2) {
        return AbstractC1177Ik0.c(this, obj, kFunction2);
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ InterfaceC1073Hk0 g(InterfaceC1073Hk0 interfaceC1073Hk0) {
        return AbstractC0969Gk0.a(this, interfaceC1073Hk0);
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return "LayoutId(id=" + a() + ')';
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ Object x(Object obj, KFunction2 kFunction2) {
        return AbstractC1177Ik0.b(this, obj, kFunction2);
    }
}
