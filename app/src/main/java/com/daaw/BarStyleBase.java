package com.daaw;

/* JADX INFO: renamed from: com.daaw.aP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class BarStyleBase implements BarStyle {
    public float[] a = new float[4];
    public float[] b = {1.0f, 1.0f, 1.0f, 1.0f};
    public float[] c = {1.0f, 1.0f, 1.0f, 1.0f};
    public boolean d = false;
    public float fixedHeight = 0.0f;
    public float barHeightMultiplier = 1.0f;
    public float g;

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        u(propertyGroup.getInt("colorFrom", -1), propertyGroup.getInt("colorTo", -1), -1);
        setFixedHeight(propertyGroup.getFloat("fixedHeight", 0.0f));
        this.barHeightMultiplier = propertyGroup.getFloat("barHeightMultiplier", 1.0f);
    }

    @Override // com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        propertyGroup.V("colorFrom", ColorUtils.m(this.b), "misc");
        propertyGroup.V("colorTo", ColorUtils.m(this.c), "misc");
        propertyGroup.putFloat("fixedHeight", this.fixedHeight, "misc", -50.0f, 50.0f);
        propertyGroup.putFloat("barHeightMultiplier", this.barHeightMultiplier, "misc", -2.0f, 2.0f);
    }

    public int s(int i, int i2, float f) {
        float f2 = ((((float) i) / ((float) i2)) + (10.0f - f)) % 1.0f; // decimal division, as in the bytecode (jadx dropped the casts)
        this.g = f2;
        if (f2 <= 0.5f) {
            AbstractC0405Bb1.r(this.b, this.c, this.a, f2 * 2.0f);
        } else {
            AbstractC0405Bb1.r(this.c, this.b, this.a, (f2 - 0.5f) * 2.0f);
        }
        return ColorUtils.m(this.a);
    }

    public BarStyleBase t(int i) {
        return u(i, i, i);
    }

    public BarStyleBase u(int i, int i2, int i3) {
        ColorUtils.q(this.b, i);
        ColorUtils.q(this.c, i2);
        return this;
    }

    public BarStyleBase setFixedHeight(float f) {
        this.d = Math.abs(f) > 0.01f;
        this.fixedHeight = f;
        return this;
    }
}
