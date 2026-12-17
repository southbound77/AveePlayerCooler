package com.daaw;

import com.daaw.SpriteBatch;

/* JADX INFO: renamed from: com.daaw.jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class TransformedSpriteBatch extends SpriteBatch {
    public float A;
    public SpriteBatch.a w;
    public Vec2 x;
    public Vec2 y;
    public float z;

    public TransformedSpriteBatch(int i) {
        super(i);
        this.w = new SpriteBatch.a();
        this.x = new Vec2(0.0f, 0.0f);
        this.y = new Vec2(0.0f, 0.0f);
    }

    @Override // com.daaw.QuadDrawer
    public void d(RenderTarget renderTarget, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, Vec2 vec2, Vec2 vec22, RenderPass renderPass) {
        if (h((RenderContext) renderTarget, 4, renderPass, false)) {
            vec2.x = renderPass.i(vec2.x);
            vec2.y = renderPass.j(vec2.y);
            vec22.x = renderPass.i(vec22.x);
            renderPass.j(vec22.y);
            vec22.y = 0.0f;
            Vec2 vec23 = this.x;
            vec23.x = (f + f5) * 0.5f;
            vec23.y = (f2 + f6) * 0.5f;
            Vec2 vec24 = this.y;
            vec24.x = (f3 + f7) * 0.5f;
            vec24.y = (f4 + f8) * 0.5f;
            float fL = Vec2.l(f - f5, f2 - f6) * 0.5f * 0.0234375f;
            float fL2 = Vec2.l(f3 - f7, f4 - f8) * 0.5f * 0.0234375f;
            SpriteBatch.a aVar = this.w;
            aVar.d = 1.0f;
            aVar.g = renderPass.k();
            SpriteBatch.a aVar2 = this.w;
            aVar2.h = i;
            aVar2.c = f9;
            Vec2 vec25 = this.x;
            aVar2.a = vec25.x;
            aVar2.b = vec25.y;
            aVar2.e = vec2.x;
            aVar2.f = vec22.y + fL;
            x(aVar2);
            SpriteBatch.a aVar3 = this.w;
            aVar3.a = f;
            aVar3.b = f2;
            aVar3.e = vec2.x;
            aVar3.f = vec2.y;
            x(aVar3);
            SpriteBatch.a aVar4 = this.w;
            Vec2 vec26 = this.y;
            aVar4.a = vec26.x;
            aVar4.b = vec26.y;
            aVar4.e = vec22.x;
            aVar4.f = vec22.y + fL2;
            x(aVar4);
            SpriteBatch.a aVar5 = this.w;
            Vec2 vec27 = this.y;
            aVar5.a = vec27.x;
            aVar5.b = vec27.y;
            aVar5.e = vec22.x;
            aVar5.f = vec22.y + fL2;
            x(aVar5);
            SpriteBatch.a aVar6 = this.w;
            aVar6.a = f;
            aVar6.b = f2;
            aVar6.e = vec2.x;
            aVar6.f = vec2.y;
            x(aVar6);
            SpriteBatch.a aVar7 = this.w;
            aVar7.a = f3;
            aVar7.b = f4;
            aVar7.e = vec22.x;
            aVar7.f = vec2.y;
            x(aVar7);
            SpriteBatch.a aVar8 = this.w;
            aVar8.a = f5;
            aVar8.b = f6;
            aVar8.e = vec2.x;
            aVar8.f = vec2.y;
            x(aVar8);
            SpriteBatch.a aVar9 = this.w;
            Vec2 vec28 = this.x;
            aVar9.a = vec28.x;
            aVar9.b = vec28.y;
            aVar9.e = vec2.x;
            aVar9.f = vec22.y + fL;
            x(aVar9);
            SpriteBatch.a aVar10 = this.w;
            aVar10.a = f7;
            aVar10.b = f8;
            aVar10.e = vec22.x;
            aVar10.f = vec2.y;
            x(aVar10);
            SpriteBatch.a aVar11 = this.w;
            aVar11.a = f7;
            aVar11.b = f8;
            aVar11.e = vec22.x;
            aVar11.f = vec2.y;
            x(aVar11);
            SpriteBatch.a aVar12 = this.w;
            Vec2 vec29 = this.x;
            aVar12.a = vec29.x;
            aVar12.b = vec29.y;
            aVar12.e = vec2.x;
            aVar12.f = vec22.y + fL;
            x(aVar12);
            SpriteBatch.a aVar13 = this.w;
            Vec2 vec210 = this.y;
            aVar13.a = vec210.x;
            aVar13.b = vec210.y;
            aVar13.e = vec22.x;
            aVar13.f = vec22.y + fL2;
            x(aVar13);
            this.b += 4;
        }
    }

    @Override // com.daaw.QuadDrawer
    public void f(RenderTarget renderTarget, HQ hq, int i, float f, Vec2 vec2, Vec2 vec22, RenderPass renderPass) {
        int i2;
        RenderContext renderContext = (RenderContext) renderTarget;
        float[] fArr = new float[8];
        char c = 4;
        int[] iArr = new int[4];
        vec2.x = renderPass.i(vec2.x);
        vec2.y = renderPass.j(vec2.y);
        vec22.x = renderPass.i(vec22.x);
        renderPass.j(vec22.y);
        vec22.y = 0.0f;
        SpriteBatch.a aVar = this.w;
        aVar.d = 1.0f;
        aVar.g = renderPass.k();
        this.w.c = f;
        int i3 = this.n;
        int i4 = i3 - (i3 % 4);
        int i5 = 0;
        while (i5 < i) {
            if ((i5 * 4) % i4 == 0 && !h(renderContext, Math.min((i - i5) * 4, i4), renderPass, false)) {
                return;
            }
            if (((Boolean) hq.j(Integer.valueOf(i5), fArr, iArr)).booleanValue()) {
                Vec2 vec23 = this.x;
                float f2 = fArr[0];
                float f3 = fArr[c];
                vec23.x = (f2 + f3) * 0.5f;
                float f4 = fArr[1];
                float f5 = fArr[5];
                vec23.y = (f4 + f5) * 0.5f;
                Vec2 vec24 = this.y;
                vec24.x = (fArr[2] + fArr[6]) * 0.5f;
                vec24.y = (fArr[3] + fArr[7]) * 0.5f;
                float fL = Vec2.l(f2 - f3, f4 - f5);
                float fL2 = Vec2.l(fArr[2] - fArr[6], fArr[3] - fArr[7]) * 0.5f;
                float f6 = fL * 0.5f * 0.0234375f;
                this.z = f6;
                this.A = fL2 * 0.0234375f;
                int i6 = i5;
                SpriteBatch.a aVar2 = this.w;
                aVar2.e = vec2.x;
                aVar2.f = vec22.y + f6;
                Vec2 vec25 = this.x;
                i2 = i6;
                y(aVar2, vec25.x, vec25.y, aVar2.c, iArr, 2);
                SpriteBatch.a aVar3 = this.w;
                aVar3.e = vec2.x;
                aVar3.f = vec2.y;
                A(aVar3, fArr, iArr, 0);
                SpriteBatch.a aVar4 = this.w;
                aVar4.e = vec22.x;
                aVar4.f = vec22.y + this.A;
                Vec2 vec26 = this.y;
                y(aVar4, vec26.x, vec26.y, aVar4.c, iArr, 3);
                SpriteBatch.a aVar5 = this.w;
                aVar5.e = vec22.x;
                aVar5.f = vec22.y + this.A;
                Vec2 vec27 = this.y;
                y(aVar5, vec27.x, vec27.y, aVar5.c, iArr, 3);
                SpriteBatch.a aVar6 = this.w;
                aVar6.e = vec2.x;
                aVar6.f = vec2.y;
                A(aVar6, fArr, iArr, 0);
                SpriteBatch.a aVar7 = this.w;
                aVar7.e = vec22.x;
                aVar7.f = vec2.y;
                A(aVar7, fArr, iArr, 1);
                SpriteBatch.a aVar8 = this.w;
                aVar8.e = vec2.x;
                aVar8.f = vec2.y;
                A(aVar8, fArr, iArr, 2);
                SpriteBatch.a aVar9 = this.w;
                aVar9.e = vec2.x;
                aVar9.f = vec22.y + this.z;
                Vec2 vec28 = this.x;
                y(aVar9, vec28.x, vec28.y, aVar9.c, iArr, 0);
                SpriteBatch.a aVar10 = this.w;
                aVar10.e = vec22.x;
                aVar10.f = vec2.y;
                A(aVar10, fArr, iArr, 3);
                SpriteBatch.a aVar11 = this.w;
                aVar11.e = vec22.x;
                aVar11.f = vec2.y;
                A(aVar11, fArr, iArr, 3);
                SpriteBatch.a aVar12 = this.w;
                aVar12.e = vec2.x;
                aVar12.f = vec22.y + this.z;
                Vec2 vec29 = this.x;
                y(aVar12, vec29.x, vec29.y, aVar12.c, iArr, 0);
                SpriteBatch.a aVar13 = this.w;
                aVar13.e = vec22.x;
                aVar13.f = vec22.y + this.A;
                Vec2 vec210 = this.y;
                y(aVar13, vec210.x, vec210.y, aVar13.c, iArr, 1);
                this.b += 4;
            } else {
                i2 = i5;
            }
            i5 = i2 + 1;
            c = 4;
        }
    }
}
