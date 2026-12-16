package com.daaw;

import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public interface ShapePath extends PropertyConfigurable {
    void d(RenderTarget renderTarget);

    int e(boolean z, int i, int i2, RectF rectF, float f, PointF pointF, PointF pointF2);

    int i(RectF rectF);

    float k(RectF rectF, int i);
}
