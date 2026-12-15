package com.daaw;

import java.util.Locale;

/* JADX INFO: renamed from: com.daaw.Lc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class Vec2 {
    public float x;
    public float y;

    public Vec2(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public static Vec2 a(String str, Vec2 vec2) {
        if (str != null) {
            try {
                int iIndexOf = str.indexOf(" ");
                if (iIndexOf >= 0) {
                    return new Vec2(Float.parseFloat(str.substring(0, iIndexOf)), Float.parseFloat(str.substring(iIndexOf + 1)));
                }
            } catch (NumberFormatException unused) {
            }
        }
        return vec2;
    }

    public static float b(float f, float f2) {
        return -f2;
    }

    public static float e(float f, float f2) {
        return -f;
    }

    public static float g(float f, float f2, float f3, float f4) {
        return (f * f3) + (f2 * f4);
    }

    public static Vec2 h(float f) {
        double radians = (float) Math.toRadians(f);
        return new Vec2((float) Math.cos(radians), (float) Math.sin(radians));
    }

    public static void i(C1665Nc1 c1665Nc1, float f) {
        double d = f;
        c1665Nc1.a = (float) Math.cos(d);
        c1665Nc1.b = (float) Math.sin(d);
    }

    public static float j(float f, float f2) {
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        if (fSqrt == 0.0f) {
            fSqrt = 1.1920929E-7f;
        }
        float f3 = f / fSqrt;
        float f4 = (float) (-Math.atan2(f2 / fSqrt == 0.0f ? 1.1920928955078125E-7d : -(f2 / fSqrt), f3 != 0.0f ? f3 : 1.1920928955078125E-7d));
        return f4 < 0.0f ? f4 + 6.2831855f : f4;
    }

    public static float l(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    public static Vec2 q() {
        return new Vec2(1.0f, 1.0f);
    }

    public static Vec2 s() {
        return new Vec2(0.0f, 0.0f);
    }

    public float f(Vec2 vec2) {
        float f = this.x - vec2.x;
        float f2 = this.y - vec2.y;
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    public float k() {
        float f = this.x;
        float f2 = this.y;
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    public void m(float f, float f2, float f3) {
        float fMax = f3 / Math.max((this.x * f) + (this.y * f2), 0.25f);
        this.x *= fMax;
        this.y *= fMax;
    }

    public void n(Vec2 vec2, float f) {
        float fMax = f / Math.max((this.x * vec2.x) + (this.y * vec2.y), 0.25f);
        this.x *= fMax;
        this.y *= fMax;
    }

    public Vec2 o() {
        float f = this.x;
        float f2 = this.y;
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        this.x /= fSqrt;
        this.y /= fSqrt;
        return this;
    }

    public Vec2 p() {
        float f = this.x;
        float f2 = this.y;
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        if (fSqrt == 0.0f) {
            fSqrt = 1.1920929E-7f;
        }
        this.x /= fSqrt;
        this.y /= fSqrt;
        return this;
    }

    public void r(float f) {
        double d = f;
        float fCos = (((float) Math.cos(d)) * this.x) - (((float) Math.sin(d)) * this.y);
        this.y = (((float) Math.sin(d)) * this.x) + (((float) Math.cos(d)) * this.y);
        this.x = fCos;
    }

    public String toString() {
        return String.format(Locale.US, "%f %f", Float.valueOf(this.x), Float.valueOf(this.y));
    }

    public static float c(float f, float f2) {
        return f;
    }

    public static float d(float f, float f2) {
        return f2;
    }
}
