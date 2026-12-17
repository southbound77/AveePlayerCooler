package com.daaw;

import com.daaw.BarStyle;

/* JADX INFO: renamed from: com.daaw.dP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3979dP0 extends BarStyleBase {
    public static Vec2 m = new Vec2(0.0f, 0.5f);
    public static Vec2 n = new Vec2(1.0f, 0.5f);
    public static Vec2 o = new Vec2(0.0f, 0.5f);
    public static Vec2 p = new Vec2(1.0f, 0.5f);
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
        float fC;
        float fE;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        C3979dP0 c3979dP0 = this;
        BarStyle.a[] aVarArr2 = aVarArr;
        int length = aVarArr2.length;
        float fRound = Math.round((f * 0.5f) / (length + 1)) * c3979dP0.barWidth;
        Vec2 vec2 = new Vec2(0.0f, 0.0f);
        Vec2 vec22 = new Vec2(0.0f, 0.0f);
        int i2 = 0;
        while (i2 < aVarArr2.length) {
            BarStyle.a aVar = aVarArr2[i2];
            int i3 = aVar.a;
            c3979dP0.k = i3 < 0 ? aVar : aVarArr2[i3];
            int i4 = aVar.b;
            c3979dP0.l = i4 < 0 ? aVar : aVarArr2[i4];
            int iS = c3979dP0.s(i2, length, f3);
            float f18 = aVar.e;
            float f19 = aVar.f;
            float f20 = aVar.d * (-2.0f) * f2;
            float fSignum = Math.signum(f20);
            float f21 = f20 * c3979dP0.barHeightMultiplier;
            if (c3979dP0.mirror) {
                f18 -= aVar.g * f21;
                f19 -= aVar.h * f21;
                f21 = (float) (((double) f21) * 2.0d);
            }
            if (c3979dP0.barWidthAffectedByShape) {
                float f22 = aVar.g;
                BarStyle.a aVar2 = c3979dP0.k;
                vec2.x = aVar2.g + f22;
                float f23 = aVar.h;
                vec2.y = aVar2.h + f23;
                BarStyle.a aVar3 = c3979dP0.l;
                vec22.x = f22 + aVar3.g;
                vec22.y = f23 + aVar3.h;
                vec22.p();
                vec2.p();
                float fB = (Vec2.b(aVar.g, aVar.h) * fRound) + f18;
                fC = (Vec2.c(aVar.g, aVar.h) * fRound) + f19;
                float fD = (Vec2.d(aVar.g, aVar.h) * fRound) + f18;
                fE = (Vec2.e(aVar.g, aVar.h) * fRound) + f19;
                float f24 = (vec2.x * f21) + fB;
                float f25 = (vec2.y * f21) + fC;
                f4 = fB;
                float f26 = (vec22.x * f21) + fD;
                float f27 = (vec22.y * f21) + fE;
                float f28 = -(Vec2.l(f24 - f26, f25 - f27) * 0.5f);
                float f29 = (vec2.x * f28) + f24;
                float f30 = (vec2.y * f28) + f25;
                float f31 = (vec22.x * f28) + f26;
                f7 = (vec22.y * f28) + f27;
                f12 = f25;
                f14 = f27;
                f10 = fD;
                f11 = f26;
                f13 = f24;
                f6 = f31;
                f8 = fSignum;
                f9 = f30;
                f5 = f29;
            } else {
                float fB2 = (Vec2.b(aVar.g, aVar.h) * fRound) + f18;
                fC = (Vec2.c(aVar.g, aVar.h) * fRound) + f19;
                float fD2 = (Vec2.d(aVar.g, aVar.h) * fRound) + f18;
                fE = (Vec2.e(aVar.g, aVar.h) * fRound) + f19;
                float f32 = aVar.g;
                float f33 = (f32 * f21) + fB2;
                f4 = fB2;
                float f34 = aVar.h;
                float f35 = (f34 * f21) + fC;
                float f36 = (f32 * f21) + fD2;
                float f37 = (f21 * f34) + fE;
                float f38 = -fRound;
                f5 = (f32 * f38) + f33;
                float f39 = (f34 * f38) + f35;
                f6 = (f32 * f38) + f36;
                f7 = (f38 * f34) + f37;
                f8 = fSignum;
                f9 = f39;
                f10 = fD2;
                f11 = f36;
                f12 = f35;
                f13 = f33;
                f14 = f37;
            }
            float f40 = fE;
            float f41 = fC;
            float f42 = f7;
            if (c3979dP0.d) {
                float f43 = aVar.g;
                float f44 = c3979dP0.fixedHeight;
                float f45 = f13 + (f43 * f8 * f44);
                float f46 = aVar.h;
                float f47 = f12 + (f46 * f8 * f44);
                float f48 = (f43 * f8 * f44) + f11;
                f40 = f14 + (f46 * f8 * f44);
                f17 = f48;
                f15 = f45;
                f16 = f47;
            } else {
                f15 = f4;
                f16 = f41;
                f17 = f10;
            }
            float f49 = f40;
            float f50 = aVar.g;
            float f51 = (f50 * fRound) + f15;
            float f52 = aVar.h;
            float f53 = (f52 * fRound) + f16;
            float f54 = (f50 * fRound) + f17;
            float f55 = (f52 * fRound) + f49;
            if (Math.abs(fRound) > 0.01f) {
                float f56 = f12;
                float f57 = f5;
                float f58 = f11;
                float f59 = f14;
                renderTarget.j().e(renderTarget, f57, f9, f6, f42, f13, f56, f58, f59, 0.0f, iS, Vec2.s(), n, renderTarget.b().d(), i);
                float f60 = f16;
                float f61 = f15;
                float f62 = f17;
                renderTarget.j().e(renderTarget, f13, f56, f58, f59, f61, f60, f62, f49, 0.0f, iS, m, p, renderTarget.b().d(), i);
                renderTarget.j().e(renderTarget, f61, f60, f62, f49, f51, f53, f54, f55, 0.0f, iS, o, Vec2.q(), renderTarget.b().d(), i);
            } else {
                renderTarget.j().e(renderTarget, f13, f12, f11, f14, f15, f16, f17, f49, 0.0f, iS, Vec2.s(), Vec2.q(), renderTarget.b().c(), i);
            }
            i2++;
            c3979dP0 = this;
            aVarArr2 = aVarArr;
        }
    }

    @Override // com.daaw.BarStyleBase, com.daaw.PropertyConfigurable
    public void q(PropertyGroup propertyGroup) {
        super.q(propertyGroup);
        propertyGroup.putFloat("barWidth", this.barWidth, "misc", 0.0f, 2.0f);
        propertyGroup.putBool("barWidthAffectedByShape", this.barWidthAffectedByShape, "b");
        propertyGroup.putBool("mirror", this.mirror, "misc");
    }
}
