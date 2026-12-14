package com.daaw;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.daaw.mj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6599mj1 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static final InterfaceC1196Ip a(E90 e90, AbstractC1300Jp abstractC1300Jp) {
        KotlinIntrinsics.g(e90, "container");
        KotlinIntrinsics.g(abstractC1300Jp, "parent");
        return AbstractC1819Op.a(new C7839r91(e90), abstractC1300Jp);
    }

    public static final InterfaceC1196Ip b(C6423m5 c6423m5, AbstractC1300Jp abstractC1300Jp, KFunction2 kFunction2) {
        if (d(c6423m5)) {
            c6423m5.setTag(RId6.inspection_slot_table_set, Collections.newSetFromMap(new WeakHashMap()));
            c();
        }
        InterfaceC1196Ip interfaceC1196IpA = AbstractC1819Op.a(new C7839r91(c6423m5.getRoot()), abstractC1300Jp);
        Object tag = c6423m5.getView().getTag(RId6.wrapped_composition_tag);
        C2961Zi1 c2961Zi1 = tag instanceof C2961Zi1 ? (C2961Zi1) tag : null;
        if (c2961Zi1 == null) {
            c2961Zi1 = new C2961Zi1(c6423m5, interfaceC1196IpA);
            c6423m5.getView().setTag(RId6.wrapped_composition_tag, c2961Zi1);
        }
        c2961Zi1.o(kFunction2);
        return c2961Zi1;
    }

    public static final void c() {
        if (AbstractC5550j00.c()) {
            return;
        }
        try {
            Field declaredField = AbstractC5550j00.class.getDeclaredField("isDebugInspectorInfoEnabled");
            declaredField.setAccessible(true);
            declaredField.setBoolean(null, true);
        } catch (Exception unused) {
        }
    }

    public static final boolean d(C6423m5 c6423m5) {
        return Build.VERSION.SDK_INT >= 29 && !C6032kj1.a.a(c6423m5).isEmpty();
    }

    public static final InterfaceC1196Ip e(androidx.compose.ui.platform.a aVar, AbstractC1300Jp abstractC1300Jp, KFunction2 kFunction2) {
        KotlinIntrinsics.g(aVar, "<this>");
        KotlinIntrinsics.g(abstractC1300Jp, "parent");
        KotlinIntrinsics.g(kFunction2, "content");
        C7361pT.a.a();
        C6423m5 c6423m5 = null;
        if (aVar.getChildCount() > 0) {
            View childAt = aVar.getChildAt(0);
            if (childAt instanceof C6423m5) {
                c6423m5 = (C6423m5) childAt;
            }
        } else {
            aVar.removeAllViews();
        }
        if (c6423m5 == null) {
            Context context = aVar.getContext();
            KotlinIntrinsics.f(context, "context");
            c6423m5 = new C6423m5(context);
            aVar.addView(c6423m5.getView(), a);
        }
        return b(c6423m5, abstractC1300Jp, kFunction2);
    }
}
