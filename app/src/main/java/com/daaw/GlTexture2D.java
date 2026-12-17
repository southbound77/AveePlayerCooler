package com.daaw;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.daaw.jc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class GlTexture2D extends GlTexture {
    public C6102kw d;

    public GlTexture2D(int i, int i2, int i3, int i4, boolean z) {
        this.d = new C6102kw();
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        this.textureId = iArr[0];
        this.width = Math.min(i, 4096);
        this.height = Math.min(i2, 4096);
        c();
        f(i3);
        i(i4);
        j(6408, null);
        if (z && AbstractC0405Bb1.c(i) && AbstractC0405Bb1.c(i2)) {
            GLES20.glGenerateMipmap(e());
        }
    }

    public static int[] n(int i, int i2) {
        int[] iArr = new int[i2];
        Arrays.fill(iArr, i);
        return iArr;
    }

    public void finalize() throws Throwable {
        super.finalize();
        this.d.a(new Func0() { // from class: com.daaw.ic1
            @Override // com.daaw.Func0
            public final Object invoke() {
                return GlTexture2D.this.o();
            }
        });
    }

    public GlTexture2D m() {
        if (k()) {
            return this;
        }
        a();
        AbstractC0441Bk1.c("Texture is not valid");
        return null;
    }

    public final /* synthetic */ Boolean o() {
        return Boolean.valueOf(!k());
    }

    public void p(int i, Bitmap bitmap) {
        c();
        h();
        GLUtils.texImage2D(e(), 0, bitmap, 0);
    }

    public GlTexture2D(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this(Bitmap.createBitmap(n(i, i2 * i3), 0, i2, i2, i3, Bitmap.Config.ARGB_8888), i4, i5, i6, z);
    }

    public GlTexture2D(Bitmap bitmap, int i, int i2, int i3, boolean z) {
        this(bitmap, i, i2, i3, z, 0, 0, bitmap.getWidth(), bitmap.getHeight());
    }

    public GlTexture2D(Bitmap bitmap, int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7) {
        Bitmap.Config config;
        this.d = new C6102kw();
        this.width = i6;
        this.height = i7;
        GLES20.glEnable(e());
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        this.textureId = iArr[0];
        c();
        g(i, i2);
        i(i3);
        if (bitmap != null) {
            Bitmap.Config config2 = bitmap.getConfig();
            if (config2 != Bitmap.Config.ARGB_4444 && config2 != (config = Bitmap.Config.ARGB_8888) && config2 != Bitmap.Config.RGB_565) {
                int[] iArrN = n(-32768, this.width * this.height);
                int i8 = this.width;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArrN, 0, i8, i8, this.height, config);
                p(6408, bitmapCreateBitmap);
                bitmapCreateBitmap.recycle();
            } else {
                p(6408, bitmap);
            }
        }
        if (z && AbstractC0405Bb1.c(this.width) && AbstractC0405Bb1.c(this.height)) {
            GLES20.glGenerateMipmap(e());
        }
    }
}
