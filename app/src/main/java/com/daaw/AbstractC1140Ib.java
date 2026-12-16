package com.daaw;

/* JADX INFO: renamed from: com.daaw.Ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1140Ib extends GlTextureRegion {
    public TextureRegion[] j;
    public Texture[] k;
    public int l;

    public AbstractC1140Ib(Texture[] gxArr, boolean z) {
        super(gxArr.length > 0 ? gxArr[0] : null, z);
        l(gxArr);
    }

    @Override // com.daaw.GlTextureRegion, com.daaw.TextureRegion
    public void a() {
        int i = 0;
        if (this.g) {
            int i2 = 0;
            while (true) {
                Texture[] gxArr = this.k;
                if (i2 >= gxArr.length) {
                    break;
                }
                Texture gx = gxArr[i2];
                if (gx != null) {
                    gx.a();
                }
                this.k[i2] = null;
                i2++;
            }
        }
        while (true) {
            TextureRegion[] iwArr = this.j;
            if (i >= iwArr.length) {
                return;
            }
            TextureRegion iw = iwArr[i];
            if (iw != null) {
                iw.a();
            }
            this.j[i] = null;
            i++;
        }
    }

    @Override // com.daaw.GlTextureRegion, com.daaw.TextureRegion
    public TextureRegion c(float f) {
        int iMin = Math.min(((int) (this.k.length * f)) % this.k.length, this.l);
        if (iMin < 0) {
            return null;
        }
        return this.j[iMin];
    }

    @Override // com.daaw.GlTextureRegion, com.daaw.TextureRegion
    public abstract boolean g();

    @Override // com.daaw.GlTextureRegion
    public int i() {
        return this.k.length;
    }

    public Texture j(int i) {
        return this.k[i];
    }

    public void k(int i, Texture gx) {
        this.k[i] = gx;
        m(i);
    }

    public final void l(Texture[] gxArr) {
        this.l = -1;
        this.k = gxArr;
        this.j = new TextureRegion[gxArr.length];
        for (int i = 0; i < gxArr.length; i++) {
            if (this.k[i] != null) {
                this.l = i;
            }
            this.j[i] = new a(this, i);
        }
    }

    public void m(int i) {
        this.l = Math.min(i, this.k.length - 1);
    }

    /* JADX INFO: renamed from: com.daaw.Ib$a */
    public static class a implements TextureRegion {
        public final AbstractC1140Ib a;
        public final int b;

        public a(AbstractC1140Ib abstractC1140Ib, int i) {
            this.a = abstractC1140Ib;
            this.b = i;
        }

        @Override // com.daaw.TextureRegion
        public float b(float f) {
            return this.a.b(f);
        }

        @Override // com.daaw.TextureRegion
        public TextureRegion c(float f) {
            return this.a.c(f);
        }

        @Override // com.daaw.TextureRegion
        public Texture d() {
            return this.a.j(this.b);
        }

        @Override // com.daaw.TextureRegion
        public float e(float f) {
            return this.a.e(f);
        }

        @Override // com.daaw.TextureRegion
        public float f() {
            return this.a.f();
        }

        @Override // com.daaw.TextureRegion
        public boolean g() {
            return this.a.g();
        }

        @Override // com.daaw.TextureRegion
        public int getHeight() {
            return this.a.getHeight();
        }

        @Override // com.daaw.TextureRegion
        public int getWidth() {
            return this.a.getWidth();
        }

        @Override // com.daaw.TextureRegion
        public void a() {
        }
    }
}
