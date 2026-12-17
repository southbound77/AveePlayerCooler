package com.daaw;

/* JADX INFO: renamed from: com.daaw.bP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class BarStyleFactory {
    public static final String[] a = {"None", "Bars", "Line", "SharpBars", "RoundBars"};

    public static BarStyle create(String str, BarStyle bx) {
        if (b(bx).equals(str)) {
            return bx;
        }
        str.getClass();
        // 1.2.252 code: jadx left these cases empty; rebuilt from the APK bytecode (string -> class it creates).
        switch (str) {
            case "Bars":
                return new SimpleBarStyle();
            case "Line":
                return new BarsBarStyle();
            case "None":
                return null;
            case "SharpBars":
                return new C4257eP0();
            case "RoundBars":
                return new C3979dP0();
            default:
                AbstractC0441Bk1.c("unknown typeName: " + str);
                break;
        }
        return bx;
    }

    public static String b(BarStyle bx) {
        if (bx == null) {
            return "None";
        }
        if (bx instanceof SimpleBarStyle) {
            return "Bars";
        }
        if (bx instanceof BarsBarStyle) {
            return "Line";
        }
        if (bx instanceof C4257eP0) {
            return "SharpBars";
        }
        if (bx instanceof C3979dP0) {
            return "RoundBars";
        }
        AbstractC0441Bk1.c("unknown instance type");
        return "unk";
    }
}
