package com.daaw;

/* JADX INFO: renamed from: com.daaw.Fb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0828Fb extends GlTextureRegion {
    public C0828Fb(Texture gx, boolean z) {
        super(gx, z);
    }

    @Override // com.daaw.GlTextureRegion, com.daaw.TextureRegion
    public float b(float f) {
        return super.b(1.0f - f);
    }

    @Override // com.daaw.GlTextureRegion, com.daaw.TextureRegion
    public float e(float f) {
        return super.e(f);
    }

    @Override // com.daaw.GlTextureRegion, com.daaw.TextureRegion
    public boolean g() {
        return true;
    }

    @Override // com.daaw.GlTextureRegion
    public TextureRegion h(Texture gx, int i, int i2, int i3, int i4, boolean z) {
        return new C0828Fb(gx, i, i2, i3, i4, z);
    }

    public C0828Fb(Texture gx, int i, int i2, int i3, int i4, boolean z) {
        super(gx, i, i2, i3, i4, z);
    }
}
