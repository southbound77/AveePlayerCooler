package com.daaw;

import android.graphics.PointF;
import android.graphics.RectF;
import com.daaw.BarStyle;

/* JADX INFO: loaded from: classes.dex */
public class BarsElement extends VisualElement {
    public BarStyle G;
    public BarStyle H;
    public ShapePath I;
    public boolean flipInput;
    public float heightScale;
    public float minHeightScale;
    public float maxHeightScale;
    public PointF N;
    public PointF O;
    public PointF P;
    public PointF Q;
    public EX R;
    public BarStyle.a[] S;
    public int softness;
    public int reactionDelay;
    public int reactionAccumulatedDelay;
    public int audioProviderIndex;
    public ValueCurve colorBlendOffset;

    public BarsElement() {
        super(2, 0.5f, 0.5f);
        this.G = null;
        this.H = null;
        this.I = null;
        this.flipInput = false;
        this.heightScale = 3.0f;
        this.minHeightScale = 0.009f;
        this.maxHeightScale = 1.0f;
        this.N = new PointF();
        this.O = new PointF();
        this.P = new PointF();
        this.Q = new PointF();
        this.R = null;
        this.S = new BarStyle.a[0];
        this.softness = 0;
        this.reactionDelay = 0;
        this.reactionAccumulatedDelay = 0;
        this.audioProviderIndex = 1;
        this.colorBlendOffset = ValueCurve.a(0.0f);
        h0(new CircleShapePath());
        i0(new SimpleBarStyle());
        setSoftness(2);
    }

    public static void Z(RenderTarget renderTarget, int i, RectF rectF, int i2, float f, BarStyle bx, ShapePath ax) {
        ShapePath ax2 = ax;
        BarStyle.a[] aVarArr = new BarStyle.a[0];
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        PointF pointF3 = new PointF();
        PointF pointF4 = new PointF();
        ax2.d(renderTarget);
        if (i2 != 0) {
            aVarArr = new BarStyle.a[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                BarStyle.a aVar = new BarStyle.a();
                aVarArr[i3] = aVar;
                aVar.c = -1;
            }
        }
        BarStyle.a[] aVarArr2 = aVarArr;
        if (i2 < 1) {
            return;
        }
        RectF rectF2 = rectF;
        float fK = ax2.k(rectF2, i2);
        int i4 = 0;
        while (i4 < i2) {
            int iE = ax2.e(false, i4, i2, rectF2, 0.0f, pointF3, pointF4);
            if (Float.isNaN(pointF4.x)) {
                pointF4.x = 1.0f;
                pointF4.y = 0.0f;
            }
            float f2 = (float) (((double) 0.0f) * 3.141592653589793d * 2.0d);
            VisualElement.rotatePointAround(pointF, rectF.centerX(), rectF.centerY(), pointF3, f2);
            VisualElement.rotatePoint(pointF2, pointF4, f2);
            if (iE >= 0) {
                aVarArr2[iE].c = i4;
            }
            BarStyle.a aVar2 = aVarArr2[i4];
            aVar2.a = iE;
            aVar2.d = f;
            aVar2.e = pointF.x;
            aVar2.f = pointF.y;
            aVar2.g = pointF2.x;
            aVar2.h = pointF2.y;
            i4++;
            rectF2 = rectF;
            ax2 = ax;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            BarStyle.a aVar3 = aVarArr2[i5];
            aVar3.b = aVar3.c;
            aVar3.c = -1;
        }
        if (bx != null) {
            bx.m(renderTarget, aVarArr2, fK, 0.5f, i, 0.0f);
        }
    }

    @Override // com.daaw.VisualElement
    public void render(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        super.render(renderContext, glFramebufferBase);
        Y(renderContext);
    }

    @Override // com.daaw.VisualElement
    public void bindRenderTarget(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase) {
        super.bindRenderTarget(renderTarget, glFramebufferBase);
        Y(renderTarget);
    }

