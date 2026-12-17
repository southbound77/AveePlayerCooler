package com.daaw;

import android.opengl.GLES20;

/* JADX INFO: renamed from: com.daaw.bc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class GlFramebuffer extends GlFramebufferBase {
    public C6102kw d;

    public GlFramebuffer(GlTexture2D glTexture2D, boolean z) {
        super(glTexture2D, z);
        this.d = new C6102kw();
    }

    public static GlFramebuffer g(int i, int i2, int i3, int i4, boolean z) {
        GlTexture2D glTexture2DM = new GlTexture2D(i, i2, i3, i4, z).m();
        if (glTexture2DM == null) {
            return null;
        }
        try {
            return new GlFramebuffer(glTexture2DM, true);
        } catch (Exception e) {
            AbstractC0441Bk1.c("exception " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean i() {
        return Boolean.valueOf(!h());
    }

    @Override // com.daaw.GlFramebufferBase
    public void c() {
        if (h()) {
            GLES20.glViewport(0, 0, getWidth(), getHeight());
            GLES20.glBindFramebuffer(36160, this.a);
        }
    }

    public GlFramebuffer f() {
        if (h()) {
            return this;
        }
        a();
        AbstractC0441Bk1.c("FrameBuffer is not valid");
        return null;
    }

    public void finalize() throws Throwable {
        super.finalize();
        this.d.a(new Func0() { // from class: com.daaw.ac1
            @Override // com.daaw.Func0
            public final Object invoke() {
                return GlFramebuffer.this.i();
            }
        });
    }

    public boolean h() {
        return this.a != 0;
    }
}
