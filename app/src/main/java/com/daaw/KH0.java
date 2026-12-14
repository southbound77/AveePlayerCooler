package com.daaw;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class KH0 implements IB {
    public final C6423m5 a;
    public final RenderNode compose;

    public KH0(C6423m5 c6423m5) {
        KotlinIntrinsics.g(c6423m5, "ownerView");
        this.a = c6423m5;
        this.compose = CH0.a("Compose");
    }

    @Override // com.daaw.IB
    public void A(int i) {
        this.compose.offsetTopAndBottom(i);
    }

    @Override // com.daaw.IB
    public boolean B() {
        return this.compose.hasDisplayList();
    }

    @Override // com.daaw.IB
    public void C(Outline outline) {
        this.compose.setOutline(outline);
    }

    @Override // com.daaw.IB
    public void D(C7434pj c7434pj, InterfaceC6090kt0 interfaceC6090kt0, KFunction1 nq) {
        KotlinIntrinsics.g(c7434pj, "canvasHolder");
        KotlinIntrinsics.g(nq, "drawBlock");
        RecordingCanvas recordingCanvasBeginRecording = this.compose.beginRecording();
        KotlinIntrinsics.f(recordingCanvasBeginRecording, "renderNode.beginRecording()");
        Canvas canvasR = c7434pj.a().r();
        c7434pj.a().s(recordingCanvasBeginRecording);
        C3336b5 c3336b5A = c7434pj.a();
        if (interfaceC6090kt0 != null) {
            c3336b5A.i();
            AbstractC6030kj.c(c3336b5A, interfaceC6090kt0, 0, 2, null);
        }
        nq.invoke(c3336b5A);
        if (interfaceC6090kt0 != null) {
            c3336b5A.o();
        }
        c7434pj.a().s(canvasR);
        this.compose.endRecording();
    }

    @Override // com.daaw.IB
    public boolean E() {
        return this.compose.getClipToBounds();
    }

    @Override // com.daaw.IB
    public int F() {
        return this.compose.getTop();
    }

    @Override // com.daaw.IB
    public void G(int i) {
        this.compose.setAmbientShadowColor(i);
    }

    @Override // com.daaw.IB
    public boolean H() {
        return this.compose.getClipToOutline();
    }

    @Override // com.daaw.IB
    public void I(boolean z) {
        this.compose.setClipToOutline(z);
    }

    @Override // com.daaw.IB
    public boolean J(boolean z) {
        return this.compose.setHasOverlappingRendering(z);
    }

    @Override // com.daaw.IB
    public void K(int i) {
        this.compose.setSpotShadowColor(i);
    }

    @Override // com.daaw.IB
    public void L(Matrix matrix) {
        KotlinIntrinsics.g(matrix, "matrix");
        this.compose.getMatrix(matrix);
    }

    @Override // com.daaw.IB
    public float M() {
        return this.compose.getElevation();
    }

    @Override // com.daaw.IB
    public int a() {
        return this.compose.getLeft();
    }

    @Override // com.daaw.IB
    public void c(float f) {
        this.compose.setAlpha(f);
    }

    @Override // com.daaw.IB
    public int d() {
        return this.compose.getRight();
    }

    @Override // com.daaw.IB
    public int getHeight() {
        return this.compose.getHeight();
    }

    @Override // com.daaw.IB
    public int getWidth() {
        return this.compose.getWidth();
    }

    @Override // com.daaw.IB
    public void h(float f) {
        this.compose.setRotationY(f);
    }

    @Override // com.daaw.IB
    public void i(float f) {
        this.compose.setRotationZ(f);
    }

    @Override // com.daaw.IB
    public void j(float f) {
        this.compose.setTranslationY(f);
    }

    @Override // com.daaw.IB
    public void k(float f) {
        this.compose.setScaleY(f);
    }

    @Override // com.daaw.IB
    public void l(UG0 ug0) {
        if (Build.VERSION.SDK_INT >= 31) {
            MH0.a.a(this.compose, ug0);
        }
    }

    @Override // com.daaw.IB
    public void m(float f) {
        this.compose.setScaleX(f);
    }

    @Override // com.daaw.IB
    public void n(float f) {
        this.compose.setTranslationX(f);
    }

    @Override // com.daaw.IB
    public float o() {
        return this.compose.getAlpha();
    }

    @Override // com.daaw.IB
    public void p(float f) {
        this.compose.setCameraDistance(f);
    }

    @Override // com.daaw.IB
    public void q(float f) {
        this.compose.setRotationX(f);
    }

    @Override // com.daaw.IB
    public void r(int i) {
        this.compose.offsetLeftAndRight(i);
    }

    @Override // com.daaw.IB
    public int s() {
        return this.compose.getBottom();
    }

    @Override // com.daaw.IB
    public void t(Canvas canvas) {
        KotlinIntrinsics.g(canvas, "canvas");
        canvas.drawRenderNode(this.compose);
    }

    @Override // com.daaw.IB
    public void u(float f) {
        this.compose.setPivotX(f);
    }

    @Override // com.daaw.IB
    public void v(boolean z) {
        this.compose.setClipToBounds(z);
    }

    @Override // com.daaw.IB
    public boolean w(int i, int i2, int i3, int i4) {
        return this.compose.setPosition(i, i2, i3, i4);
    }

    @Override // com.daaw.IB
    public void x() {
        this.compose.discardDisplayList();
    }

    @Override // com.daaw.IB
    public void y(float f) {
        this.compose.setPivotY(f);
    }

    @Override // com.daaw.IB
    public void z(float f) {
        this.compose.setElevation(f);
    }
}
