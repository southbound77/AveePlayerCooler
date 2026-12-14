package com.daaw;

/* JADX INFO: renamed from: com.daaw.Vf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ThemeSearchFilter {
    public final int a;
    public final boolean b;

    public ThemeSearchFilter(int i) {
        this.a = i;
        this.b = true;
    }

    public static boolean a(VisualElement visualElement, String str, String str2) {
        return visualElement.getTypeName().equals(str) && b(visualElement.getVersion(), str2);
    }

    public static boolean b(String str, String str2) {
        if (str.length() == 0 && str2.equals("10")) {
            return true;
        }
        if (str.equals("10") && str2.length() == 0) {
            return true;
        }
        return str.equals(str2);
    }

    public ThemeSearchFilter(int i, boolean z) {
        this.a = i;
        this.b = z;
    }
}
