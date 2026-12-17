package com.daaw.avee.comp.Common.View;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.daaw.RColor;

/* JADX INFO: loaded from: classes.dex */
public final class InfiniteSeekBar extends View {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Paint paint;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Paint paintTransparent;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int rawProgress;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public float step;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final int fixedStepWidth;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int trackLength;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public float initialTouchX;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public int initialProgress;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public VelocityTracker velocityTracker;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Scroller scroller;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final int minFlingVelocity;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final int maxFlingVelocity;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public a onProgressChangeListener;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final float lineHeightRatio;

    public interface a {
        void a(InfiniteSeekBar infiniteSeekBar, float f, boolean z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfiniteSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    private final int getInvertedProgress() {
        return this.trackLength - this.rawProgress;
    }

    private final float getProgress() {
        return (((float) this.rawProgress) / ((float) this.fixedStepWidth)) * this.step; // decimal division, as in the bytecode (jadx dropped the casts)
    }

    private final void setInvertedProgress(int invertedProgress) {
        this.rawProgress = this.trackLength - invertedProgress;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.scroller.computeScrollOffset()) {
            setInvertedProgress(this.scroller.getCurrX());
            a aVar = this.onProgressChangeListener;
            if (aVar != null) {
                aVar.a(this, getProgress(), false);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        float height2 = (getHeight() * this.lineHeightRatio) / 2;
        int i = this.rawProgress;
        int i2 = this.fixedStepWidth;
        int i3 = ((i - width) + 100) / i2;
        int i4 = ((i + width) - 100) / i2;
        if (i3 <= i4) {
            int i5 = i3;
            while (true) {
                float f = ((this.fixedStepWidth * i5) + width) - i;
                float f2 = height;
                canvas.drawLine(f, f2 - height2, f, f2 + height2, i5 % 5 == 0 ? this.paint : this.paintTransparent);
                if (i5 == i4) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        float f3 = width;
        float f4 = height;
        canvas.drawLine(f3, (f4 - height2) - 40.0f, f3, f4 + height2 + 40.0f, this.paint);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.trackLength = this.fixedStepWidth;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Integer numValueOf = event != null ? Integer.valueOf(event.getActionMasked()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.initialTouchX = event.getX();
            this.initialProgress = getInvertedProgress();
            getParent().requestDisallowInterceptTouchEvent(true);
            VelocityTracker velocityTracker = this.velocityTracker;
            if (velocityTracker == null) {
                this.velocityTracker = VelocityTracker.obtain();
            } else if (velocityTracker != null) {
                velocityTracker.clear();
            }
            VelocityTracker velocityTracker2 = this.velocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            if (!this.scroller.isFinished()) {
                this.scroller.abortAnimation();
            }
            requestFocus();
            return true;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            VelocityTracker velocityTracker3 = this.velocityTracker;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(event);
            }
            float x = (event.getX() - this.initialTouchX) / 2;
            getParent().requestDisallowInterceptTouchEvent(true);
            setInvertedProgress(this.initialProgress + ((int) x));
            a aVar = this.onProgressChangeListener;
            if (aVar != null) {
                aVar.a(this, getProgress(), true);
            }
            invalidate();
            return true;
        }
        if ((numValueOf == null || numValueOf.intValue() != 1) && (numValueOf == null || numValueOf.intValue() != 3)) {
            return super.onTouchEvent(event);
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        VelocityTracker velocityTracker4 = this.velocityTracker;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(event);
        }
        VelocityTracker velocityTracker5 = this.velocityTracker;
        if (velocityTracker5 != null) {
            velocityTracker5.computeCurrentVelocity(1000, this.maxFlingVelocity);
        }
        VelocityTracker velocityTracker6 = this.velocityTracker;
        int xVelocity = velocityTracker6 != null ? (int) velocityTracker6.getXVelocity() : 0;
        if (Math.abs(xVelocity) > this.minFlingVelocity) {
            this.scroller.fling(getInvertedProgress(), 0, xVelocity, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            postInvalidateOnAnimation();
        }
        VelocityTracker velocityTracker7 = this.velocityTracker;
        if (velocityTracker7 != null) {
            velocityTracker7.recycle();
        }
        this.velocityTracker = null;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    public final void setOnProgressChangeListener(a listener) {
        this.onProgressChangeListener = listener;
    }

    public final void setProgress(float progress) {
        this.rawProgress = (int) ((progress / this.step) * this.fixedStepWidth);
        invalidate();
    }

    public final void setStep(float stepVal) {
        this.step = stepVal;
    }

    public /* synthetic */ InfiniteSeekBar(Context context, AttributeSet attributeSet, int i, int i2, Object unusedMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniteSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(androidx.core.content.ContextCompat.getColor(context, RColor.white_alpha_2));
        paint.setStrokeWidth(5.0f);
        this.paint = paint;
        Paint paint2 = new Paint(paint);
        paint2.setAlpha(30);
        this.paintTransparent = paint2;
        this.step = (float) Math.pow(10.0f, -3);
        this.fixedStepWidth = 50;
        this.scroller = new Scroller(context);
        this.minFlingVelocity = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.maxFlingVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        setPadding(0, 0, 0, 0);
        this.lineHeightRatio = 0.85f;
    }
}
