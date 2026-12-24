package com.daaw;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.daaw.ResourceLoader;

/* JADX INFO: renamed from: com.daaw.mY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ImageElement extends ColorKeyElement {
    public ResourceLoader Z;
    public float[] color = {1.0f, 1.0f, 1.0f, 1.0f};
    public float[] colorTo = {1.0f, 1.0f, 1.0f, 1.0f};
    public MeasureBinding O = MeasureBinding.a();
    public ValueCurve saturation = ValueCurve.a(1.0f);
    public boolean blurEnabled = false;
    public int blurDivider = 5;
    public int blurRadius = 7;
    public boolean blurredBorder = false;
    public boolean keepAspectRatio = true;
    public ShapePath V = null;
    public float[] W = new float[4];
    public float[] X = new float[4];
    public final Matrix4 Y = new Matrix4();
    public int maskMode = 0;
    public Action3 b0 = new d();
    public Action3 c0 = new e();

    /* JADX INFO: renamed from: com.daaw.mY$a */
    public class a implements GQ {
        public a() {
        }

        @Override // com.daaw.GQ
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap a(Object _p0, Object _p1) {
        RenderContext renderContext = (RenderContext) _p0;
        Bitmap bitmap = (Bitmap) _p1;
            bitmap.getConfig();
            if (ImageElement.this.blurEnabled) {
                int iMin = Math.min(1 << ImageElement.this.blurDivider, 512 /* AdRequest.MAX_CONTENT_URL_LENGTH */);
                int width = (int) (iMin * (((float) bitmap.getWidth()) / ((float) bitmap.getHeight()))); // decimal division, as in the bytecode (jadx dropped the casts)
                try {
                    return PJ.a((width <= 0 || iMin <= 0) ? bitmap : Bitmap.createScaledBitmap(bitmap, width, iMin, true), ImageElement.this.blurRadius);
                } catch (Exception e) {
                    AbstractC0441Bk1.c("Art blurring failed: " + e.getMessage());
                } catch (OutOfMemoryError unused) {
                    AbstractC0441Bk1.c("Art blurring failed: OutOfMemoryError");
                }
            }
            return bitmap;
        }
    }

    /* JADX INFO: renamed from: com.daaw.mY$b */
    public class b implements GQ {
        public b() {
        }

        @Override // com.daaw.GQ
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap a(Object _p0, Object _p1) {
        RenderContext renderContext = (RenderContext) _p0;
        Bitmap bitmap = (Bitmap) _p1;
            if (!ImageElement.this.blurredBorder || !ImageElement.this.keepAspectRatio) {
                return null;
            }
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 32, 32, true);
            try {
                return PJ.a(bitmapCreateScaledBitmap, 7);
            } catch (Exception e) {
                AbstractC0441Bk1.c("Art blurring failed: " + e.getMessage());
                return bitmapCreateScaledBitmap;
            } catch (OutOfMemoryError unused) {
                AbstractC0441Bk1.c("Art blurring failed: OutOfMemoryError");
                return bitmapCreateScaledBitmap;
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.mY$c */
    public class c implements ResourceLoader.b {
        public c() {
        }

        @Override // com.daaw.C9264wF.b
        public void a() {
            ImageElement.this.resetLoadState();
        }
    }

    /* JADX INFO: renamed from: com.daaw.mY$d */
    public class d implements Action3 {
        public d() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, ImageElement.this.Y.a());
        }
    }

    /* JADX INFO: renamed from: com.daaw.mY$e */
    public class e implements Action3 {
        public e() {
        }

        @Override // com.daaw.Action3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1, Object _p2) {
        RenderContext renderContext = (RenderContext) _p0;
        GlShader glShader = (GlShader) _p1;
        RenderPass renderPass = (RenderPass) _p2;
            glShader.E("u_projView", false, ImageElement.this.Y.a());
            glShader.v("Color2", 0.0f, 0.0f, 0.0f, 1.0f);
            glShader.s("saturation", ImageElement.this.saturation.i(renderContext.b().a()));
            if (ImageElement.this.maskMode == 1) {
                glShader.s("maskadd", 0.0f);
                glShader.s("maskmul", 1.0f);
                glShader.s("mask_l_add", 0.0f);
                glShader.s("mask_l_mul", 1.0f);
            } else if (ImageElement.this.maskMode == 2) {
                glShader.s("maskadd", 0.0f);
                glShader.s("maskmul", 1.0f);
                glShader.s("mask_l_add", 1.0f);
                glShader.s("mask_l_mul", -1.0f);
            } else if (ImageElement.this.maskMode == 3) {
                glShader.s("maskadd", 1.0f);
                glShader.s("maskmul", -1.0f);
                glShader.s("mask_l_add", 1.0f);
                glShader.s("mask_l_mul", 0.0f);
            } else {
                glShader.s("maskadd", 0.0f);
                glShader.s("maskmul", 1.0f);
                glShader.s("mask_l_add", 1.0f);
                glShader.s("mask_l_mul", 0.0f);
            }
            if (renderPass.e(0) == renderPass.e(1)) {
                glShader.s("tex2_y_add", 0.0f);
                glShader.s("tex2_y_mul", 1.0f);
            } else {
                glShader.s("tex2_y_add", 1.0f);
                glShader.s("tex2_y_mul", -1.0f);
            }
        }
    }

    public ImageElement() {
        Z(new a(), new b());
        this.Z = new ResourceLoader(new c(), null, null, null);
    }

    @Override // com.daaw.ColorKeyElement, com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        float fHeight;
        float f;
        int i;
        float fCenterX;
        float fCenterY;
        super.render(renderContext, glFramebufferBase);
        this.Z.u(renderContext, glFramebufferBase);
        TextureRegion iwM = this.G.m(renderContext);
        TextureRegion iwN = this.G.n(renderContext);
        if (P2Step.frame == 1) {
            android.util.Log.i("P2BEAT", "image " + this.G.j() + " " + (iwM == null ? "NOT LOADED" : iwM.getWidth() + "x" + iwM.getHeight()) + " mask " + this.Z.j() + " color " + java.util.Arrays.toString(this.color));
        }
        if (iwM == null) {
            return;
        }
        TextureRegion iwC = iwM.c(this.I.i(renderContext.u.b) * 2.0f);
        RectF rectFN = computeBounds(renderContext.b().a());
        float fS = getCurrentRotation(renderContext.b().a());
        int iO0 = o0(renderContext.b().a());
        applyRotation(renderContext, this.Y, rectFN.centerX(), rectFN.centerY(), fS);
        ShaderProgram shaderProgramT = renderContext.u.t();
        RenderPass renderPass = new RenderPass(getBlendMode(), new TextureRegion[]{iwC, this.Z.m(renderContext)}, shaderProgramT, this.c0, 1);
        if (this.V != null) {
            q0(renderContext, rectFN, iO0, renderPass);
            return;
        }
        float fWidth = rectFN.width();
        float fHeight2 = rectFN.height();
        RenderPass renderPass2 = null;
        if (this.keepAspectRatio || Y()) {
            float fWidth2 = rectFN.width() / rectFN.height();
            float width = iwC == null ? 1.0f : ((float) iwC.getWidth()) / ((float) iwC.getHeight()); // decimal division, as in the bytecode (jadx dropped the casts)
            boolean z = width > fWidth2;
            if (Y()) {
                if (z) {
                    fHeight = rectFN.height();
                    float f2 = width * fHeight;
                    fHeight2 = fHeight;
                    fWidth = f2;
                } else {
                    fWidth = rectFN.width();
                    fHeight2 = fWidth / width;
                }
            } else if (z) {
                fWidth = rectFN.width();
                fHeight2 = fWidth / width;
            } else {
                fHeight = rectFN.height();
                float f22 = width * fHeight;
                fHeight2 = fHeight;
                fWidth = f22;
            }
            if (iwN != null) {
                renderPass2 = new RenderPass(getBlendMode(), new TextureRegion[]{iwN, this.Z.m(renderContext)}, shaderProgramT, this.c0);
            }
        }
        float f3 = fHeight2;
        if (Y()) {
            float fCenterX2 = rectFN.centerX() - (fWidth * 0.5f);
            float fCenterY2 = rectFN.centerY() - (f3 * 0.5f);
            float f4 = ((fWidth / fWidth) - 1.0f) * 0.5f;
            float f5 = ((f3 / f3) - 1.0f) * 0.5f;
            SpriteBatch spriteBatchP = renderContext.u.p();
            Vec2 vec2 = new Vec2(0.0f - f4, 0.0f - f5);
            Vec2 vec22 = new Vec2(f4 + 1.0f, f5 + 1.0f);
            i = iO0;
            f = fWidth;
            fCenterX = fCenterX2;
            fCenterY = fCenterY2;
            spriteBatchP.o(renderContext, fCenterX, fCenterY, 0.0f, f, f3, i, vec2, vec22, renderPass, false);
        } else {
            f = fWidth;
            i = iO0;
            fCenterX = rectFN.centerX() - (f * 0.5f);
            fCenterY = rectFN.centerY() - (0.5f * f3);
            renderContext.u.p().o(renderContext, fCenterX, fCenterY, 0.0f, f, f3, i, Vec2.s(), Vec2.q(), renderPass, false);
        }
        float f6 = fCenterX;
        float f7 = fCenterY;
        if (renderPass2 != null) {
            r0(renderContext, i, rectFN, new RectF(f6, f7, f6 + f, f3 + f7), renderPass2);
        }
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "Image";
    }

    @Override // com.daaw.ColorKeyElement, com.daaw.VisualElement
    public void invalidateResources() {
        super.invalidateResources();
        ResourceLoader resourceLoader = this.Z;
        if (resourceLoader != null) {
            resourceLoader.p();
        }
    }

    public final int o0(ViewportMapper viewportMapper) {
        AbstractC0405Bb1.r(this.color, this.colorTo, this.W, Math.max(Math.min(this.O.j(viewportMapper, 0.0f), 1.0f), 0.0f));
        return ColorUtils.k(this.W);
    }

    public int p0() {
        return this.maskMode;
    }

    public final void q0(RenderContext renderContext, RectF rectF, int i, RenderPass renderPass) {
        float fWidth;
        float fHeight;
        float f;
        float fWidth2 = rectF.width() / rectF.height();
        float width = ((float) renderPass.f().getWidth()) / ((float) renderPass.f().getHeight()); // decimal division, as in the bytecode (jadx dropped the casts)
        if (width > fWidth2) {
            fWidth = rectF.width();
            fHeight = fWidth / width;
        } else if (width < fWidth2) {
            fHeight = rectF.height();
            fWidth = width * fHeight;
        } else {
            fWidth = rectF.width();
            fHeight = rectF.height();
        }
        float f2 = 1.0f;
        if (fWidth > fHeight) {
            f2 = 1.0f / width;
            f = 1.0f;
        } else {
            f = width * 1.0f;
        }
        float f3 = f2 * 0.5f;
        float f4 = f * 0.5f;
        renderContext.u.p().u(renderContext, rectF, i, new Vec2(0.5f - f3, f4 + 0.5f), new Vec2(f3 + 0.5f, 0.5f - f4), renderPass, this.V);
    }

    public void r0(RenderContext renderContext, int i, RectF rectF, RectF rectF2, RenderPass renderPass) {
        float f;
        float f2;
        float f3;
        RectF rectF3;
        float f4;
        float f5;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        RectF rectF4 = new RectF();
        rectF4.set(rectF.left, rectF.top, rectF.right, rectF2.top);
        if (rectF4.height() > 0.0f) {
            f = fWidth;
            f2 = fHeight;
            f3 = 0.0f;
            rectF3 = rectF4;
            renderContext.u.p().o(renderContext, rectF4.left, rectF4.top, 0.0f, rectF4.width(), rectF4.height(), i, new Vec2(0.0f, rectF2.bottom / fHeight), Vec2.q(), renderPass, false);
        } else {
            f = fWidth;
            f2 = fHeight;
            f3 = 0.0f;
            rectF3 = rectF4;
        }
        rectF3.set(rectF.left, rectF2.bottom, rectF.right, rectF.bottom);
        if (rectF3.height() > f3) {
            SpriteBatch spriteBatchP = renderContext.u.p();
            float f6 = rectF3.left;
            float f7 = rectF3.top;
            float fWidth2 = rectF3.width();
            float fHeight2 = rectF3.height();
            Vec2 vec2S = Vec2.s();
            Vec2 vec2 = new Vec2(1.0f, rectF2.top / f2);
            f4 = 1.0f;
            f5 = 0.0f;
            spriteBatchP.o(renderContext, f6, f7, 0.0f, fWidth2, fHeight2, i, vec2S, vec2, renderPass, false);
        } else {
            f4 = 1.0f;
            f5 = 0.0f;
        }
        rectF3.set(rectF.left, rectF2.top, rectF2.left, rectF2.bottom);
        if (rectF3.width() > f5) {
            renderContext.u.p().o(renderContext, rectF3.left, rectF3.top, 0.0f, rectF3.width(), rectF3.height(), i, Vec2.s(), new Vec2(rectF2.left / f, f4), renderPass, false);
        }
        rectF3.set(rectF2.right, rectF2.top, rectF.right, rectF2.bottom);
        if (rectF3.width() > f5) {
            renderContext.u.p().o(renderContext, rectF3.left, rectF3.top, 0.0f, rectF3.width(), rectF3.height(), i, new Vec2(rectF2.right / f, 0.0f), Vec2.q(), renderPass, false);
        }
    }

    public void s0(boolean z, int i, int i2) {
        if (this.blurEnabled == z && this.blurDivider == i && this.blurRadius == i2) {
            return;
        }
        this.blurEnabled = z;
        this.blurDivider = i;
        this.blurRadius = i2;
        invalidateResources();
    }

    @Override // com.daaw.ColorKeyElement, com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        setKeepAspectRatio(propertyGroup.getBool("keepAspectRatio", true));
        setBlurredBorder(propertyGroup.getBool("blurredBorder", false));
        this.color = propertyGroup.getFloatArray("Color", new float[]{1.0f, 1.0f, 1.0f, 1.0f});
        this.colorTo = propertyGroup.getFloatArray("ColorTo", new float[]{1.0f, 1.0f, 1.0f, 1.0f});
        this.O.n(propertyGroup.getGroup("MeasureColorBlend"), "Nothing", 0.5f, 0.5f);
        this.saturation = propertyGroup.getCurve("saturation", ValueCurve.a(1.0f));
        s0(propertyGroup.getBool("blurEnabled", false), propertyGroup.getInt("blurDivider", 5), propertyGroup.getInt("blurRadius", 7));
        PropertyGroup propertyGroupH = propertyGroup.getGroup("Shape");
        ShapePath axA = ShapePathFactory.create(propertyGroupH.getObjType("None"), this.V);
        this.V = axA;
        if (axA != null) {
            axA.readProperties(propertyGroupH);
        }
        this.Z.C(propertyGroup.x("MaskImage", null));
        setMaskMode(propertyGroup.getEnumIndex("maskMode", MaskModes.a, 0));
    }

    public void setBlurredBorder(boolean z) {
        if (this.blurredBorder == z) {
            return;
        }
        this.blurredBorder = z;
        invalidateResources();
    }

    public void setKeepAspectRatio(boolean z) {
        if (this.keepAspectRatio == z) {
            return;
        }
        this.keepAspectRatio = z;
        invalidateResources();
    }

    @Override // com.daaw.ColorKeyElement, com.daaw.VisualElement
    public boolean onLoadResources(RenderContext renderContext) {
        super.onLoadResources(renderContext);
        this.Z.q(renderContext, getBounds(renderContext.u.b), 0);
        return false;
    }

    public void setMaskMode(int i) {
        this.maskMode = i;
    }

    @Override // com.daaw.ColorKeyElement, com.daaw.VisualElement
    public void onPrepareFrame(RenderContext renderContext, int i) {
        super.onPrepareFrame(renderContext, i);
        this.Z.r(renderContext, i);
    }

    @Override // com.daaw.ColorKeyElement, com.daaw.VisualElement
    public void onRelease(RenderContext renderContext) {
        super.onRelease(renderContext);
        ResourceLoader resourceLoader = this.Z;
        if (resourceLoader != null) {
            resourceLoader.s(renderContext);
        }
    }

    @Override // com.daaw.ColorKeyElement, com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        this.Z.t(renderTarget, glFramebufferBase, mw);
    }

    @Override // com.daaw.ColorKeyElement, com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        propertyGroup.putBool("keepAspectRatio", this.keepAspectRatio, "1_image");
        propertyGroup.putBool("blurredBorder", this.blurredBorder, "1_image");
        propertyGroup.setName(getString(RString2.title_image));
        propertyGroup.K("Color", this.color, "2_color");
        propertyGroup.K("ColorTo", this.colorTo, "2_color");
        this.O.o(propertyGroup.putGroup("MeasureColorBlend", "", "2_color", new String[0]));
        propertyGroup.putCurve("saturation", this.saturation, "2_color", 0.0f, 1.0f);
        propertyGroup.putBool("blurEnabled", this.blurEnabled, "blur");
        propertyGroup.putIntRange("blurDivider", this.blurDivider, "blur", 0, 10);
        propertyGroup.putIntRange("blurRadius", this.blurRadius, "blur", 1, 25);
        PropertyGroup propertyGroupG = propertyGroup.putGroup("Shape", ShapePathFactory.b(this.V), "1_image", ShapePathFactory.c);
        ShapePath ax = this.V;
        if (ax != null) {
            ax.q(propertyGroupG);
        }
        errorReporter.a(this.Z.j());
        propertyGroup.putImage("MaskImage", this.Z.j(), "1_image", ResourceLoader.t);
        String[] strArr = MaskModes.a;
        propertyGroup.putEnum("maskMode", AbstractC0405Bb1.a(strArr, p0(), strArr[0]), "1_image", strArr);
    }

    @Override // com.daaw.ColorKeyElement
    public void a0(RenderContext renderContext) {
    }
}
