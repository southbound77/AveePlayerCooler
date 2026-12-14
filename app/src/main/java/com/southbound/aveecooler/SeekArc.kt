package com.southbound.aveecooler

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import kotlin.math.atan2
import kotlin.math.min

/**
 * Round knob like the SeekArc library Avee 1.2 uses for Bass / Treble
 * (max 30, rotation 180, start angle 30, sweep 300, touch inside).
 */
class SeekArc(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    var max = 30
    var progress = 15
        set(v) { field = v.coerceIn(0, max); invalidate() }
    var onChange: ((progress: Int, fromUser: Boolean) -> Unit)? = null

    private val rotationDeg = 180
    private val startAngle = 30
    private val sweepAngle = 300
    private val density = resources.displayMetrics.density
    private val track = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeWidth = 2 * density; color = 0xFFCCCCCC.toInt() }
    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeWidth = 4 * density; strokeCap = Paint.Cap.ROUND; color = 0xFF33B5E5.toInt() }
    private val thumb = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFF33B5E5.toInt() }
    private val rect = RectF()

    fun setColors(trackColor: Int, progressColor: Int) {
        track.color = trackColor; fill.color = progressColor; thumb.color = progressColor; invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        val side = min(width - paddingLeft - paddingRight, height - paddingTop - paddingBottom).toFloat()
        val cx = width / 2f; val cy = height / 2f
        rect.set(cx - side / 2, cy - side / 2, cx + side / 2, cy + side / 2)
        val start = (startAngle - 90 + rotationDeg).toFloat()
        val swept = sweepAngle * progress / max.toFloat()
        canvas.drawArc(rect, start, sweepAngle.toFloat(), false, track)
        canvas.drawArc(rect, start, swept, false, fill)
        val a = Math.toRadians((start + swept).toDouble())
        canvas.drawCircle(cx + side / 2 * Math.cos(a).toFloat(), cy + side / 2 * Math.sin(a).toFloat(), 7 * density, thumb)
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.action) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE -> {
                parent?.requestDisallowInterceptTouchEvent(true)
                var deg = Math.toDegrees(atan2((event.y - height / 2f).toDouble(), (event.x - width / 2f).toDouble())) -
                    (startAngle - 90 + rotationDeg)
                while (deg < 0) deg += 360.0
                deg %= 360.0
                if (deg <= sweepAngle) {
                    progress = Math.round(deg / sweepAngle * max).toInt()
                    onChange?.invoke(progress, true)
                }
                return true
            }
        }
        return true
    }
}
