package com.southbound.aveecooler

import kotlin.math.log10

/**
 * Avee 1.2.252's equalizer model, taken from its code: presets are gain curves over a
 * log-frequency axis (20 Hz .. 22.05 kHz) sampled at the device's band centres, and the
 * Bass / Treble knobs add the "Bass Boost" / "Treble Boost" curves. Gains are -1..1.
 */
object EqCurves {
    class Preset(val name: String, val points: List<Pair<Float, Float>>)

    private const val LO = 20.0
    private const val HI = 22050.0

    val presets = listOf(
        Preset("Default", listOf(20.0f to 0.0000f, 20000.0f to 0.0000f)),
        Preset("Classical", listOf(55.0f to 0.3000f, 77.0f to 0.2000f, 110.0f to 0.1000f, 156.0f to 0.0000f, 220.0f to 0.2000f, 311.0f to 0.1000f, 440.0f to 0.2000f, 622.0f to 0.1000f, 880.0f to 0.2000f, 1200.0f to 0.3000f, 1800.0f to 0.1000f, 2500.0f to 0.1000f, 3500.0f to 0.1000f, 5000.0f to 0.2000f, 7000.0f to 0.4000f, 10000.0f to 0.3000f, 14000.0f to 0.2000f, 20000.0f to 0.1000f)),
        Preset("Club", listOf(55.0f to 0.0000f, 77.0f to 0.0000f, 110.0f to 0.0000f, 156.0f to 0.2000f, 220.0f to 0.2000f, 311.0f to 0.5000f, 440.0f to 0.5000f, 622.0f to 0.8000f, 880.0f to 0.8000f, 1200.0f to 0.8000f, 1800.0f to 0.8000f, 2500.0f to 0.8000f, 3500.0f to 0.8000f, 5000.0f to 0.5000f, 7000.0f to 0.5000f, 10000.0f to 0.2000f, 14000.0f to 0.0000f, 20000.0f to 0.0000f)),
        Preset("Dance", listOf(55.0f to 0.8462f, 77.0f to 0.8462f, 110.0f to 0.6154f, 156.0f to 0.6154f, 220.0f to 0.6154f, 311.0f to 0.3846f, 440.0f to 0.3846f, 622.0f to 0.0000f, 880.0f to 0.0000f, 1200.0f to 0.0000f, 1800.0f to 0.0000f, 2500.0f to -0.3846f, 3500.0f to -0.3846f, 5000.0f to -0.3846f, 7000.0f to -0.6154f, 10000.0f to -0.6154f, 14000.0f to 0.0000f, 20000.0f to 0.0000f)),
        Preset("Disco", listOf(55.0f to 0.3000f, 77.0f to 0.3000f, 110.0f to 0.1000f, 156.0f to 0.1000f, 220.0f to 0.3000f, 311.0f to 0.1000f, 440.0f to 0.1000f, 622.0f to 0.1000f, 880.0f to 0.2000f, 1200.0f to 0.6000f, 1800.0f to 0.5000f, 2500.0f to 0.4000f, 3500.0f to 0.3000f, 5000.0f to 0.2000f, 7000.0f to 0.2000f, 10000.0f to 0.2000f, 14000.0f to 0.2000f, 20000.0f to 0.1000f)),
        Preset("Drum & Bass", listOf(55.0f to 0.3000f, 77.0f to 0.4000f, 110.0f to 0.3000f, 156.0f to 0.2000f, 220.0f to 0.2000f, 311.0f to 0.1000f, 440.0f to 0.0000f, 622.0f to 0.0000f, 880.0f to 0.1000f, 1200.0f to 0.3000f, 1800.0f to 0.5000f, 2500.0f to 0.3000f, 3500.0f to 0.2000f, 5000.0f to 0.1000f, 7000.0f to 0.2000f, 10000.0f to 0.2000f, 14000.0f to 0.1000f, 20000.0f to 0.2000f)),
        Preset("Heavy Metal", listOf(55.0f to 0.4000f, 77.0f to 0.3000f, 110.0f to 0.2000f, 156.0f to 0.3000f, 220.0f to 0.6000f, 311.0f to 0.6000f, 440.0f to 0.6000f, 622.0f to 0.6000f, 880.0f to 0.6000f, 1200.0f to 0.5000f, 1800.0f to 0.4000f, 2500.0f to 0.3000f, 3500.0f to 0.3000f, 5000.0f to 0.3000f, 7000.0f to 0.2000f, 10000.0f to 0.2000f, 14000.0f to 0.2000f, 20000.0f to 0.1000f)),
        Preset("Jazz", listOf(55.0f to 0.0000f, 77.0f to 0.1000f, 110.0f to 0.2000f, 156.0f to 0.2000f, 220.0f to 0.3000f, 311.0f to 0.1000f, 440.0f to 0.2000f, 622.0f to 0.0000f, 880.0f to 0.0000f, 1200.0f to 0.2000f, 1800.0f to 0.1000f, 2500.0f to 0.2000f, 3500.0f to 0.4000f, 5000.0f to 0.3000f, 7000.0f to 0.3000f, 10000.0f to 0.2000f, 14000.0f to 0.1000f, 20000.0f to 0.0000f)),
        Preset("Latin", listOf(55.0f to 0.0000f, 77.0f to -0.2000f, 110.0f to -0.1000f, 156.0f to 0.0000f, 220.0f to 0.1000f, 311.0f to 0.1000f, 440.0f to 0.2000f, 622.0f to 0.2000f, 880.0f to 0.3000f, 1200.0f to 0.4000f, 1800.0f to 0.1000f, 2500.0f to 0.2000f, 3500.0f to 0.2000f, 5000.0f to 0.2000f, 7000.0f to 0.3000f, 10000.0f to 0.2000f, 14000.0f to 0.1000f, 20000.0f to 0.1000f)),
        Preset("New Age", listOf(55.0f to 0.3000f, 77.0f to 0.1000f, 110.0f to 0.3000f, 156.0f to 0.2000f, 220.0f to 0.2000f, 311.0f to 0.2000f, 440.0f to 0.3000f, 622.0f to 0.2000f, 880.0f to 0.0000f, 1200.0f to 0.2000f, 1800.0f to 0.4000f, 2500.0f to 0.1000f, 3500.0f to 0.3000f, 5000.0f to 0.2000f, 7000.0f to 0.4000f, 10000.0f to 0.2000f, 14000.0f to 0.1000f, 20000.0f to 0.1000f)),
        Preset("Party", listOf(55.0f to 0.7000f, 77.0f to 0.6000f, 110.0f to 0.5000f, 156.0f to 0.3000f, 220.0f to 0.2000f, 311.0f to 0.1000f, 440.0f to 0.0000f, 622.0f to 0.0000f, 880.0f to 0.0000f, 1200.0f to 0.0000f, 1800.0f to 0.0000f, 2500.0f to 0.0000f, 3500.0f to 0.0000f, 5000.0f to 0.1000f, 7000.0f to 0.2000f, 10000.0f to 0.4000f, 14000.0f to 0.5000f, 20000.0f to 0.5000f)),
        Preset("Pop", listOf(55.0f to 0.1000f, 77.0f to -0.1000f, 110.0f to -0.3000f, 156.0f to 0.0000f, 220.0f to 0.1000f, 311.0f to 0.2000f, 440.0f to 0.3000f, 622.0f to 0.1000f, 880.0f to 0.1000f, 1200.0f to 0.2000f, 1800.0f to 0.0000f, 2500.0f to -0.1000f, 3500.0f to -0.2000f, 5000.0f to 0.0000f, 7000.0f to 0.1000f, 10000.0f to 0.2000f, 14000.0f to 0.2000f, 20000.0f to 0.2000f)),
        Preset("Rock", listOf(55.0f to 0.3000f, 77.0f to -0.3000f, 110.0f to -0.2000f, 156.0f to -0.2000f, 220.0f to -0.2000f, 311.0f to -0.2000f, 440.0f to -0.2000f, 622.0f to -0.2000f, 880.0f to -0.1000f, 1200.0f to -0.1000f, 1800.0f to -0.1000f, 2500.0f to -0.1000f, 3500.0f to 0.0000f, 5000.0f to 0.1000f, 7000.0f to 0.2000f, 10000.0f to 0.3000f, 14000.0f to 0.4000f, 20000.0f to 0.5000f)),
        Preset("Techno", listOf(55.0f to 0.3000f, 77.0f to 0.5000f, 110.0f to 0.3000f, 156.0f to 0.1000f, 220.0f to -0.1000f, 311.0f to 0.0000f, 440.0f to 0.1000f, 622.0f to 0.1000f, 880.0f to 0.2000f, 1200.0f to 0.5000f, 1800.0f to 0.3000f, 2500.0f to 0.2000f, 3500.0f to 0.5000f, 5000.0f to 0.1000f, 7000.0f to 0.2000f, 10000.0f to 0.3000f, 14000.0f to 0.4000f, 20000.0f to 0.4000f)),
        Preset("Vocal", listOf(55.0f to 0.2000f, 77.0f to -0.1000f, 110.0f to -0.1000f, 156.0f to -0.1000f, 220.0f to 0.2000f, 311.0f to 0.2000f, 440.0f to 0.4000f, 622.0f to 0.3000f, 880.0f to 0.4000f, 1200.0f to 0.4000f, 1800.0f to 0.3000f, 2500.0f to 0.2000f, 3500.0f to 0.0000f, 5000.0f to 0.0000f, 7000.0f to 0.0000f, 10000.0f to 0.0000f, 14000.0f to -0.1000f, 20000.0f to -0.1000f)),
    )

