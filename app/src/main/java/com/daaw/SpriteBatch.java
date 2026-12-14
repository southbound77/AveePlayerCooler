package com.daaw;

import android.graphics.PointF;
import android.graphics.RectF;
import android.opengl.GLES20;
import com.daaw.ShaderProgram;

/* JADX INFO: renamed from: com.daaw.ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpriteBatch implements QuadDrawer, InterfaceC4856gX {
    public final ShaderProgram.a[] a;
    public int b;
    public VertexBuffer c;
    public Texture[] d;
    public boolean e;
    public RenderPass f;
    public a g;
    public a h;
    public a i;
    public a j;
    public int k;
    public PointF l;
    public PointF m;
    public final int n;
    public Vec2 o;
    public Vec2 p;
    public Vec2 q;
    public Vec2 r;
    public Vec2 s;
    public Vec2 t;
    public Vec2 u;
    public Vec2 v;

    /* JADX INFO: renamed from: com.daaw.ih$a */
    public static class a {
        public float a;
        public float b;
        public float c;
        public float d;
        public float e;
        public float f;
        public float g;
        public int h;
    }

    public SpriteBatch(int i) {
        ShaderProgram.a[] aVarArr = {new ShaderProgram.a("Position", 3, 5126), new ShaderProgram.a("TexCoord", 2, 5126), new ShaderProgram.a("Color", 4, 5121)};
        this.a = aVarArr;
        this.b = 0;
        this.d = new Texture[]{null, null};
        this.e = false;
        this.f = new RenderPass();
        this.g = new a();
        this.h = new a();
        this.i = new a();
        this.j = new a();
        this.l = new PointF();
        this.m = new PointF();
        this.o = new Vec2(0.0f, 0.0f);
        this.p = new Vec2(0.0f, 0.0f);
        this.q = new Vec2(0.0f, 0.0f);
        this.r = new Vec2(0.0f, 0.0f);
        this.s = new Vec2(0.0f, 0.0f);
        this.t = new Vec2(0.0f, 0.0f);
        this.u = new Vec2(0.0f, 0.0f);
        this.v = new Vec2(0.0f, 0.0f);
        int i2 = i * 3;
        this.n = i;
        int i3 = 0;
        for (ShaderProgram.a aVar : aVarArr) {
            i3 += aVar.e;
        }
        this.c = new VertexBuffer(i2, i3);
    }

    public void A(a aVar, float[] fArr, int[] iArr, int i) {
        int i2 = i * 2;
        this.c.k(fArr[i2]);
        this.c.k(fArr[i2 + 1]);
        this.c.k(aVar.c);
        this.c.k(aVar.e);
        this.c.k(aVar.f);
        this.c.l(v(iArr[i]));
    }

    public void B(a aVar, float[] fArr, float f, float f2, int[] iArr, int i) {
        int i2 = i * 2;
        this.c.k(fArr[i2]);
        this.c.k(fArr[i2 + 1]);
        this.c.k(fArr[8]);
        this.c.k(f);
        this.c.k(f2);
        this.c.l(v(iArr[0]));
    }

    @Override // com.daaw.InterfaceC4856gX
    public void a() {
        this.c.g();
    }

    @Override // com.daaw.QuadDrawer
    public void b(RenderTarget renderTarget, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, Vec2 vec2, Vec2 vec22, TextureRegion iw, int i2, ShaderProgram shaderProgram) {
        if (i((RenderContext) renderTarget, iw, 10, i2, shaderProgram)) {
            this.k = ColorUtils.t(i, 0);
            vec2.x = iw.e(vec2.x);
            vec2.y = iw.b(vec2.y);
            vec22.x = iw.e(vec22.x);
            vec22.y = iw.b(vec22.y);
            a aVar = this.h;
            aVar.d = 1.0f;
            aVar.g = iw.f();
            a aVar2 = this.h;
            aVar2.h = i;
            aVar2.c = f9;
            a aVar3 = this.i;
            aVar3.d = 1.0f;
            aVar3.g = iw.f();
            a aVar4 = this.i;
            aVar4.h = this.k;
            aVar4.c = f9;
            a aVar5 = this.h;
            aVar5.a = f5;
            aVar5.b = f6;
            aVar5.e = vec2.x;
            aVar5.f = vec22.y;
            x(aVar5);
            a aVar6 = this.h;
            aVar6.a = f;
            aVar6.b = f2;
            aVar6.e = vec2.x;
            aVar6.f = vec2.y;
            x(aVar6);
            a aVar7 = this.h;
            aVar7.a = f7;
            aVar7.b = f8;
            aVar7.e = vec22.x;
            aVar7.f = vec22.y;
            x(aVar7);
            a aVar8 = this.h;
            aVar8.a = f7;
            aVar8.b = f8;
            aVar8.e = vec22.x;
            aVar8.f = vec22.y;
            x(aVar8);
            a aVar9 = this.h;
            aVar9.a = f;
            aVar9.b = f2;
            aVar9.e = vec2.x;
            aVar9.f = vec2.y;
            x(aVar9);
            a aVar10 = this.h;
            aVar10.a = f3;
            aVar10.b = f4;
            aVar10.e = vec22.x;
            aVar10.f = vec2.y;
            x(aVar10);
            float fSignum = Math.signum(((f - f3) * (f2 + f4)) + ((f3 - f7) * (f4 + f8)) + ((f7 - f) * (f8 + f2)));
            Vec2 vec23 = this.s;
            vec23.x = -(f4 - f2);
            vec23.y = f3 - f;
            vec23.p();
            Vec2 vec24 = this.t;
            vec24.x = -(f8 - f4);
            vec24.y = f7 - f3;
            vec24.p();
            Vec2 vec25 = this.u;
            vec25.x = -(f6 - f8);
            vec25.y = f5 - f7;
            vec25.p();
            Vec2 vec26 = this.v;
            vec26.x = -(f2 - f6);
            vec26.y = f - f5;
            vec26.p();
            Vec2 vec27 = this.o;
            Vec2 vec28 = this.s;
            float f10 = vec28.x;
            Vec2 vec29 = this.v;
            vec27.x = f10 + vec29.x;
            vec27.y = vec28.y + vec29.y;
            float f11 = 1.5f * fSignum;
            vec27.n(vec28, f11);
            Vec2 vec210 = this.p;
            Vec2 vec211 = this.s;
            float f12 = vec211.x;
            Vec2 vec212 = this.t;
            vec210.x = f12 + vec212.x;
            vec210.y = vec211.y + vec212.y;
            vec210.n(vec212, f11);
            Vec2 vec213 = this.q;
            Vec2 vec214 = this.t;
            float f13 = vec214.x;
            Vec2 vec215 = this.u;
            vec213.x = f13 + vec215.x;
            vec213.y = vec214.y + vec215.y;
            vec213.n(vec215, f11);
            Vec2 vec216 = this.r;
            Vec2 vec217 = this.u;
            float f14 = vec217.x;
            Vec2 vec218 = this.v;
            vec216.x = f14 + vec218.x;
            vec216.y = vec217.y + vec218.y;
            vec216.n(vec218, f11);
            Vec2 vec219 = this.o;
            vec219.x = f - vec219.x;
            vec219.y = f2 - vec219.y;
            Vec2 vec220 = this.p;
            vec220.x = f3 - vec220.x;
            vec220.y = f4 - vec220.y;
            Vec2 vec221 = this.q;
            vec221.x = f7 - vec221.x;
            vec221.y = f8 - vec221.y;
            Vec2 vec222 = this.r;
            vec222.x = f5 - vec222.x;
            vec222.y = f6 - vec222.y;
            a aVar11 = this.h;
            aVar11.a = f;
            aVar11.b = f2;
            aVar11.e = vec2.x;
            aVar11.f = vec2.y;
            x(aVar11);
            a aVar12 = this.h;
            aVar12.a = f3;
            aVar12.b = f4;
            aVar12.e = vec22.x;
            aVar12.f = vec2.y;
            x(aVar12);
            a aVar13 = this.i;
            Vec2 vec223 = this.o;
            aVar13.a = vec223.x;
            aVar13.b = vec223.y;
            aVar13.e = vec2.x;
            aVar13.f = vec2.y;
            x(aVar13);
            a aVar14 = this.i;
            Vec2 vec224 = this.o;
            aVar14.a = vec224.x;
            aVar14.b = vec224.y;
            aVar14.e = vec2.x;
            aVar14.f = vec2.y;
            x(aVar14);
            a aVar15 = this.h;
            aVar15.a = f3;
            aVar15.b = f4;
            aVar15.e = vec22.x;
            aVar15.f = vec2.y;
            x(aVar15);
            a aVar16 = this.i;
            Vec2 vec225 = this.p;
            aVar16.a = vec225.x;
            aVar16.b = vec225.y;
            aVar16.e = vec22.x;
            aVar16.f = vec2.y;
            x(aVar16);
            a aVar17 = this.h;
            aVar17.a = f3;
            aVar17.b = f4;
            aVar17.e = vec2.x;
            aVar17.f = vec2.y;
            x(aVar17);
            a aVar18 = this.h;
            aVar18.a = f7;
            aVar18.b = f8;
            aVar18.e = vec22.x;
            aVar18.f = vec2.y;
            x(aVar18);
            a aVar19 = this.i;
            Vec2 vec226 = this.p;
            aVar19.a = vec226.x;
            aVar19.b = vec226.y;
            aVar19.e = vec2.x;
            aVar19.f = vec2.y;
            x(aVar19);
            a aVar20 = this.i;
            Vec2 vec227 = this.p;
            aVar20.a = vec227.x;
            aVar20.b = vec227.y;
            aVar20.e = vec2.x;
            aVar20.f = vec2.y;
            x(aVar20);
            a aVar21 = this.h;
            aVar21.a = f7;
            aVar21.b = f8;
            aVar21.e = vec22.x;
            aVar21.f = vec2.y;
            x(aVar21);
            a aVar22 = this.i;
            Vec2 vec228 = this.q;
            aVar22.a = vec228.x;
            aVar22.b = vec228.y;
            aVar22.e = vec22.x;
            aVar22.f = vec2.y;
            x(aVar22);
            a aVar23 = this.h;
            aVar23.a = f7;
            aVar23.b = f8;
            aVar23.e = vec2.x;
            aVar23.f = vec2.y;
            x(aVar23);
            a aVar24 = this.h;
            aVar24.a = f5;
            aVar24.b = f6;
            aVar24.e = vec22.x;
            aVar24.f = vec2.y;
            x(aVar24);
            a aVar25 = this.i;
            Vec2 vec229 = this.q;
            aVar25.a = vec229.x;
            aVar25.b = vec229.y;
            aVar25.e = vec2.x;
            aVar25.f = vec2.y;
            x(aVar25);
            a aVar26 = this.i;
            Vec2 vec230 = this.q;
            aVar26.a = vec230.x;
            aVar26.b = vec230.y;
            aVar26.e = vec2.x;
            aVar26.f = vec2.y;
            x(aVar26);
            a aVar27 = this.h;
            aVar27.a = f5;
            aVar27.b = f6;
            aVar27.e = vec22.x;
            aVar27.f = vec2.y;
            x(aVar27);
            a aVar28 = this.i;
            Vec2 vec231 = this.r;
            aVar28.a = vec231.x;
            aVar28.b = vec231.y;
            aVar28.e = vec22.x;
            aVar28.f = vec2.y;
            x(aVar28);
            a aVar29 = this.h;
            aVar29.a = f5;
            aVar29.b = f6;
            aVar29.e = vec2.x;
            aVar29.f = vec2.y;
            x(aVar29);
            a aVar30 = this.h;
            aVar30.a = f;
            aVar30.b = f2;
            aVar30.e = vec22.x;
            aVar30.f = vec2.y;
            x(aVar30);
            a aVar31 = this.i;
            Vec2 vec232 = this.r;
            aVar31.a = vec232.x;
            aVar31.b = vec232.y;
            aVar31.e = vec2.x;
            aVar31.f = vec2.y;
            x(aVar31);
            a aVar32 = this.i;
            Vec2 vec233 = this.r;
            aVar32.a = vec233.x;
            aVar32.b = vec233.y;
            aVar32.e = vec2.x;
            aVar32.f = vec2.y;
            x(aVar32);
            a aVar33 = this.h;
            aVar33.a = f;
            aVar33.b = f2;
            aVar33.e = vec22.x;
            aVar33.f = vec2.y;
            x(aVar33);
            a aVar34 = this.i;
            Vec2 vec234 = this.o;
            aVar34.a = vec234.x;
            aVar34.b = vec234.y;
            aVar34.e = vec22.x;
            aVar34.f = vec2.y;
            x(aVar34);
            this.b += 10;
        }
    }

    @Override // com.daaw.QuadDrawer
    public void c(RenderTarget renderTarget, IQ iq, int i, float f, Vec2 vec2, Vec2 vec22, TextureRegion iw, int i2, ShaderProgram shaderProgram) {
        RenderContext renderContext;
        RenderContext renderContext2;
        float[] fArr;
        int[] iArr;
        float[] fArr2;
        int i3 = i;
        TextureRegion iw2 = iw;
        RenderContext renderContext3 = (RenderContext) renderTarget;
        float[] fArr3 = new float[8];
        int[] iArr2 = new int[4];
        float[] fArr4 = new float[8];
        vec2.x = iw2.e(vec2.x);
        vec2.y = iw2.b(vec2.y);
        vec22.x = iw2.e(vec22.x);
        vec22.y = iw2.b(vec22.y);
        a aVar = this.g;
        aVar.d = 1.0f;
        aVar.g = iw2.f();
        this.g.c = f;
        a aVar2 = this.h;
        aVar2.d = 1.0f;
        aVar2.g = iw2.f();
        this.h.c = f;
        a aVar3 = this.i;
        aVar3.d = 1.0f;
        aVar3.g = iw2.f();
        a aVar4 = this.i;
        aVar4.c = f;
        aVar4.d = 1.0f;
        aVar4.g = iw2.f();
        this.i.c = f;
        int i4 = this.n;
        int i5 = i4 - (i4 % 6);
        int i6 = 0;
        int i7 = 0;
        while (i7 < i3) {
            if ((i7 * 6) % i5 == 0) {
                renderContext = renderContext3;
                if (!i(renderContext, iw2, Math.min((i3 - i7) * 6, i5), i2, shaderProgram)) {
                    return;
                }
            } else {
                renderContext = renderContext3;
            }
            if (((Boolean) iq.c(Integer.valueOf(i7), fArr3, iArr2, fArr4)).booleanValue()) {
                a aVar5 = this.h;
                aVar5.e = vec2.x;
                aVar5.f = vec22.y;
                A(aVar5, fArr3, iArr2, 2);
                a aVar6 = this.h;
                aVar6.e = vec2.x;
                aVar6.f = vec2.y;
                A(aVar6, fArr3, iArr2, i6);
                a aVar7 = this.h;
                aVar7.e = vec22.x;
                aVar7.f = vec22.y;
                A(aVar7, fArr3, iArr2, 3);
                a aVar8 = this.h;
                aVar8.e = vec22.x;
                aVar8.f = vec22.y;
                A(aVar8, fArr3, iArr2, 3);
                a aVar9 = this.h;
                aVar9.e = vec2.x;
                aVar9.f = vec2.y;
                A(aVar9, fArr3, iArr2, i6);
                a aVar10 = this.h;
                aVar10.e = vec22.x;
                aVar10.f = vec2.y;
                A(aVar10, fArr3, iArr2, 1);
                a aVar11 = this.g;
                aVar11.h = iArr2[i6];
                this.h.h = iArr2[1];
                this.i.h = iArr2[3];
                this.j.h = iArr2[2];
                float f2 = fArr3[i6];
                float f3 = fArr3[1];
                float f4 = fArr3[2];
                float f5 = fArr3[3];
                renderContext2 = renderContext;
                float f6 = fArr3[6];
                float f7 = fArr3[7];
                float f8 = fArr3[4];
                fArr = fArr3;
                float f9 = fArr[5];
                iArr = iArr2;
                Vec2 vec23 = this.o;
                fArr2 = fArr4;
                vec23.x = f2 - fArr4[0];
                vec23.y = f3 - fArr2[1];
                Vec2 vec24 = this.p;
                vec24.x = f4 - fArr2[2];
                vec24.y = f5 - fArr2[3];
                Vec2 vec25 = this.q;
                vec25.x = f6 - fArr2[4];
                vec25.y = f7 - fArr2[5];
                Vec2 vec26 = this.r;
                vec26.x = f8 - fArr2[6];
                vec26.y = f9 - fArr2[7];
                aVar11.a = f2;
                aVar11.b = f3;
                aVar11.e = vec2.x;
                aVar11.f = vec2.y;
                x(aVar11);
                a aVar12 = this.h;
                aVar12.a = f4;
                aVar12.b = f5;
                aVar12.e = vec22.x;
                aVar12.f = vec2.y;
                x(aVar12);
                a aVar13 = this.g;
                Vec2 vec27 = this.o;
                aVar13.a = vec27.x;
                aVar13.b = vec27.y;
                aVar13.e = vec2.x;
                aVar13.f = vec2.y;
                z(aVar13, 0);
                a aVar14 = this.g;
                Vec2 vec28 = this.o;
                aVar14.a = vec28.x;
                aVar14.b = vec28.y;
                aVar14.e = vec2.x;
                aVar14.f = vec2.y;
                z(aVar14, 0);
                a aVar15 = this.h;
                aVar15.a = f4;
                aVar15.b = f5;
                aVar15.e = vec22.x;
                aVar15.f = vec2.y;
                x(aVar15);
                a aVar16 = this.h;
                Vec2 vec29 = this.p;
                aVar16.a = vec29.x;
                aVar16.b = vec29.y;
                aVar16.e = vec22.x;
                aVar16.f = vec2.y;
                z(aVar16, 0);
                a aVar17 = this.i;
                aVar17.a = f6;
                aVar17.b = f7;
                aVar17.e = vec2.x;
                aVar17.f = vec2.y;
                x(aVar17);
                a aVar18 = this.j;
                aVar18.a = f8;
                aVar18.b = f9;
                aVar18.e = vec22.x;
                aVar18.f = vec2.y;
                x(aVar18);
                a aVar19 = this.i;
                Vec2 vec210 = this.q;
                aVar19.a = vec210.x;
                aVar19.b = vec210.y;
                aVar19.e = vec2.x;
                aVar19.f = vec2.y;
                z(aVar19, 0);
                a aVar20 = this.i;
                Vec2 vec211 = this.q;
                aVar20.a = vec211.x;
                aVar20.b = vec211.y;
                aVar20.e = vec2.x;
                aVar20.f = vec2.y;
                z(aVar20, 0);
                a aVar21 = this.j;
                aVar21.a = f8;
                aVar21.b = f9;
                aVar21.e = vec22.x;
                aVar21.f = vec2.y;
                x(aVar21);
                a aVar22 = this.j;
                Vec2 vec212 = this.r;
                aVar22.a = vec212.x;
                aVar22.b = vec212.y;
                aVar22.e = vec22.x;
                aVar22.f = vec2.y;
                z(aVar22, 0);
                this.b += 6;
            } else {
                renderContext2 = renderContext;
                fArr = fArr3;
                iArr = iArr2;
                fArr2 = fArr4;
            }
            i7++;
            i3 = i;
            iw2 = iw;
            renderContext3 = renderContext2;
            fArr3 = fArr;
            iArr2 = iArr;
            fArr4 = fArr2;
            i6 = 0;
        }
    }

    @Override // com.daaw.QuadDrawer
    public void e(RenderTarget renderTarget, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, Vec2 vec2, Vec2 vec22, TextureRegion iw, int i2) {
        k(renderTarget, f, f2, f3, f4, f5, f6, f7, f8, f9, i, vec2, vec22, new RenderPass(i2, iw, (ShaderProgram) null, (Action3) null), false);
    }

    public ShaderProgram g(GlShader glShader) {
        return new ShaderProgram(this.c, glShader, this.a);
    }

    public boolean h(RenderContext renderContext, int i, RenderPass renderPass, boolean z) {
        if (w() - ((this.c.i() * 3) * i) < 0 || !this.f.b(renderPass)) {
            z = true;
        }
        if (z) {
            q(renderContext, this.f);
        }
        this.f.a(renderPass);
        if (w() - ((this.c.i() * 3) * i) >= 0) {
            return true;
        }
        AbstractC0441Bk1.c("buffer too small");
        return false;
    }

    public boolean i(RenderContext renderContext, TextureRegion iw, int i, int i2, ShaderProgram shaderProgram) {
        return h(renderContext, i, new RenderPass(i2, iw, shaderProgram, (Action3) null), false);
    }

    public void j(RenderContext renderContext, HQ hq, HQ hq2, HQ hq3, HQ hq4, int i, float f, Vec2 vec2, Vec2 vec22, RenderPass renderPass) {
        int i2;
        int i3 = hq2 != null ? 4 : 2;
        if (hq3 != null) {
            i3 += 2;
        }
        if (hq4 != null) {
            i3 += 2;
        }
        int i4 = i3;
        float[] fArr = new float[9];
        int[] iArr = new int[1];
        vec2.x = renderPass.i(vec2.x);
        vec2.y = renderPass.j(vec2.y);
        vec22.x = renderPass.i(vec22.x);
        vec22.y = renderPass.j(vec22.y);
        a aVar = this.h;
        aVar.d = 1.0f;
        aVar.g = renderPass.k();
        this.h.c = f;
        fArr[8] = f;
        int i5 = this.n;
        int i6 = i5 - (i5 % i4);
        boolean z = false;
        int i7 = 0;
        while (i7 < i) {
            if ((i7 * i4) % i6 == 0 && !h(renderContext, Math.min((i - i7) * i4, i6), renderPass, z)) {
                return;
            }
            if (((Boolean) hq.j(Integer.valueOf(i7), fArr, iArr)).booleanValue()) {
                i2 = i7;
                B(this.h, fArr, vec2.x, vec22.y, iArr, 2);
                B(this.h, fArr, vec2.x, vec2.y, iArr, 0);
                B(this.h, fArr, vec22.x, vec22.y, iArr, 3);
                B(this.h, fArr, vec22.x, vec22.y, iArr, 3);
                B(this.h, fArr, vec2.x, vec2.y, iArr, 0);
                B(this.h, fArr, vec22.x, vec2.y, iArr, 1);
                if (hq2 != null) {
                    hq2.j(Integer.valueOf(i2), fArr, iArr);
                    B(this.h, fArr, vec2.x, vec22.y, iArr, 2);
                    B(this.h, fArr, vec2.x, vec2.y, iArr, 0);
                    B(this.h, fArr, vec22.x, vec22.y, iArr, 3);
                    B(this.h, fArr, vec22.x, vec22.y, iArr, 3);
                    B(this.h, fArr, vec2.x, vec2.y, iArr, 0);
                    B(this.h, fArr, vec22.x, vec2.y, iArr, 1);
                }
                if (hq3 != null) {
                    hq3.j(Integer.valueOf(i2), fArr, iArr);
                    B(this.h, fArr, vec2.x, vec22.y, iArr, 2);
                    B(this.h, fArr, vec2.x, vec2.y, iArr, 0);
                    B(this.h, fArr, vec22.x, vec22.y, iArr, 3);
                    B(this.h, fArr, vec22.x, vec22.y, iArr, 3);
                    B(this.h, fArr, vec2.x, vec2.y, iArr, 0);
                    B(this.h, fArr, vec22.x, vec2.y, iArr, 1);
                }
                if (hq4 != null) {
                    hq4.j(Integer.valueOf(i2), fArr, iArr);
                    B(this.h, fArr, vec2.x, vec22.y, iArr, 2);
                    B(this.h, fArr, vec2.x, vec2.y, iArr, 0);
                    B(this.h, fArr, vec22.x, vec22.y, iArr, 3);
                    B(this.h, fArr, vec22.x, vec22.y, iArr, 3);
                    B(this.h, fArr, vec2.x, vec2.y, iArr, 0);
                    B(this.h, fArr, vec22.x, vec2.y, iArr, 1);
                }
                this.b += i4;
            } else {
                i2 = i7;
            }
            i7 = i2 + 1;
            z = false;
        }
    }

    public void k(RenderTarget renderTarget, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, Vec2 vec2, Vec2 vec22, RenderPass renderPass, boolean z) {
        RenderContext renderContext = (RenderContext) renderTarget;
        if (h(renderContext, 2, renderPass, z)) {
            vec2.x = renderPass.i(vec2.x);
            vec2.y = renderPass.j(vec2.y);
            vec22.x = renderPass.i(vec22.x);
            vec22.y = renderPass.j(vec22.y);
            a aVar = this.h;
            aVar.d = 1.0f;
            aVar.g = renderPass.k();
            a aVar2 = this.h;
            aVar2.h = i;
            aVar2.c = f9;
            aVar2.a = f5;
            aVar2.b = f6;
            aVar2.e = vec2.x;
            aVar2.f = vec22.y;
            x(aVar2);
            a aVar3 = this.h;
            aVar3.a = f;
            aVar3.b = f2;
            aVar3.e = vec2.x;
            aVar3.f = vec2.y;
            x(aVar3);
            a aVar4 = this.h;
            aVar4.a = f7;
            aVar4.b = f8;
            aVar4.e = vec22.x;
            aVar4.f = vec22.y;
            x(aVar4);
            a aVar5 = this.h;
            aVar5.a = f7;
            aVar5.b = f8;
            aVar5.e = vec22.x;
            aVar5.f = vec22.y;
            x(aVar5);
            a aVar6 = this.h;
            aVar6.a = f;
            aVar6.b = f2;
            aVar6.e = vec2.x;
            aVar6.f = vec2.y;
            x(aVar6);
            a aVar7 = this.h;
            aVar7.a = f3;
            aVar7.b = f4;
            aVar7.e = vec22.x;
            aVar7.f = vec2.y;
            x(aVar7);
            this.b += 2;
            if (z) {
                h(renderContext, 0, renderPass, z);
            }
        }
    }

    public void l(RenderTarget renderTarget, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, Vec2 vec2, Vec2 vec22, RenderPass renderPass) {
        k(renderTarget, f, f2, f3, f4, f7, f8, f5, f6, f9, i, vec2, vec22, renderPass, false);
    }

    public void m(RenderTarget renderTarget, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, Vec2 vec2, Vec2 vec22, RenderPass renderPass, boolean z) {
        k(renderTarget, f, f2, f3, f4, f7, f8, f5, f6, f9, i, vec2, vec22, renderPass, z);
    }

    public void n(RenderContext renderContext, float f, float f2, float f3, float f4, float f5, int i, Vec2 vec2, Vec2 vec22, RenderPass renderPass, boolean z) {
        if (h(renderContext, 2, renderPass, z)) {
            vec2.x = renderPass.i(vec2.x);
            vec2.y = renderPass.j(vec2.y);
            vec22.x = renderPass.i(vec22.x);
            vec22.y = renderPass.j(vec22.y);
            a aVar = this.h;
            aVar.d = 1.0f;
            aVar.g = renderPass.k();
            a aVar2 = this.h;
            aVar2.h = i;
            aVar2.c = f3;
            aVar2.a = f;
            float f6 = f5 + f2;
            aVar2.b = f6;
            aVar2.e = vec2.x;
            aVar2.f = vec22.y;
            x(aVar2);
            a aVar3 = this.h;
            aVar3.a = f;
            aVar3.b = f2;
            aVar3.e = vec2.x;
            aVar3.f = vec2.y;
            x(aVar3);
            a aVar4 = this.h;
            float f7 = f4 + f;
            aVar4.a = f7;
            aVar4.b = f6;
            aVar4.e = vec22.x;
            aVar4.f = vec22.y;
            x(aVar4);
            a aVar5 = this.h;
            aVar5.a = f7;
            aVar5.b = f6;
            aVar5.e = vec22.x;
            aVar5.f = vec22.y;
            x(aVar5);
            a aVar6 = this.h;
            aVar6.a = f;
            aVar6.b = f2;
            aVar6.e = vec2.x;
            aVar6.f = vec2.y;
            x(aVar6);
            a aVar7 = this.h;
            aVar7.a = f7;
            aVar7.b = f2;
            aVar7.e = vec22.x;
            aVar7.f = vec2.y;
            x(aVar7);
            this.b += 2;
            if (z) {
                h(renderContext, 2, renderPass, z);
            }
        }
    }

    public void o(RenderTarget renderTarget, float f, float f2, float f3, float f4, float f5, int i, Vec2 vec2, Vec2 vec22, RenderPass renderPass, boolean z) {
        float f6 = f2 + f5;
        float f7 = f + f4;
        m(renderTarget, f, f6, f7, f6, f7, f2, f, f2, f3, i, vec2, vec22, renderPass, z);
    }

    public void p(RenderContext renderContext) {
        RenderPass renderPass = new RenderPass();
        if (q(renderContext, this.f)) {
            this.f.a(renderPass);
        }
    }

    public final boolean q(RenderContext renderContext, RenderPass renderPass) {
        if (this.e) {
            return false;
        }
        this.e = true;
        if (this.b > 0) {
            renderContext.k();
            this.c.h();
            t(renderContext, renderPass);
            this.b = 0;
        }
        this.c.f();
        this.e = false;
        return true;
    }

    public void r(RenderContext renderContext) {
        p(renderContext);
    }

    public void s(RenderContext renderContext) {
        this.b = 0;
        this.c.f();
        this.f.h();
    }

    public final void t(RenderContext renderContext, RenderPass renderPass) {
        ShaderProgram shaderProgramS = renderPass.c;
        if (shaderProgramS == null) {
            shaderProgramS = renderContext.u.s();
        }
        renderContext.e(renderPass.a);
        int iD = renderPass.d();
        while (true) {
            iD--;
            if (iD < 0) {
                renderContext.T(renderPass.g());
                shaderProgramS.a(renderContext, renderPass.d, renderPass);
                shaderProgramS.b(4, 0, this.b * 3);
                shaderProgramS.d(renderContext);
                return;
            }
            GLES20.glActiveTexture(33984 + iD);
            Texture gxC = renderPass.c(iD);
            if (gxC == null || !gxC.b().k()) {
                GLES20.glBindTexture(3553, 0);
            } else {
                gxC.b().c();
            }
        }
    }

    public void u(RenderContext renderContext, RectF rectF, int i, Vec2 vec2, Vec2 vec22, RenderPass renderPass, ShapePath ax) {
        RenderContext renderContext2 = renderContext;
        RenderPass renderPass2 = renderPass;
        int i2 = ax.i(rectF);
        int i3 = i2 - 1;
        ax.e(false, i3, i2, rectF, 0.0f, this.l, this.m);
        int i4 = i3;
        PointF pointF = this.l;
        float f = pointF.x;
        float f2 = pointF.y;
        vec2.x = renderPass2.i(vec2.x);
        vec2.y = renderPass2.j(vec2.y);
        vec22.x = renderPass2.i(vec22.x);
        float fJ = renderPass2.j(vec22.y);
        vec22.y = fJ;
        float f3 = vec2.x;
        float f4 = vec22.x;
        float f5 = (f3 + f4) * 0.5f;
        float f6 = (vec2.y + fJ) * 0.5f;
        float fWidth = (f4 - f3) * (1.0f / rectF.width());
        float fHeight = (vec22.y - vec2.y) * (1.0f / rectF.height());
        a aVar = this.h;
        aVar.d = 1.0f;
        aVar.g = renderPass2.k();
        a aVar2 = this.h;
        aVar2.h = i;
        aVar2.c = 0.0f;
        boolean z = false;
        int i5 = 0;
        while (i5 < i2) {
            int i6 = this.n;
            if (i5 % i6 == 0 && !h(renderContext2, Math.min(i2 - i5, i6), renderPass2, z)) {
                return;
            }
            float f7 = f6;
            float f8 = f;
            float f9 = fHeight;
            int i7 = i4;
            float f10 = f2;
            ax.e(false, i5, i2, rectF, 0.0f, this.l, this.m);
            a aVar3 = this.h;
            aVar3.a = f8;
            aVar3.b = f10;
            aVar3.e = ((f8 - rectF.centerX()) * fWidth) + f5;
            this.h.f = ((f10 - rectF.centerY()) * f9) + f5;
            x(this.h);
            this.h.a = rectF.centerX();
            this.h.b = rectF.centerY();
            a aVar4 = this.h;
            aVar4.e = f5;
            aVar4.f = f7;
            x(aVar4);
            a aVar5 = this.h;
            PointF pointF2 = this.l;
            float f11 = pointF2.x;
            aVar5.a = f11;
            aVar5.b = pointF2.y;
            aVar5.e = ((f11 - rectF.centerX()) * fWidth) + f5;
            this.h.f = ((this.l.y - rectF.centerY()) * f9) + f5;
            x(this.h);
            this.b++;
            PointF pointF3 = this.l;
            f = pointF3.x;
            f2 = pointF3.y;
            i5++;
            fHeight = f9;
            f6 = f7;
            i4 = i7;
            z = false;
        }
        float f12 = fHeight;
        int i8 = i4;
        if (renderContext2.H()) {
            int iT = ColorUtils.t(i, 0);
            ax.e(false, i8, i2, rectF, 0.0f, this.l, this.m);
            PointF pointF4 = this.l;
            float f13 = pointF4.x;
            float f14 = pointF4.y;
            PointF pointF5 = this.m;
            float f15 = (pointF5.x * (-1.5f)) + f13;
            float f16 = (pointF5.y * (-1.5f)) + f14;
            int i9 = this.n;
            int i10 = i9 - (i9 % 2);
            float f17 = f15;
            int i11 = 0;
            while (i11 < i2) {
                if ((i11 * 2) % i10 == 0 && !h(renderContext2, Math.min((i2 - i11) * 2, i10), renderPass2, false)) {
                    return;
                }
                float f18 = f16;
                float f19 = f17;
                float f20 = f13;
                int i12 = i10;
                ax.e(false, i11, i2, rectF, 0.0f, this.l, this.m);
                PointF pointF6 = this.l;
                float f21 = pointF6.x;
                PointF pointF7 = this.m;
                f17 = (pointF7.x * (-1.5f)) + f21;
                f16 = (pointF7.y * (-1.5f)) + pointF6.y;
                a aVar6 = this.h;
                aVar6.a = f20;
                aVar6.b = f14;
                aVar6.e = ((f20 - rectF.centerX()) * fWidth) + f5;
                this.h.f = ((f14 - rectF.centerY()) * f12) + f5;
                a aVar7 = this.h;
                aVar7.h = i;
                x(aVar7);
                a aVar8 = this.h;
                PointF pointF8 = this.l;
                float f22 = pointF8.x;
                aVar8.a = f22;
                aVar8.b = pointF8.y;
                aVar8.e = ((f22 - rectF.centerX()) * fWidth) + f5;
                this.h.f = ((this.l.y - rectF.centerY()) * f12) + f5;
                a aVar9 = this.h;
                aVar9.h = i;
                x(aVar9);
                a aVar10 = this.h;
                aVar10.a = f17;
                aVar10.b = f16;
                aVar10.e = ((f17 - rectF.centerX()) * fWidth) + f5;
                this.h.f = ((f16 - rectF.centerY()) * f12) + f5;
                a aVar11 = this.h;
                aVar11.h = iT;
                x(aVar11);
                x(this.h);
                a aVar12 = this.h;
                aVar12.a = f19;
                aVar12.b = f18;
                aVar12.e = ((f19 - rectF.centerX()) * fWidth) + f5;
                this.h.f = ((f18 - rectF.centerY()) * f12) + f5;
                a aVar13 = this.h;
                aVar13.h = iT;
                x(aVar13);
                a aVar14 = this.h;
                aVar14.a = f20;
                aVar14.b = f14;
                aVar14.e = ((f20 - rectF.centerX()) * fWidth) + f5;
                this.h.f = ((f14 - rectF.centerY()) * f12) + f5;
                a aVar15 = this.h;
                aVar15.h = i;
                x(aVar15);
                this.b += 2;
                PointF pointF9 = this.l;
                f13 = pointF9.x;
                f14 = pointF9.y;
                i11++;
                renderContext2 = renderContext;
                renderPass2 = renderPass;
                i10 = i12;
            }
        }
    }

    public final int v(int i) {
        return ((i >> 16) & 255) | ((-16711936) & i) | ((i << 16) & 16711680);
    }

    public final int w() {
        return this.c.m();
    }

    public void x(a aVar) {
        this.c.k(aVar.a);
        this.c.k(aVar.b);
        this.c.k(aVar.c);
        this.c.k(aVar.e);
        this.c.k(aVar.f);
        this.c.l(v(aVar.h));
    }

    public void y(a aVar, float f, float f2, float f3, int[] iArr, int i) {
        this.c.k(f);
        this.c.k(f2);
        this.c.k(f3);
        this.c.k(aVar.e);
        this.c.k(aVar.f);
        this.c.l(v(iArr[i]));
    }

    public void z(a aVar, int i) {
        this.c.k(aVar.a);
        this.c.k(aVar.b);
        this.c.k(aVar.c);
        this.c.k(aVar.e);
        this.c.k(aVar.f);
        this.c.l(v(ColorUtils.t(aVar.h, i)));
    }
}
