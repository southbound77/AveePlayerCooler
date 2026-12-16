package com.daaw;

/* JADX INFO: renamed from: com.daaw.x10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class InterpolationUtils {
    public static float a(float f, float f2, double d) {
        return f + ((f2 - f) * ((float) d));
    }

    public static void b(Vec2 vec2, Vec2 vec22, Vec2 vec23, double d) {
        float f = vec22.x;
        float f2 = (float) d;
        vec2.x = f + ((vec23.x - f) * f2);
        float f3 = vec22.y;
        vec2.y = f3 + ((vec23.y - f3) * f2);
    }
}