    public final void Y(RenderTarget renderTarget) {
        AudioSampleSource audioSampleSourceB = renderTarget.b().a().b(this.audioProviderIndex - 1);
        if (audioSampleSourceB != null) {
            if ((this.G == null && this.H == null) || this.I == null) {
                return;
            }
            RectF rectFN = computeBounds(renderTarget.b().a());
            float fS = getCurrentRotation(renderTarget.b().a());
            RectF rectFP = computeCenteredBounds(renderTarget.b().a());
            float fCenterX = rectFP.centerX();
            float fCenterY = rectFP.centerY();
            float fMax = Math.max(0.0f, Math.min(1.0f, this.colorBlendOffset.i(renderTarget.b().a())));
            this.I.d(renderTarget);
            EX exF = audioSampleSourceB.f(this.reactionDelay, this.reactionAccumulatedDelay, this.softness, this.R);
            this.R = exF;
            int size = exF.size();
            if (size != this.S.length) {
                this.S = new BarStyle.a[size];
                for (int i = 0; i < size; i++) {
                    this.S[i] = new BarStyle.a();
                    this.S[i].c = -1;
                }
            }
            if (size < 1) {
                return;
            }
            float fE = renderTarget.b().a().e(this.minHeightScale);
            float fE2 = renderTarget.b().a().e(this.maxHeightScale);
            float fE3 = renderTarget.b().a().e(this.heightScale) * 0.002f;
            float fK = this.I.k(rectFN, size);
            float fSignum = Math.signum(fE3);
            float fAbs = Math.abs(fE3);
            if (this.G == null && this.H == null) {
                return;
            }
            for (int i2 = 0; i2 < size; i2++) {
                int iE = this.I.e(this.flipInput, i2, size, rectFN, 0.0f, this.P, this.Q);
                if (Float.isNaN(this.Q.x)) {
                    PointF pointF = this.Q;
                    pointF.x = 1.0f;
                    pointF.y = 0.0f;
                }
                float f = (float) (((double) fS) * 3.141592653589793d * 2.0d);
                VisualElement.rotatePointAround(this.N, fCenterX, fCenterY, this.P, f);
                VisualElement.rotatePoint(this.O, this.Q, f);
                if (iE >= 0) {
                    this.S[iE].c = i2;
                }
                BarStyle.a aVar = this.S[i2];
                aVar.a = iE;
                aVar.d = (Math.min(this.R.get(i2) * fAbs, fE2) * fSignum) + fE;
                PointF pointF2 = this.N;
                aVar.e = pointF2.x;
                aVar.f = pointF2.y;
                PointF pointF3 = this.O;
                aVar.g = pointF3.x;
                aVar.h = pointF3.y;
            }
            for (int i3 = 0; i3 < size; i3++) {
                BarStyle.a aVar2 = this.S[i3];
                aVar2.b = aVar2.c;
                aVar2.c = -1;
            }
            BarStyle bx = this.G;
            if (bx != null) {
                bx.m(renderTarget, this.S, fK, 0.5f, getBlendMode(), fMax);
            }
            BarStyle bx2 = this.H;
            if (bx2 != null) {
                bx2.m(renderTarget, this.S, fK, 0.5f, getBlendMode(), fMax);
            }
        }
    }

    public void setAudioProviderIndex(int i) {
        this.audioProviderIndex = i;
    }

    public void setHeightScale(float f) {
        this.heightScale = f;
    }

    public void setColorBlendOffset(ValueCurve valueCurve) {
        this.colorBlendOffset = valueCurve;
    }

    public void setMaxHeightScale(float f) {
        this.maxHeightScale = f;
    }

    public void setMinHeightScale(float f) {
        this.minHeightScale = f;
    }

    public void setReactionAccumulatedDelay(int i) {
        this.reactionAccumulatedDelay = i;
    }

    public void setReactionDelay(int i) {
        this.reactionDelay = i;
    }

    @Override // com.daaw.VisualElement
    public String getTypeName() {
        return "Bars";
    }

    public void h0(ShapePath ax) {
        this.I = ax;
    }

    public void i0(BarStyle bx) {
        this.G = bx;
    }

