package com.daaw;

import android.graphics.RectF;
import android.net.Uri;
import com.daaw.ResourceLoader;

/* JADX INFO: renamed from: com.daaw.be0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class AppLogoElement extends TextElement {
    public static EventFunc1 Y = new EventFunc1();
    public ResourceLoader R;
    public G3 Q = new G3(Uri.EMPTY, "internalres:anim128_g_m10_15", "");
    public int S = 0;
    public float T = 0.0f;
    public float[] U = new float[4];
    public float V = 0.0f;
    public final float W = 2.4f;
    public final int X = 26;

    /* JADX INFO: renamed from: com.daaw.be0$a */
    public class a implements ResourceLoader.b {
        public a() {
        }

        @Override // com.daaw.C9264wF.b
        public void a() {
            AppLogoElement.this.resetLoadState();
        }
    }

    /* JADX INFO: renamed from: com.daaw.be0$b */
    public class b implements FQ {
        public b() {
        }

        @Override // com.daaw.FQ
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public G3 a(Object _p0) {
        RenderTarget renderTarget = (RenderTarget) _p0;
            return AppLogoElement.this.Q;
        }
    }

    public AppLogoElement() {
        ResourceLoader resourceLoader = new ResourceLoader(new a(), new b(), null, null);
        this.R = resourceLoader;
        resourceLoader.z(true);
        setColor(-1869574000);
        setBlendMode(4);
        setFontSize(26);
        setTypeFace("internal_3");
        setText("{MarkedArtistAndTitle}");
        setPosition(0.0f, 1.0f);
        setAlignment(0.0f, 1.2f);
        P(true, false);
    }

    @Override // com.daaw.TextElement, com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        super.render(renderContext, glFramebufferBase);
        this.R.u(renderContext, glFramebufferBase);
    }

    @Override // com.daaw.VisualElement
    public void setAlignment(Vec2 vec2) {
        super.setAlignment(vec2);
    }

    @Override // com.daaw.VisualElement
    public void setPosition(Vec2 vec2) {
        super.setPosition(vec2);
    }

    @Override // com.daaw.VisualElement
    public boolean isVisible() {
        return super.isVisible();
    }

    @Override // com.daaw.TextElement
    public Vec2 Z(RectF rectF) {
        float fA = AbstractC3938dF.a(0.0f, this.T, 0.0f, 1.0f, 1.0f);
        float fHeight = rectF.height() * 0.0f;
        return new Vec2((-fHeight) + (((rectF.height() * 1.05f * 2.4f) + (rectF.height() * 0.15f * 2.4f) + fHeight) * ((fA * 0.5f) + 0.5f)), rectF.height() * (-0.16f) * 2.4f);
    }

    @Override // com.daaw.TextElement
    public void e0(RenderContext renderContext, RectF rectF) {
        super.e0(renderContext, rectF);
        if (renderContext.J() == 1) {
            l0();
        } else if (renderContext.J() == 2) {
            k0();
        }
        if (this.V > 3.5f) {
            k0();
        }
        int i = this.S;
        if (i == 0) {
            n0(0);
            this.T = 0.0f;
            this.V = 0.0f;
            return;
        }
        if (i == 1) {
            float fD = this.T + (renderContext.d() * 1.25f);
            this.T = fD;
            if (fD >= 0.999f) {
                this.T = 0.999f;
                this.S = 2;
            }
            Math.max(0.0f, (this.T - 0.5f) * 2.0f);
            float fA = AbstractC3938dF.a(0.0f, this.T, 0.0f, 1.0f, 1.0f);
            float[] fArr = this.U;
            n0(ColorUtils.f(new float[]{fArr[0] * fA, fArr[1] * fA, fArr[2] * fA, fArr[3] * fA}));
        } else if (i == 2) {
            this.V += renderContext.d();
            float[] fArr2 = this.U;
            n0(ColorUtils.f(new float[]{fArr2[0], fArr2[1], fArr2[2], fArr2[3]}));
            this.T = 0.999f;
        } else if (i == 3) {
            float fD2 = this.T - (renderContext.d() * 1.25f);
            this.T = fD2;
            if (fD2 <= 0.0f) {
                this.T = 0.0f;
                this.S = 0;
            }
            float fA2 = AbstractC3938dF.a(0.0f, Math.max(0.0f, (this.T - 0.25f) * 1.3333334f), 0.0f, 1.0f, 1.0f);
            float[] fArr3 = this.U;
            n0(ColorUtils.f(new float[]{fArr3[0] * fA2, fArr3[1] * fA2, fArr3[2] * fA2, fArr3[3] * fA2}));
        }
        TextureRegion iwM = this.R.m(renderContext);
        if (iwM == null) {
            return;
        }
        TextureRegion iwC = iwM.c(this.T);
        float fHeight = rectF.height() * 2.4f;
        renderContext.u.p().o(renderContext, rectF.left + (rectF.height() * 0.15f * 2.4f), rectF.bottom - fHeight, 0.0f, fHeight, fHeight, -1, Vec2.s(), Vec2.q(), new RenderPass(getBlendMode(), iwC, (ShaderProgram) null, (Action3) null), false);
    }

    @Override // com.daaw.TextElement
    public void setColor(int i) {
        super.setColor(i);
        ColorUtils.n(this.U, i);
    }

    @Override // com.daaw.TextElement, com.daaw.VisualElement
    public String getTypeName() {
        return "AppLogo";
    }

    @Override // com.daaw.TextElement
    public void setFontSize(int i) {
        super.setFontSize(i);
    }

    public void k0() {
        if (this.S == 0) {
            return;
        }
        this.S = 3;
    }

    @Override // com.daaw.VisualElement
    public void invalidateResources() {
        super.invalidateResources();
        ResourceLoader resourceLoader = this.R;
        if (resourceLoader != null) {
            resourceLoader.p();
        }
    }

    public void l0() {
        if (this.S == 2) {
            return;
        }
        this.S = 1;
    }

    public void n0(int i) {
        super.setColor(i);
    }

    @Override // com.daaw.TextElement, com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.c0(propertyGroup);
        setVisible(propertyGroup.getBool("visible", true));
        setColor(propertyGroup.getInt("color", -1869574000));
        P(true, false);
        if (((Boolean) Y.invoke(this, Boolean.FALSE)).booleanValue()) {
            return;
        }
        a0(0.56f, 0.56f);
        b0(26);
        setPosition(0.0f, 1.0f);
        setAlignment(0.0f, 1.2f);
    }

    @Override // com.daaw.TextElement, com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        super.onLoadResources(renderContext);
        this.R.q(renderContext, getBounds(renderContext.u.b), 0);
        return false;
    }

    @Override // com.daaw.VisualElement
    public void onPrepareFrame(RenderContext renderContext, int i) {
        this.R.r(renderContext, i);
    }

    @Override // com.daaw.TextElement, com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        ResourceLoader resourceLoader = this.R;
        if (resourceLoader != null) {
            resourceLoader.s(renderContext);
        }
    }

    @Override // com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        this.R.t(renderTarget, glFramebufferBase, mw);
    }

    @Override // com.daaw.TextElement, com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.d0(propertyGroup);
        propertyGroup.setName(getString(RString2.title_app_logo));
        propertyGroup.putBool("visible", this.visible, "0_general");
        propertyGroup.v0("visible", "pb", "AppLogo");
        propertyGroup.V("color", ColorUtils.f(this.U), "0_general");
        if (((Boolean) Y.invoke(this, Boolean.FALSE)).booleanValue()) {
            return;
        }
        propertyGroup.remove("position");
    }
}
