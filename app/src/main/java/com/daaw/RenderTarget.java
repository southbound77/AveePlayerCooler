package com.daaw;

/* JADX INFO: renamed from: com.daaw.wX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface RenderTarget {

    /* JADX INFO: renamed from: com.daaw.wX$a */
    public interface a {
        ViewportMapper a();

        VisualizerHost b();

        GlTextureRegion c();

        GlTextureRegion d();

        GlTextureRegion e();

        GlTextureRegion f();
    }

    int a();

    a b();

    boolean c();

    float d();

    void e(int i);

    int f();

    float g();

    boolean h();

    void i(GlFramebufferBase glFramebufferBase);

    QuadDrawer j();
}
