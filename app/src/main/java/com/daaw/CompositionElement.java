package com.daaw;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Hp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class CompositionElement extends ContainerElement implements ProgressCallback {
    public static EventFunc1 U = new EventFunc1();
    public boolean H;
    public GlFramebuffer I;
    public final boolean J;
    public boolean K;
    public List L;
    public float M;
    public float N;
    public float introFadeDuration;
    public float outroFadeDuration;
    public int introFadeColor;
    public int R;
    public Boolean S;
    public StatTextElement T;

    public CompositionElement(boolean z) {
        this.H = false;
        this.L = new ArrayList();
        this.M = 0.0f;
        this.N = 0.0f;
        this.introFadeDuration = 0.0f;
        this.outroFadeDuration = 0.0f;
        this.introFadeColor = -553648128;
        this.R = 0;
        this.S = Boolean.FALSE;
        this.J = z;
        if (z) {
            this.introFadeDuration = 0.0f;
            this.outroFadeDuration = 0.0f;
        }
    }

    public static int i0(String str) {
        String[] strArr = new String[2];
        AbstractC0405Bb1.B(str, 58, strArr);
        if ("composition".equals(strArr[0])) {
            return AbstractC0405Bb1.x(strArr[1], -1);
        }
        return -1;
    }

    public static String o0(int i) {
        return "composition:" + i;
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        StatTextElement statTextElement;
        v0(renderContext.u.a.e());
        prepareFrame(renderContext);
        this.K = true;
        Vec3 vec3I = renderContext.u.b().i();
        if (this.J) {
            super.render(renderContext, glFramebufferBase);
            d0(renderContext, glFramebufferBase);
            if (glFramebufferBase == null && (statTextElement = this.T) != null) {
                statTextElement.render(renderContext, glFramebufferBase);
            }
            q0(renderContext, vec3I);
            return;
        }
        GlFramebuffer glFramebuffer = this.I;
        if (glFramebuffer == null) {
            return;
        }
        renderContext.i(glFramebuffer);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        w0(renderContext);
        d0(renderContext, this.I);
        q0(renderContext, vec3I);
    }

    @Override // com.daaw.VisualElement
    public void F(RenderContext renderContext) {
        if (this.J) {
            super.F(renderContext);
            renderChildren(renderContext);
        } else {
            super.F(renderContext);
            renderChildren(renderContext);
        }
    }

    @Override // com.daaw.VisualElement
    public boolean loadFrom(PropertyGroup propertyGroup, int i) {
        VisualElement appLogoElement;
        super.loadFrom(propertyGroup, i);
        if (propertyGroup instanceof ElementProperties) {
            f0((ElementProperties) propertyGroup);
        }
        if (this.J && !((Boolean) U.invoke(this, Boolean.FALSE)).booleanValue()) {
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= this.children.size()) {
                    appLogoElement = null;
                    break;
                }
                appLogoElement = (VisualElement) this.children.get(i2);
                if (!(appLogoElement instanceof AppLogoElement)) {
                    i2++;
                } else {
                    // 1.2.252 bytecode (com.daaw.Hp.K): both branches leave the loop (jadx lost the breaks).
                    // "getChildAt" is a misnamed remove-at: the logo is taken out and added back at the end.
                    if (i2 != this.children.size() - 1) {
                        getChildAt(i2);
                    } else {
                        z = true;
                    }
                    break;
                }
            }
            if (!z) {
                if (appLogoElement == null) {
                    appLogoElement = new AppLogoElement();
                }
                addChild(appLogoElement);
            }
        }
        return true;
    }

    @Override // com.daaw.VisualElement
    public boolean isVisible() {
        if (super.isVisible()) {
            return !this.K;
        }
        return false;
    }

    @Override // com.daaw.ContainerElement
    public VisualElement Y(int i, String str, String str2) {
        return ElementFactory.create(str, str2, null);
    }

    @Override // com.daaw.ProgressCallback
    public void a(int i) {
        this.L.add(Integer.valueOf(i));
    }

    @Override // com.daaw.VisualElement
    public boolean saveTo(PropertyGroup propertyGroup, int i, ErrorReporter errorReporter) {
        super.saveTo(propertyGroup, i, errorReporter);
        if (!(propertyGroup instanceof ElementProperties)) {
            return true;
        }
        b0((ElementProperties) propertyGroup, errorReporter);
        return true;
    }

    public List g0() {
        return this.L;
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "Composition";
    }

    public GlFramebuffer h0() {
        return this.I;
    }

    public final int j0() {
        return this.introFadeColor;
    }

    public final float k0() {
        return this.introFadeDuration;
    }

    public final float l0() {
        return this.outroFadeDuration;
    }

    public boolean m0() {
        return this.S.booleanValue();
    }

    public boolean n0() {
        return this.J;
    }

    public void p0() {
        this.K = true;
    }

    public final void q0(RenderContext renderContext, Vec3 vec3) {
        if (vec3 == null) {
            return;
        }
        int i = this.introFadeColor;
        if (vec3.y > 14000.0f) {
            float f = this.introFadeDuration;
            float fMin = f > 0.01f ? Math.min(1.0f, (vec3.x / 1000.0f) / f) : 1.0f;
            float f2 = this.outroFadeDuration;
            float fMax = f2 > 0.01f ? Math.max(0.0f, Math.min(1.0f, ((vec3.y - vec3.x) / 1000.0f) / f2)) : 1.0f;
            if (fMin < 1.0f) {
                i = this.introFadeColor;
                this.N = 1.0f - fMin;
            } else if (fMax < 1.0f) {
                i = this.introFadeColor;
                this.N = 1.0f - fMax;
            } else {
                this.N = 0.0f;
            }
        }
        float f3 = (this.M * 0.9f) + (this.N * 0.100000024f);
        this.M = f3;
        if (f3 > 0.01f) {
            renderContext.x(ColorUtils.t(i, (int) (ColorUtils.h(i) * this.M)), new RenderPass(this.R, renderContext.u.c(), (ShaderProgram) null, (Action3) null));
        }
    }

    public final void setIntroFadeColor(int i) {
        this.introFadeColor = i;
    }

    public final void setIntroFadeDuration(float f) {
        this.introFadeDuration = f;
    }

    @Override // com.daaw.ContainerElement, com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        this.R = BlendModes.fromName(propertyGroup.x("introBlendMode", BlendModes.toName(0)), 0);
        setIntroFadeDuration(propertyGroup.getFloat("introFadeDuration", 0.0f));
        setOutroFadeDuration(propertyGroup.getFloat("outroFadeDuration", 0.0f));
        setIntroFadeColor(propertyGroup.getInt("introFadeColor", -553648128));
        setAllowRecursion(propertyGroup.getBool("allowRecursion", false));
    }

    public final void setOutroFadeDuration(float f) {
        this.outroFadeDuration = f;
    }

    public final void setAllowRecursion(boolean z) {
        this.S = Boolean.valueOf(z);
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        if (!this.J) {
            this.H = renderContext.u.a.e();
            try {
                SizeI sizeII = renderContext.I();
                GlFramebuffer glFramebuffer = this.I;
                if (glFramebuffer != null) {
                    glFramebuffer.a();
                }
                GlFramebuffer glFramebufferG = GlFramebuffer.g(sizeII.width, sizeII.height, 9729, 10497, this.H);
                this.I = glFramebufferG;
                if (glFramebufferG != null) {
                    this.I = glFramebufferG.f();
                }
            } catch (Exception e) {
                AbstractC0441Bk1.c(e.getMessage());
            }
        }
        return super.onLoadResources(renderContext);
    }

    public void v0(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        invalidateResources();
    }

    public final void w0(RenderContext renderContext) {
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        renderContext.T(1);
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        GlFramebuffer glFramebuffer = this.I;
        if (glFramebuffer != null) {
            glFramebuffer.a();
        }
        this.I = null;
    }

    @Override // com.daaw.ContainerElement, com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        this.L.clear();
        super.y(renderTarget, glFramebufferBase, this);
        this.K = false;
    }

    @Override // com.daaw.ContainerElement, com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        propertyGroup.setName(getString(RString2.title_composition));
        propertyGroup.putEnum("introBlendMode", BlendModes.toName(this.R), "2_introOutro", BlendModes.toNames(BlendModes.modes));
        propertyGroup.putFloat("introFadeDuration", k0(), "2_introOutro", 0.0f, 10.0f);
        propertyGroup.putFloat("outroFadeDuration", l0(), "2_introOutro", 0.0f, 10.0f);
        propertyGroup.V("introFadeColor", j0(), "2_introOutro");
        propertyGroup.putBool("allowRecursion", this.S.booleanValue(), "misc");
    }

    public CompositionElement() {
        this.H = false;
        this.L = new ArrayList();
        this.M = 0.0f;
        this.N = 0.0f;
        this.introFadeDuration = 0.0f;
        this.outroFadeDuration = 0.0f;
        this.introFadeColor = -553648128;
        this.R = 0;
        this.S = Boolean.FALSE;
        this.J = false;
    }
}
