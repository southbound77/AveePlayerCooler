package com.daaw;

/* JADX INFO: renamed from: com.daaw.Ub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class AudioProviderElement extends VisualElement {
    public AudioSampleSource G;

    public AudioProviderElement() {
        super(0, 0.5f, 0.5f);
        this.G = null;
        Y(null);
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        super.render(renderContext, glFramebufferBase);
    }

    public void Y(AudioSampleSource audioSampleSource) {
        this.G = audioSampleSource;
    }

    /** "Spectrum" in 1.2; only Vizee's extra part starts with another */
    protected String defaultSource() {
        return "Spectrum";
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "AudioProvider";
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        AudioSampleSource audioSampleSourceA = AudioSourceFactory.create(propertyGroup.getGroup("sampleProvider").getObjType(defaultSource()), this.G);
        this.G = audioSampleSourceA;
        if (audioSampleSourceA != null) {
            audioSampleSourceA.readProperties(propertyGroup);
        }
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        return super.onLoadResources(renderContext);
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
    }

    @Override // com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        AudioSampleSource audioSampleSource = this.G;
        if (audioSampleSource != null) {
            audioSampleSource.p(renderTarget, renderTarget.b().b());
            renderTarget.b().a().p(P2Step.beat(this.G.c()));
            renderTarget.b().a().q(this.G.j());
            android.util.Log.i("P2BEAT", android.os.SystemClock.elapsedRealtime() + " " + (P2Step.frame >= 0 ? "f" + P2Step.frame : AveeAudio.positionMs()) + " " + this.G.c() + " " + renderTarget.d());
        }
        renderTarget.b().a().a(this.G);
    }

    @Override // com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        propertyGroup.setName(getString(RString2.title_audio_data_provider));
        propertyGroup.putGroup("sampleProvider", AudioSourceFactory.b(this.G, defaultSource()), "0_general", AudioSourceFactory.offered(this.G));
        AudioSampleSource audioSampleSource = this.G;
        if (audioSampleSource != null) {
            audioSampleSource.q(propertyGroup);
        }
    }
}
