package com.daaw;

import android.graphics.PointF;
import com.daaw.BarStyle;

/* JADX INFO: renamed from: com.daaw.cP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class BarsBarStyle extends BarStyleBase implements HQ, IQ {
    public BarStyle.a A;
    public BarStyle.a[] B;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public BarStyle.a x;
    public BarStyle.a y;
    public BarStyle.a z;
    public PointF h = new PointF();
    public PointF i = new PointF();
    public PointF j = new PointF();
    public Vec2 k = new Vec2(0.0f, 0.0f);
    public Vec2 l = new Vec2(0.0f, 0.0f);
    public Vec2 m = new Vec2(0.0f, 0.0f);
    public Vec2 n = new Vec2(0.0f, 0.0f);
    public Vec2 C = new Vec2(0.0f, 0.0f);
    public Vec2 D = new Vec2(0.0f, 0.0f);
    public Vec2 E = new Vec2(0.0f, 0.0f);
    public Vec2 F = new Vec2(0.0f, 0.0f);
    public Vec2 G = new Vec2(0.0f, 0.0f);
    public Vec2 H = new Vec2(0.0f, 0.0f);
    public Vec2 I = new Vec2(0.0f, 0.0f);
    public Vec2 J = new Vec2(0.0f, 0.0f);
    public Vec2 K = new Vec2(0.0f, 0.0f);
    public Vec2 L = new Vec2(0.0f, 0.0f);
    public Vec2 M = new Vec2(0.0f, 0.0f);
    public Vec2 N = new Vec2(0.0f, 0.0f);
    public boolean mirror = true;
    public boolean flipEveryOther = false;
    public float Q = 0.0f;

    @Override // com.daaw.BarStyleBase, com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        this.mirror = propertyGroup.getBool("mirror", false);
        this.flipEveryOther = propertyGroup.getBool("flipEveryOther", false);
    }

    @Override // com.daaw.BarStyle
    public void m(RenderTarget renderTarget, BarStyle.a[] aVarArr, float f, float f2, int i, float f3) {
        this.B = aVarArr;
        this.w = f2;
        this.Q = f3;
        int length = aVarArr.length;
        boolean zH = renderTarget.h();
        RenderPass renderPass = !zH ? new RenderPass(i, renderTarget.b().f(), (ShaderProgram) null, (Action3) null, 2) : null;
        int i2 = 0;
        while (true) {
            BarStyle.a[] aVarArr2 = this.B;
            if (i2 >= aVarArr2.length) {
                break;
            }
            BarStyle.a aVar = aVarArr2[i2];
            this.x = aVar;
            int i3 = aVar.a;
            BarStyle.a aVar2 = i3 < 0 ? aVar : aVarArr2[i3];
            this.z = aVar2;
            int i4 = aVar.b;
            BarStyle.a aVar3 = i4 < 0 ? aVar : aVarArr2[i4];
            this.A = aVar3;
            float f4 = aVar.d;
            float f5 = aVar2.d;
            float f6 = aVar3.d;
            if (this.flipEveryOther) {
                if (i2 % 2 == 0) {
                    f4 *= -1.0f;
                } else {
                    f5 *= -1.0f;
                }
            }
            PointF pointF = this.h;
            pointF.x = aVar2.e;
            pointF.y = aVar2.f;
            PointF pointF2 = this.i;
            pointF2.x = aVar.e;
            pointF2.y = aVar.f;
            PointF pointF3 = this.j;
            pointF3.x = aVar3.e;
            pointF3.y = aVar3.f;
            float f7 = this.w;
            float f8 = this.barHeightMultiplier;
            float f9 = f5 * (-2.0f) * f7 * f8;
            float f10 = f4 * (-2.0f) * f7 * f8;
            if (this.mirror) {
                pointF.x -= aVar2.g * f9;
                pointF.y -= aVar2.h * f9;
                pointF2.x -= aVar.g * f10;
                pointF2.y -= aVar.h * f10;
                f10 = (float) (((double) f10) * 2.0d);
            }
            if (this.d ? this.fixedHeight <= 0.0f : f10 >= 0.0f) {
                float f11 = pointF2.x;
                this.u = f11;
                float f12 = pointF2.y;
                this.v = f12;
                float f13 = (aVar.g * f10) + f11;
                this.s = f13;
                float f14 = (aVar.h * f10) + f12;
                this.t = f14;
                aVar.u = false;
                aVar.s = f13;
                aVar.t = f14;
                aVar.k = f11;
                aVar.l = f12;
                aVar.m = f13;
                aVar.n = f14;
            } else {
                float f15 = pointF2.x;
                this.s = f15;
                float f16 = pointF2.y;
                this.t = f16;
                float f17 = (aVar.g * f10) + f15;
                this.u = f17;
                float f18 = (aVar.h * f10) + f16;
                this.v = f18;
                aVar.u = true;
                aVar.s = f17;
                aVar.t = f18;
                aVar.k = f17;
                aVar.l = f18;
                aVar.m = f15;
                aVar.n = f16;
            }
            aVar.o = aVar.k;
            aVar.p = aVar.l;
            aVar.q = aVar.m;
            aVar.r = aVar.n;
            i2++;
        }
        if (this.d) {
            int i5 = 0;
            while (true) {
                BarStyle.a[] aVarArr3 = this.B;
                if (i5 >= aVarArr3.length) {
                    break;
                }
                BarStyle.a aVar4 = aVarArr3[i5];
                this.x = aVar4;
                y(aVar4, this.n, this.fixedHeight, 0);
                BarStyle.a aVar5 = this.x;
                if (aVar5.u) {
                    float f19 = aVar5.s;
                    Vec2 vec2 = this.n;
                    float f20 = f19 + vec2.x;
                    aVar5.q = f20;
                    float f21 = aVar5.t + vec2.y;
                    aVar5.r = f21;
                    aVar5.m = f20;
                    aVar5.n = f21;
                } else {
                    float f22 = aVar5.s;
                    Vec2 vec22 = this.n;
                    float f23 = f22 + vec22.x;
                    aVar5.o = f23;
                    float f24 = aVar5.t + vec22.y;
                    aVar5.p = f24;
                    aVar5.k = f23;
                    aVar5.l = f24;
                }
                i5++;
            }
        }
        if (zH) {
            renderTarget.j().c(renderTarget, this, length, 0.0f, Vec2.s(), Vec2.q(), renderTarget.b().c(), i, null);
        } else {
            renderTarget.j().f(renderTarget, this, length, 0.0f, Vec2.s(), Vec2.q(), renderPass);
        }
    }

    @Override // com.daaw.BarStyleBase, com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        super.q(propertyGroup);
        propertyGroup.putBool("mirror", this.mirror, "b");
        propertyGroup.putBool("flipEveryOther", this.flipEveryOther, "b");
    }

    @Override // com.daaw.HQ
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Boolean j(Object _p0, Object _p1, Object _p2) {
        Integer num = (Integer) _p0;
        float[] fArr = (float[]) _p1;
        int[] iArr = (int[]) _p2;
        BarStyle.a aVar = this.B[num.intValue()];
        this.x = aVar;
        int i = aVar.a;
        if (i < 0) {
            return Boolean.FALSE;
        }
        BarStyle.a[] aVarArr = this.B;
        this.z = aVarArr[i];
        int iS = s(i, aVarArr.length, this.Q);
        int iS2 = s(num.intValue(), this.B.length, this.Q);
        iArr[0] = iS;
        iArr[1] = iS2;
        iArr[2] = iS;
        iArr[3] = iS2;
        BarStyle.a aVar2 = this.z;
        float f = aVar2.o;
        this.q = f;
        float f2 = aVar2.p;
        this.r = f2;
        float f3 = aVar2.q;
        this.o = f3;
        float f4 = aVar2.r;
        this.p = f4;
        BarStyle.a aVar3 = this.x;
        float f5 = aVar3.o;
        this.u = f5;
        float f6 = aVar3.p;
        this.v = f6;
        float f7 = aVar3.q;
        this.s = f7;
        float f8 = aVar3.r;
        this.t = f8;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f5;
        fArr[3] = f6;
        fArr[4] = f3;
        fArr[5] = f4;
        fArr[6] = f7;
        fArr[7] = f8;
        return Boolean.TRUE;
    }

    @Override // com.daaw.IQ
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Boolean c(Object _p0, Object _p1, Object _p2, Object _p3) {
        Integer num = (Integer) _p0;
        float[] fArr = (float[]) _p1;
        int[] iArr = (int[]) _p2;
        float[] fArr2 = (float[]) _p3;
        BarStyle.a aVar = this.B[num.intValue()];
        this.x = aVar;
        int i = aVar.a;
        if (i < 0) {
            return Boolean.FALSE;
        }
        this.z = this.B[i];
        iArr[1] = s(num.intValue(), this.B.length, this.Q);
        int iS = s(this.x.a, this.B.length, this.Q);
        iArr[0] = iS;
        iArr[2] = iS;
        iArr[3] = iArr[1];
        BarStyle.a aVar2 = this.z;
        float f = aVar2.o;
        this.q = f;
        float f2 = aVar2.p;
        this.r = f2;
        float f3 = aVar2.q;
        this.o = f3;
        float f4 = aVar2.r;
        this.p = f4;
        BarStyle.a aVar3 = this.x;
        float f5 = aVar3.o;
        this.u = f5;
        float f6 = aVar3.p;
        this.v = f6;
        float f7 = aVar3.q;
        this.s = f7;
        float f8 = aVar3.r;
        this.t = f8;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f5;
        fArr[3] = f6;
        fArr[4] = f3;
        fArr[5] = f4;
        fArr[6] = f7;
        fArr[7] = f8;
        int i2 = aVar2.a;
        if (i2 >= 0) {
            BarStyle.a[] aVarArr = this.B;
            BarStyle.a aVar4 = aVarArr[i2];
            this.y = aVar4;
            float f9 = aVar4.o;
            float f10 = aVar4.p;
            float f11 = aVar4.q;
            float f12 = aVar4.r;
            int i3 = aVar3.b;
            if (i3 >= 0) {
                BarStyle.a aVar5 = aVarArr[i3];
                this.A = aVar5;
                float f13 = aVar5.o;
                float f14 = aVar5.p;
                float f15 = aVar5.q;
                z(-(f2 - f10), f - f9, -(f6 - f2), f5 - f, -(f14 - f6), f13 - f5, -(f4 - f12), f3 - f11, -(f8 - f4), f7 - f3, -(aVar5.r - f8), f15 - f7, fArr2);
            } else {
                z(-(f2 - f10), f - f9, -(f6 - f2), f5 - f, -(f6 - f2), f5 - f, -(f4 - f12), f3 - f11, -(f8 - f4), f7 - f3, -(f8 - f4), f7 - f3, fArr2);
            }
        } else {
            int i4 = aVar3.b;
            if (i4 >= 0) {
                BarStyle.a aVar6 = this.B[i4];
                this.A = aVar6;
                float f16 = aVar6.o;
                z(-(f6 - f2), f5 - f, -(f6 - f2), f5 - f, -(aVar6.p - f6), f16 - f5, -(f8 - f4), f7 - f3, -(f8 - f4), f7 - f3, -(aVar6.r - f6), aVar6.q - f7, fArr2);
            } else {
                z(-(f6 - f2), f5 - f, -(f6 - f2), f5 - f, -(f6 - f2), f5 - f, -(f8 - f4), f7 - f3, -(f8 - f4), f7 - f3, -(f8 - f4), f7 - f3, fArr2);
            }
        }
        return Boolean.TRUE;
    }

    public final void y(BarStyle.a aVar, Vec2 vec2, float f, int i) {
        int i2 = aVar.b;
        if (i2 < 0) {
            this.A = aVar;
            Vec2 vec22 = this.l;
            vec22.x = 0.0f;
            vec22.y = 0.0f;
        } else {
            BarStyle.a aVar2 = this.B[i2];
            this.A = aVar2;
            this.l.x = -(aVar2.b(i) - aVar.b(i));
            this.l.y = this.A.a(i) - aVar.a(i);
            this.l.o();
        }
        int i3 = aVar.a;
        if (i3 < 0) {
            Vec2 vec23 = this.l;
            float f2 = vec23.x;
            aVar.i = f2;
            float f3 = vec23.y;
            aVar.j = f3;
            vec2.x = f2 * f;
            vec2.y = f3 * f;
            return;
        }
        BarStyle.a aVar3 = this.B[i3];
        this.k.x = -(aVar.b(i) - aVar3.b(i));
        this.k.y = aVar.a(i) - aVar3.a(i);
        this.k.o();
        Vec2 vec24 = this.m;
        Vec2 vec25 = this.k;
        float f4 = vec25.x;
        Vec2 vec26 = this.l;
        vec24.x = f4 + vec26.x;
        vec24.y = vec25.y + vec26.y;
        vec24.o();
        Vec2 vec27 = this.m;
        float f5 = vec27.x;
        aVar.i = f5;
        float f6 = vec27.y;
        aVar.j = f6;
        Vec2 vec28 = this.k;
        float f7 = -vec28.x;
        vec28.x = f7;
        float f8 = -vec28.y;
        vec28.y = f8;
        float fMax = f / Math.max(Math.abs(Vec2.g(f5, f6, f7, f8)), 0.25f);
        vec2.x = aVar.i * 1.0f * fMax;
        vec2.y = aVar.j * 1.0f * fMax;
    }

    public void z(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float[] fArr) {
        double dSqrt = Math.sqrt((f * f) + (f2 * f2));
        float f13 = (float) (((double) f) / dSqrt);
        float f14 = (float) (((double) f2) / dSqrt);
        double dSqrt2 = Math.sqrt((f3 * f3) + (f4 * f4));
        float f15 = (float) (((double) f3) / dSqrt2);
        float f16 = (float) (((double) f4) / dSqrt2);
        double dSqrt3 = Math.sqrt((f5 * f5) + (f6 * f6));
        double dSqrt4 = Math.sqrt((f7 * f7) + (f8 * f8));
        float f17 = (float) (((double) f7) / dSqrt4);
        float f18 = (float) (((double) f8) / dSqrt4);
        double dSqrt5 = Math.sqrt((f9 * f9) + (f10 * f10));
        float f19 = (float) (((double) f9) / dSqrt5);
        float f20 = (float) (((double) f10) / dSqrt5);
        double dSqrt6 = Math.sqrt((f11 * f11) + (f12 * f12));
        Vec2 vec2 = this.C;
        vec2.x = f15 + f13;
        vec2.y = f16 + f14;
        vec2.m(f15, f16, 1.5f);
        Vec2 vec22 = this.D;
        vec22.x = ((float) (((double) f5) / dSqrt3)) + f15;
        vec22.y = ((float) (((double) f6) / dSqrt3)) + f16;
        vec22.m(f15, f16, 1.5f);
        Vec2 vec23 = this.E;
        vec23.x = ((float) (((double) f11) / dSqrt6)) + f19;
        vec23.y = ((float) (((double) f12) / dSqrt6)) + f20;
        vec23.m(f19, f20, 1.5f);
        Vec2 vec24 = this.F;
        vec24.x = f17 + f19;
        vec24.y = f18 + f20;
        vec24.m(f19, f20, 1.5f);
        Vec2 vec25 = this.C;
        fArr[0] = vec25.x;
        fArr[1] = vec25.y;
        Vec2 vec26 = this.D;
        fArr[2] = vec26.x;
        fArr[3] = vec26.y;
        Vec2 vec27 = this.E;
        fArr[4] = -vec27.x;
        fArr[5] = -vec27.y;
        Vec2 vec28 = this.F;
        fArr[6] = -vec28.x;
        fArr[7] = -vec28.y;
    }
}
