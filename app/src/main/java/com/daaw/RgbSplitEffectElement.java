package com.daaw;

import android.graphics.RectF;
import android.opengl.GLES20;
import com.daaw.ResourceLoader;

/* JADX INFO: renamed from: com.daaw.wJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class RgbSplitEffectElement extends VisualElement {
    public static final String[] Y = {"composition:0"};
    public int color;
    public int H;
    public ResourceLoader I;
    public boolean showUnblurredContent;
    public boolean showUnblurredContentUnder;
    public ValueCurve splitMultiplier;
    public ValueCurve splitAmount;
    public float[] N;
    public float[] O;
    public float[] P;
    public Vec2[] Q;
    public G3 R;
    public boolean S;
    public final Matrix4 T;
    public Action3 U;
    public Action2 V;
    public Action3 W;
    public Action3 X;

    /* JADX INFO: renamed from: com.daaw.wJ0$a */
    public class a implements ResourceLoader.b {
        public a() {
        }

        @Override // com.daaw.C9264wF.b
        public void a() {
            RgbSplitEffectElement.this.resetLoadState();
        }
    }

    /* JADX INFO: renamed from: com.daaw.wJ0$b */
    public class b implements FQ {
        public b() {
        }

        @Override // com.daaw.FQ
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public G3 a(Object _p0) {
        RenderTarget renderTarget = (RenderTarget) _p0;
            if (renderTarget != null) {
                RgbSplitEffectElement.this.R = renderTarget.b().b().k();
            }
            return RgbSplitEffectElement.this.R;
        }
    }

    /* JADX INFO: renamed from: com.daaw.wJ0$e */
    public class e implements Action3 {
        public e() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, RgbSplitEffectElement.this.T.a());
        }
    }

    /* JADX INFO: renamed from: com.daaw.wJ0$f */
    public class f implements Action3 {
        public f() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, RgbSplitEffectElement.this.T.a());
            float fI = RgbSplitEffectElement.this.splitMultiplier.i(renderContext.b().a());
            Vec2 vec2 = new Vec2(0.0f, 0.0f);
            RgbSplitEffectElement.this.splitAmount.j(renderContext.b().a(), vec2);
            glShader.t("dirAmount", vec2.x * fI, vec2.y * fI);
            glShader.u("splitColor0", RgbSplitEffectElement.this.N[0], RgbSplitEffectElement.this.N[1], RgbSplitEffectElement.this.N[2]);
            glShader.u("splitColor1", RgbSplitEffectElement.this.O[0], RgbSplitEffectElement.this.O[1], RgbSplitEffectElement.this.O[2]);
            glShader.u("splitColor2", RgbSplitEffectElement.this.P[0], RgbSplitEffectElement.this.P[1], RgbSplitEffectElement.this.P[2]);
        }
    }

    public RgbSplitEffectElement() {
        super(4, 1.0f, 1.0f);
        this.color = -1;
        this.H = 2;
        this.showUnblurredContent = false;
        this.showUnblurredContentUnder = false;
        this.splitMultiplier = ValueCurve.a(6.0f);
        this.splitAmount = new ValueCurve(new MeasureBinding("BeatRandomShake", 0.5f, 0.5f));
        this.N = new float[]{1.0f, 0.0f, 0.0f, 1.0f};
        this.O = new float[]{0.0f, 1.0f, 0.0f, 1.0f};
        this.P = new float[]{0.0f, 0.0f, 1.0f, 1.0f};
        this.Q = new Vec2[3];
        this.R = null;
        this.S = true;
        this.T = new Matrix4();
        this.U = new c();
        this.V = new d();
        this.W = new e();
        this.X = new f();
        setScale(1.0f, 1.0f);
        setBlendMode(4);
        this.Q[0] = new Vec2(1.0f, 1.0f);
        int i = 1;
        while (true) {
            Vec2[] c1458Lc1Arr = this.Q;
            if (i >= c1458Lc1Arr.length) {
                this.I = new ResourceLoader(new a(), new b(), null, null);
                setTargetImage("composition:1");
                return;
            } else {
                c1458Lc1Arr[i] = new Vec2(0.0f, 0.0f);
                i++;
            }
        }
    }

    private void v0(RenderContext renderContext) {
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        renderContext.T(1);
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        this.I.u(renderContext, glFramebufferBase);
        TextureRegion iwM = this.I.m(renderContext);
        if (iwM == null) {
            super.render(renderContext, glFramebufferBase);
            return;
        }
        prepareFrame(renderContext);
        RectF rectFN = computeBounds(renderContext.b().a());
        applyRotation(renderContext, this.T, rectFN.centerX(), rectFN.centerY(), getCurrentRotation(renderContext.b().a()));
        v0(renderContext);
        super.render(renderContext, glFramebufferBase);
        if (this.showUnblurredContentUnder) {
            renderContext.u(rectFN.left, rectFN.top, -1, new RenderPass(e0(), iwM, renderContext.u.u(), this.W));
        }
        for (int length = this.Q.length - 1; length >= 0; length--) {
            Vec2 vec2 = this.Q[length];
            float f2 = vec2.x;
            if (f2 != 0.0f) {
                float f3 = vec2.y;
                if (f3 != 0.0f) {
                    float f4 = (1.0f / f2) * 0.5f;
                    float f5 = (1.0f / f3) * 0.5f;
                    renderContext.v(rectFN.left, rectFN.top, this.color, new Vec2(0.5f - f4, 0.5f - f5), new Vec2(f4 + 0.5f, f5 + 0.5f), new RenderPass(getBlendMode(), iwM, renderContext.u.r(), this.X));
                }
            }
        }
        if (this.showUnblurredContent) {
            renderContext.u(rectFN.left, rectFN.top, -1, new RenderPass(e0(), iwM, (ShaderProgram) null, (Action3) null));
        }
    }

    @Override // com.daaw.VisualElement
    public void F(RenderContext renderContext) {
        super.F(renderContext);
    }

    public int e0() {
        return this.H;
    }

    public boolean f0() {
        return this.showUnblurredContent;
    }

    public boolean g0() {
        return this.showUnblurredContentUnder;
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "RgbSplitEffect";
    }

    public int h0() {
        return ColorUtils.f(this.N);
    }

    public int i0() {
        return ColorUtils.f(this.O);
    }

    public int j0() {
        return ColorUtils.f(this.P);
    }

    public String k0() {
        return this.I.j();
    }

    @Override // com.daaw.VisualElement
    public void invalidateResources() {
        super.invalidateResources();
        ResourceLoader resourceLoader = this.I;
        if (resourceLoader != null) {
            resourceLoader.p();
        }
    }

    public void l0(int i) {
        this.H = i;
    }

    public void setColor(int i) {
        this.color = i;
    }

    public void setShowUnblurredContent(boolean z) {
        this.showUnblurredContent = z;
    }

    public void setShowUnblurredContentUnder(boolean z) {
        this.showUnblurredContentUnder = z;
    }

    public void setSplitAmount(ValueCurve valueCurve) {
        this.splitAmount = valueCurve;
    }

    public void setSplitColor0(int i) {
        ColorUtils.n(this.N, i);
    }

    public void setSplitColor1(int i) {
        ColorUtils.n(this.O, i);
    }

    public void setSplitColor2(int i) {
        ColorUtils.n(this.P, i);
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        super.readRotationProps(propertyGroup);
        l0(BlendModes.fromName(propertyGroup.getGroup("blendModeContent").C(), this.H));
        setColor(propertyGroup.getInt("color", -1));
        setTargetImage(propertyGroup.x("targetImage", "composition:1"));
        setShowUnblurredContent(propertyGroup.getBool("showUnblurredContent", false));
        setShowUnblurredContentUnder(propertyGroup.getBool("showUnblurredContentUnder", false));
        setSplitMultiplier(propertyGroup.getCurve("splitMultiplier", ValueCurve.a(6.0f)));
        setSplitAmount(propertyGroup.getCurve("splitAmount", new ValueCurve(new MeasureBinding("BeatRandomShake", 0.5f, 0.5f))));
        setSplitColor0(propertyGroup.getInt("splitColor0", -65536));
        setSplitColor1(propertyGroup.getInt("splitColor1", -16711936));
        setSplitColor2(propertyGroup.getInt("splitColor2", -16776961));
        this.Q[0] = new Vec2(1.0f, 1.0f);
    }

    public void setSplitMultiplier(ValueCurve valueCurve) {
        this.splitMultiplier = valueCurve;
    }

    public void setTargetImage(String str) {
        this.I.C(str);
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        this.I.q(renderContext, getBounds(renderContext.u.b), 0);
        return super.onLoadResources(renderContext);
    }

    @Override // com.daaw.VisualElement
    public void onPrepareFrame(RenderContext renderContext, int i) {
        this.I.r(renderContext, i);
        super.onPrepareFrame(renderContext, i);
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        ResourceLoader resourceLoader = this.I;
        if (resourceLoader != null) {
            resourceLoader.s(renderContext);
        }
    }

    @Override // com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        this.I.t(renderTarget, glFramebufferBase, mw);
    }

    @Override // com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        super.writeRotationProps(propertyGroup);
        propertyGroup.setName(getString(RString2.title_rgb_split_effect));
        propertyGroup.putGroup("blendModeContent", BlendModes.toName(this.H), "1_appearance", BlendModes.modeNames);
        propertyGroup.putColor("color", this.color, "1_appearance");
        errorReporter.a(k0());
        propertyGroup.putImage("targetImage", k0(), "1_appearance", Y);
        propertyGroup.putBool("showUnblurredContent", f0(), "1_appearance");
        propertyGroup.putBool("showUnblurredContentUnder", g0(), "1_appearance");
        propertyGroup.putCurve("splitMultiplier", this.splitMultiplier, "2_splitEffect", 0.0f, 6.0f);
        propertyGroup.putCurve2("splitAmount", this.splitAmount, "2_splitEffect", -0.5f, 0.5f);
        propertyGroup.putColor("splitColor0", h0(), "2_splitEffect");
        propertyGroup.putColor("splitColor1", i0(), "2_splitEffect");
        propertyGroup.putColor("splitColor2", j0(), "2_splitEffect");
    }

    /* JADX INFO: renamed from: com.daaw.wJ0$d */
    public class d implements Action2 {
        public d() {
        }

        @Override // com.daaw.Action2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        }
    }

    /* JADX INFO: renamed from: com.daaw.wJ0$c */
    public class c implements Action3 {
        public c() {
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
