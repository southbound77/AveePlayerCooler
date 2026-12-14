package com.southbound.aveecooler

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.util.AttributeSet
import android.view.MotionEvent
import android.widget.SeekBar
import androidx.appcompat.widget.AppCompatSeekBar

/** Avee 1.2's vertical seek bar (com.daaw.avee.Common.VerticalSeekBar). */
class VerticalSeekBar(context: Context, attrs: AttributeSet?) : AppCompatSeekBar(context, attrs) {
    var onUserChange: SeekBar.OnSeekBarChangeListener? = null

    fun refresh() = onSizeChanged(width, height, 0, 0)

    override fun onDraw(canvas: Canvas) {
        canvas.rotate(-90f)
        canvas.translate(-height.toFloat(), 0f)
        super.onDraw(canvas)
    }

    @Synchronized
    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        super.onMeasure(heightMeasureSpec, widthMeasureSpec)
        setMeasuredDimension(measuredHeight, measuredWidth)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) = super.onSizeChanged(h, w, oldh, oldw)

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (!isEnabled) return false
        when (event.action) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_UP, MotionEvent.ACTION_MOVE -> {
                parent?.requestDisallowInterceptTouchEvent(true)
                val p = (max - (max * event.y / height).toInt()).coerceIn(0, max)
                progress = p
                refresh()
                onUserChange?.onProgressChanged(this, p, true)
            }
        }
        return true
    }
}
