package com.daaw.avee.comp.Visualizer;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import com.daaw.StatusBarUtils;
import com.daaw.GlTexture;
import com.daaw.EventAction2;
import com.daaw.EventAction3;
import com.daaw.EventAction4;
import com.daaw.EventFunc0;
import com.daaw.EventFunc1;
import com.daaw.EventFunc2;
import com.daaw.EventFunc5;
import com.daaw.Vec2;
import com.daaw.ThemeData;
import com.daaw.ViewportSize;
import com.daaw.FrameStats;
import com.daaw.EventAction0;
import com.daaw.F3;
import com.daaw.G3;
import com.daaw.ErrorReporter;
import com.daaw.Action1;
import com.daaw.InterfaceC7381pY;
import com.daaw.VisualizerHost;
import com.daaw.RenderTarget;
import com.daaw.RootElement;
import com.daaw.Vec3;
import com.daaw.VisualizerRenderer;

/* JADX INFO: loaded from: classes.dex */
public class VisualizerViewCore extends GLSurfaceView {
    public static EventFunc1 F = new EventFunc1();
    public static EventFunc2 G = new EventFunc2();
    public static EventFunc5 H = new EventFunc5();
    public static EventFunc0 I = new EventFunc0();
    public static EventAction2 J = new EventAction2();
    public static EventFunc0 K = new EventFunc0();
    public static EventAction0 L = new EventAction0();
    public static EventAction2 M = new EventAction2();
    public static EventFunc0 N = new EventFunc0();
    public static EventAction4 O = new EventAction4();
    public static EventFunc0 P = new EventFunc0();
    public static EventFunc0 Q = new EventFunc0();
    public static EventAction3 R = new EventAction3();
    public static EventFunc1 S = new EventFunc1();
    public static EventFunc1 T = new EventFunc1();
    public static EventFunc1 U = new EventFunc1();
    public static EventFunc1 V = new EventFunc1();
    public int B;
    public VisualizerRenderer C;
    public int D;
    public VisualizerHost E;

    public class a implements VisualizerHost {
        public a() {
        }

        @Override // com.daaw.VisualizerHost
        public Vec2 a(String str, Vec2 vec2, Vec2 vec22, ViewportSize viewportSize, RenderTarget renderTarget) {
            return (Vec2) VisualizerViewCore.H.invoke(str, vec2, vec22, viewportSize, renderTarget, vec22);
        }

        @Override // com.daaw.VisualizerHost
        public int b() {
            return ((Integer) VisualizerViewCore.Q.invoke(0)).intValue();
        }

        @Override // com.daaw.VisualizerHost
        public void c(InterfaceC7381pY interfaceC7381pY, F3 f3) {
            VisualizerViewCore.J.invoke(interfaceC7381pY, f3);
        }

        @Override // com.daaw.VisualizerHost
        public String d(String str) {
            return (String) VisualizerViewCore.G.invoke(str, VisualizerViewCore.this, str);
        }

        @Override // com.daaw.VisualizerHost
        public boolean e() {
            return ((Boolean) VisualizerViewCore.P.invoke(Boolean.FALSE)).booleanValue();
        }

        @Override // com.daaw.VisualizerHost
        public void f() {
            VisualizerViewCore.L.invoke();
        }

        @Override // com.daaw.VisualizerHost
        public int g() {
            return ((Integer) VisualizerViewCore.U.invoke(VisualizerViewCore.this.getContext(), 3)).intValue();
        }

        @Override // com.daaw.VisualizerHost
        public void h(GlTexture glTexture, boolean z, String str) {
            VisualizerViewCore.R.invoke(glTexture, Boolean.valueOf(z), str);
        }

        @Override // com.daaw.VisualizerHost
        public Vec3 i() {
            return (Vec3) VisualizerViewCore.V.invoke(VisualizerViewCore.this.getContext(), null);
        }

        @Override // com.daaw.VisualizerHost
        public com.daaw.avee.comp.playback.AudioSampleBuffer j(int i) {
            return (com.daaw.avee.comp.playback.AudioSampleBuffer) VisualizerViewCore.F.invoke(Integer.valueOf(i), null);
        }

