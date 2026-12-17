package com.daaw;

/* JADX INFO: renamed from: com.daaw.Hb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class GlTextureRegion implements TextureRegion {
    public static final JQ h = new a();
    public static final TextureRegion i = new b();
    public Texture a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: com.daaw.Hb$a */
    public static class a implements JQ {
    }

    public GlTextureRegion(Texture gx, boolean z) {
        this.f = 1;
        this.a = gx;
        this.g = z;
        this.b = 0;
        this.c = 0;
        this.d = gx.getWidth();
        this.e = gx.getHeight();
        if (this.a.getHeight() < 1 || this.a.getWidth() < 1) {
            AbstractC0441Bk1.c("texture invalid dimensions");
        }
    }

    @Override // com.daaw.TextureRegion
    public void a() {
        Texture gx;
        if (!this.g || (gx = this.a) == null) {
            return;
        }
        gx.a();
    }

    @Override // com.daaw.TextureRegion
    public float b(float f) {
        return (((float) this.c) / ((float) this.a.getHeight())) + ((((float) this.e) / ((float) this.a.getHeight())) * f); // decimal division, as in the bytecode (jadx dropped the casts)
    }

    @Override // com.daaw.TextureRegion
    public TextureRegion c(float f) {
        return h(this.a, this.b, this.c, this.d, this.e, false);
    }

    @Override // com.daaw.TextureRegion
    public Texture d() {
        return this.a;
    }

    @Override // com.daaw.TextureRegion
    public float e(float f) {
        return (((float) this.b) / ((float) this.a.getWidth())) + ((((float) this.d) / ((float) this.a.getWidth())) * f); // decimal division, as in the bytecode (jadx dropped the casts)
    }

    @Override // com.daaw.TextureRegion
    public float f() {
        return 0.0f;
    }

    @Override // com.daaw.TextureRegion
    public boolean g() {
        return false;
    }

    @Override // com.daaw.TextureRegion
    public int getHeight() {
        return this.e;
    }

    @Override // com.daaw.TextureRegion
    public int getWidth() {
        return this.d;
    }

    public TextureRegion h(Texture gx, int i2, int i3, int i4, int i5, boolean z) {
        return new GlTextureRegion(gx, i2, i3, i4, i5, z);
    }

    public int i() {
        return this.f;
    }

    public GlTextureRegion(Texture gx, int i2, int i3, int i4, int i5, boolean z) {
        this.f = 1;
        this.a = gx;
        this.g = z;
        if (gx.getHeight() < 1 || gx.getWidth() < 1) {
            AbstractC0441Bk1.c("texture invalid dimensions");
        }
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    /* JADX INFO: renamed from: com.daaw.Hb$b */
    public static class b implements TextureRegion {
        @Override // com.daaw.TextureRegion
        public float b(float f) {
            return 1.0f;
        }

        @Override // com.daaw.TextureRegion
        public Texture d() {
            return null;
        }

        @Override // com.daaw.TextureRegion
        public float e(float f) {
            return 1.0f;
        }

        @Override // com.daaw.TextureRegion
        public float f() {
            return 0.0f;
        }

        @Override // com.daaw.TextureRegion
        public boolean g() {
            return false;
        }

        @Override // com.daaw.TextureRegion
        public int getHeight() {
            return 1;
        }

        @Override // com.daaw.TextureRegion
        public int getWidth() {
            return 1;
        }

        @Override // com.daaw.TextureRegion
        public void a() {
        }

        @Override // com.daaw.TextureRegion
        public TextureRegion c(float f) {
            return this;
        }
    }
}
