package com.daaw;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: renamed from: com.daaw.ch0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3779ch0 {
    public static int a(int i, int i2) {
        return AbstractC6338ln.o(i, (Color.alpha(i) * i2) / 255);
    }

    public static int b(Context context, int i, int i2) {
        TypedValue typedValueA = AbstractC2744Xg0.a(context, i);
        return typedValueA != null ? l(context, typedValueA) : i2;
    }

    public static int c(Context context, int i, String str) {
        return l(context, AbstractC2744Xg0.e(context, i, str));
    }

    public static int d(View view, int i) {
        return l(view.getContext(), AbstractC2744Xg0.f(view, i));
    }

    public static int e(View view, int i, int i2) {
        return b(view.getContext(), i, i2);
    }

    public static ColorStateList f(Context context, int i, ColorStateList colorStateList) {
        TypedValue typedValueA = AbstractC2744Xg0.a(context, i);
        ColorStateList colorStateListM = typedValueA != null ? m(context, typedValueA) : null;
        return colorStateListM == null ? colorStateList : colorStateListM;
    }

    public static ColorStateList g(Context context, int i) {
        TypedValue typedValueA = AbstractC2744Xg0.a(context, i);
        if (typedValueA == null) {
            return null;
        }
        int i2 = typedValueA.resourceId;
        if (i2 != 0) {
            return ContextCompat.d(context, i2);
        }
        int i3 = typedValueA.data;
        if (i3 != 0) {
            return ColorStateList.valueOf(i3);
        }
        return null;
    }

    public static boolean h(int i) {
        return i != 0 && AbstractC6338ln.f(i) > 0.5d;
    }

    public static int i(int i, int i2) {
        return AbstractC6338ln.j(i2, i);
    }

    public static int j(int i, int i2, float f) {
        return i(i, AbstractC6338ln.o(i2, Math.round(Color.alpha(i2) * f)));
    }

    public static int k(View view, int i, int i2, float f) {
        return j(d(view, i), d(view, i2), f);
    }

    public static int l(Context context, TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? ContextCompat.c(context, i) : typedValue.data;
    }

    public static ColorStateList m(Context context, TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? ContextCompat.d(context, i) : ColorStateList.valueOf(typedValue.data);
    }
}
