package com.southbound.aveecooler

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.util.AttributeSet
import android.view.View
import androidx.media3.common.util.UnstableApi
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.log10
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sin

/**
 * First visualizer: an Avee-style circle of mirrored spectrum bars around the album art.
 * (The full .viz template engine will replace this.)
 */
@UnstableApi
class VisualizerView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null,
) : View(context, attrs) {

    private val fftSize = 2048
    private val bars = 72                      // per half; mirrored to 144 around the circle
    private val samples = FloatArray(fftSize)
    private val re = FloatArray(fftSize)
    private val im = FloatArray(fftSize)
    private val window = FloatArray(fftSize) { 0.5f - 0.5f * cos(2.0 * PI * it / (fftSize - 1)).toFloat() }
    private val values = FloatArray(bars)
    private val smooth = FloatArray(bars)

    private val barPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { strokeCap = Paint.Cap.ROUND }
    private val ringPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; color = Color.WHITE }
    private val artPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val bgPaint = Paint()

    var art: Bitmap? = null
        set(value) {
            field = value
            artPaint.shader = null
            invalidate()
        }

    /** Delay compensation in ms (Settings → Visualizer audio offset adds to this). */
    var delayMs = 200

    var running = false
        set(value) {
            field = value
            if (value) postInvalidateOnAnimation()
        }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        bgPaint.shader = RadialGradient(
            w / 2f, h * 0.45f, hypot(w.toFloat(), h.toFloat()) * 0.6f,
            Color.rgb(28, 14, 40), Color.BLACK, Shader.TileMode.CLAMP,
        )
        artPaint.shader = null
    }

    private fun computeSpectrum() {
        val fresh = System.currentTimeMillis() - AudioTap.lastWriteMs < 400
        if (fresh) {
            AudioTap.read(samples, delayMs)
            for (i in 0 until fftSize) { re[i] = samples[i] * window[i]; im[i] = 0f }
            fft(re, im)
            val sr = AudioTap.sampleRate.toFloat()
            val binHz = sr / fftSize
            val lo = 40f; val hi = min(16000f, sr / 2)
            for (b in 0 until bars) {
                val f0 = lo * (hi / lo).pow(b / bars.toFloat())
                val f1 = lo * (hi / lo).pow((b + 1) / bars.toFloat())
                val k0 = (f0 / binHz).toInt().coerceIn(1, fftSize / 2 - 1)
                val k1 = (f1 / binHz).toInt().coerceIn(k0, fftSize / 2 - 1)
                var m = 0f
                for (k in k0..k1) m = max(m, hypot(re[k], im[k]))
                val db = 20f * log10(max(m * 2f / fftSize, 1e-7f))
                values[b] = ((db + 62f) / 62f).coerceIn(0f, 1f)
            }
        } else {
            values.fill(0f)
        }
        // fast rise, slower fall, plus a little blur across neighbours (like Avee's "softness")
        for (b in 0 until bars) {
            val v = values[b]
            smooth[b] = if (v > smooth[b]) smooth[b] + (v - smooth[b]) * 0.7f else smooth[b] * 0.82f + v * 0.18f
        }
        for (b in 1 until bars - 1) values[b] = (smooth[b - 1] + 2 * smooth[b] + smooth[b + 1]) / 4f
        values[0] = smooth[0]; values[bars - 1] = smooth[bars - 1]
    }

    override fun onDraw(canvas: Canvas) {
        val w = width.toFloat(); val h = height.toFloat()
        canvas.drawRect(0f, 0f, w, h, bgPaint)
        computeSpectrum()

        val cx = w / 2f; val cy = h * 0.45f
        val radius = min(w, h) * 0.22f
        val maxLen = min(w, h) * 0.22f
        val total = bars * 2
        val step = (2 * PI * radius / total).toFloat()
        barPaint.strokeWidth = step * 0.55f
        if (barPaint.shader == null) {
            barPaint.shader = LinearGradient(
                cx - radius - maxLen, 0f, cx + radius + maxLen, 0f,
                intArrayOf(Color.rgb(0, 229, 255), Color.rgb(255, 43, 214), Color.rgb(0, 229, 255)),
                null, Shader.TileMode.CLAMP,
            )
        }

        // mirrored around the circle, bass at the bottom (same layout as Avee's mirrored spectrum)
        for (i in 0 until total) {
            val b = if (i < bars) bars - 1 - i else i - bars
            val len = values[b] * maxLen + 3f
            val a = 2 * PI * i / total
            val dx = -sin(a).toFloat(); val dy = cos(a).toFloat()
            val x0 = cx - dx * radius; val y0 = cy - dy * radius
            canvas.drawLine(x0, y0, x0 - dx * len, y0 - dy * len, barPaint)
        }

        // album art in a circle (or a soft glow if there is none)
        val artRadius = radius * 0.92f
        val bmp = art
        if (bmp != null) {
            if (artPaint.shader == null) {
                val s = BitmapShader(bmp, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
                val scale = (artRadius * 2) / min(bmp.width, bmp.height)
                s.setLocalMatrix(Matrix().apply {
                    setScale(scale, scale)
                    postTranslate(cx - bmp.width * scale / 2, cy - bmp.height * scale / 2)
                })
                artPaint.shader = s
            }
            canvas.drawCircle(cx, cy, artRadius, artPaint)
        } else {
            fillPaint.shader = RadialGradient(cx, cy, artRadius, Color.rgb(40, 20, 60), Color.rgb(10, 5, 20), Shader.TileMode.CLAMP)
            canvas.drawCircle(cx, cy, artRadius, fillPaint)
        }
        ringPaint.strokeWidth = radius * 0.035f
        canvas.drawCircle(cx, cy, artRadius, ringPaint)

        if (running) postInvalidateOnAnimation()
    }

    /** In-place iterative radix-2 FFT. */
    private fun fft(re: FloatArray, im: FloatArray) {
        val n = re.size
        var j = 0
        for (i in 1 until n) {
            var bit = n shr 1
            while (j and bit != 0) { j = j xor bit; bit = bit shr 1 }
            j = j xor bit
            if (i < j) {
                var t = re[i]; re[i] = re[j]; re[j] = t
                t = im[i]; im[i] = im[j]; im[j] = t
            }
        }
        var len = 2
        while (len <= n) {
            val ang = -2 * PI / len
            val wr = cos(ang).toFloat(); val wi = sin(ang).toFloat()
            var i = 0
            while (i < n) {
                var cr = 1f; var ci = 0f
                for (k in 0 until len / 2) {
                    val ur = re[i + k]; val ui = im[i + k]
                    val vr = re[i + k + len / 2] * cr - im[i + k + len / 2] * ci
                    val vi = re[i + k + len / 2] * ci + im[i + k + len / 2] * cr
                    re[i + k] = ur + vr; im[i + k] = ui + vi
                    re[i + k + len / 2] = ur - vr; im[i + k + len / 2] = ui - vi
                    val nr = cr * wr - ci * wi
                    ci = cr * wi + ci * wr; cr = nr
                }
                i += len
            }
            len = len shl 1
        }
    }
}
