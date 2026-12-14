package com.daaw;

import android.opengl.GLES20;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.daaw.b31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class GlTexture implements Texture {
    public int textureId;
    public int width;
    public int height;

    @Override // com.daaw.Texture
    public void a() {
        if (k()) {
            GLES20.glDeleteTextures(1, new int[]{this.textureId}, 0);
            this.textureId = 0;
        }
    }

    public void c() {
        if (!k()) {
            throw new IllegalStateException("trying to bind a texture that was disposed");
        }
        GLES20.glBindTexture(e(), this.textureId);
    }

    public int d() {
        return this.textureId;
    }

    public int e() {
        return 3553;
    }

    public void f(int i) {
        g(i, i);
    }

    public void g(int i, int i2) {
        c();
        GLES20.glTexParameteri(e(), 10241, i);
        GLES20.glTexParameteri(e(), 10240, i2);
    }

    @Override // com.daaw.Texture
    public int getHeight() {
        return this.height;
    }

    @Override // com.daaw.Texture
    public int getWidth() {
        return this.width;
    }

    public void h() {
        GLES20.glPixelStorei(3317, 1);
        GLES20.glPixelStorei(3333, 1);
    }

    public void i(int i) {
        c();
        GLES20.glTexParameteri(e(), 10242, i);
        GLES20.glTexParameteri(e(), 10243, i);
    }

    public void j(int i, ByteBuffer byteBuffer) {
        c();
        h();
        GLES20.glTexImage2D(e(), 0, 6408, this.width, this.height, 0, i, 5121, byteBuffer);
    }

    public boolean k() {
        return this.textureId != 0;
    }

    @Override // com.daaw.Texture
    public GlTexture b() {
        return this;
    }
}
