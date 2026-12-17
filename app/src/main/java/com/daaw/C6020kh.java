package com.daaw;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: renamed from: com.daaw.kh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C6020kh implements QuadDrawer {
    public static final int[] e = {-1, -1, -1, -1, -1, -1};
    public Canvas a;
    public Paint b;
    public final int c;
    public final float d;

    /* JADX INFO: renamed from: com.daaw.kh$a */
    public class a implements HQ {
        public final /* synthetic */ IQ a;
        public final /* synthetic */ float[] b;

        public a(IQ iq, float[] fArr) {
            this.a = iq;
            this.b = fArr;
        }

        @Override // com.daaw.HQ
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean j(Object _p0, Object _p1, Object _p2) {
        Integer num = (Integer) _p0;
        float[] fArr = (float[]) _p1;
        int[] iArr = (int[]) _p2;
            return (Boolean) this.a.c(num, fArr, iArr, this.b);
        }
    }

    public C6020kh() {
        Paint paint = new Paint();
        this.b = paint;
        this.c = 70;
        this.d = 3.0f;
        paint.setColor(1090519039);
    }

    public void a(RenderTarget renderTarget, HQ hq, int i, float f, Vec2 vec2, Vec2 vec22, RenderPass renderPass) {
        float[] fArr = new float[8];
        char c = 4;
        int[] iArr = new int[4];
        char c2 = 0;
        int i2 = 0;
        while (i2 < i) {
            if (((Boolean) hq.j(Integer.valueOf(i2), fArr, iArr)).booleanValue()) {
                this.b.setColor(ColorUtils.t(iArr[c2], 70));
                float f2 = fArr[c2];
                float f3 = fArr[1];
                float f4 = fArr[2];
                float f5 = fArr[3];
                float f6 = fArr[c];
                float f7 = fArr[5];
                float f8 = fArr[6];
                float f9 = fArr[7];
                this.a.drawLine(f2, f3, f4, f5, this.b);
                this.a.drawLine(f4, f5, f6, f7, this.b);
                this.a.drawLine(f6, f7, f8, f9, this.b);
                this.a.drawLine(f8, f9, f2, f3, this.b);
                this.a.drawLine(f4, f5, f8, f9, this.b);
                this.a.drawLine(f6, f7, f2, f3, this.b);
                g(f2, f3, this.b);
                g(f4, f5, this.b);
                g(f6, f7, this.b);
                g(f8, f9, this.b);
            }
            i2++;
            c = 4;
            c2 = 0;
        }
    }

    @Override // com.daaw.QuadDrawer
    public void b(RenderTarget renderTarget, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, Vec2 vec2, Vec2 vec22, TextureRegion iw, int i2, ShaderProgram shaderProgram) {
        e(renderTarget, f, f2, f3, f4, f5, f6, f7, f8, f9, i, vec2, vec22, iw, i2);
    }

    @Override // com.daaw.QuadDrawer
    public void c(RenderTarget renderTarget, IQ iq, int i, float f, Vec2 vec2, Vec2 vec22, TextureRegion iw, int i2, ShaderProgram shaderProgram) {
        a(renderTarget, new a(iq, new float[8]), i, f, vec2, vec22, new RenderPass(i2, iw, shaderProgram, (Action3) null));
    }

    @Override // com.daaw.QuadDrawer
    public void d(RenderTarget renderTarget, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, Vec2 vec2, Vec2 vec22, RenderPass renderPass) {
        e(renderTarget, f, f2, f3, f4, f5, f6, f7, f8, f9, i, vec2, vec22, renderPass.f(), renderPass.a);
    }

    @Override // com.daaw.QuadDrawer
    public void e(RenderTarget renderTarget, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, Vec2 vec2, Vec2 vec22, TextureRegion iw, int i2) {
        this.b.setColor(ColorUtils.t(i, 70));
        this.a.drawLine(f, f2, f3, f4, this.b);
        this.a.drawLine(f3, f4, f5, f6, this.b);
        this.a.drawLine(f5, f6, f7, f8, this.b);
        this.a.drawLine(f7, f8, f, f2, this.b);
        this.a.drawLine(f3, f4, f7, f8, this.b);
        this.a.drawLine(f5, f6, f, f2, this.b);
        g(f, f2, this.b);
        g(f3, f4, this.b);
        g(f5, f6, this.b);
        g(f7, f8, this.b);
    }

    @Override // com.daaw.QuadDrawer
    public void f(RenderTarget renderTarget, HQ hq, int i, float f, Vec2 vec2, Vec2 vec22, RenderPass renderPass) {
        a(renderTarget, hq, i, f, vec2, vec22, renderPass);
    }

    public void g(float f, float f2, Paint paint) {
        this.a.drawCircle(f, f2, 3.0f, paint);
    }

    public void h(Canvas canvas) {
        this.a = canvas;
    }
}
