package com.daaw;

import android.graphics.Typeface;

/* JADX INFO: renamed from: com.daaw.nv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6936nv0 implements InterfaceC6099kv0 {
    @Override // com.daaw.InterfaceC6099kv0
    public Typeface a(FontWeight so, int i) {
        KotlinIntrinsics.g(so, "fontWeight");
        return c(null, so, i);
    }

    @Override // com.daaw.InterfaceC6099kv0
    public Typeface b(C6520mS c6520mS, FontWeight so, int i) {
        KotlinIntrinsics.g(c6520mS, "name");
        KotlinIntrinsics.g(so, "fontWeight");
        Typeface typefaceD = d(AbstractC7215ov0.b(c6520mS.m(), so), so, i);
        return typefaceD == null ? c(c6520mS.m(), so, i) : typefaceD;
    }

    public final Typeface c(String str, FontWeight so, int i) {
        if (PO.f(i, PO.b.b()) && KotlinIntrinsics.c(so, FontWeight.C.d()) && (str == null || str.length() == 0)) {
            Typeface typeface = Typeface.DEFAULT;
            KotlinIntrinsics.f(typeface, "DEFAULT");
            return typeface;
        }
        int iC = O5.c(so, i);
        if (str == null || str.length() == 0) {
            Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(iC);
            KotlinIntrinsics.f(typefaceDefaultFromStyle, "{\n            Typeface.d…le(targetStyle)\n        }");
            return typefaceDefaultFromStyle;
        }
        Typeface typefaceCreate = Typeface.create(str, iC);
        KotlinIntrinsics.f(typefaceCreate, "{\n            Typeface.c…y, targetStyle)\n        }");
        return typefaceCreate;
    }

    public final Typeface d(String str, FontWeight so, int i) {
        if (str.length() == 0) {
            return null;
        }
        Typeface typefaceC = c(str, so, i);
        if (KotlinIntrinsics.c(typefaceC, Typeface.create(Typeface.DEFAULT, O5.c(so, i))) || KotlinIntrinsics.c(typefaceC, c(null, so, i))) {
            return null;
        }
        return typefaceC;
    }
}
