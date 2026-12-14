package com.daaw;

/* JADX INFO: renamed from: com.daaw.sF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ReferentialEqualityPolicy implements InterfaceC7645qU0 {
    public static final ReferentialEqualityPolicy a = new ReferentialEqualityPolicy();

    @Override // com.daaw.InterfaceC7645qU0
    public boolean a(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // com.daaw.InterfaceC7645qU0
    public /* synthetic */ Object b(Object obj, Object obj2, Object obj3) {
        return AbstractC7366pU0.a(this, obj, obj2, obj3);
    }

    public String toString() {
        return "ReferentialEqualityPolicy";
    }
}
