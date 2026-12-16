package com.daaw;

import android.graphics.RectF;
import android.opengl.GLES20;
import com.daaw.ResourceLoader;

/* JADX INFO: renamed from: com.daaw.ol0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class MotionBlurEffectElement extends VisualElement {
    public static final String[] d0 = {"composition:0"};
    public static final String[] e0 = {"EffectTransform", "Manual"};
    public String G;
    public int color;
    public int I;
    public ResourceLoader J;
    public boolean showUnblurredContent;
    public boolean showUnblurredContentUnder;
    public boolean relativeMotionMode;
    public ValueCurve blurAmountMultiplier;
    public ValueCurve posBlurAmount;
    public ValueCurve scaleBlurAmount;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float X;
    public final Matrix4 Y;
    public Action3 Z;
    public Action2 a0;
    public Action3 b0;
    public Action3 c0;

    /* JADX INFO: renamed from: com.daaw.ol0$a */
    public class a implements ResourceLoader.b {
        public a() {
        }

        @Override // com.daaw.C9264wF.b
        public void a() {
            MotionBlurEffectElement.this.resetLoadState();
        }
    }

    /* JADX INFO: renamed from: com.daaw.ol0$d */
    public class d implements Action3 {
        public d() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, MotionBlurEffectElement.this.Y.a());
        }
    }

    /* JADX INFO: renamed from: com.daaw.ol0$e */
    public class e implements Action3 {
        public e() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            TextureRegion iwF = renderPass.f();
            float width = 1.0f / iwF.getWidth();
            float height = 1.0f / iwF.getHeight();
            glShader.E("u_projView", false, MotionBlurEffectElement.this.Y.a());
            float fI = MotionBlurEffectElement.this.blurAmountMultiplier.i(renderContext.b().a());
            Vec2 vec2 = new Vec2(MotionBlurEffectElement.this.S, MotionBlurEffectElement.this.T);
            vec2.x = vec2.x * fI * width;
            vec2.y = vec2.y * fI * height;
            if (vec2.k() > 4.0f) {
                vec2.o();
                vec2.x *= 4.0f;
                vec2.y *= 4.0f;
            }
            glShader.t("posAmount", (-vec2.x) * 2.0f, vec2.y * 2.0f);
            Vec2 vec22 = new Vec2(MotionBlurEffectElement.this.W, MotionBlurEffectElement.this.X);
            float f = vec22.x * fI * width;
            vec22.x = f;
            float f2 = vec22.y * fI * height;
            vec22.y = f2;
            glShader.t("scaleAmount", (-f) * 2.0f, f2 * 2.0f);
        }
    }

    public MotionBlurEffectElement() {
        super(4, 1.0f, 1.0f);
        this.G = "";
        this.color = -1;
        this.I = 2;
        this.showUnblurredContent = false;
        this.showUnblurredContentUnder = false;
        this.relativeMotionMode = true;
        this.blurAmountMultiplier = ValueCurve.a(1.0f);
        this.posBlurAmount = ValueCurve.b(0.5f, 0.5f);
        this.scaleBlurAmount = ValueCurve.b(0.0f, 0.0f);
        this.Q = 0.0f;
        this.R = 0.0f;
        this.S = 0.0f;
        this.T = 0.0f;
        this.U = 0.0f;
        this.V = 0.0f;
        this.W = 0.0f;
        this.X = 0.0f;
        this.Y = new Matrix4();
        this.Z = new b();
        this.a0 = new c();
        this.b0 = new d();
        this.c0 = new e();
        this.defaultMeasureSource = "BeatCamShakeMore";
        setBlendMode(4);
        setScale(1.0f, 1.0f);
        this.J = new ResourceLoader(new a(), null, null, null);
        setTargetImage("composition:1");
    }

    private void s0(RenderContext renderContext) {
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        renderContext.T(1);
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        RectF rectFR;
        this.J.u(renderContext, glFramebufferBase);
        TextureRegion iwM = this.J.m(renderContext);
        prepareFrame(renderContext);
        if (iwM == null) {
            super.render(renderContext, glFramebufferBase);
            return;
        }
        boolean z = this.relativeMotionMode;
        RectF rectFN = computeBounds(renderContext.b().a());
        applyRotation(renderContext, this.Y, rectFN.centerX(), rectFN.centerY(), getCurrentRotation(renderContext.b().a()));
        if (e0[1].equals(this.G)) {
            rectFR = VisualElement.computeRectBetween(renderContext.b().a(), this.posBlurAmount, this.scaleBlurAmount);
        } else {
            rectFR = rectFN;
            z = true;
        }
        if (z) {
            this.S = this.Q - rectFR.centerX();
            this.T = this.R - rectFR.centerY();
            this.Q = rectFR.centerX();
            this.R = rectFR.centerY();
            this.W = this.U - rectFR.width();
            this.X = this.V - rectFR.height();
            this.U = rectFR.width();
            this.V = rectFR.height();
        } else {
            this.S = rectFR.centerX();
            this.T = rectFR.centerY();
            this.Q = rectFR.centerX();
            this.R = rectFR.centerY();
            this.W = rectFR.width();
            this.X = rectFR.height();
            this.U = rectFR.width();
            this.V = rectFR.height();
        }
        s0(renderContext);
        super.render(renderContext, glFramebufferBase);
        if (this.showUnblurredContentUnder) {
            ShaderProgram shaderProgramU = renderContext.u.u();
            renderContext.j().o(renderContext, rectFN.left, rectFN.top, 0.0f, rectFN.width(), rectFN.height(), -1, Vec2.s(), Vec2.q(), new RenderPass(e0(), this.J.m(renderContext), shaderProgramU, this.b0), true);
        }
        ColorUtils.n(new float[4], this.color);
        renderContext.j().o(renderContext, rectFN.left, rectFN.top, 0.0f, rectFN.width(), rectFN.height(), -1, Vec2.s(), Vec2.q(), new RenderPass(getBlendMode(), iwM, renderContext.u.q(), this.c0), true);
        if (this.showUnblurredContent) {
            renderContext.j().o(renderContext, rectFN.left, rectFN.top, 0.0f, rectFN.width(), rectFN.height(), -1, Vec2.s(), Vec2.q(), new RenderPass(e0(), iwM, (ShaderProgram) null, (Action3) null), true);
        }
    }

    @Override // com.daaw.VisualElement
    public void F(RenderContext renderContext) {
        super.F(renderContext);
    }

    public int e0() {
        return this.I;
    }

    public boolean f0() {
        return this.relativeMotionMode;
    }

    public boolean g0() {
        return this.showUnblurredContent;
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "MotionBlurEffect";
    }

    public boolean h0() {
        return this.showUnblurredContentUnder;
    }

    public String i0() {
        return this.J.j();
    }

    public void j0(int i) {
        this.I = i;
    }

    public void setColor(int i) {
        this.color = i;
    }

    @Override // com.daaw.VisualElement
    public void invalidateResources() {
        super.invalidateResources();
        ResourceLoader resourceLoader = this.J;
        if (resourceLoader != null) {
            resourceLoader.p();
        }
    }

    public void setRelativeMotionMode(boolean z) {
        this.relativeMotionMode = z;
    }

    public void setShowUnblurredContent(boolean z) {
        this.showUnblurredContent = z;
    }

    public void setShowUnblurredContentUnder(boolean z) {
        this.showUnblurredContentUnder = z;
    }

    public void setScaleBlurAmount(ValueCurve valueCurve) {
        this.scaleBlurAmount = valueCurve;
    }

    public void setPosBlurAmount(ValueCurve valueCurve) {
        this.posBlurAmount = valueCurve;
    }

    public void setBlurAmountMultiplier(ValueCurve valueCurve) {
        this.blurAmountMultiplier = valueCurve;
    }

    public void setTargetImage(String str) {
        this.J.C(str);
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        super.readRotationProps(propertyGroup);
        j0(BlendModes.fromName(propertyGroup.getGroup("blendModeContent").C(), 2));
        setColor(propertyGroup.getInt("color", -1));
        setTargetImage(propertyGroup.x("TargetImage", "composition:1"));
        setShowUnblurredContent(propertyGroup.getBool("showUnblurredContent", false));
        setShowUnblurredContentUnder(propertyGroup.getBool("showUnblurredContentUnder", false));
        setBlurAmountMultiplier(propertyGroup.getCurve("blurAmountMultiplier", ValueCurve.a(1.0f)));
        PropertyGroup propertyGroupH = propertyGroup.getGroup("motionSource");
        this.G = propertyGroupH.getObjType(e0[0]);
        setPosBlurAmount(propertyGroupH.getCurve("posBlurAmount", ValueCurve.b(0.5f, 0.5f)));
        setScaleBlurAmount(propertyGroupH.getCurve("scaleBlurAmount", ValueCurve.b(0.0f, 0.0f)));
        setRelativeMotionMode(propertyGroup.getBool("relativeMotionMode", true));
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        this.J.q(renderContext, getBounds(renderContext.u.b), 0);
        return super.onLoadResources(renderContext);
    }

    @Override // com.daaw.VisualElement
    public void onPrepareFrame(RenderContext renderContext, int i) {
        this.J.r(renderContext, i);
        super.onPrepareFrame(renderContext, i);
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        ResourceLoader resourceLoader = this.J;
        if (resourceLoader != null) {
            resourceLoader.s(renderContext);
        }
    }

    @Override // com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        this.J.t(renderTarget, glFramebufferBase, mw);
    }

    @Override // com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        super.writeRotationProps(propertyGroup);
        propertyGroup.setName(getString(RString2.title_motion_blur_effect));
        propertyGroup.putGroup("blendModeContent", BlendModes.toName(this.I), "1_appearance", BlendModes.modeNames);
        propertyGroup.putColor("color", this.color, "1_appearance");
        errorReporter.a(i0());
        propertyGroup.putImage("TargetImage", i0(), "1_appearance", d0);
        propertyGroup.putBool("showUnblurredContent", g0(), "1_appearance");
        propertyGroup.putBool("showUnblurredContentUnder", h0(), "1_appearance");
        propertyGroup.putCurve("blurAmountMultiplier", this.blurAmountMultiplier, "2_motionBlur", 0.0f, 2.0f);
        String str = this.G;
        String[] strArr = e0;
        PropertyGroup propertyGroupG = propertyGroup.putGroup("motionSource", str, "2_motionBlur", strArr);
        if (strArr[1].equals(this.G)) {
            propertyGroupG.putCurve2("posBlurAmount", this.posBlurAmount, "2_motionBlur", 0.0f, 2.0f);
            propertyGroupG.putCurve2("scaleBlurAmount", this.scaleBlurAmount, "2_motionBlur", -1.0f, 1.0f);
        }
        propertyGroup.putBool("relativeMotionMode", f0(), "2_motionBlur");
    }

    /* JADX INFO: renamed from: com.daaw.ol0$c */
    public class c implements Action2 {
        public c() {
        }

        @Override // com.daaw.Action2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        }
    }

    /* JADX INFO: renamed from: com.daaw.ol0$b */
    public class b implements Action3 {
        public b() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
        }
    }
}
