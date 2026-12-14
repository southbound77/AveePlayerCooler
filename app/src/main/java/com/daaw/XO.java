package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public abstract class XO {
    public static final String[] a = {"None", "Vortex"};

    public static MotionCurve a(String str, MotionCurve motionCurve) {
        if (b(motionCurve).equals(str)) {
            return motionCurve;
        }
        str.getClass();
        if (str.equals("Vortex")) {
            return new C4054dg1();
        }
        if (str.equals("None")) {
            return null;
        }
        AbstractC0441Bk1.c("unknown typeName: " + str);
        return motionCurve;
    }

    public static String b(MotionCurve motionCurve) {
        if (motionCurve == null) {
            return "None";
        }
        if (motionCurve instanceof C4054dg1) {
            return "Vortex";
        }
        AbstractC0441Bk1.c("unknown instance type");
        return "unk";
    }
}