        @Override // com.daaw.VisualizerHost
        public G3 k() {
            return (G3) VisualizerViewCore.I.invoke(null);
        }

        @Override // com.daaw.VisualizerHost
        public int l() {
            return ((Integer) VisualizerViewCore.T.invoke(VisualizerViewCore.this.getContext(), 0)).intValue();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ ThemeData B;

        public b(ThemeData themeData) {
            this.B = themeData;
        }

        @Override // java.lang.Runnable
        public void run() {
            VisualizerViewCore.this.setThemeElements(this.B);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ RootElement B;

        public c(RootElement rootElement) {
            this.B = rootElement;
        }

        @Override // java.lang.Runnable
        public void run() {
            VisualizerViewCore.this.setThemeElements(this.B);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VisualizerViewCore.this.j();
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ String B;
        public final /* synthetic */ Action1 C;
        public final /* synthetic */ VisualizerViewCore D;

        public e(String str, Action1 action1, VisualizerViewCore visualizerViewCore) {
            this.B = str;
            this.C = action1;
            this.D = visualizerViewCore;
        }

        @Override // java.lang.Runnable
        public void run() {
            VisualizerViewCore.this.setThemeCustomizationData(ThemeData.fromSavedString(this.B));
            Action1 action1 = this.C;
            if (action1 != null) {
                action1.invoke(this.D);
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ int B;
        public final /* synthetic */ int C;

        public f(int i, int i2) {
            this.B = i;
            this.C = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            VisualizerViewCore.this.o(this.B, this.C);
        }
    }

    public VisualizerViewCore(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = 2;
        this.D = 0;
        this.E = new a();
        setEGLContextClientVersion(this.B);
        setEGLConfigChooser(true);
        VisualizerRenderer visualizerRenderer = new VisualizerRenderer(context, context.getResources(), this.E);
        this.C = visualizerRenderer;
        setRenderer(visualizerRenderer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setThemeElements(RootElement rootElement) {
        this.C.h(rootElement);
    }

    public final /* synthetic */ void g(ThemeData themeData, ErrorReporter errorReporter, Action1 action1, VisualizerViewCore visualizerViewCore) {
        this.C.c(themeData, errorReporter);
        if (action1 != null) {
            action1.invoke(visualizerViewCore);
        }
    }

    public FrameStats getFrameStats() {
        return this.C.a();
    }

    public int getFrameTimeMs() {
        return this.C.b();
    }

    public void h(ThemeData themeData, ErrorReporter errorReporter) {
        this.C.c(themeData, errorReporter);
    }

    public void i(final ThemeData themeData, final ErrorReporter errorReporter, final Action1 action1) {
        queueEvent(new Runnable() { // from class: com.daaw.Yf1
            @Override // java.lang.Runnable
            public final void run() {
                VisualizerViewCore.this.g(themeData, errorReporter, action1, VisualizerViewCore.this);
            }
        });
    }

    public final void j() {
        this.C.d();
    }

    public void k() {
        queueEvent(new d());
    }

    public final void l() {
        this.C.e();
    }

    public void m() {
        queueEvent(new Runnable() { // from class: com.daaw.Xf1
            @Override // java.lang.Runnable
            public final void run() {
                VisualizerViewCore.this.l();
            }
        });
    }

    public void n(ThemeData themeData, Action1 action1) {
        queueEvent(new e(themeData.o(), action1, this));
    }

    public final void o(int i, int i2) {
        this.C.i(i, i2);
    }

    public void p(int i, int i2) {
        queueEvent(new f(i, i2));
    }

    public void setThemeCustomizationData(ThemeData themeData) {
        StatusBarUtils.b();
        this.C.f(themeData);
    }

    public void setThemeElementsUiTh(ThemeData themeData) {
        queueEvent(new b(themeData));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setThemeElements(ThemeData themeData) {
        this.C.g(themeData);
    }

    public void setThemeElementsUiTh(RootElement rootElement) {
        queueEvent(new c(rootElement));
    }
}
