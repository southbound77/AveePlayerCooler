package com.daaw;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.SystemClock;
import com.daaw.RenderTarget;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RenderContext implements RenderTarget {
    public final float[] d;
    public final c u;
    public final float a = -10.0f;
    public final float[] b = new float[16];
    public final float[] c = new float[16];
    public float e = 0.0f;
    public float f = 0.0f;
    public int g = 0;
    public long h = 0;
    public long i = 0;
    public long j = 0;
    public float k = 0.0f;
    public int l = 2;
    public int m = 2;
    public int n = 2;
    public int o = 2;
    public int p = 0;
    public int q = 0;
    public int r = -1;
    public FrameStats s = new FrameStats();
    public GlFramebufferBase t = null;
    public List v = new ArrayList();
    public boolean w = false;
    public boolean x = true;
    public int y = 0;
    public int z = 0;
    public final Matrix4 A = new Matrix4();
    public final Matrix4 B = new Matrix4();
    public final Matrix4 C = new Matrix4();
    public final Matrix4 D = new Matrix4();
    public final Matrix4 E = new Matrix4();

    public class a implements Action2 {
        public a() {
        }

        @Override // com.daaw.Action2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
            glShader.E("u_projView", false, RenderContext.this.K());
            glShader.x("u_texture", 0);
        }
    }

    public class b implements Action2 {
        public b() {
        }

        @Override // com.daaw.Action2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
            glShader.x("u_texture", 0);
        }
    }

    public static class c implements RenderTarget.a {
        public GlTextureRegion A;
        public GlTextureRegion B;
        public GlTextureRegion C;
        public GlTextureRegion D;
        public GlTextureRegion E;
        public C1249Jc0 F;
        public Bitmap G;
        public Bitmap H;
        public Bitmap I;
        public Bitmap J;
        public Bitmap K;
        public Bitmap L;
        public Bitmap M;
        public GlTextureRegion[] N = new GlTextureRegion[5];
        public final VisualizerHost a;
        public final ViewportMapper b;
        public GlShader c;
        public GlShader d;
        public GlShader e;
        public GlShader f;
        public GlShader g;
        public GlShader h;
        public GlShader i;
        public GlShader j;
        public GlShader k;
        public SpriteBatch l;
        public TextRenderer m;
        public BQ n;
        public ShaderProgram o;
        public ShaderProgram p;
        public ShaderProgram q;
        public ShaderProgram r;
        public ShaderProgram s;
        public ShaderProgram t;
        public ShaderProgram u;
        public ShaderProgram v;
        public ShaderProgram w;
        public GlTextureRegion x;
        public GlTextureRegion y;
        public GlTextureRegion z;

        public c(RenderContext renderContext, VisualizerHost visualizerHost) {
            this.a = visualizerHost;
            this.b = new ViewportMapper(renderContext);
        }

        public GlShader A(Resources resources, int i, int i2) {
            try {
                GlShader glShader = new GlShader(AbstractC0934Gb1.q(resources, i), AbstractC0934Gb1.q(resources, i2));
                if (glShader.k().length() == 0) {
                    return glShader;
                }
                AbstractC0441Bk1.c(glShader.k());
                return glShader;
            } catch (Exception e) {
                AbstractC0441Bk1.c("(" + i + "; " + i2 + ") Resources loading error: " + e.getMessage());
                return null;
            }
        }

        public GlShader B(String str, String str2) {
            try {
                GlShader glShader = new GlShader(str, str2);
                if (glShader.k().length() != 0) {
                    AbstractC0441Bk1.c(glShader.k());
                }
                return glShader;
            } catch (Exception unused) {
                AbstractC0441Bk1.c("error parsing the shader");
                return null;
            }
        }

        public void C(Resources resources) {
            this.G = BitmapFactory.decodeResource(resources, RDrawable.path_edge);
            this.H = BitmapFactory.decodeResource(resources, RDrawable.circle_w_a_64);
            this.I = BitmapFactory.decodeResource(resources, RDrawable.square_w_a_64);
            this.J = BitmapFactory.decodeResource(resources, RDrawable.square_ysides_w_a_64);
            this.K = BitmapFactory.decodeResource(resources, RDrawable.random16);
            this.L = BitmapFactory.decodeResource(resources, RDrawable.ic_launcher);
            this.M = BitmapFactory.decodeResource(resources, RDrawable.loading_placeholder);
        }

        public void D() {
            Context contextK = com.daaw.avee.a.k();
            if (contextK == null) {
                return;
            }
            Resources resources = contextK.getResources();
            String old = ids();
            BQ bq = this.n;
            if (bq != null) {
                bq.b();
            }
            this.n = new BQ();
            GlTexture2D glTexture2D = new GlTexture2D(-1, 2, 2, 9729, 9729, 10497, false);
            GlTexture2D glTexture2D2 = new GlTexture2D(-16777216, 2, 2, 9729, 9729, 10497, false);
            GlTextureRegion glTextureRegion = this.x;
            if (glTextureRegion != null) {
                glTextureRegion.a();
            }
            this.x = new GlTextureRegion(glTexture2D, true);
            GlTextureRegion glTextureRegion2 = this.y;
            if (glTextureRegion2 != null) {
                glTextureRegion2.a();
            }
            this.y = new GlTextureRegion(glTexture2D2, true);
            GlTextureRegion glTextureRegion3 = this.z;
            if (glTextureRegion3 != null) {
                glTextureRegion3.a();
            }
            this.z = new GlTextureRegion(new GlTexture2D(this.G, 9729, 9729, 10497, true), true);
            GlTextureRegion glTextureRegion4 = this.C;
            if (glTextureRegion4 != null) {
                glTextureRegion4.a();
            }
            this.C = new GlTextureRegion(new GlTexture2D(this.H, 9729, 9729, 10497, true), true);
            GlTextureRegion glTextureRegion5 = this.A;
            if (glTextureRegion5 != null) {
                glTextureRegion5.a();
            }
            this.A = new GlTextureRegion(new GlTexture2D(this.I, 9729, 9729, 10497, true), true);
            GlTextureRegion glTextureRegion6 = this.B;
            if (glTextureRegion6 != null) {
                glTextureRegion6.a();
            }
            this.B = new GlTextureRegion(new GlTexture2D(this.J, 9729, 9729, 10497, true), true);
            GlTextureRegion glTextureRegion7 = this.D;
            if (glTextureRegion7 != null) {
                glTextureRegion7.a();
            }
            this.D = new GlTextureRegion(new GlTexture2D(this.K, 9729, 9729, 10497, false), true);
            GlTextureRegion glTextureRegion8 = this.E;
            if (glTextureRegion8 != null) {
                glTextureRegion8.a();
            }
            this.E = new GlTextureRegion(new GlTexture2D(this.M, 9729, 9729, 10497, false), true);
            this.F = new C1249Jc0(this.E.d(), false);
            android.util.Log.i("VizeeCtx", "context " + android.opengl.EGL14.eglGetCurrentContext().getNativeHandle() + " " + GLES20.glGetString(GLES20.GL_RENDERER) + " | old " + old + " | new " + ids());
            this.c = j(this.c);
            GlShader glShaderA = A(resources, RRaw.blur_vert, RRaw.blurh_frag);
            this.c = glShaderA;
            AbstractC6278lb.f(glShaderA);
            this.d = j(this.d);
            GlShader glShaderA2 = A(resources, RRaw.blur_vert, RRaw.blurv_frag);
            this.d = glShaderA2;
            AbstractC6278lb.f(glShaderA2);
            this.e = j(this.e);
            GlShader glShaderA3 = A(resources, RRaw.buffer_vert, RRaw.blur_kernel_frag);
            this.e = glShaderA3;
            AbstractC6278lb.f(glShaderA3);
            this.f = j(this.f);
            GlShader glShaderA4 = A(resources, RRaw.blur_vert, RRaw.blur_stack_frag);
            this.f = glShaderA4;
            AbstractC6278lb.f(glShaderA4);
            this.g = j(this.g);
            GlShader glShaderA5 = A(resources, RRaw.fxaa_vert, RRaw.fxaa_frag);
            this.g = glShaderA5;
            AbstractC6278lb.f(glShaderA5);
            this.h = j(this.h);
            GlShader glShaderA6 = A(resources, RRaw.buffer_vert, RRaw.buffer_frag);
            this.h = glShaderA6;
            AbstractC6278lb.f(glShaderA6);
            this.i = j(this.i);
            GlShader glShaderA7 = A(resources, RRaw.buffer_fx_ligh_vert, RRaw.buffer_fx_light_frag);
            this.i = glShaderA7;
            AbstractC6278lb.f(glShaderA7);
            this.j = j(this.j);
            GlShader glShaderA8 = A(resources, RRaw.buffer_rgb_split_vert, RRaw.buffer_rgb_split_frag);
            this.j = glShaderA8;
            AbstractC6278lb.f(glShaderA8);
            this.k = j(this.k);
            GlShader glShaderA9 = A(resources, RRaw.buffer_motion_blur_vert, RRaw.buffer_motion_blur_frag);
            this.k = glShaderA9;
            AbstractC6278lb.f(glShaderA9);
            this.o = null;
            this.p = null;
            this.q = null;
            this.r = null;
            this.s = null;
            this.t = null;
            this.u = null;
            this.v = null;
            this.w = null;
            try {
                this.l = (SpriteBatch) AbstractC0405Bb1.i(this.l);
                TransformedSpriteBatch transformedSpriteBatch = new TransformedSpriteBatch(400 /* RCHTTPStatusCodes.BAD_REQUEST */);
                this.l = transformedSpriteBatch;
                this.o = transformedSpriteBatch.g(this.h);
                this.p = this.l.g(this.h);
                this.q = this.l.g(this.i);
                this.r = this.l.g(this.j);
                this.s = this.l.g(this.k);
                this.t = this.l.g(m());
                this.u = this.l.g(n());
                this.v = this.l.g(l());
                this.w = this.l.g(o());
            } catch (Exception e) {
                AbstractC0441Bk1.c("Resources loading error: " + e.getMessage());
                AbstractC5075hI.a.invoke("Resources loading error: " + e.getMessage());
            }
            try {
                this.m = new TextRenderer(this.l);
            } catch (Exception e2) {
                AbstractC0441Bk1.c("Resources loading error: " + e2.getMessage());
                AbstractC5075hI.a.invoke("Resources loading error: " + e2.getMessage());
            }
        }

        private String ids() {
            StringBuilder b = new StringBuilder();
            for (GlTextureRegion r : new GlTextureRegion[]{this.x, this.y, this.z, this.C, this.A, this.B, this.D, this.E}) {
                int id = r == null ? 0 : ((GlTexture) r.d()).textureId;
                b.append(id).append(id != 0 && GLES20.glIsTexture(id) ? "ok " : "GONE ");
            }
            return b.toString();
        }

        public GlShader E(GlShader glShader) {
            return j(glShader);
        }

        @Override // com.daaw.InterfaceC9336wX.a
        public ViewportMapper a() {
            return this.b;
        }

        @Override // com.daaw.InterfaceC9336wX.a
        public VisualizerHost b() {
            return this.a;
        }

        @Override // com.daaw.InterfaceC9336wX.a
        public GlTextureRegion c() {
            return this.x;
        }

        @Override // com.daaw.InterfaceC9336wX.a
        public GlTextureRegion d() {
            return this.C;
        }

        @Override // com.daaw.InterfaceC9336wX.a
        public GlTextureRegion e() {
            return this.A;
        }

        @Override // com.daaw.InterfaceC9336wX.a
        public GlTextureRegion f() {
            return this.B;
        }

        public ShaderProgram i(GlShader glShader) {
            if (glShader == null) {
                return null;
            }
            return this.l.g(glShader);
        }

        public final GlShader j(GlShader glShader) {
            if (glShader == null) {
                return null;
            }
            glShader.e();
            return null;
        }

        public GlShader k() {
            return this.i;
        }

        public GlShader l() {
            return this.e;
        }

        public GlShader m() {
            return this.c;
        }

        public GlShader n() {
            return this.d;
        }

        public GlShader o() {
            return this.f;
        }

        public SpriteBatch p() {
            return this.l;
        }

        public ShaderProgram q() {
            return this.s;
        }

        public ShaderProgram r() {
            return this.r;
        }

        public ShaderProgram s() {
            return this.o;
        }

        public ShaderProgram t() {
            return this.q;
        }

        public ShaderProgram u() {
            return this.p;
        }

        public ShaderProgram v() {
            return this.w;
        }

        public TextRenderer w() {
            return this.m;
        }

        public BQ x() {
            return this.n;
        }

        public GlShader y() {
            return this.g;
        }

        public boolean z() {
            return (this.l == null || this.m == null || this.h == null) ? false : true;
        }
    }

    public RenderContext(VisualizerHost visualizerHost) {
        float[] fArr = new float[16];
        this.d = fArr;
        this.u = new c(this, visualizerHost);
        Matrix.setIdentityM(fArr, 0);
        Matrix.translateM(fArr, 0, 0.0f, 0.0f, -10.0f);
    }

    @Override // com.daaw.RenderTarget
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public SpriteBatch j() {
        return this.u.p();
    }

    public GlFramebuffer B(int i) {
        if (i < this.v.size()) {
            return (GlFramebuffer) this.v.get(i);
        }
        return null;
    }

    public FrameStats C() {
        return this.s;
    }

    public int D() {
        return this.g;
    }

    public float E() {
        return this.f;
    }

    public int F() {
        int i = this.q;
        return i < 2 ? this.m : i;
    }

    public int G() {
        int i = this.p;
        return i < 2 ? this.l : i;
    }

    public boolean H() {
        return true;
    }

    public SizeI I() {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(34024, iArr, 0);
        int i = iArr[0];
        AbstractC0441Bk1.a("OGL Max render buffer size: " + i);
        AbstractC0441Bk1.a("fullscreen size: " + G() + "; " + F());
        return new SizeI(Math.min(G(), i), Math.min(F(), i));
    }

    public int J() {
        return this.z;
    }

    public float[] K() {
        return this.b;
    }

    public boolean L(Vec2 vec2, float f) {
        return true;
    }

    public void M() {
        this.u.l.r(this);
        this.z = 0;
    }

    public void N(int i, int i2, int i3) {
        FrameStats frameStats = this.s;
        frameStats.d = frameStats.e;
        frameStats.e = 0;
        frameStats.f = frameStats.g;
        frameStats.g = 0;
        frameStats.h = frameStats.i;
        frameStats.i = 0;
        frameStats.k = frameStats.j;
        frameStats.j = 0;
        this.p = i2;
        this.q = i3;
        if (i > 0) {
            this.g = i;
            this.i = 0L;
            float f = i * 0.001f;
            this.e = f;
            this.f = f;
            frameStats.b = (int) (1.0f / f);
        } else {
            long jUptimeMillis = SystemClock.uptimeMillis();
            int i4 = (int) (jUptimeMillis - this.i);
            this.g = i4;
            FrameStats frameStats2 = this.s;
            int i5 = frameStats2.c + 1;
            frameStats2.c = i5;
            if (jUptimeMillis - this.h >= 1000) {
                frameStats2.b = i5;
                frameStats2.c = 0;
                this.h = jUptimeMillis;
            }
            this.i = jUptimeMillis;
            if (i4 < 0) {
                this.g = 0;
            }
            if (this.g > 200) {
                this.g = 200 /* RCHTTPStatusCodes.SUCCESS */;
            }
            float f2 = this.g * 0.001f;
            this.e = f2;
            this.f = (this.f * 0.5f) + (f2 * 0.5f);
        }
        long j = this.j + ((long) this.g);
        this.j = j;
        this.k = j * 0.001f;
        this.s.a = 0;
        this.w = this.u.a.l() > 0;
        this.x = (this.u.a.g() & 1) != 0;
        q();
        o(null, true);
        this.u.s().c(true, new a());
        this.u.u().c(true, new b());
        p(this.u.k());
        this.u.k().E("u_projView", false, K());
        this.u.k().x("u_texture", 0);
        this.u.k().x("u_texture2", 1);
        this.u.k().s("maskadd", 0.0f);
        this.u.k().s("maskmul", 1.0f);
        this.u.k().s("mask_l_add", 1.0f);
        this.u.k().s("mask_l_mul", 0.0f);
        this.u.k().s("tex2_y_add", 0.0f);
        this.u.k().s("tex2_y_mul", 1.0f);
        this.u.k().v("Color2", 0.0f, 0.0f, 0.0f, 1.0f);
        this.u.k().s("saturation", 1.0f);
        if (this.u.F != null) {
            this.u.F.j(this.e);
        }
        this.u.l.s(this);
        this.u.a().o();
    }

    public void O(GlTexture glTexture) {
        this.u.a.h(glTexture, this.s.b() > 0, "" + this.s.a + " / " + this.s.f + " / " + this.s.h);
    }

    public void P(Resources resources) {
        this.u.C(resources);
    }

    public boolean Q(Context context, int i, int i2) {
        if (this.n == i && this.o == i2) {
            return false;
        }
        this.n = i;
        this.o = i2;
        this.l = i;
        this.m = i2;
        return true;
    }

    public void R() {
        W();
        GLES20.glEnable(3042);
        this.u.D();
    }

    public void S(int i, GlFramebuffer glFramebuffer) {
        while (i >= this.v.size()) {
            this.v.add(null);
        }
        this.v.set(i, glFramebuffer);
    }

    public void T(int i) {
        if (i == 2) {
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
        } else if (i == 1) {
            GLES20.glTexParameteri(3553, 10242, 33648);
            GLES20.glTexParameteri(3553, 10243, 33648);
        }
    }

    public void U(int i) {
        this.z = i;
    }

    public void W() {
        this.r = -1;
    }

    @Override // com.daaw.RenderTarget
    public int a() {
        int i = this.q;
        return i < 2 ? this.m : i;
    }

    @Override // com.daaw.RenderTarget
    public RenderTarget.a b() {
        return this.u;
    }

    @Override // com.daaw.RenderTarget
    public boolean c() {
        return this.x;
    }

    @Override // com.daaw.RenderTarget
    public float d() {
        return this.e;
    }

    @Override // com.daaw.RenderTarget
    public void e(int i) {
        if (this.r == i) {
            return;
        }
        this.u.l.r(this);
        switch (i) {
            case 0:
                GLES20.glBlendFunc(770, 771);
                break;
            case 1:
                GLES20.glBlendFunc(1, 769);
                break;
            case 2:
                GLES20.glBlendFunc(1, 1);
                break;
            case 3:
                GLES20.glBlendFunc(1, 0);
                break;
            case 4:
                GLES20.glBlendFunc(1, 771);
                break;
            case 5:
                GLES20.glBlendFunc(770, 1);
                break;
            case 6:
                GLES20.glBlendFunc(775, 769);
                break;
        }
        this.r = i;
    }

    @Override // com.daaw.RenderTarget
    public int f() {
        int i = this.p;
        return i < 2 ? this.l : i;
    }

    @Override // com.daaw.RenderTarget
    public float g() {
        return this.k;
    }

    @Override // com.daaw.RenderTarget
    public boolean h() {
        return this.w;
    }

    @Override // com.daaw.RenderTarget
    public void i(GlFramebufferBase glFramebufferBase) {
        o(glFramebufferBase, false);
    }

    public void k() {
        this.s.e++;
    }

    public void l() {
        this.s.i++;
    }

    public void m() {
        this.s.j++;
    }

    public void n() {
        this.s.g++;
    }

    public void o(GlFramebufferBase glFramebufferBase, boolean z) {
        if (z || this.t != glFramebufferBase) {
            this.t = glFramebufferBase;
            m();
            this.u.l.r(this);
            if (glFramebufferBase != null) {
                glFramebufferBase.c();
                Matrix.orthoM(this.c, 0, 0.0f, glFramebufferBase.getWidth(), glFramebufferBase.getHeight(), 0.0f, 0.01f, 100.0f);
                Matrix.multiplyMM(this.b, 0, this.c, 0, this.d, 0);
            } else {
                GLES20.glViewport(0, 0, f(), a());
                GLES20.glBindFramebuffer(36160, 0);
                Matrix.orthoM(this.c, 0, 0.0f, f(), a(), 0.0f, 0.01f, 100.0f);
                Matrix.multiplyMM(this.b, 0, this.c, 0, this.d, 0);
            }
        }
    }

    public void p(GlProgram glProgram) {
        this.u.l.r(this);
        if (glProgram != null) {
            glProgram.z();
        }
    }

    public void q() {
        for (int i = 0; i < this.v.size(); i++) {
            this.v.set(i, null);
        }
    }

    public void r(Matrix4 matrix4, Matrix4 matrix42) {
        Matrix.multiplyMM(matrix4.a(), 0, this.c, 0, matrix42.a(), 0);
    }

    public void s(Matrix4 matrix4, Vec2 vec2, GlFramebufferBase glFramebufferBase, float f, float f2, float f3, float f4, float f5, float f6) {
        float height;
        float f7;
        if (glFramebufferBase == null) {
            f7 = f();
            height = a();
        } else {
            float width = glFramebufferBase.getWidth();
            height = glFramebufferBase.getHeight();
            f7 = width;
        }
        vec2.x = f7;
        vec2.y = height;
        this.D.setIdentity();
        this.D.translate(f7 * f4, height * f5, f6);
        Matrix.perspectiveM(this.E.a(), 0, f, f7 / height, f2, f3);
        Matrix.multiplyMM(matrix4.a(), 0, this.E.a(), 0, this.D.a(), 0);
    }

    public void t(Vec2 vec2, float f, GlFramebufferBase glFramebufferBase, float f2, float f3) {
        float fAbs = (float) Math.abs(((double) f) * Math.tan(Math.toRadians(f3 * 0.5f)));
        vec2.y = fAbs;
        vec2.x = fAbs * f2;
    }

    public void u(float f, float f2, int i, RenderPass renderPass) {
        this.u.l.o(this, f, f2, 0.0f, f(), a(), i, Vec2.s(), Vec2.q(), renderPass, true);
    }

    public void v(float f, float f2, int i, Vec2 vec2, Vec2 vec22, RenderPass renderPass) {
        this.u.l.o(this, f, f2, 0.0f, f(), a(), i, vec2, vec22, renderPass, false);
    }

    public void w(int i, TextureRegion iw, int i2) {
        this.u.l.o(this, 0.0f, 0.0f, 0.0f, f(), a(), i, Vec2.s(), Vec2.q(), new RenderPass(i2, iw, (ShaderProgram) null, (Action3) null), false);
    }

    public void x(int i, RenderPass renderPass) {
        u(0.0f, 0.0f, i, renderPass);
    }

    public void y(int i, Vec2 vec2, Vec2 vec22, RenderPass renderPass) {
        this.u.l.o(this, -1.0f, -1.0f, 0.0f, 2.0f, 2.0f, i, vec2, vec22, renderPass, false);
    }

    public void z() {
        this.s.a++;
    }

    public void V() {
    }
}
