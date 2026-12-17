package com.daaw;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.opengl.GLES20;
import com.daaw.ResourceLoader;
import com.daaw.RenderContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.daaw.Zu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class CustomShaderElement extends VisualElement {
    public static final String[] Q = {"composition:0"};
    public GlShader G;
    public boolean H;
    public String shaderFragment;
    public String shaderVertex;
    public VariablesGroup K;
    public ResourceLoader L;
    public LinkedHashMap M;
    public final Matrix4 N;
    public G3 O;
    public Action3 P;

    /* JADX INFO: renamed from: com.daaw.Zu$a */
    public class a implements Action3 {
        public a() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, CustomShaderElement.this.N.a());
            ViewportMapper viewportMapperA = renderContext.b().a();
            Map mapC = CustomShaderElement.this.K.c();
            CustomShaderElement.this.M.clear();
            int i = 1;
            for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) mapC.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof ValueCurve) {
                    glShader.s(str, ((ValueCurve) value).i(viewportMapperA));
                }
                if (value instanceof Boolean) {
                    glShader.s(str, ((Boolean) value).booleanValue() ? 1.0f : 0.0f);
                } else if ((value instanceof ResourceLoader) && !str.equals("u_texture")) {
                    CustomShaderElement.this.M.put(str, (ResourceLoader) value);
                    glShader.x(str, i);
                    i++;
                }
            }
        }
    }

    public CustomShaderElement() {
        super(4, 1.0f, 1.0f);
        this.K = new VariablesGroup();
        this.M = new LinkedHashMap();
        this.N = new Matrix4();
        this.O = null;
        this.P = new a();
        d0();
        setBlendMode(4);
        setScale(1.0f, 1.0f);
        this.L = b0();
    }

    private void h0(RenderContext renderContext) {
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        renderContext.T(1);
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        TextureRegion[] iwArrF0 = f0(renderContext, glFramebufferBase);
        if (iwArrF0 == null) {
            super.render(renderContext, glFramebufferBase);
            return;
        }
        prepareFrame(renderContext);
        RectF rectFN = computeBounds(renderContext.b().a());
        applyRotation(renderContext, this.N, rectFN.centerX(), rectFN.centerY(), getCurrentRotation(renderContext.b().a()));
        h0(renderContext);
        super.render(renderContext, glFramebufferBase);
        RenderContext.c cVar = renderContext.u;
        GlShader glShader = this.G;
        if (glShader == null || this.H) {
            this.H = false;
            this.G = cVar.E(glShader);
            this.G = cVar.B(this.shaderVertex, this.shaderFragment);
        }
        renderContext.v(rectFN.left, rectFN.top, -1, Vec2.s(), Vec2.q(), new RenderPass(getBlendMode(), iwArrF0, cVar.i(this.G), this.P));
    }

    public final ResourceLoader b0() {
        return new ResourceLoader(new ResourceLoader.b() { // from class: com.daaw.Xu
            @Override // com.daaw.C9264wF.b
            public final void a() {
                CustomShaderElement.this.resetLoadState();
            }
        }, new FQ() { // from class: com.daaw.Yu
            @Override // com.daaw.FQ
            public final Object a(Object obj) {
                return CustomShaderElement.this.e0((RenderTarget) obj);
            }
        }, null, null);
    }

    public String c0() {
        return this.L.j();
    }

    public void d0() {
        Context contextI = com.daaw.avee.a.i();
        if (contextI == null) {
            return;
        }
        Resources resources = contextI.getResources();
        this.shaderVertex = AbstractC0934Gb1.q(resources, RRaw.buffer_rgb_split_vert);
        this.shaderFragment = AbstractC0934Gb1.q(resources, RRaw.buffer_rgb_split_frag);
    }

    public final /* synthetic */ G3 e0(RenderTarget renderTarget) {
        if (renderTarget != null) {
            this.O = renderTarget.b().b().k();
        }
        return this.O;
    }

    public TextureRegion[] f0(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        this.L.u(renderContext, glFramebufferBase);
        ArrayList arrayList = new ArrayList();
        TextureRegion iwM = this.L.m(renderContext);
        if (iwM == null) {
            return null;
        }
        arrayList.add(iwM);
        Iterator it = this.M.values().iterator();
        while (it.hasNext()) {
            TextureRegion iwM2 = ((ResourceLoader) it.next()).m(renderContext);
            if (iwM2 == null) {
                return null;
            }
            arrayList.add(iwM2);
        }
        while (arrayList.size() < 2) {
            arrayList.add(null);
        }
        return (TextureRegion[]) arrayList.toArray(new TextureRegion[0]);
    }

    public void setTargetImage(String str) {
        this.L.C(str);
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "CustomShader";
    }

    @Override // com.daaw.VisualElement
    public void invalidateResources() {
        super.invalidateResources();
        ResourceLoader resourceLoader = this.L;
        if (resourceLoader != null) {
            resourceLoader.p();
        }
        Iterator it = this.M.values().iterator();
        while (it.hasNext()) {
            ((ResourceLoader) it.next()).p();
        }
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        super.readRotationProps(propertyGroup);
        setTargetImage(propertyGroup.x("TargetImage", "composition:1"));
        this.shaderVertex = propertyGroup.x("shaderVertex", this.shaderVertex);
        this.shaderFragment = propertyGroup.x("shaderFragment", this.shaderFragment);
        this.K.readProperties(propertyGroup);
        this.H = true;
    }

    @Override // com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        super.onLoadResources(renderContext);
        RectF rectFQ = getBounds(renderContext.u.b);
        this.L.q(renderContext, rectFQ, 0);
        Iterator it = this.M.values().iterator();
        while (it.hasNext()) {
            ((ResourceLoader) it.next()).q(renderContext, rectFQ, 0);
        }
        return false;
    }

    @Override // com.daaw.VisualElement
    public void onPrepareFrame(RenderContext renderContext, int i) {
        super.onPrepareFrame(renderContext, i);
        this.L.r(renderContext, i);
        Iterator it = this.M.values().iterator();
        while (it.hasNext()) {
            ((ResourceLoader) it.next()).r(renderContext, i);
        }
    }

    @Override // com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        ResourceLoader resourceLoader = this.L;
        if (resourceLoader != null) {
            resourceLoader.s(renderContext);
        }
        Iterator it = this.M.values().iterator();
        while (it.hasNext()) {
            ((ResourceLoader) it.next()).s(renderContext);
        }
    }

    @Override // com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        this.L.t(renderTarget, glFramebufferBase, mw);
        Iterator it = this.M.values().iterator();
        while (it.hasNext()) {
            ((ResourceLoader) it.next()).t(renderTarget, glFramebufferBase, mw);
        }
    }

    @Override // com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        super.writeRotationProps(propertyGroup);
        propertyGroup.setName(getTypeName());
        errorReporter.a(c0());
        propertyGroup.putImage("TargetImage", c0(), "1_appearance", Q);
        propertyGroup.putEditableText("shaderFragment", this.shaderFragment, "shader");
        propertyGroup.putEditableText("shaderVertex", this.shaderVertex, "shader");
        this.K.q(propertyGroup);
    }
}
