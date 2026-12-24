package com.daaw;

import android.content.Context;
import android.content.res.Resources;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import com.daaw.avee.comp.Visualizer.VisualizerViewCore;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public class VisualizerRenderer implements GLSurfaceView.Renderer {
    public final RenderContext renderContext;
    public Context context;
    public VisualizerHost host;
    public RootElement rootElement = null;
    public boolean d = false;
    public long f = System.currentTimeMillis();

    public VisualizerRenderer(Context context, Resources resources, VisualizerHost visualizerHost) {
        this.context = null;
        this.context = context;
        this.host = visualizerHost;
        RenderContext renderContext = new RenderContext(visualizerHost);
        this.renderContext = renderContext;
        renderContext.P(resources);
        d();
    }

    public FrameStats a() {
        return this.renderContext.C();
    }

    public int b() {
        return this.renderContext.D();
    }

    public void c(ThemeData themeData, ErrorReporter errorReporter) {
        RootElement rootElement = this.rootElement;
        if (rootElement != null) {
            rootElement.p0(themeData, errorReporter);
        }
    }

    public void d() {
        ThemeData themeData = (ThemeData) VisualizerViewCore.K.invoke(null);
        if (themeData != null) {
            g(themeData);
        }
    }

    public void e() {
        RootElement rootElement = this.rootElement;
        if (rootElement != null) {
            rootElement.invalidateResources();
        }
    }

    public void f(ThemeData themeData) {
        RootElement rootElement = this.rootElement;
        if (rootElement != null) {
            rootElement.t0(themeData);
        }
    }

    public void g(ThemeData themeData) {
        if (this.rootElement == null) {
            this.rootElement = BuiltinThemes.getInstance().e(0, false, "");
        }
        this.rootElement.t0(themeData);
        RootElement rootElement = this.rootElement;
        if (rootElement != null) {
            rootElement.invalidateResources();
        }
        this.host.f();
    }

    public void h(RootElement rootElement) {
        this.rootElement = rootElement;
        if (rootElement != null) {
            rootElement.invalidateResources();
        }
        this.host.f();
    }

    public void i(int i, int i2) {
        if (i2 <= 0) {
            this.renderContext.U(i);
            return;
        }
        VisualElement visualElementE = this.rootElement.findById(i2);
        if (visualElementE != null) {
            visualElementE.onSelected(i);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        com.southbound.aveecooler.LagWatch.frameStart();
        try {
            drawFrame();
        } finally {
            com.southbound.aveecooler.LagWatch.frameEnd();
        }
    }

    private void drawFrame() {
        if (this.d && this.renderContext.u.z()) {
            RootElement rootElement = this.rootElement;
            C7349pQ c7349pQ = (C7349pQ) VisualizerViewCore.N.invoke(null);
            GLES20.glClearColor(0.1f, 0.1f, 0.1f, 1.0f);
            GLES20.glClear(16640);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            this.renderContext.T(1);
            if (c7349pQ != null) {
                this.renderContext.N(c7349pQ.c, c7349pQ.a, c7349pQ.b);
            } else {
                this.renderContext.N(P2Step.active() ? (P2Step.frame % 3 == 0 ? 16 : 17) : -1, -1, -1);
            }
            VisualizerViewCore.M.invoke(Float.valueOf(this.renderContext.d()), Float.valueOf(this.renderContext.g()));
            if (rootElement != null) {
                rootElement.y(this.renderContext, null, null);
            }
            if (rootElement != null) {
                rootElement.s0(c7349pQ != null, c7349pQ != null && c7349pQ.d, c7349pQ != null ? c7349pQ.e : null);
            }
            if (rootElement != null) {
                rootElement.render(this.renderContext, null);
            }
            this.renderContext.M();
            this.renderContext.i(null);
            if (P2Step.frame >= 0) {
                P2Step.drawn();
            }
            if (rootElement == null || c7349pQ == null || rootElement.l0() == null) {
                return;
            }
            int[] iArrL0 = rootElement.l0();
            VisualizerViewCore.O.invoke(iArrL0, Integer.valueOf(rootElement.n0()), Integer.valueOf(rootElement.m0()), iArrL0);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        AbstractC0441Bk1.c("onSurfaceChanged: " + i + " ; " + i2);
        this.renderContext.Q(com.daaw.avee.a.i(), i, i2);
        RootElement rootElement = this.rootElement;
        if (rootElement != null) {
            rootElement.invalidateResources();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.d = true;
        this.renderContext.R();
        RootElement rootElement = this.rootElement;
        if (rootElement != null) {
            rootElement.invalidateResources();
        }
    }
}
