package com.daaw;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.Pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1875Pd {
    public final Map a = new LinkedHashMap();

    public final Map a() {
        return this.a;
    }

    public final Unit b(int i, String str) {
        KotlinIntrinsics.g(str, "value");
        AbstractC6314li0.a(this.a.get(Integer.valueOf(i)));
        return null;
    }
}
