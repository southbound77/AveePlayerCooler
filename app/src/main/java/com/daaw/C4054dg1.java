package com.daaw;

/* JADX INFO: renamed from: com.daaw.dg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4054dg1 implements MotionCurve {
    public float a = 50.0f;
    public float b = 50.0f;

    @Override // com.daaw.MotionCurve
    public float r(float f, float f2, Vec2 vec2) {
        float f3 = this.b;
        vec2.x = f2 * f3;
        vec2.y = (-f) * f3;
        return 1.0f / ((((f * f) + (f2 * f2)) / this.a) + 1.0f);
    }

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
    }

    @Override // com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
    }
}
