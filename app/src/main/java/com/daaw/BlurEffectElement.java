package com.daaw;

import android.opengl.GLES20;
import com.daaw.ResourceLoader;

/* JADX INFO: renamed from: com.daaw.jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class BlurEffectElement extends VisualElement {
    public boolean G;
    public float blurRadius;
    public float blurMultiplier;
    public GlFramebuffer[] J;
    public int color;
    public Vec2[] L;
    public int[] M;
    public boolean showUnblurredContent;
    public boolean showUnblurredContentUnder;
    public int P;
    public int sourceCompositionIndex;
    public final Matrix4 R;
    public int S;
    public int T;
    public ResourceLoader U;
    public boolean V;
    public GlTexture W;
    public Action3 X;
    public Action3 Y;
    public Action3 Z;
    public Action3 a0;

    /* JADX INFO: renamed from: com.daaw.jg$a */
    public class a implements ResourceLoader.b {
        public a() {
        }

        @Override // com.daaw.C9264wF.b
        public void a() {
            BlurEffectElement.this.resetLoadState();
        }
    }

    /* JADX INFO: renamed from: com.daaw.jg$b */
    public class b implements Action3 {
        public b() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, BlurEffectElement.this.R.a());
            glShader.v("Color2", 0.0f, 0.0f, 0.0f, 1.0f);
            glShader.s("saturation", 1.0f);
            glShader.s("maskadd", 1.0f);
            glShader.s("maskmul", -1.0f);
            glShader.s("mask_l_add", 1.0f);
            glShader.s("mask_l_mul", 0.0f);
            if (renderPass.e(0) == renderPass.e(1)) {
                glShader.s("tex2_y_add", 0.0f);
                glShader.s("tex2_y_mul", 1.0f);
            } else {
                glShader.s("tex2_y_add", 1.0f);
                glShader.s("tex2_y_mul", -1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.jg$c */
    public class c implements Action3 {
        public c() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, BlurEffectElement.this.R.a());
            glShader.v("Color2", 0.0f, 0.0f, 0.0f, 1.0f);
            glShader.s("saturation", 1.0f);
            glShader.s("maskadd", 0.0f);
            glShader.s("maskmul", 1.0f);
            glShader.s("mask_l_add", 1.0f);
            glShader.s("mask_l_mul", 0.0f);
            if (renderPass.e(0) == renderPass.e(1)) {
                glShader.s("tex2_y_add", 0.0f);
                glShader.s("tex2_y_mul", 1.0f);
            } else {
                glShader.s("tex2_y_add", 1.0f);
                glShader.s("tex2_y_mul", -1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.jg$d */
    public class d implements Action3 {
        public d() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, BlurEffectElement.this.R.a());
            float[] fArr = new float[4];
            ColorUtils.n(fArr, BlurEffectElement.this.color);
            glShader.v("Color2", fArr[0], fArr[1], fArr[2], fArr[3]);
            glShader.s("saturation", 1.0f);
            glShader.s("maskadd", 0.0f);
            glShader.s("maskmul", 1.0f);
            glShader.s("mask_l_add", 1.0f);
            glShader.s("mask_l_mul", 0.0f);
            if (renderPass.e(0) == renderPass.e(1)) {
                glShader.s("tex2_y_add", 0.0f);
                glShader.s("tex2_y_mul", 1.0f);
            } else {
                glShader.s("tex2_y_add", 1.0f);
                glShader.s("tex2_y_mul", -1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.jg$e */
    public class e implements Action3 {
        public e() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, renderContext.K());
            TextureRegion iwF = renderPass.f();
            glShader.t("resolution", 1.0f / iwF.getWidth(), 1.0f / iwF.getHeight());
            glShader.s("blurWH", BlurEffectElement.this.blurRadius * 2.0f);
        }
    }

    public BlurEffectElement() {
        super(2, 1.0f, 1.0f);
        this.G = false;
        this.blurRadius = 1.0f;
        this.blurMultiplier = 4.1f;
        this.J = new GlFramebuffer[0];
        this.color = -16777216;
        this.L = new Vec2[3];
        this.M = new int[3];
        this.showUnblurredContent = false;
        this.showUnblurredContentUnder = false;
        this.P = 2;
        int i = 1;
        this.sourceCompositionIndex = 1;
        this.R = new Matrix4();
        this.S = 100;
        this.T = 100;
        this.V = true;
        this.X = new b();
        this.Y = new c();
        this.Z = new d();
        this.a0 = new e();
        setScale(1.0f, 1.0f);
        this.L[0] = new Vec2(1.0f, 1.0f);
        while (true) {
            Vec2[] c1458Lc1Arr = this.L;
            if (i >= c1458Lc1Arr.length) {
                break;
            }
            c1458Lc1Arr[i] = new Vec2(0.0f, 0.0f);
            i++;
        }
        int i2 = 0;
        while (true) {
            int[] iArr = this.M;
            if (i2 >= iArr.length) {
                this.U = new ResourceLoader(new a(), null, null, null);
                j0(ResourceLoader.t[0]);
                return;
            } else {
                iArr[i2] = -1;
                i2++;
            }
        }
    }

    private void o0(RenderContext renderContext) {
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        renderContext.T(1);
    }

    /** 1.2.252 code: jadx could not decompile this; rebuilt from the APK bytecode (com.daaw.jg.B). */
    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        this.U.u(renderContext, glFramebufferBase);
        GlFramebuffer src = renderContext.B(this.sourceCompositionIndex);
        n0(renderContext.u.a.e());
        prepareFrame(renderContext);
        if (src == null || this.W == null) {
            super.render(renderContext, glFramebufferBase);
            return;
        }
        android.graphics.RectF r = computeBounds(renderContext.b().a());
        applyRotation(renderContext, this.R, r.centerX(), r.centerY(), getCurrentRotation(renderContext.b().a()));
        o0(renderContext);
        GlTexture blurred = this.W;
        this.W = null;
        super.render(renderContext, glFramebufferBase);
        if (this.showUnblurredContentUnder) {
            renderContext.u(r.left, r.top, -1, new RenderPass(c0(),
                    new TextureRegion[]{new GlTextureRegion(src, false), this.U.m(renderContext)},
                    renderContext.u.t(), this.X));
        }
        for (int i = this.L.length - 1; i >= 0; i--) {
            Vec2 scale = this.L[i];
            if (scale.x == 0.0f || scale.y == 0.0f) {
                continue;
            }
            float hx = (1.0f / scale.x) * 0.5f;
            float hy = (1.0f / scale.y) * 0.5f;
            renderContext.v(r.left, r.top, this.M[i], new Vec2(0.5f - hx, 0.5f - hy), new Vec2(hx + 0.5f, hy + 0.5f),
                    new RenderPass(getBlendMode(), new TextureRegion[]{new GlTextureRegion(blurred, false), this.U.m(renderContext)},
                            renderContext.u.t(), this.Z));
        }
        if (this.showUnblurredContent) {
            renderContext.u(r.left, r.top, -1, new RenderPass(c0(),
                    new TextureRegion[]{new GlTextureRegion(src.b(), false), renderContext.u.c()},
                    renderContext.u.t(), this.Y));
        }
    }

    /** 1.2.252 code: jadx could not decompile this; rebuilt from the APK bytecode (com.daaw.jg.F). */
    @Override // com.daaw.VisualElement
    public void F(RenderContext renderContext) {
        super.F(renderContext);
        this.W = null;
        if (!this.V) {
            return;
        }
        GlFramebuffer src = renderContext.B(this.sourceCompositionIndex);
        n0(renderContext.u.a.e());
        prepareFrame(renderContext);
        if (src == null) {
            return;
        }
        GlTexture out;
        if (this.blurRadius > 0.0f && this.J.length > 0) {
            p0(renderContext, this.J[0], src.b());
            for (int i = 1; i < this.J.length; i++) {
                p0(renderContext, this.J[i], this.J[i - 1].b());
            }
            out = this.J[this.J.length - 1].b();
        } else {
            out = src.b();
        }
        this.W = out;
    }

    public int c0() {
        return this.P;
    }

    public boolean d0() {
        return this.showUnblurredContent;
    }

    public boolean e0() {
        return this.showUnblurredContentUnder;
    }

    public void f0(int i) {
        this.P = i;
    }

    public void setBlurMultiplier(float f) {
        if (this.blurMultiplier == f) {
            return;
        }
        this.blurMultiplier = f;
        invalidateResources();
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "BlurEffect";
    }

    public void setBlurRadius(float f) {
        this.blurRadius = f;
    }

    public void setColor(int i) {
        this.color = i;
    }

    public void j0(String str) {
        this.U.C(str);
    }

    public void setSourceCompositionIndex(int i) {
        this.sourceCompositionIndex = i;
    }

    @Override // com.daaw.VisualElement
    public void invalidateResources() {
        super.invalidateResources();
        ResourceLoader resourceLoader = this.U;
        if (resourceLoader != null) {
            resourceLoader.p();
        }
    }

    public void setShowUnblurredContent(boolean z) {
        this.showUnblurredContent = z;
    }

    public void setShowUnblurredContentUnder(boolean z) {
        this.showUnblurredContentUnder = z;
    }

    public void n0(boolean z) {
        if (this.G == z) {
            return;
        }
        this.G = z;
        invalidateResources();
    }

    public final void p0(RenderContext renderContext, GlFramebufferBase glFramebufferBase, GlTexture glTexture) {
        renderContext.i(glFramebufferBase);
        renderContext.y(-1, Vec2.s(), Vec2.q(), new RenderPass(3, new GlTextureRegion(glTexture, false), renderContext.u.v(), this.a0, 2));
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        super.readRotationProps(propertyGroup);
        setScale(1.0f, 1.0f);
        f0(BlendModes.fromName(propertyGroup.getGroup("blendModeContent").C(), 2));
        setColor(propertyGroup.getInt("color", -16777216));
        setSourceCompositionIndex(propertyGroup.getInt("sourceCompositionIndex", 1));
        this.U.C(propertyGroup.x("MaskImage", ResourceLoader.t[0]));
        setBlurRadius(propertyGroup.getFloat("blurRadius", 2.0f));
        setBlurMultiplier(propertyGroup.getFloat("blurMultiplier", 4.1f));
        setShowUnblurredContent(propertyGroup.getBool("showUnblurredContent", false));
        setShowUnblurredContentUnder(propertyGroup.getBool("showUnblurredContentUnder", false));
        this.L[0] = propertyGroup.getVec2("1layerScale", new Vec2(1.0f, 1.0f));
        this.L[1] = propertyGroup.getVec2("2layerScale", new Vec2(0.0f, 0.0f));
        this.L[2] = propertyGroup.getVec2("3layerScale", new Vec2(0.0f, 0.0f));
        this.M[0] = propertyGroup.getInt("1layerColor", -1);
        this.M[1] = propertyGroup.getInt("2layerColor", -1);
        this.M[2] = propertyGroup.getInt("3layerColor", -1);
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        SizeI sizeII;
        int i;
        GlFramebuffer[] c3477bc1Arr;
        this.G = renderContext.u.a.e();
        this.U.q(renderContext, getBounds(renderContext.u.b), 0);
        int iRound = Math.round(this.blurMultiplier);
        try {
            sizeII = renderContext.I();
            i = 0;
        } catch (Exception e2) {
            AbstractC0441Bk1.c(e2.getMessage());
        }
        while (true) {
            c3477bc1Arr = this.J;
            if (i >= c3477bc1Arr.length) {
                break;
            }
            GlFramebuffer glFramebuffer = c3477bc1Arr[i];
            if (glFramebuffer != null) {
                glFramebuffer.a();
            }
            i++;
            return super.onLoadResources(renderContext);
        }
        if (c3477bc1Arr.length != iRound) {
            this.J = new GlFramebuffer[iRound];
        }
        int iMax = sizeII.width;
        int iMax2 = sizeII.height;
        for (int i2 = 0; i2 < this.J.length; i2++) {
            iMax = Math.max(2, iMax / 2);
            iMax2 = Math.max(2, iMax2 / 2);
            this.J[i2] = GlFramebuffer.g(iMax, iMax2, 9729, 10497, false);
            GlFramebuffer[] c3477bc1Arr2 = this.J;
            GlFramebuffer glFramebuffer2 = c3477bc1Arr2[i2];
            if (glFramebuffer2 != null) {
                c3477bc1Arr2[i2] = glFramebuffer2.f();
            }
        }
        return super.onLoadResources(renderContext);
    }

    @Override // com.daaw.VisualElement
    public void onPrepareFrame(RenderContext renderContext, int i) {
        super.onPrepareFrame(renderContext, i);
        this.U.r(renderContext, i);
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        ResourceLoader resourceLoader = this.U;
        if (resourceLoader != null) {
            resourceLoader.s(renderContext);
        }
        int i = 0;
        while (true) {
            GlFramebuffer[] c3477bc1Arr = this.J;
            if (i >= c3477bc1Arr.length) {
                return;
            }
            GlFramebuffer glFramebuffer = c3477bc1Arr[i];
            if (glFramebuffer != null) {
                glFramebuffer.a();
            }
            this.J[i] = null;
            i++;
        }
    }

    @Override // com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        mw.a(this.sourceCompositionIndex);
        this.U.t(renderTarget, glFramebufferBase, mw);
    }

    @Override // com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        super.writeRotationProps(propertyGroup);
        propertyGroup.setName(getString(RString2.title_blur_effect));
        propertyGroup.putGroup("blendModeContent", BlendModes.toName(this.P), "1_appearance", BlendModes.modeNames);
        propertyGroup.V("color", this.color, "1_appearance");
        propertyGroup.putIntRange("sourceCompositionIndex", this.sourceCompositionIndex, "1_appearance", 1, 5);
        errorReporter.a(this.U.j());
        propertyGroup.putImage("MaskImage", this.U.j(), "1_appearance", ResourceLoader.t);
        propertyGroup.putFloat("blurRadius", this.blurRadius, "2_blur", 0.0f, 3.0f);
        propertyGroup.putFloat("blurMultiplier", this.blurMultiplier, "2_blur", 1.0f, 6.0f);
        propertyGroup.putBool("showUnblurredContent", d0(), "1_appearance");
        propertyGroup.putBool("showUnblurredContentUnder", e0(), "1_appearance");
        propertyGroup.putVec2("1layerScale", this.L[0], "2_blur", 0.0f, 10.0f);
        propertyGroup.putVec2("2layerScale", this.L[1], "2_blur", 0.0f, 10.0f);
        propertyGroup.putVec2("3layerScale", this.L[2], "2_blur", 0.0f, 10.0f);
        propertyGroup.V("1layerColor", this.M[0], "2_blur");
        propertyGroup.V("2layerColor", this.M[1], "2_blur");
        propertyGroup.V("3layerColor", this.M[2], "2_blur");
    }
}
