package com.daaw;

import android.graphics.RectF;
import com.daaw.ResourceLoader;

/* JADX INFO: renamed from: com.daaw.wk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class MirrorEffectElement extends VisualElement {
    public static final String[] M = {"composition:0"};
    public static final String[] N = {"Horizontal", "Vertical", "HorizontalAndVertical"};
    public int color;
    public ResourceLoader H;
    public int I;
    public boolean flipMirror;
    public final Matrix4 K;
    public Action3 L;

    /* JADX INFO: renamed from: com.daaw.wk0$a */
    public class a implements ResourceLoader.b {
        public a() {
        }

        @Override // com.daaw.C9264wF.b
        public void a() {
            MirrorEffectElement.this.resetLoadState();
        }
    }

    /* JADX INFO: renamed from: com.daaw.wk0$b */
    public class b implements Action3 {
        public b() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, MirrorEffectElement.this.K.a());
        }
    }

    public MirrorEffectElement() {
        super(4, 1.0f, 1.0f);
        this.color = -1;
        this.I = 0;
        this.flipMirror = false;
        this.K = new Matrix4();
        this.L = new b();
        setBlendMode(4);
        setScale(1.0f, 1.0f);
        this.H = new ResourceLoader(new a(), null, null, null);
        setTargetImage("composition:1");
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        this.H.u(renderContext, glFramebufferBase);
        super.render(renderContext, glFramebufferBase);
        RectF rectFN = computeBounds(renderContext.b().a());
        applyRotation(renderContext, this.K, rectFN.centerX(), rectFN.centerY(), getCurrentRotation(renderContext.b().a()));
        Vec2 vec2 = new Vec2(0.0f, 0.0f);
        Vec2 vec22 = new Vec2(1.0f, 0.0f);
        ShaderProgram shaderProgramU = renderContext.u.u();
        RenderPass renderPass = new RenderPass(getBlendMode(), this.H.m(renderContext), shaderProgramU, this.L);
        int i = this.I;
        if (i == 0) {
            float fCenterX = rectFN.centerX();
            if (this.flipMirror) {
                vec2.x = 0.0f;
                vec2.y = 1.0f;
                vec22.x = 0.5f;
                vec22.y = 0.0f;
            } else {
                vec2.x = 1.0f;
                vec2.y = 1.0f;
                vec22.x = 0.5f;
                vec22.y = 0.0f;
            }
            SpriteBatch spriteBatchJ = renderContext.j();
            float f = rectFN.left;
            float f2 = rectFN.top;
            float f3 = rectFN.bottom;
            spriteBatchJ.l(renderContext, f, f2, fCenterX, f2, fCenterX, f3, f, f3, 0.0f, this.color, vec2, vec22, renderPass);
            if (this.flipMirror) {
                vec2.x = 0.5f;
                vec2.y = 1.0f;
                vec22.x = 0.0f;
                vec22.y = 0.0f;
            } else {
                vec2.x = 0.5f;
                vec2.y = 1.0f;
                vec22.x = 1.0f;
                vec22.y = 0.0f;
            }
            SpriteBatch spriteBatchJ2 = renderContext.j();
            float f4 = rectFN.top;
            float f5 = rectFN.right;
            float f6 = rectFN.bottom;
            spriteBatchJ2.l(renderContext, fCenterX, f4, f5, f4, f5, f6, fCenterX, f6, 0.0f, this.color, vec2, vec22, renderPass);
            return;
        }
        if (i == 1) {
            if (this.flipMirror) {
                vec2.x = 0.0f;
                vec2.y = 0.0f;
                vec22.x = 1.0f;
                vec22.y = 0.5f;
            } else {
                vec2.x = 0.0f;
                vec2.y = 1.0f;
                vec22.x = 1.0f;
                vec22.y = 0.5f;
            }
            SpriteBatch spriteBatchJ3 = renderContext.j();
            float f7 = rectFN.left;
            float f8 = rectFN.top;
            float f9 = rectFN.right;
            spriteBatchJ3.l(renderContext, f7, f8, f9, f8, f9, rectFN.centerY(), rectFN.left, rectFN.centerY(), 0.0f, this.color, vec2, vec22, renderPass);
            if (this.flipMirror) {
                vec2.x = 0.0f;
                vec2.y = 0.5f;
                vec22.x = 1.0f;
                vec22.y = 0.0f;
            } else {
                vec2.x = 0.0f;
                vec2.y = 0.5f;
                vec22.x = 1.0f;
                vec22.y = 1.0f;
            }
            SpriteBatch spriteBatchJ4 = renderContext.j();
            float f10 = rectFN.left;
            float fCenterY = rectFN.centerY();
            float f11 = rectFN.right;
            float fCenterY2 = rectFN.centerY();
            float f12 = rectFN.right;
            float f13 = rectFN.bottom;
            spriteBatchJ4.l(renderContext, f10, fCenterY, f11, fCenterY2, f12, f13, rectFN.left, f13, 0.0f, this.color, vec2, vec22, renderPass);
            return;
        }
        if (i == 2) {
            if (this.flipMirror) {
                vec2.x = 0.0f;
                vec2.y = 1.0f;
                vec22.x = 0.5f;
                vec22.y = 0.5f;
            } else {
                vec2.x = 1.0f;
                vec2.y = 1.0f;
                vec22.x = 0.5f;
                vec22.y = 0.5f;
            }
            renderContext.j().l(renderContext, rectFN.left, rectFN.top, rectFN.centerX(), rectFN.top, rectFN.centerX(), rectFN.centerY(), rectFN.left, rectFN.centerY(), 0.0f, this.color, vec2, vec22, renderPass);
            if (this.flipMirror) {
                vec2.x = 0.5f;
                vec2.y = 1.0f;
                vec22.x = 0.0f;
                vec22.y = 0.5f;
            } else {
                vec2.x = 0.5f;
                vec2.y = 1.0f;
                vec22.x = 1.0f;
                vec22.y = 0.5f;
            }
            SpriteBatch spriteBatchJ5 = renderContext.j();
            float fCenterX2 = rectFN.centerX();
            float f14 = rectFN.top;
            float f15 = rectFN.right;
            spriteBatchJ5.l(renderContext, fCenterX2, f14, f15, f14, f15, rectFN.centerY(), rectFN.centerX(), rectFN.centerY(), 0.0f, this.color, vec2, vec22, renderPass);
            if (this.flipMirror) {
                vec2.x = 0.0f;
                vec2.y = 0.5f;
                vec22.x = 0.5f;
                vec22.y = 1.0f;
            } else {
                vec2.x = 1.0f;
                vec2.y = 0.5f;
                vec22.x = 0.5f;
                vec22.y = 1.0f;
            }
            SpriteBatch spriteBatchJ6 = renderContext.j();
            float f16 = rectFN.left;
            float fCenterY3 = rectFN.centerY();
            float fCenterX3 = rectFN.centerX();
            float fCenterY4 = rectFN.centerY();
            float fCenterX4 = rectFN.centerX();
            float f17 = rectFN.bottom;
            spriteBatchJ6.l(renderContext, f16, fCenterY3, fCenterX3, fCenterY4, fCenterX4, f17, rectFN.left, f17, 0.0f, this.color, vec2, vec22, renderPass);
            if (this.flipMirror) {
                vec2.x = 0.5f;
                vec2.y = 0.5f;
                vec22.x = 0.0f;
                vec22.y = 1.0f;
            } else {
                vec2.x = 0.5f;
                vec2.y = 0.5f;
                vec22.x = 1.0f;
                vec22.y = 1.0f;
            }
            renderContext.j().l(renderContext, rectFN.centerX(), rectFN.centerY(), rectFN.right, rectFN.centerY(), rectFN.right, rectFN.bottom, rectFN.centerX(), rectFN.bottom, 0.0f, this.color, vec2, vec22, renderPass);
        }
    }

    public boolean Z() {
        return this.flipMirror;
    }

    public int a0() {
        return this.I;
    }

    public String b0() {
        return this.H.j();
    }

    public void setColor(int i) {
        this.color = i;
    }

    public void setFlipMirror(boolean z) {
        this.flipMirror = z;
    }

    public void e0(int i) {
        this.I = i;
    }

    public void setTargetImage(String str) {
        this.H.C(str);
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "MirrorEffect";
    }

    @Override // com.daaw.VisualElement
    public void invalidateResources() {
        super.invalidateResources();
        ResourceLoader resourceLoader = this.H;
        if (resourceLoader != null) {
            resourceLoader.p();
        }
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        super.readRotationProps(propertyGroup);
        setTargetImage(propertyGroup.x("TargetImage", "composition:1"));
        String[] strArr = N;
        e0(AbstractC0405Bb1.e(strArr, propertyGroup.getString("mirrorMode", strArr[0])));
        setFlipMirror(propertyGroup.getBool("flipMirror", false));
        setColor(propertyGroup.getInt("color", -1));
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        this.H.q(renderContext, getBounds(renderContext.u.b), 0);
        return super.onLoadResources(renderContext);
    }

    @Override // com.daaw.VisualElement
    public void onPrepareFrame(RenderContext renderContext, int i) {
        this.H.r(renderContext, i);
        super.onPrepareFrame(renderContext, i);
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        ResourceLoader resourceLoader = this.H;
        if (resourceLoader != null) {
            resourceLoader.s(renderContext);
        }
    }

    @Override // com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        this.H.t(renderTarget, glFramebufferBase, mw);
    }

    @Override // com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        super.writeRotationProps(propertyGroup);
        propertyGroup.setName(getString(RString2.title_mirror_effect));
        errorReporter.a(b0());
        propertyGroup.putImage("TargetImage", b0(), "1_appearance", M);
        String[] strArr = N;
        propertyGroup.putEnum("mirrorMode", AbstractC0405Bb1.a(strArr, a0(), strArr[0]), "1_appearance", strArr);
        propertyGroup.putBool("flipMirror", Z(), "1_appearance");
        propertyGroup.V("color", this.color, "1_appearance");
    }
}
