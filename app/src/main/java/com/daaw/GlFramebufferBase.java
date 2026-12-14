package com.daaw;

import android.opengl.GLES20;

/* JADX INFO: renamed from: com.daaw.oQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class GlFramebufferBase implements Texture {
    public int a;
    public GlTexture b;
    public boolean c;

    public GlFramebufferBase(GlTexture glTexture, boolean z) throws C3357b90 {
        this.b = glTexture;
        this.c = z;
        if (!d()) {
            throw new C3357b90("FBO extension not supported in hardware");
        }
        glTexture.c();
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        int i = iArr[0];
        this.a = i;
        GLES20.glBindFramebuffer(36160, i);
        GLES20.glFramebufferTexture2D(36160, 36064, glTexture.e(), glTexture.d(), 0);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus == 36053) {
            GLES20.glBindFramebuffer(36160, 0);
            return;
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteFramebuffers(1, new int[]{this.a}, 0);
        throw new C3357b90("exception " + iGlCheckFramebufferStatus + " when checking FBO status");
    }

    public static boolean d() {
        return true;
    }

    @Override // com.daaw.Texture
    public void a() {
        if (this.a == 0) {
            return;
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteFramebuffers(1, new int[]{this.a}, 0);
        if (this.c) {
            this.b.a();
        }
        this.a = 0;
    }

    @Override // com.daaw.Texture
    public GlTexture b() {
        return this.b;
    }

    public abstract void c();

    @Override // com.daaw.Texture
    public int getHeight() {
        return this.b.getHeight();
    }

    @Override // com.daaw.Texture
    public int getWidth() {
        return this.b.getWidth();
    }
}
