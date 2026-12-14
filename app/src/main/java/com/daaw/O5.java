package com.daaw;

import com.daaw.FontWeight;

/* JADX INFO: loaded from: classes.dex */
public abstract class O5 {
    public static final FontWeight a(FontWeight.a aVar) {
        KotlinIntrinsics.g(aVar, "<this>");
        return aVar.g();
    }

    public static final int b(boolean z, boolean z2) {
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    public static final int c(FontWeight so, int i) {
        KotlinIntrinsics.g(so, "fontWeight");
        return b(so.compareTo(a(FontWeight.C)) >= 0, PO.f(i, PO.b.a()));
    }
}
