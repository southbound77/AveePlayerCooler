package com.daaw;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class RenderPass {
    public int a;
    public Texture[] b;
    public ShaderProgram c;
    public Action3 d;
    public TextureRegion e;
    public int f;
    public boolean[] g;

    public RenderPass(int i, TextureRegion iw, ShaderProgram shaderProgram, Action3 action3) {
        this(i, iw, shaderProgram, action3, 1);
    }

    public void a(RenderPass renderPass) {
        this.a = renderPass.a;
        this.c = renderPass.c;
        this.d = renderPass.d;
        int i = 0;
        int i2 = 0;
        while (true) {
            Texture[] gxArr = this.b;
            if (i2 >= gxArr.length) {
                break;
            }
            gxArr[i2] = renderPass.b[i2];
            i2++;
        }
        this.f = renderPass.f;
        while (true) {
            boolean[] zArr = this.g;
            if (i >= zArr.length) {
                this.e = renderPass.e;
                return;
            } else {
                zArr[i] = renderPass.g[i];
                i++;
            }
        }
    }

    public boolean b(RenderPass renderPass) {
        if (renderPass.a != this.a || renderPass.f != this.f || !AbstractC0405Bb1.g(renderPass.c, this.c) || !AbstractC0405Bb1.g(renderPass.d, this.d)) {
            return false;
        }
        int i = 0;
        while (true) {
            Texture[] gxArr = this.b;
            if (i >= gxArr.length) {
                return true;
            }
            if (!AbstractC0405Bb1.g(gxArr[i], renderPass.b[i])) {
                return false;
            }
            i++;
        }
    }

    public Texture c(int i) {
        return this.b[i];
    }

    public int d() {
        return this.b.length;
    }

    public boolean e(int i) {
        return this.g[i];
    }

    public TextureRegion f() {
        return this.e;
    }

    public int g() {
        return this.f;
    }

    public void h() {
        this.d = null;
        this.c = null;
        this.a = 0;
        int i = 0;
        while (true) {
            Texture[] gxArr = this.b;
            if (i >= gxArr.length) {
                break;
            }
            gxArr[i] = null;
            i++;
        }
        int i2 = 0;
        while (true) {
            boolean[] zArr = this.g;
            if (i2 >= zArr.length) {
                this.e = GlTextureRegion.i;
                this.f = 2;
                return;
            } else {
                zArr[i2] = false;
                i2++;
            }
        }
    }

    public float i(float f) {
        return this.e.e(f);
    }

    public float j(float f) {
        return this.e.b(f);
    }

    public float k() {
        return this.e.f();
    }

    public RenderPass(int i, TextureRegion iw, ShaderProgram shaderProgram, Action3 action3, int i2) {
        Texture[] gxArr = {null, null};
        this.b = gxArr;
        this.g = new boolean[]{false, false};
        this.a = i;
        gxArr[0] = iw != null ? iw.d() : null;
        this.b[1] = null;
        this.c = shaderProgram;
        this.d = action3;
        this.f = i2;
        this.g[0] = iw != null && iw.g();
        boolean[] zArr = this.g;
        zArr[1] = zArr[0];
        this.e = iw == null ? GlTextureRegion.i : iw;
    }

    public RenderPass(int i, TextureRegion[] iwArr, ShaderProgram shaderProgram, Action3 action3) {
        this(i, iwArr, shaderProgram, action3, 1);
    }

    public RenderPass(int i, TextureRegion[] iwArr, ShaderProgram shaderProgram, Action3 action3, int i2) {
        this.b = new Texture[]{null, null};
        boolean[] zArr = {false, false};
        this.g = zArr;
        this.a = i;
        this.c = shaderProgram;
        this.d = action3;
        this.f = i2;
        TextureRegion iw = iwArr[0];
        zArr[0] = iw != null && iw.g();
        boolean[] zArr2 = this.g;
        TextureRegion iw2 = iwArr[1];
        zArr2[1] = iw2 != null && iw2.g();
        ArrayList arrayList = new ArrayList();
        for (TextureRegion iw3 : iwArr) {
            if (iw3 != null) {
                arrayList.add(iw3.d());
            } else {
                arrayList.add(null);
            }
        }
        this.b = (Texture[]) arrayList.toArray(new Texture[0]);
        TextureRegion iw4 = iwArr[0];
        this.e = iw4 == null ? GlTextureRegion.i : iw4;
    }

    public RenderPass() {
        this.b = new Texture[]{null, null};
        this.g = new boolean[]{false, false};
        h();
    }
}
