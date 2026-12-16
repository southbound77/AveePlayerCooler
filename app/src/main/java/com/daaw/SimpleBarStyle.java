package com.daaw;

import com.daaw.BarStyle;

/* JADX INFO: loaded from: classes.dex */
public class SimpleBarStyle extends BarStyleBase {
    public float barWidth = 0.5f;
    public boolean mirror = false;
    public boolean barWidthAffectedByShape = false;
    public BarStyle.a k;
    public BarStyle.a l;

    @Override // com.daaw.BarStyleBase, com.daaw.PropertyConfigurable
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        this.barWidth = propertyGroup.getFloat("barWidth", 0.5f);
        this.barWidthAffectedByShape = propertyGroup.getBool("barWidthAffectedByShape", false);
        this.mirror = propertyGroup.getBool("mirror", false);
    }

    @Override // com.daaw.BarStyle
    public void m(RenderTarget renderTarget, BarStyle.a[] aVarArr, float f, float f2, int i, float f3) {
        int i2;
        float fC;
        float f4;
        float fE;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        int i3;
        RenderPass renderPass;
        BarStyle.a[] aVarArr2 = aVarArr;
        int length = aVarArr2.length;
        float fRound = Math.round((0.5f * f) / (length + 1)) * this.barWidth;
        Vec2 vec2 = new Vec2(0.0f, 0.0f);
        Vec2 vec22 = new Vec2(0.0f, 0.0f);
        boolean zH = renderTarget.h();
        RenderPass renderPass2 = !zH ? new RenderPass(i, renderTarget.b().e(), (ShaderProgram) null, (Action3) null, 2) : null;
        int i4 = 0;
        while (i4 < aVarArr2.length) {
            BarStyle.a aVar = aVarArr2[i4];
            int i5 = aVar.a;
            this.k = i5 < 0 ? aVar : aVarArr2[i5];
            int i6 = aVar.b;
            this.l = i6 < 0 ? aVar : aVarArr2[i6];
            int iS = s(i4, length, f3);
            float f11 = aVar.e;
            float f12 = aVar.f;
            float f13 = aVar.d * (-2.0f) * f2;
            float fD = AbstractC0405Bb1.d(f13);
            float f14 = f13 * this.barHeightMultiplier;
            if (this.mirror) {
                f11 -= aVar.g * f14;
                f12 -= aVar.h * f14;
                i2 = length;
                f14 = (float) (((double) f14) * 2.0d);
            } else {
                i2 = length;
            }
            if (this.barWidthAffectedByShape) {
                float f15 = aVar.g;
                BarStyle.a aVar2 = this.k;
                vec2.x = aVar2.g + f15;
                float f16 = aVar.h;
                vec2.y = aVar2.h + f16;
                BarStyle.a aVar3 = this.l;
                vec22.x = f15 + aVar3.g;
                vec22.y = f16 + aVar3.h;
                vec22.p();
                vec2.p();
                float fB = (Vec2.b(aVar.g, aVar.h) * fRound) + f11;
                fC = (Vec2.c(aVar.g, aVar.h) * fRound) + f12;
                f4 = fB;
                float fD2 = (Vec2.d(aVar.g, aVar.h) * fRound) + f11;
                fE = (Vec2.e(aVar.g, aVar.h) * fRound) + f12;
                float f17 = (vec2.x * f14) + f4;
                f9 = (vec2.y * f14) + fC;
                f5 = fD2;
                float f18 = (vec22.x * f14) + f5;
                f7 = (vec22.y * f14) + fE;
                f8 = f17;
                f6 = f18;
            } else {
                float fB2 = (Vec2.b(aVar.g, aVar.h) * fRound) + f11;
                fC = (Vec2.c(aVar.g, aVar.h) * fRound) + f12;
                f4 = fB2;
                float fD3 = (Vec2.d(aVar.g, aVar.h) * fRound) + f11;
                fE = (Vec2.e(aVar.g, aVar.h) * fRound) + f12;
                float f19 = aVar.g;
                float f20 = (f19 * f14) + f4;
                f5 = fD3;
                float f21 = aVar.h;
                float f22 = (f21 * f14) + fC;
                f6 = (f19 * f14) + f5;
                f7 = (f21 * f14) + fE;
                f8 = f20;
                f9 = f22;
            }
            float f23 = f7;
            if (this.d) {
                float f24 = aVar.g;
                float f25 = this.fixedHeight;
                float f26 = (f24 * fD * f25) + f8;
                float f27 = aVar.h;
                float f28 = f9 + (f27 * fD * f25);
                float f29 = (f24 * fD * f25) + f6;
                fE = f23 + (f27 * fD * f25);
                f10 = f26;
                fC = f28;
                f5 = f29;
            } else {
                f10 = f4;
            }
            float f30 = fE;
            if (zH) {
                i3 = i4;
                renderTarget.j().b(renderTarget, f8, f9, f6, f23, f10, fC, f5, f30, 0.0f, iS, Vec2.s(), Vec2.q(), renderTarget.b().c(), i, null);
                renderPass = renderPass2;
            } else {
                i3 = i4;
                renderPass = renderPass2;
                renderTarget.j().d(renderTarget, f8, f9, f6, f23, f10, fC, f5, f30, 0.0f, iS, Vec2.s(), Vec2.q(), renderPass);
            }
            i4 = i3 + 1;
            aVarArr2 = aVarArr;
            renderPass2 = renderPass;
            length = i2;
        }
    }

    @Override // com.daaw.BarStyleBase, com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        super.q(propertyGroup);
        propertyGroup.putFloat("barWidth", this.barWidth, "misc", 0.0f, 2.0f);
        propertyGroup.putBool("barWidthAffectedByShape", this.barWidthAffectedByShape, "b");
        propertyGroup.putBool("mirror", this.mirror, "b");
    }
}
