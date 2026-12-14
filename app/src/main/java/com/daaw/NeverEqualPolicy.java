package com.daaw;

/* JADX INFO: renamed from: com.daaw.Ln0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class NeverEqualPolicy implements InterfaceC7645qU0 {
    public static final NeverEqualPolicy a = new NeverEqualPolicy();

    @Override // com.daaw.InterfaceC7645qU0
    public boolean a(Object obj, Object obj2) {
        return false;
    }

    @Override // com.daaw.InterfaceC7645qU0
    public /* synthetic */ Object b(Object obj, Object obj2, Object obj3) {
        return AbstractC7366pU0.a(this, obj, obj2, obj3);
    }

    public String toString() {
        return "NeverEqualPolicy";
    }
}
