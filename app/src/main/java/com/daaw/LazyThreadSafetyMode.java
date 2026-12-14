package com.daaw;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.daaw.pb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyThreadSafetyMode {
    public static final LazyThreadSafetyMode B = new LazyThreadSafetyMode("SYNCHRONIZED", 0);
    public static final LazyThreadSafetyMode C = new LazyThreadSafetyMode("PUBLICATION", 1);
    public static final LazyThreadSafetyMode D = new LazyThreadSafetyMode("NONE", 2);
    public static final /* synthetic */ LazyThreadSafetyMode[] E;
    public static final /* synthetic */ YG F;

    static {
        LazyThreadSafetyMode[] enumC7395pb0ArrA = a();
        E = enumC7395pb0ArrA;
        F = AbstractC3110aH.a(enumC7395pb0ArrA);
    }

    public LazyThreadSafetyMode(String str, int i) {
    }

    public static final /* synthetic */ LazyThreadSafetyMode[] a() {
        return new LazyThreadSafetyMode[]{B, C, D};
    }

    public static LazyThreadSafetyMode valueOf(String str) {
        return (LazyThreadSafetyMode) Enum.valueOf(LazyThreadSafetyMode.class, str);
    }

    public static LazyThreadSafetyMode[] values() {
        return (LazyThreadSafetyMode[]) E.clone();
    }
}
