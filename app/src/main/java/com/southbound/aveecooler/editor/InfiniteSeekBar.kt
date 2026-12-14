package com.southbound.aveecooler.editor

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.VelocityTracker
import android.view.View
import android.view.ViewConfiguration
import android.widget.Scroller
import androidx.core.content.ContextCompat
import com.southbound.aveecooler.R
import kotlin.math.abs
import kotlin.math.pow

/**
 * Avee 1.2's endless "tick ruler" slider (com.daaw.avee.comp.Common.View.InfiniteSeekBar):
 * drag left/right to change the value by [step] per tick, fling to keep going.
 */
class InfiniteSeekBar @JvmOverloads constructor(context: Context, attrs: AttributeSet? = null, defStyle: Int = 0) :
    View(context, attrs, defStyle) {

    fun interface OnProgressChangeListener {
        fun onProgressChanged(bar: InfiniteSeekBar, value: Float, fromUser: Boolean)
    }

    private val paint = Paint().apply {
        isAntiAlias = true
        color = ContextCompat.getColor(context, R.color.white_alpha_2)
        strokeWidth = 5f
    }
    private val paintTransparent = Paint(paint).apply { alpha = 30 }
    private var rawProgress = 0
    private var step = 10f.pow(-3)
    private val fixedStepWidth = 50
    private var trackLength = 0
    private var initialTouchX = 0f
    private var initialProgress = 0
    private var velocityTracker: VelocityTracker? = null
    private val scroller = Scroller(context)
    private val minFlingVelocity = ViewConfiguration.get(context).scaledMinimumFlingVelocity
    private val maxFlingVelocity = ViewConfiguration.get(context).scaledMaximumFlingVelocity
    private val lineHeightRatio = 0.85f
    private var listener: OnProgressChangeListener? = null

    init { setPadding(0, 0, 0, 0) }

    private var invertedProgress: Int
        get() = trackLength - rawProgress
        set(v) { rawProgress = trackLength - v }

    private val progress: Float get() = (rawProgress / fixedStepWidth.toFloat()) * step

    override fun computeScroll() {
        if (scroller.computeScrollOffset()) {
            invertedProgress = scroller.currX
            listener?.onProgressChanged(this, progress, false)
            invalidate()
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width / 2
        val h = height / 2
        val half = height * lineHeightRatio / 2
        val first = (rawProgress - w + 100) / fixedStepWidth
        val last = (rawProgress + w - 100) / fixedStepWidth
        if (first <= last) {
            for (i in first..last) {
                val x = (fixedStepWidth * i + w - rawProgress).toFloat()
                canvas.drawLine(x, h - half, x, h + half, if (i % 5 == 0) paint else paintTransparent)
            }
        }
        canvas.drawLine(w.toFloat(), h - half - 40f, w.toFloat(), h + half + 40f, paint)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        trackLength = fixedStepWidth
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                initialTouchX = event.x
                initialProgress = invertedProgress
                parent?.requestDisallowInterceptTouchEvent(true)
                velocityTracker = (velocityTracker ?: VelocityTracker.obtain()).also { it.clear(); it.addMovement(event) }
                if (!scroller.isFinished) scroller.abortAnimation()
                requestFocus()
                return true
            }
            MotionEvent.ACTION_MOVE -> {
                velocityTracker?.addMovement(event)
                parent?.requestDisallowInterceptTouchEvent(true)
                invertedProgress = initialProgress + ((event.x - initialTouchX) / 2).toInt()
                listener?.onProgressChanged(this, progress, true)
                invalidate()
                return true
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                parent?.requestDisallowInterceptTouchEvent(false)
                velocityTracker?.let {
                    it.addMovement(event)
                    it.computeCurrentVelocity(1000, maxFlingVelocity.toFloat())
                    val vx = it.xVelocity.toInt()
                    if (abs(vx) > minFlingVelocity) {
                        scroller.fling(invertedProgress, 0, vx, 0, Int.MIN_VALUE, Int.MAX_VALUE, 0, 0)
                        postInvalidateOnAnimation()
                    }
                    it.recycle()
                }
                velocityTracker = null
                performClick()
                return true
            }
        }
        return super.onTouchEvent(event)
    }

    override fun performClick(): Boolean { super.performClick(); return true }

    fun setOnProgressChangeListener(l: OnProgressChangeListener) { listener = l }

    fun setProgress(value: Float) {
        rawProgress = ((value / step) * fixedStepWidth).toInt()
        invalidate()
    }

    fun setStep(value: Float) { step = value }
}
