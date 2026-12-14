package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public final class StructuralEqualityPolicy implements InterfaceC7645qU0 {
    public static final StructuralEqualityPolicy a = new StructuralEqualityPolicy();

    @Override // com.daaw.InterfaceC7645qU0
    public boolean a(Object obj, Object obj2) {
        return KotlinIntrinsics.c(obj, obj2);
    }

    @Override // com.daaw.InterfaceC7645qU0
    public /* synthetic */ Object b(Object obj, Object obj2, Object obj3) {
        return AbstractC7366pU0.a(this, obj, obj2, obj3);
    }

    public String toString() {
        return "StructuralEqualityPolicy";
    }
}
