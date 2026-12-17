package com.daaw;

/* JADX INFO: renamed from: com.daaw.Gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0932Gb extends AbstractC1140Ib {
    public C0932Gb(Texture[] gxArr, boolean z) {
        super(gxArr, z);
    }

    @Override // com.daaw.GlTextureRegion, com.daaw.TextureRegion
    public float b(float f) {
        return super.b(1.0f - f);
    }

    @Override // com.daaw.GlTextureRegion, com.daaw.TextureRegion
    public float e(float f) {
        return super.e(f);
    }

    @Override // com.daaw.AbstractC1140Ib, com.daaw.GlTextureRegion, com.daaw.TextureRegion
    public boolean g() {
        return true;
    }

    @Override // com.daaw.GlTextureRegion
    public TextureRegion h(Texture gx, int i, int i2, int i3, int i4, boolean z) {
        return new C0828Fb(gx, i, i2, i3, i4, z);
    }
}
