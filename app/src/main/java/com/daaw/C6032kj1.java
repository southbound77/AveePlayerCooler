package com.daaw;

import android.view.View;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.kj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6032kj1 {
    public static final C6032kj1 a = new C6032kj1();

    public final Map<Integer, Integer> a(View view) {
        KotlinIntrinsics.g(view, "view");
        Map<Integer, Integer> attributeSourceResourceMap = view.getAttributeSourceResourceMap();
        KotlinIntrinsics.f(attributeSourceResourceMap, "view.attributeSourceResourceMap");
        return attributeSourceResourceMap;
    }
}
