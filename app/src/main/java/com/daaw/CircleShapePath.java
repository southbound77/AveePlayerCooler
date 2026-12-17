package com.daaw;

import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class CircleShapePath implements ShapePath {
    public float radius = 1.0f;
    public float gap = 0.0f;

    @Override // com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        this.radius = propertyGroup.getFloat("radius", 1.0f);
        this.gap = propertyGroup.getFloat("gap", 0.0f);
    }

    @Override // com.daaw.ShapePath
    public int e(boolean z, int i, int i2, RectF rectF, float f, PointF pointF, PointF pointF2) {
        float f2 = (((float) (z ? i2 - i : i)) / ((float) i2)) + f; // float division, as in the bytecode (jadx dropped the casts)
        float f3 = this.gap;
        double d = ((double) ((f2 * (1.0f - f3)) + (f3 * 0.5f))) * 6.283185307179586d;
        pointF2.x = (float) ((-Math.sin(d)) * 1.0d);
        pointF2.y = (float) (Math.cos(d) * 1.0d);
        float fWidth = (rectF.width() < rectF.height() ? rectF.width() : rectF.height()) * 0.5f * this.radius;
        pointF.x = rectF.centerX() + ((-pointF2.x) * fWidth);
        pointF.y = rectF.centerY() + ((-pointF2.y) * fWidth);
        return ((i + i2) - 1) % i2;
    }

    @Override // com.daaw.ShapePath
    public int i(RectF rectF) {
        return Math.max((int) ((k(rectF, 0) / 18.0f) + 0.5f), 18);
    }

    @Override // com.daaw.ShapePath
    public float k(RectF rectF, int i) {
        return ((float) (((double) ((rectF.width() < rectF.height() ? rectF.width() : rectF.height()) * 0.5f * this.radius)) * 6.283185307179586d)) * (1.0f - this.gap);
    }

    @Override // com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        propertyGroup.putFloat("radius", this.radius, "misc", 0.5f, 3.0f);
        propertyGroup.putFloat("gap", this.gap, "misc", 0.0f, 0.9f);
    }

    @Override // com.daaw.ShapePath
    public void d(RenderTarget renderTarget) {
    }
}
