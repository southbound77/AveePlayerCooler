package com.daaw;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;

/* JADX INFO: renamed from: com.daaw.wF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ResourceLoader implements InterfaceC7381pY {
    public static final String[] s = {"internalres:white", "internalres:black", "internalres:particle_circle_blur4", "internalres:vignette80", "internalres:rainbow128", "internalres:particle_blur01_more", "internalres:lens_flare", "internalres:lens_flare_2", "composition:0"};
    public static final String[] t = {"internalres:transparent", "internalres:white", "internalres:black", "internalres:particle_circle_blur4", "internalres:particle_blur01", "internalres:particle_blur_inv", "internalres:vignette80", "composition:0"};
    public static C7027oF0 u = new C7027oF0(null);
    public FQ a;
    public b b;
    public GQ c;
    public GQ d;
    public Object k;
    public TextureRegion e = null;
    public TextureRegion f = null;
    public G3 g = new G3(Uri.EMPTY, "", "");
    public String h = null;
    public int i = 0;
    public BitmapRef j = null;
    public int l = 0;
    public boolean m = false;
    public int n = -1;
    public int o = 0;
    public C7027oF0 p = new C7027oF0(null);
    public boolean q = false;
    public C6265lY r = new C6265lY(-16711936, true, 1.0f, 1.0f);

    /* JADX INFO: renamed from: com.daaw.wF$a */
    public static class a {
        public int a = 0;
        public AbstractC1140Ib b = null;
        public RunnableC2621Wb1 c = null;
    }

    /* JADX INFO: renamed from: com.daaw.wF$b */
    public interface b {
        void a();
    }

    public ResourceLoader(b bVar, FQ fq, GQ gq, GQ gq2) {
        this.b = bVar;
        this.a = fq;
        this.c = gq;
        this.d = gq2;
    }

    public static boolean c(C7027oF0 c7027oF0, C7027oF0 c7027oF02, RenderContext renderContext, BitmapRef bitmapRef, C7027oF0 c7027oF03, int i, GQ gq, GQ gq2) {
        if (bitmapRef == null) {
            c7027oF0.a = null;
            if (c7027oF02 != null) {
                c7027oF02.a = null;
            }
            return true;
        }
        Bitmap bitmapG = BitmapRef.g(bitmapRef);
        if (bitmapG == null) {
            c7027oF0.a = null;
            if (c7027oF02 != null) {
                c7027oF02.a = null;
            }
            return true;
        }
        if (c7027oF02 != null) {
            Bitmap bitmap = gq != null ? (Bitmap) gq2.a(renderContext, bitmapG) : null;
            if (bitmap != null) {
                c7027oF02.a = new C0828Fb(new GlTexture2D(bitmap, 9729, 9729, 10497, false), true);
            } else {
                c7027oF02.a = null;
            }
            if (bitmap != null && bitmapG != bitmap) {
                bitmap.recycle();
            }
        }
        int iD = bitmapRef.d();
        if (iD > 1) {
            if (i == 0) {
                bitmapRef.h();
                c7027oF03.a = new ObjectPair(new Texture[iD], new a());
            }
            Object obj = c7027oF03.a;
            a aVar = obj != null ? (a) ((ObjectPair) obj).second : null;
            if (aVar == null) {
                return true;
            }
            if (aVar.a < iD) {
                if (aVar.c == null) {
                    bitmapRef.a();
                    aVar.c = bitmapRef.e();
                }
                if (aVar.c.c()) {
                    Bitmap bitmapCreateBitmap = (Bitmap) aVar.c.b();
                    if (bitmapCreateBitmap == null) {
                        bitmapCreateBitmap = Bitmap.createBitmap(32, 32, Bitmap.Config.ARGB_8888);
                    }
                    GlTexture2D glTexture2D = new GlTexture2D(v(bitmapCreateBitmap, 0, u), 9729, 9729, 10497, false);
                    int i2 = aVar.a;
                    if (i2 == 0) {
                        Texture[] gxArr = (Texture[]) ((ObjectPair) c7027oF03.a).first;
                        gxArr[i2] = glTexture2D;
                        aVar.b = new C0932Gb(gxArr, true);
                    }
                    Texture[] gxArr2 = (Texture[]) ((ObjectPair) c7027oF03.a).first;
                    int i3 = aVar.a;
                    gxArr2[i3] = glTexture2D;
                    AbstractC1140Ib abstractC1140Ib = aVar.b;
                    if (abstractC1140Ib != null) {
                        abstractC1140Ib.k(i3, glTexture2D);
                    }
                    aVar.a++;
                    aVar.c = null;
                }
                c7027oF0.a = aVar.b;
                return false;
            }
            c7027oF0.a = aVar.b;
            c7027oF03.a = null;
        } else {
            Bitmap bitmap2 = gq != null ? (Bitmap) gq.a(renderContext, bitmapG) : bitmapG;
            if (bitmap2 != null) {
                c7027oF0.a = new C0828Fb(new GlTexture2D(v(bitmap2, 0, u), 9729, 9729, 10497, false), true);
            } else {
                c7027oF0.a = null;
            }
            if (bitmap2 != null && bitmapG != bitmap2) {
                bitmap2.recycle();
            }
        }
        return true;
    }

    public void A(float f) {
        C6265lY c6265lY = this.r;
        if (c6265lY.d == f) {
            return;
        }
        c6265lY.d = f;
        o();
    }

    public void B(float f) {
        C6265lY c6265lY = this.r;
        if (c6265lY.c == f) {
            return;
        }
        c6265lY.c = f;
        o();
    }

    public void C(String str) {
        this.h = str;
        int iI0 = CompositionElement.i0(str);
        this.i = iI0;
        if (iI0 > 0) {
            F(null);
            return;
        }
        String str2 = this.h;
        if (str2 != null && str2.length() > 0) {
            F(new G3(Uri.EMPTY, this.h, ""));
        } else {
            FQ fq = this.a;
            F(fq != null ? (G3) fq.a(null) : null);
        }
    }

    public void D(int i) {
        if (this.n == i) {
            return;
        }
        this.n = i;
        o();
    }

    public void E(boolean z) {
        if (this.m == z) {
            return;
        }
        this.m = z;
        o();
    }

    public void F(G3 g3) {
        G3 g32;
        if (g3 == null && this.g == null) {
            return;
        }
        if (g3 != null && (g32 = this.g) != null && AbstractC0405Bb1.h(g32.a.getPath(), g3.a.getPath()) && AbstractC0405Bb1.h(this.g.b, g3.b) && AbstractC0405Bb1.h(this.g.c, g3.c)) {
            return;
        }
        this.g = g3;
        o();
    }

    @Override // com.daaw.InterfaceC7381pY
    public void a(Object obj) {
        this.k = obj;
    }

    @Override // com.daaw.InterfaceC7381pY
    public void b(BitmapRef bitmapRef, String str, String str2) {
        G3 g3 = this.g;
        if (g3 != null && AbstractC0405Bb1.h(str2, g3.b) && AbstractC0405Bb1.h(str2, this.g.b)) {
            o();
            BitmapRef.c(this.j);
            this.j = bitmapRef;
            this.o = 2;
        }
    }

    public void d() {
        TextureRegion iw = this.e;
        if (iw != null) {
            iw.a();
        }
        this.e = null;
    }

    public void e() {
        TextureRegion iw = this.f;
        if (iw != null) {
            iw.a();
        }
        this.f = null;
    }

    public boolean f(RenderContext renderContext, BitmapRef bitmapRef, int i) {
        if (bitmapRef == null) {
            d();
            return true;
        }
        C7027oF0 c7027oF0 = new C7027oF0(null);
        C7027oF0 c7027oF02 = new C7027oF0(null);
        boolean zC = c(c7027oF0, c7027oF02, renderContext, bitmapRef, this.p, i, this.c, this.d);
        if (this.e != c7027oF0.a) {
            d();
        }
        this.e = (TextureRegion) c7027oF0.a;
        e();
        this.f = (TextureRegion) c7027oF02.a;
        return zC;
    }

    public int g() {
        return this.l;
    }

    public boolean h() {
        return this.q;
    }

    public C6265lY i() {
        return this.r;
    }

    public String j() {
        return this.h;
    }

    public int k() {
        return this.n;
    }

    public boolean l() {
        return this.m;
    }

    public TextureRegion m(RenderContext renderContext) {
        int i = this.i;
        if (i <= 0) {
            return this.e;
        }
        GlFramebuffer glFramebufferB = renderContext.B(i);
        return glFramebufferB == null ? renderContext.u.c() : new GlTextureRegion(glFramebufferB.b(), false);
    }

    public TextureRegion n(RenderContext renderContext) {
        if (this.i > 0) {
            return null;
        }
        return this.f;
    }

    public final void o() {
        p();
        this.b.a();
    }

    public void p() {
        this.o = 0;
    }

    public boolean q(RenderContext renderContext, RectF rectF, int i) {
        if (this.o == 0) {
            BitmapRef.c(this.j);
            this.j = null;
            this.o = 1;
            G3 g3 = this.g;
            if (g3 == null) {
                o();
                BitmapRef.c(this.j);
                this.j = null;
                this.o = 2;
            } else {
                renderContext.u.a.c(this, new F3(g3.a, g3.b, g3.c, !this.m, (int) rectF.width(), (int) rectF.height(), (int) rectF.width(), (int) rectF.height(), this.l, this.n, this.q ? this.r : null));
            }
        }
        return true;
    }

    public boolean r(RenderContext renderContext, int i) {
        if (this.o != 2 || !f(renderContext, this.j, i)) {
            return true;
        }
        this.o = 3;
        BitmapRef.c(this.j);
        this.j = null;
        return true;
    }

    public void s(RenderContext renderContext) {
        d();
        e();
    }

    public void t(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        int i = this.i;
        if (i > 0) {
            mw.a(i);
        }
        String str = this.h;
        if ((str == null || str.length() <= 0) && this.i <= 0) {
            FQ fq = this.a;
            F(fq != null ? (G3) fq.a(renderTarget) : null);
        }
    }

    public void u(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        if (this.o == 3 || this.i > 0) {
            return;
        }
        renderContext.z();
    }

    public void w(int i) {
        if (this.l == i) {
            return;
        }
        this.l = i;
        o();
    }

    public void x(boolean z) {
        C6265lY c6265lY = this.r;
        if (c6265lY.b == z) {
            return;
        }
        c6265lY.b = z;
        o();
    }

    public void y(int i) {
        C6265lY c6265lY = this.r;
        if (c6265lY.a == i) {
            return;
        }
        c6265lY.a = i;
        o();
    }

    public void z(boolean z) {
        if (this.q == z) {
            return;
        }
        this.q = z;
        o();
    }

    public static Bitmap v(Bitmap bitmap, int i, C7027oF0 c7027oF0) {
        return bitmap;
    }
}