    public void setSoftness(int i) {
        this.softness = i;
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
        super.readProperties(propertyGroup);
        super.readRotationProps(propertyGroup);
        this.flipInput = propertyGroup.getBool("flipInput", false);
        setHeightScale(propertyGroup.getFloat("heightScale", 3.0f));
        setMinHeightScale(propertyGroup.getFloat("minHeightScale", 0.009f));
        setMaxHeightScale(propertyGroup.getFloat("maxHeightScale", 1.0f));
        PropertyGroup propertyGroupH = propertyGroup.getGroup("ShapePath");
        ShapePath axA = ShapePathFactory.create(propertyGroupH.getObjType("Circle"), this.I);
        this.I = axA;
        if (axA != null) {
            axA.readProperties(propertyGroupH);
        }
        setColorBlendOffset(propertyGroup.getCurve("colorBlendOffset", ValueCurve.a(0.0f)));
        setSoftness(propertyGroup.getInt("softness", 2));
        setReactionDelay(propertyGroup.getInt("reactionDelay", 0));
        setReactionAccumulatedDelay(propertyGroup.getInt("reactionAccumulatedDelay", 0));
        setAudioProviderIndex(propertyGroup.getInt("audioProviderIndex", 1));
        PropertyGroup propertyGroupH2 = propertyGroup.getGroup("Segment1");
        BarStyle bxA = BarStyleFactory.create(propertyGroupH2.getObjType("Bars"), this.G);
        this.G = bxA;
        if (bxA != null) {
            bxA.readProperties(propertyGroupH2);
        }
        PropertyGroup propertyGroupH3 = propertyGroup.getGroup("Segment2");
        BarStyle bxA2 = BarStyleFactory.create(propertyGroupH3.getObjType("None"), this.H);
        this.H = bxA2;
        if (bxA2 != null) {
            bxA2.readProperties(propertyGroupH3);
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
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
        super.writeProperties(propertyGroup, errorReporter);
        super.writeRotationProps(propertyGroup);
        propertyGroup.setName(getString(RString2.title_segment));
        propertyGroup.putBool("flipInput", this.flipInput, "1_bars");
        propertyGroup.putFloat("heightScale", this.heightScale, "1_bars", -10.0f, 10.0f);
        propertyGroup.putFloat("minHeightScale", this.minHeightScale, "1_bars", -0.03f, 0.03f);
        propertyGroup.putFloat("maxHeightScale", this.maxHeightScale, "1_bars", 0.1f, 1.0f);
        PropertyGroup propertyGroupG = propertyGroup.putGroup("ShapePath", ShapePathFactory.b(this.I), "1_bars", LaunchIntentHandler.o ? ShapePathFactory.b : ShapePathFactory.a);
        ShapePath ax = this.I;
        if (ax != null) {
            ax.q(propertyGroupG);
        }
        propertyGroup.putCurve("colorBlendOffset", this.colorBlendOffset, "1_bars", 0.0f, 1.0f);
        propertyGroup.putIntRange("softness", this.softness, "2_Behavior", 0, 20);
        propertyGroup.putIntRange("reactionDelay", this.reactionDelay, "2_Behavior", 0, 9);
        propertyGroup.putIntRange("reactionAccumulatedDelay", this.reactionAccumulatedDelay, "2_Behavior", 0, 9);
        propertyGroup.putIntRange("audioProviderIndex", this.audioProviderIndex, "2_Behavior", 1, 4);
        String strB = BarStyleFactory.b(this.G);
        String[] strArr = BarStyleFactory.a;
        PropertyGroup propertyGroupG2 = propertyGroup.putGroup("Segment1", strB, "1_bars", strArr);
        BarStyle bx = this.G;
        if (bx != null) {
            bx.q(propertyGroupG2);
        }
        PropertyGroup propertyGroupG3 = propertyGroup.putGroup("Segment2", BarStyleFactory.b(this.H), "1_bars", strArr);
        BarStyle bx2 = this.H;
        if (bx2 != null) {
            bx2.q(propertyGroupG3);
        }
    }
}
