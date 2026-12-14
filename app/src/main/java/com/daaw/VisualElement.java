package com.daaw;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.daaw.uF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class VisualElement {
    public static String VERSION = "10";
    public static final String[] ANCHOR_NAMES = {"Na", "Start", "Center", "End"};
    public static ShapePath highlightShape = new DefaultShapePath();
    public static BarsBarStyle highlightColor = (BarsBarStyle) new BarsBarStyle().u(-1, -1, -1);
    public int defaultBlendMode;
    public float defaultScaleX;
    public float defaultScaleY;
    public int id;
    public ContainerElement parent;
    public boolean u;
    public String defaultMeasureSource = "Nothing";
    public String customName = "";
    public boolean resourcesLoaded = false;
    public int blendMode = 0;
    public int frameCount = 0;
    public boolean visible = true;
    public MeasureBinding rotationMeasure = MeasureBinding.a();
    public float rotation = 0.0f;
    public MeasureBinding positionMeasure = MeasureBinding.a();
    public int anchorX = 0;
    public int anchorY = 0;
    public float posX = 0.5f;
    public float posY = 0.5f;
    public float alignX = 0.5f;
    public float alignY = 0.5f;
    public boolean v = false;
    public boolean w = false;
    public float scaleX = 0.5f;
    public float scaleY = 0.5f;
    public MeasureBinding scaleMeasure = MeasureBinding.a();
    public boolean scaleIsUniform = false;
    public float highlightTime = Float.MAX_VALUE;

    /* JADX INFO: renamed from: com.daaw.uF$a */
    public static class IdGenerator {
        public static int nextId = 1;

        public static int next() {
            int i = nextId;
            nextId = i + 1;
            return i;
        }
    }

    public VisualElement(int i, float f, float f2) {
        this.id = -1;
        this.id = defaultBlendMode.a();
        this.defaultBlendMode = i;
        this.defaultScaleX = f;
        this.defaultScaleY = f2;
    }

    public static void rotatePointAround(PointF pointF, float f, float f2, PointF pointF2, float f3) {
        double d = f3;
        pointF.x = (float) ((((double) f) + (((double) (pointF2.x - f)) * Math.cos(d))) - (((double) (pointF2.y - f2)) * Math.sin(d)));
        pointF.y = (float) (((double) f2) + (((double) (pointF2.x - f)) * Math.sin(d)) + (((double) (pointF2.y - f2)) * Math.cos(d)));
    }

    public static void rotatePoint(PointF pointF, PointF pointF2, float f) {
        double d = f;
        pointF.x = (float) ((((double) pointF2.x) * Math.cos(d)) - (((double) pointF2.y) * Math.sin(d)));
        pointF.y = (float) ((((double) pointF2.x) * Math.sin(d)) + (((double) pointF2.y) * Math.cos(d)));
    }

    public static RectF computeRectBetween(ViewportMapper viewportMapper, ValueCurve valueCurve, ValueCurve valueCurve2) {
        Vec2 vec2 = new Vec2(0.0f, 0.0f);
        valueCurve.j(viewportMapper, vec2);
        float fK = viewportMapper.k(0.5f, true) - viewportMapper.k(vec2.x, true);
        float fL = viewportMapper.l(0.5f, true) - viewportMapper.l(vec2.y, true);
        valueCurve2.j(viewportMapper, vec2);
        float f = viewportMapper.f(vec2.x, false);
        float fG = viewportMapper.g(vec2.y, false);
        float fC = fK - viewportMapper.c(0.5f, false, f, fG);
        float fD = fL - viewportMapper.d(0.5f, false, f, fG);
        return new RectF(fC, fD, f + fC, fG + fD);
    }

    public void writeRotationProps(PropertyGroup propertyGroup) {
        propertyGroup.putFloat("rotation", this.rotation * 360.0f, "0_general", 0.0f, 300.0f);
        this.rotationMeasure.o(propertyGroup.putGroup("measureRot", "", "0_general", new String[0]));
    }

    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        prepareFrame(renderContext);
        renderContext.i(glFramebufferBase);
        renderContext.e(this.blendMode);
    }

    public void prepareFrame(RenderContext renderContext) {
        if (!this.resourcesLoaded) {
            onLoadResources(renderContext);
            renderContext.n();
        }
        this.resourcesLoaded = true;
        if (this.frameCount == 0) {
            renderContext.l();
        }
        onPrepareFrame(renderContext, this.frameCount);
        this.frameCount++;
    }

    public void drawSelectionHighlight(RenderContext renderContext) {
        float f = this.highlightTime / 1.0f;
        if (f > 1.0f) {
            return;
        }
        RectF rectFN = computeBounds(renderContext.u.b);
        this.highlightTime += renderContext.d();
        float f2 = 1.0f - f;
        highlightColor.t(ColorUtils.e(f2, f2, f2, f2));
        BarsElement.Z(renderContext, 0, rectFN, 8, 2.5f, highlightColor, highlightShape);
    }

    public void E(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        prepareFrame(renderContext);
    }

    public void F(RenderContext renderContext) {
        prepareFrame(renderContext);
    }

    public void bindRenderTarget(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase) {
        renderTarget.i(glFramebufferBase);
        renderTarget.e(this.blendMode);
    }

    public void setBlendMode(int i) {
        this.blendMode = i;
    }

    public boolean loadFrom(PropertyGroup propertyGroup, int i) {
        if (propertyGroup == null) {
            return false;
        }
        readProperties(propertyGroup);
        return true;
    }

    public void setAlignment(float f, float f2) {
        this.alignX = f;
        this.alignY = f2;
    }

    public void setAlignment(Vec2 vec2) {
        this.alignX = vec2.x;
        this.alignY = vec2.y;
    }

    public void setPosition(float f, float f2) {
        this.posX = f;
        this.posY = f2;
    }

    public void setPosition(Vec2 vec2) {
        this.posX = vec2.x;
        this.posY = vec2.y;
    }

    public void P(boolean z, boolean z2) {
        this.u = z;
        this.v = z2;
    }

    public void setRotation(float f) {
        this.rotation = f;
    }

    public void setScale(float f, float f2) {
        this.scaleX = f;
        this.scaleY = f2;
    }

    public void setScale(Vec2 vec2) {
        this.scaleX = vec2.x;
        this.scaleY = vec2.y;
    }

    public void setScaleIsUniform(boolean z) {
        this.scaleIsUniform = z;
    }

    public void onSelected(int i) {
        startHighlight();
    }

    public void setVisible(boolean z) {
        this.visible = z;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void startHighlight() {
        this.highlightTime = 0.0f;
    }

    public void applyRotation(RenderContext renderContext, Matrix4 matrix4, float f, float f2, float f3) {
        applyRotation(renderContext, matrix4, f, f2, f3, -10.0f);
    }

    public void applyRotation(RenderContext renderContext, Matrix4 matrix4, float f, float f2, float f3, float f4) {
        Matrix4 matrix42 = renderContext.A;
        matrix42.setIdentity();
        matrix42.rotateZ(f3 * 360.0f);
        renderContext.C.setIdentity();
        renderContext.C.translate(-f, -f2, f4);
        renderContext.B.multiply(matrix42, renderContext.C);
        matrix42.setIdentity();
        matrix42.translate(f, f2, 0.0f);
        renderContext.C.multiply(matrix42, renderContext.B);
        renderContext.r(matrix4, renderContext.C);
    }

    public void release() {
        release(null);
    }

    public VisualElement findById(int i) {
        if (this.id == i) {
            return this;
        }
        return null;
    }

    public int getBlendMode() {
        return this.blendMode;
    }

    public boolean saveTo(PropertyGroup propertyGroup, int i, ErrorReporter errorReporter) {
        if (propertyGroup == null) {
            return false;
        }
        propertyGroup.setObjType(getTypeName());
        propertyGroup.setVersion(getVersion());
        writeProperties(propertyGroup, errorReporter);
        return true;
    }

    public abstract String getTypeName();

    public String getVersion() {
        return VERSION;
    }

    public String getString(int i) {
        Context contextI = com.daaw.avee.a.i();
        return contextI == null ? "" : contextI.getString(i);
    }

    public void release(RenderContext renderContext) {
        onRelease(renderContext);
        resetLoadState();
    }

    public void invalidateResources() {
        this.resourcesLoaded = false;
        this.frameCount = 0;
    }

    public void resetLoadState() {
        this.resourcesLoaded = false;
        this.frameCount = 0;
    }

    public RectF computeBounds(ViewportMapper viewportMapper) {
        Vec2 vec2L = this.positionMeasure.l(viewportMapper);
        float fI = viewportMapper.i(this.anchorX) + viewportMapper.k(this.posX, this.anchorX != 0 || this.u) + viewportMapper.k(vec2L.x, true);
        float fJ = viewportMapper.j(this.anchorY) + viewportMapper.l(this.posY, this.anchorY != 0 || this.v) + viewportMapper.l(vec2L.y, true);
        Vec2 vec2L2 = this.scaleMeasure.l(viewportMapper);
        float f = viewportMapper.f(this.scaleX + vec2L2.x, this.scaleIsUniform);
        float fG = viewportMapper.g(this.scaleY + vec2L2.y, this.scaleIsUniform);
        float fC = fI - viewportMapper.c(this.alignX, false, f, fG);
        float fD = fJ - viewportMapper.d(this.alignY, false, f, fG);
        return new RectF(fC, fD, f + fC, fG + fD);
    }

    public RectF computeBoundsWithSize(ViewportMapper viewportMapper, SizeI sizeI) {
        Vec2 vec2L = this.positionMeasure.l(viewportMapper);
        float fI = viewportMapper.i(this.anchorX) + viewportMapper.k(this.posX, this.anchorX != 0 || this.u) + viewportMapper.k(vec2L.x, true);
        float fJ = viewportMapper.j(this.anchorY) + viewportMapper.l(this.posY, this.anchorY != 0 || this.v) + viewportMapper.l(vec2L.y, true);
        this.scaleMeasure.l(viewportMapper);
        float f = sizeI.width;
        float f2 = sizeI.height;
        float fC = fI - viewportMapper.c(this.alignX, this.w, f, f2);
        float fD = fJ - viewportMapper.d(this.alignY, this.w, f, f2);
        return new RectF(fC, fD, f + fC, f2 + fD);
    }

    public RectF computeCenteredBounds(ViewportMapper viewportMapper) {
        Vec2 vec2L = this.positionMeasure.l(viewportMapper);
        float fI = viewportMapper.i(this.anchorX) + viewportMapper.k(this.posX, this.anchorX != 0 || this.u) + viewportMapper.k(vec2L.x, true);
        float fJ = viewportMapper.j(this.anchorY) + viewportMapper.l(this.posY, this.anchorY != 0 || this.v) + viewportMapper.l(vec2L.y, true);
        Vec2 vec2L2 = this.scaleMeasure.l(viewportMapper);
        float f = viewportMapper.f(this.scaleX + vec2L2.x, this.scaleIsUniform);
        float fG = viewportMapper.g(this.scaleY + vec2L2.y, this.scaleIsUniform);
        float fC = fI - viewportMapper.c(0.5f, false, f, fG);
        float fD = fJ - viewportMapper.d(0.5f, false, f, fG);
        return new RectF(fC, fD, f + fC, fG + fD);
    }

    public RectF getBounds(ViewportMapper viewportMapper) {
        return computeBounds(viewportMapper);
    }

    public float getCurrentRotation(ViewportMapper viewportMapper) {
        return (this.rotation + this.rotationMeasure.i(viewportMapper)) % 1.0f;
    }

    public void readProperties(PropertyGroup propertyGroup) {
        this.customName = propertyGroup.getTagValue();
        setVisible(propertyGroup.getBool("visible", true));
        setBlendMode(BlendModes.fromName(propertyGroup.getGroup("blendMode").getObjType(BlendModes.toName(this.defaultBlendMode)), this.defaultBlendMode));
        setPosition(propertyGroup.getVec2("position", new Vec2(0.5f, 0.5f)));
        String[] strArr = AnchorModes.a;
        this.anchorX = propertyGroup.getEnumIndex("anchorX", strArr, 0);
        this.anchorY = propertyGroup.getEnumIndex("anchorY", strArr, 0);
        this.positionMeasure.n(propertyGroup.getGroup("MeasurePos"), this.defaultMeasureSource, 0.5f, 0.5f);
        setAlignment(propertyGroup.getVec2("alignmentPosition", new Vec2(0.5f, 0.5f)));
        setScaleIsUniform(propertyGroup.getBool("scaleIsUniform", false));
        setScale(propertyGroup.getVec2("scale", new Vec2(this.defaultScaleX, this.defaultScaleY)));
        this.scaleMeasure.n(propertyGroup.getGroup("measureScale"), "Nothing", 0.5f, 0.5f);
    }

    public void readRotationProps(PropertyGroup propertyGroup) {
        setRotation(propertyGroup.getFloat("rotation", 0.0f) / 360.0f);
        this.rotationMeasure.n(propertyGroup.getGroup("measureRot"), "Nothing", 0.5f, 0.5f);
    }

    public boolean onLoadResources(RenderContext renderContext) {
        return true;
    }

    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        propertyGroup.X("_id", this.id, "");
        propertyGroup.setTag(this.customName);
        propertyGroup.putBool("visible", this.visible, "0_general");
        propertyGroup.putGroup("blendMode", BlendModes.toName(this.blendMode), "0_general", BlendModes.modeNames);
        propertyGroup.putVec2("position", new Vec2(this.posX, this.posY), "0_general", -1.0f, 1.0f);
        String strA = AnchorModes.a(this.anchorX, 0);
        String[] strArr = AnchorModes.a;
        propertyGroup.putEnum("anchorX", strA, "0_general", strArr);
        propertyGroup.putEnum("anchorY", AnchorModes.a(this.anchorY, 0), "0_general", strArr);
        this.positionMeasure.p(propertyGroup.putGroup("MeasurePos", "", "0_general", new String[0]));
        propertyGroup.putVec2("alignmentPosition", new Vec2(this.alignX, this.alignY), "0_general", 0.0f, 1.0f);
        propertyGroup.putBool("scaleIsUniform", this.scaleIsUniform, "0_general");
        propertyGroup.putVec2("scale", new Vec2(this.scaleX, this.scaleY), "0_general", 0.0f, 2.0f);
        this.scaleMeasure.q(propertyGroup.putGroup("measureScale", "", "0_general", new String[0]));
    }

    public void onRelease(RenderContext renderContext) {
    }

    public void onPrepareFrame(RenderContext renderContext, int i) {
    }

    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
    }
}
