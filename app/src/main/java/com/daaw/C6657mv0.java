package com.daaw;

import android.graphics.Typeface;
import com.daaw.PO;

/* JADX INFO: renamed from: com.daaw.mv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6657mv0 implements InterfaceC6099kv0 {
    @Override // com.daaw.InterfaceC6099kv0
    public Typeface a(FontWeight so, int i) {
        KotlinIntrinsics.g(so, "fontWeight");
        return c(null, so, i);
    }

    @Override // com.daaw.InterfaceC6099kv0
    public Typeface b(C6520mS c6520mS, FontWeight so, int i) {
        KotlinIntrinsics.g(c6520mS, "name");
        KotlinIntrinsics.g(so, "fontWeight");
        return c(c6520mS.m(), so, i);
    }

    public final Typeface c(String str, FontWeight so, int i) {
        PO.a aVar = PO.b;
        if (PO.f(i, aVar.b()) && KotlinIntrinsics.c(so, FontWeight.C.d()) && (str == null || str.length() == 0)) {
            Typeface typeface = Typeface.DEFAULT;
            KotlinIntrinsics.f(typeface, "DEFAULT");
            return typeface;
        }
        Typeface typefaceCreate = Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), so.o(), PO.f(i, aVar.a()));
        KotlinIntrinsics.f(typefaceCreate, "create(\n            fami…ontStyle.Italic\n        )");
        return typefaceCreate;
    }
}
