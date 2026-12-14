package com.daaw;

/* JADX INFO: renamed from: com.daaw.Fe0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0841Fe0 {
    public static final C0841Fe0 b = new C0841Fe0();
    public final LruCache a = new LruCache(20);

    public static C0841Fe0 b() {
        return b;
    }

    public C0737Ee0 a(String str) {
        if (str == null) {
            return null;
        }
        return (C0737Ee0) this.a.c(str);
    }

    public void c(String str, C0737Ee0 c0737Ee0) {
        if (str == null) {
            return;
        }
        this.a.d(str, c0737Ee0);
    }
}
