package com.daaw;

import android.opengl.Matrix;

/* JADX INFO: renamed from: com.daaw.cc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class Matrix4 {
    public float[] values = new float[16];

    public float[] a() {
        return this.values;
    }

    public void multiply(Matrix4 matrix4, Matrix4 matrix42) {
        Matrix.multiplyMM(a(), 0, matrix4.a(), 0, matrix42.a(), 0);
    }

    public void rotateZ(float f) {
        Matrix.rotateM(this.values, 0, f, 0.0f, 0.0f, 1.0f);
    }

    public void setIdentity() {
        Matrix.setIdentityM(this.values, 0);
    }

    public void translate(float f, float f2, float f3) {
        Matrix.translateM(this.values, 0, f, f2, f3);
    }
}
