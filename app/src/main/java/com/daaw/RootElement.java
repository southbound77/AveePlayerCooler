package com.daaw;

import android.opengl.GLES20;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RootElement extends ContainerElement {
    public int H;
    public int I;
    public String J;
    public boolean K;
    public GlFramebuffer[] L;
    public GlFramebuffer M;
    public boolean N;
    public boolean O;
    public int[] P;
    public int Q;
    public int R;
    public int S;

    public RootElement(String str, int i) {
        this.K = false;
        this.L = new GlFramebuffer[1];
        this.M = null;
        this.N = false;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.J = str;
        this.H = i;
        this.I = i;
    }

    private void u0(RenderContext renderContext) {
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        renderContext.T(1);
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        prepareFrame(renderContext);
        GlFramebuffer[] c3477bc1Arr = this.L;
        int i = this.S;
        if (c3477bc1Arr[i % c3477bc1Arr.length] == null) {
            super.render(renderContext, glFramebufferBase);
            d0(renderContext, glFramebufferBase);
        } else {
            r0(renderContext, c3477bc1Arr[i % c3477bc1Arr.length], glFramebufferBase);
            this.S++;
        }
    }

    @Override // com.daaw.VisualElement
    public void F(RenderContext renderContext) {
        super.F(renderContext);
    }

    @Override // com.daaw.ContainerElement
    public void d0(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        q0(renderContext, glFramebufferBase, 0);
    }

    public boolean equals(Object obj) {
        return (obj instanceof RootElement) && this.H == ((RootElement) obj).H;
    }

    @Override // com.daaw.ContainerElement
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public CompositionElement Y(int i, String str, String str2) {
        AbstractC6278lb.d("Composition", str);
        AbstractC6278lb.i(VisualElement.VERSION.equals(str2) || str2.length() == 0);
        return new CompositionElement(i == 0);
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "Root";
    }

    @Override // com.daaw.ContainerElement
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void addChild(VisualElement visualElement) {
        CompositionElement compositionElement = (CompositionElement) visualElement;
        if (this.children.size() == 0) {
            AbstractC6278lb.i(compositionElement.n0());
        }
        super.addChild(compositionElement);
    }

    public int hashCode() {
        return (this.H * 45) + 47;
    }

    public GlFramebuffer i0(RenderContext renderContext, GlFramebuffer glFramebuffer) {
        try {
            SizeI sizeII = renderContext.I();
            glFramebuffer = GlFramebuffer.g(sizeII.width, sizeII.height, 9729, 10497, false);
            return glFramebuffer != null ? glFramebuffer.f() : glFramebuffer;
        } catch (Exception e) {
            AbstractC0441Bk1.c(e.getMessage());
            return glFramebuffer;
        }
    }

    public GlFramebuffer j0(GlFramebuffer glFramebuffer) {
        if (glFramebuffer == null) {
            return null;
        }
        glFramebuffer.a();
        return null;
    }

    public int k0() {
        return this.I;
    }

    public int[] l0() {
        return this.P;
    }

    public int m0() {
        return this.R;
    }

    public int n0() {
        return this.Q;
    }

    public String o0() {
        return this.J;
    }

    public void p0(ThemeData themeData, ErrorReporter errorReporter) {
        if (b0(themeData, errorReporter)) {
            themeData.t(o0());
            themeData.q(k0());
            themeData.s("Root");
        }
    }

    public final void q0(RenderContext renderContext, GlFramebufferBase glFramebufferBase, int i) {
        if (i >= this.children.size()) {
            return;
        }
        CompositionElement compositionElement = (CompositionElement) this.children.get(i);
        Boolean bool = Boolean.FALSE;
        if (compositionElement.isVisible()) {
            compositionElement.p0();
            List listG0 = compositionElement.g0();
            for (int i2 = 0; i2 < listG0.size(); i2++) {
                q0(renderContext, glFramebufferBase, ((Integer) listG0.get(i2)).intValue());
            }
            compositionElement.F(renderContext);
            compositionElement.render(renderContext, glFramebufferBase);
            bool = Boolean.TRUE;
        }
        if (bool.booleanValue() || compositionElement.m0()) {
            renderContext.S(i, compositionElement.h0());
        }
    }

    public void r0(RenderContext renderContext, GlFramebuffer glFramebuffer, GlFramebufferBase glFramebufferBase) {
        super.render(renderContext, glFramebuffer);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        u0(renderContext);
        d0(renderContext, glFramebuffer);
        if (this.O) {
            int[][] iArr = {this.P};
            renderContext.i(glFramebuffer);
            this.P = ColorUtils.i(0, 0, glFramebuffer.getWidth(), glFramebuffer.getHeight(), iArr);
            this.Q = glFramebuffer.getWidth();
            this.R = glFramebuffer.getHeight();
        }
        GlFramebuffer glFramebuffer2 = this.M;
        if (glFramebuffer2 == null) {
            super.render(renderContext, glFramebufferBase);
            if (this.N) {
                renderContext.w(-1, new GlTextureRegion(glFramebuffer.b(), false), getBlendMode());
            }
            GLES20.glFinish();
            renderContext.O(glFramebuffer.b());
            return;
        }
        renderContext.i(glFramebuffer2);
        renderContext.e(0);
        renderContext.p(renderContext.u.y());
        renderContext.u.y().s("resolutionW", glFramebuffer.b().getWidth() * 1.0f);
        renderContext.u.y().s("resolutionH", glFramebuffer.b().getHeight() * 1.0f);
        glFramebuffer.b().c();
        renderContext.u.x().e(renderContext.u.y(), "Position");
        super.render(renderContext, this.M);
        if (this.N) {
            renderContext.w(-1, new GlTextureRegion(glFramebuffer.b(), false), getBlendMode());
        }
        GLES20.glFinish();
        renderContext.O(this.M.b());
    }

    public void s0(boolean z, boolean z2, int[] iArr) {
        this.O = z2;
        if (z2) {
            this.P = iArr;
        } else {
            this.P = null;
        }
        if (this.K == z) {
            return;
        }
        this.K = z;
        invalidateResources();
    }

    public void t0(ThemeData themeData) {
        if (themeData == null) {
            return;
        }
        this.I = themeData.h();
        f0(themeData);
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        int i = 0;
        if (this.K) {
            while (true) {
                GlFramebuffer[] c3477bc1Arr = this.L;
                if (i >= c3477bc1Arr.length) {
                    break;
                }
                c3477bc1Arr[i] = j0(c3477bc1Arr[i]);
                GlFramebuffer[] c3477bc1Arr2 = this.L;
                c3477bc1Arr2[i] = i0(renderContext, c3477bc1Arr2[i]);
                i++;
            }
            this.M = j0(this.M);
        } else {
            while (true) {
                GlFramebuffer[] c3477bc1Arr3 = this.L;
                if (i >= c3477bc1Arr3.length) {
                    break;
                }
                c3477bc1Arr3[i] = j0(c3477bc1Arr3[i]);
                i++;
            }
            this.M = j0(this.M);
        }
        return super.onLoadResources(renderContext);
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        int i = 0;
        while (true) {
            GlFramebuffer[] c3477bc1Arr = this.L;
            if (i >= c3477bc1Arr.length) {
                this.M = j0(this.M);
                return;
            } else {
                c3477bc1Arr[i] = j0(c3477bc1Arr[i]);
                i++;
            }
        }
    }

    public RootElement() {
        this.J = "10";
        this.K = false;
        this.L = new GlFramebuffer[1];
        this.M = null;
        this.N = false;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
    }
}
