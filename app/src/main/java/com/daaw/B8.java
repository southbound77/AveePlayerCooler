package com.daaw;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public final class B8 {
    public static final B8 a = new B8();

    public static final AbstractC4933gn a(Bitmap bitmap) {
        AbstractC4933gn abstractC4933gnB;
        KotlinIntrinsics.g(bitmap, "<this>");
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (abstractC4933gnB = b(colorSpace)) == null) ? C5490in.a.r() : abstractC4933gnB;
    }

    public static final AbstractC4933gn b(ColorSpace colorSpace) {
        KotlinIntrinsics.g(colorSpace, "<this>");
        return KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.SRGB)) ? C5490in.a.r() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.ACES)) ? C5490in.a.a() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.ACESCG)) ? C5490in.a.b() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.ADOBE_RGB)) ? C5490in.a.c() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.BT2020)) ? C5490in.a.d() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.BT709)) ? C5490in.a.e() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.CIE_LAB)) ? C5490in.a.f() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.CIE_XYZ)) ? C5490in.a.g() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.DCI_P3)) ? C5490in.a.i() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.DISPLAY_P3)) ? C5490in.a.j() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB)) ? C5490in.a.k() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB)) ? C5490in.a.l() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.LINEAR_SRGB)) ? C5490in.a.m() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.NTSC_1953)) ? C5490in.a.n() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB)) ? C5490in.a.p() : KotlinIntrinsics.c(colorSpace, ColorSpace.get(ColorSpace.Named.SMPTE_C)) ? C5490in.a.q() : C5490in.a.r();
    }

    public static final Bitmap c(int i, int i2, int i3, boolean z, AbstractC4933gn abstractC4933gn) {
        KotlinIntrinsics.g(abstractC4933gn, "colorSpace");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i, i2, S5.d(i3), z, d(abstractC4933gn));
        KotlinIntrinsics.f(bitmapCreateBitmap, "createBitmap(\n          …orkColorSpace()\n        )");
        return bitmapCreateBitmap;
    }

    public static final ColorSpace d(AbstractC4933gn abstractC4933gn) {
        KotlinIntrinsics.g(abstractC4933gn, "<this>");
        C5490in c5490in = C5490in.a;
        ColorSpace colorSpace = ColorSpace.get(KotlinIntrinsics.c(abstractC4933gn, c5490in.r()) ? ColorSpace.Named.SRGB : KotlinIntrinsics.c(abstractC4933gn, c5490in.a()) ? ColorSpace.Named.ACES : KotlinIntrinsics.c(abstractC4933gn, c5490in.b()) ? ColorSpace.Named.ACESCG : KotlinIntrinsics.c(abstractC4933gn, c5490in.c()) ? ColorSpace.Named.ADOBE_RGB : KotlinIntrinsics.c(abstractC4933gn, c5490in.d()) ? ColorSpace.Named.BT2020 : KotlinIntrinsics.c(abstractC4933gn, c5490in.e()) ? ColorSpace.Named.BT709 : KotlinIntrinsics.c(abstractC4933gn, c5490in.f()) ? ColorSpace.Named.CIE_LAB : KotlinIntrinsics.c(abstractC4933gn, c5490in.g()) ? ColorSpace.Named.CIE_XYZ : KotlinIntrinsics.c(abstractC4933gn, c5490in.i()) ? ColorSpace.Named.DCI_P3 : KotlinIntrinsics.c(abstractC4933gn, c5490in.j()) ? ColorSpace.Named.DISPLAY_P3 : KotlinIntrinsics.c(abstractC4933gn, c5490in.k()) ? ColorSpace.Named.EXTENDED_SRGB : KotlinIntrinsics.c(abstractC4933gn, c5490in.l()) ? ColorSpace.Named.LINEAR_EXTENDED_SRGB : KotlinIntrinsics.c(abstractC4933gn, c5490in.m()) ? ColorSpace.Named.LINEAR_SRGB : KotlinIntrinsics.c(abstractC4933gn, c5490in.n()) ? ColorSpace.Named.NTSC_1953 : KotlinIntrinsics.c(abstractC4933gn, c5490in.p()) ? ColorSpace.Named.PRO_PHOTO_RGB : KotlinIntrinsics.c(abstractC4933gn, c5490in.q()) ? ColorSpace.Named.SMPTE_C : ColorSpace.Named.SRGB);
        KotlinIntrinsics.f(colorSpace, "get(frameworkNamedSpace)");
        return colorSpace;
    }
}
