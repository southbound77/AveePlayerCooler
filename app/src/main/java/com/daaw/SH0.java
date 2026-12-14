package com.daaw;

import com.daaw.RenderTarget;

/* JADX INFO: loaded from: classes.dex */
public class SH0 implements RenderTarget.a {
    public ViewportMapper a;
    public VisualizerHost b;

    public SH0(ViewportMapper viewportMapper, VisualizerHost visualizerHost) {
        this.a = viewportMapper;
        this.b = visualizerHost;
    }

    @Override // com.daaw.InterfaceC9336wX.a
    public ViewportMapper a() {
        return this.a;
    }

    @Override // com.daaw.InterfaceC9336wX.a
    public VisualizerHost b() {
        return this.b;
    }

    @Override // com.daaw.InterfaceC9336wX.a
    public GlTextureRegion c() {
        return null;
    }

    @Override // com.daaw.InterfaceC9336wX.a
    public GlTextureRegion d() {
        return null;
    }

    @Override // com.daaw.InterfaceC9336wX.a
    public GlTextureRegion e() {
        return null;
    }

    @Override // com.daaw.InterfaceC9336wX.a
    public GlTextureRegion f() {
        return null;
    }
}