    private val bassBoost = listOf(100f to 1f, 500f to 0f)
    private val trebleBoost = listOf(1000f to 0f, 20000f to 1f)

    private fun axis(hz: Float): Float {
        val lo = log10(LO).toFloat()
        val span = log10(HI).toFloat() - lo
        return if (hz.toDouble() == LO) 0f else (log10(hz) - lo) / span
    }

    /** Builds the curve's (position, gain) points the same way Avee does. */
    private fun curve(points: List<Pair<Float, Float>>): List<Pair<Float, Float>> {
        val out = ArrayList<Pair<Float, Float>>()
        fun add(x: Float, y: Float) {
            val i = out.indexOfFirst { it.first >= x }
            if (i >= 0 && out[i].first == x) return
            if (i >= 0) out.add(i, x to y) else out.add(x to y)
        }
        val lo = log10(LO).toFloat()
        for ((hz, gain) in points) {
            val l = log10(hz)
            if (l >= lo) {
                val f = (l - lo) / (log10(HI).toFloat() - lo)
                add(f, gain)
                if (f > 1f) break
            } else add(0f, gain)
        }
        return out
    }

    private fun sample(c: List<Pair<Float, Float>>, x: Float): Float {
        if (c.isEmpty()) return 0f
        var prev = -1
        for (i in c.indices) {
            if (c[i].first == x) return c[i].second
            if (c[i].first > x) return lerp(c, prev, i, x)
            prev = i
        }
        return lerp(c, prev, c.size, x)
    }

    private fun lerp(c: List<Pair<Float, Float>>, a0: Int, b0: Int, x: Float): Float {
        val a = a0.coerceAtLeast(0)
        val b = b0.coerceAtMost(c.size - 1)
        if (a == b) return c[b].second
        val t = (x - c[a].first) / (c[b].first - c[a].first)
        return c[a].second * (1 - t) + c[b].second * t
    }

    fun sampleAt(points: List<Pair<Float, Float>>, bandHz: FloatArray): FloatArray {
        val c = curve(points)
        return FloatArray(bandHz.size) { sample(c, axis(bandHz[it])) }
    }

    /** Final band gains = base + bass * BassBoost + treble * TrebleBoost, clamped to -1..1. */
    fun combine(base: FloatArray, bass: Float, treble: Float, bandHz: FloatArray): FloatArray {
        val b = sampleAt(bassBoost, bandHz)
        val t = sampleAt(trebleBoost, bandHz)
        return FloatArray(base.size) { (base[it] + b[it] * bass + t[it] * treble).coerceIn(-1f, 1f) }
    }
}
