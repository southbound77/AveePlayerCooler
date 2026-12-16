package com.daaw;

import android.graphics.PointF;
import com.daaw.BarStyle;

/* JADX INFO: renamed from: com.daaw.eP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4257eP0 extends BarStyleBase {
    public float barWidth = 0.5f;
    public boolean mirror = false;
    public PointF j = new PointF();
    public PointF k = new PointF();

    @Override // com.daaw.BarStyleBase, com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        this.barWidth = propertyGroup.getFloat("barWidth", 0.5f);
        this.mirror = propertyGroup.getBool("mirror", false);
    }

    @Override // com.daaw.BarStyle
    public void m(RenderTarget renderTarget, BarStyle.a[] aVarArr, float f, float f2, int i, float f3) {
        float fB;
        float fC;
        float fB2;
        float fC2;
        float fD;
        float fE;
        float fD2;
        float fE2;
        float f4;
        BarStyle.a[] aVarArr2 = aVarArr;
        int length = aVarArr2.length;
        float fRound = Math.round((1.0f * f) / (length + 1)) * this.barWidth;
        int i2 = 0;
        while (i2 < aVarArr2.length) {
            BarStyle.a aVar = aVarArr2[i2];
            int i3 = aVar.a;
            if (i3 >= 0) {
                BarStyle.a aVar2 = aVarArr2[i3];
                int iS = s(i2, length, f3);
                PointF pointF = this.j;
                pointF.x = aVar2.e;
                pointF.y = aVar2.f;
                PointF pointF2 = this.k;
                pointF2.x = aVar.e;
                pointF2.y = aVar.f;
                float f5 = aVar2.d * (-2.0f) * f2;
                float f6 = this.barHeightMultiplier;
                float f7 = f5 * f6;
                float f8 = aVar.d * (-2.0f) * f2 * f6;
                if (this.mirror) {
                    pointF.x -= aVar2.g * f7;
                    pointF.y -= aVar2.h * f7;
                    f7 = (float) (((double) f7) * 2.0d);
                    pointF2.x -= aVar.g * f8;
                    pointF2.y -= aVar.h * f8;
                    f8 = (float) (((double) f8) * 2.0d);
                }
                if (f7 < 0.0f) {
                    fB2 = (Vec2.b(aVar.g, aVar.h) * fRound) + this.k.x;
                    fC2 = (Vec2.c(aVar.g, aVar.h) * fRound) + this.k.y;
                    fB = (aVar.g * f7) + fB2;
                    fC = (aVar.h * f7) + fC2;
                } else {
                    fB = (Vec2.b(aVar.g, aVar.h) * fRound) + this.k.x;
                    fC = (Vec2.c(aVar.g, aVar.h) * fRound) + this.k.y;
                    fB2 = (aVar.g * f7) + fB;
                    fC2 = (aVar.h * f7) + fC;
                }
                float f9 = fB;
                float f10 = fC;
                if (f8 < 0.0f) {
                    fD2 = (Vec2.d(aVar.g, aVar.h) * fRound) + this.k.x;
                    fE2 = (Vec2.e(aVar.g, aVar.h) * fRound) + this.k.y;
                    fD = (aVar.g * f8) + fD2;
                    fE = (aVar.h * f8) + fE2;
                } else {
                    fD = (Vec2.d(aVar.g, aVar.h) * fRound) + this.k.x;
                    fE = (Vec2.e(aVar.g, aVar.h) * fRound) + this.k.y;
                    fD2 = (aVar.g * f8) + fD;
                    fE2 = (aVar.h * f8) + fE;
                }
                if (this.d) {
                    float fSignum = Math.signum(f8);
                    float f11 = aVar.g;
                    float f12 = this.fixedHeight;
                    fB2 = (f11 * fSignum * f12) + f9;
                    float f13 = aVar.h;
                    fD2 = (f11 * fSignum * f12) + fD;
                    f4 = fE + (f13 * fSignum * f12);
                    fC2 = (f13 * fSignum * f12) + f10;
                } else {
                    f4 = fE2;
                }
                float f14 = fD2;
                if (renderTarget.h()) {
                    renderTarget.j().b(renderTarget, f9, f10, fD, fE, fB2, fC2, f14, f4, 0.0f, iS, Vec2.s(), Vec2.q(), renderTarget.b().c(), i, null);
                } else {
                    RenderPass renderPass = new RenderPass(i, renderTarget.b().e(), (ShaderProgram) null, (Action3) null, 2);
                    float f15 = fD;
                    renderTarget.j().d(renderTarget, f9, f10, f15, fE, fB2, fC2, f14, f4, 0.0f, iS, Vec2.s(), Vec2.q(), renderPass);
                }
            }
            i2++;
            aVarArr2 = aVarArr;
        }
    }

    @Override // com.daaw.BarStyleBase, com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        super.q(propertyGroup);
        propertyGroup.putFloat("barWidth", this.barWidth, "misc", 0.0f, 2.0f);
        propertyGroup.putBool("mirror", this.mirror, "misc");
    }
}
