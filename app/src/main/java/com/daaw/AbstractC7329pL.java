package com.daaw;

/* JADX INFO: renamed from: com.daaw.pL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7329pL implements InterfaceC9200w10 {
    public static AbstractC7329pL c() {
        return d(FirebaseApp.l());
    }

    public static AbstractC7329pL d(FirebaseApp firebaseApp) {
        return (AbstractC7329pL) firebaseApp.j(AbstractC7329pL.class);
    }

    public abstract void e(K8 k8);
}
