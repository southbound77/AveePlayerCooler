package com.daaw;

import com.daaw.ResourceLoader;

/* JADX INFO: renamed from: com.daaw.hY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class ColorKeyElement extends VisualElement {
    public ResourceLoader G;
    public G3 H;
    public MeasureBinding I;
    public boolean generatedAlbumArtHintShiftHue;
    public boolean generatedAlbumArtHintNoText;
    public boolean L;

    /* JADX INFO: renamed from: com.daaw.hY$a */
    public class a implements ResourceLoader.b {
        public a() {
        }

        @Override // com.daaw.C9264wF.b
        public void a() {
            ColorKeyElement.this.resetLoadState();
        }
    }

    /* JADX INFO: renamed from: com.daaw.hY$b */
    public class b implements FQ {
        public b() {
        }

        @Override // com.daaw.FQ
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public G3 a(Object _p0) {
        RenderTarget renderTarget = (RenderTarget) _p0;
            if (renderTarget != null) {
                ColorKeyElement.this.H = renderTarget.b().b().k();
            }
            return ColorKeyElement.this.H;
        }
    }

    public ColorKeyElement() {
        super(0, 1.0f, 1.0f);
        this.H = null;
        this.I = new MeasureBinding("TotalTimeAndBeat", 0.5f, 0.5f);
        this.generatedAlbumArtHintShiftHue = false;
        this.generatedAlbumArtHintNoText = false;
        this.L = false;
        setScale(1.0f, 1.0f);
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        super.render(renderContext, glFramebufferBase);
        this.G.u(renderContext, glFramebufferBase);
        a0(renderContext);
    }

    public boolean Y() {
        return this.G.l();
    }

    public void Z(GQ gq, GQ gq2) {
        this.G = new ResourceLoader(new a(), new b(), gq, gq2);
    }

    public abstract void a0(RenderContext renderContext);

    public void b0(int i) {
        this.G.w(i);
        this.generatedAlbumArtHintShiftHue = (i & 1) != 0;
        this.generatedAlbumArtHintNoText = (i & 2) != 0;
        this.L = (i & 4) != 0;
    }

    public void setCustomImage(String str) {
        this.G.C(str);
    }

    public void setGeneratedAlbumArtColor(int i) {
        this.G.D(i);
    }

    public void setKeepAspectRatioAndCropToFit(boolean z) {
        this.G.E(z);
    }

    @Override // com.daaw.VisualElement
    public void invalidateResources() {
        super.invalidateResources();
        ResourceLoader resourceLoader = this.G;
        if (resourceLoader != null) {
            resourceLoader.p();
        }
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        super.readRotationProps(propertyGroup);
        setCustomImage(propertyGroup.x("customImage", null));
        int iS = propertyGroup.getInt("generatedAlbumArtHint", 0);
        this.generatedAlbumArtHintShiftHue = propertyGroup.getBool("generatedAlbumArtHintShiftHue", (iS & 1) != 0);
        this.generatedAlbumArtHintNoText = propertyGroup.getBool("generatedAlbumArtHintNoText", (iS & 2) != 0);
        boolean zO = propertyGroup.getBool("generatedAlbumArtHintForceGen", (iS & 4) != 0);
        this.L = zO;
        b0((this.generatedAlbumArtHintShiftHue ? 1 : 0) | (this.generatedAlbumArtHintNoText ? 2 : 0) | (zO ? 4 : 0));
        setGeneratedAlbumArtColor(propertyGroup.getInt("generatedAlbumArtColor", -1));
        setKeepAspectRatioAndCropToFit(propertyGroup.getBool("keepAspectRatioAndCropToFit", false));
        this.G.z(propertyGroup.getBool("colorKeyEnabled", false));
        this.G.x(propertyGroup.getBool("autoDetectColorKey", true));
        this.G.y(propertyGroup.getInt("colorKey", -16711936));
        this.G.B(propertyGroup.getFloat("transparencyStrength", 1.0f));
        this.G.A(propertyGroup.getFloat("opacityStrength", 1.0f));
        this.I.n(propertyGroup.getGroup("measureAnimationSpeed"), "TotalTimeAndBeat", 0.5f, 0.5f);
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        super.onLoadResources(renderContext);
        this.G.q(renderContext, computeBounds(renderContext.u.b), 0);
        return false;
    }

    @Override // com.daaw.VisualElement
    public void onPrepareFrame(RenderContext renderContext, int i) {
        this.G.r(renderContext, i);
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        ResourceLoader resourceLoader = this.G;
        if (resourceLoader != null) {
            resourceLoader.s(renderContext);
        }
    }

    @Override // com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        this.G.t(renderTarget, glFramebufferBase, mw);
    }

    @Override // com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        super.writeRotationProps(propertyGroup);
        errorReporter.a(this.G.j());
        propertyGroup.putImage("customImage", this.G.j(), "1_image", ResourceLoader.s);
        this.I.o(propertyGroup.putGroup("measureAnimationSpeed", "", "1_image", new String[0]));
        propertyGroup.Z("generatedAlbumArtHint", this.G.g(), "generatedAlbumArt", 0, 7);
        propertyGroup.putBool("generatedAlbumArtHintShiftHue", (this.G.g() & 1) != 0, "generatedAlbumArt");
        propertyGroup.putBool("generatedAlbumArtHintNoText", (this.G.g() & 2) != 0, "generatedAlbumArt");
        propertyGroup.putBool("generatedAlbumArtHintForceGen", (this.G.g() & 4) != 0, "generatedAlbumArt");
        propertyGroup.V("generatedAlbumArtColor", this.G.k(), "generatedAlbumArt");
        propertyGroup.putBool("keepAspectRatioAndCropToFit", this.G.l(), "1_image");
        propertyGroup.putBool("colorKeyEnabled", this.G.h(), "2_ColorKey");
        propertyGroup.putBool("autoDetectColorKey", this.G.i().b, "2_ColorKey");
        propertyGroup.putHighlightColor("colorKey", this.G.i().a, "2_ColorKey");
        propertyGroup.putFloat("transparencyStrength", this.G.i().c, "2_ColorKey", 0.0f, 4.0f);
        propertyGroup.putFloat("opacityStrength", this.G.i().d, "2_ColorKey", 0.0f, 4.0f);
    }
}
