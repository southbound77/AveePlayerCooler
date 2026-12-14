package com.southbound.aveecooler

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.southbound.aveecooler.databinding.DialogEqualizerBarBinding
import com.southbound.aveecooler.databinding.DialogEqualizerBinding
import java.util.Locale
import kotlin.math.roundToInt

/**
 * Avee 1.2's equalizer dialog: on/off switch, preset spinner (Custom + Avee's 15 presets),
 * one vertical bar per band (-15..15), Bass and Treble knobs (-15..15) and the Virtualizer slider.
 * Same behaviour as 1.2: moving a bar switches to Custom and resets the knobs.
 */
object EqualizerDialog {
    private const val Q = 30 // bar range, as in 1.2
    private const val Z = 30 // knob range, as in 1.2

    fun show(activity: Activity): AlertDialog? {
        if (!AudioFx.available) {
            Toast.makeText(activity, R.string.eq_unavailable, Toast.LENGTH_LONG).show()
            return null
        }
        val p = Prefs.of(activity)
        val t = AveeTheme.current(activity)
        val style = if (t.dark) androidx.appcompat.R.style.Theme_AppCompat_Dialog_Alert
            else androidx.appcompat.R.style.Theme_AppCompat_Light_Dialog_Alert
        val ctx = androidx.appcompat.view.ContextThemeWrapper(activity, style)
        val inflater = android.view.LayoutInflater.from(ctx)
        val b = DialogEqualizerBinding.inflate(inflater)
        val bands = AudioFx.bandCount
        val hz = FloatArray(bands) { AudioFx.bandCenterHz(it) }
        val maxLevel = AudioFx.levelRange.second.coerceAtLeast(1)

        // state (gains are -1..1)
        val base = FloatArray(bands) { p.getFloat("eq_base_$it", AudioFx.bandLevel(it) / maxLevel.toFloat()) }
        var bass = p.getFloat("eq_bassK", 0f)
        var treble = p.getFloat("eq_trebleK", 0f)
        var preset = p.getInt("eq_preset", -1)
        var loading = true

        val bars = ArrayList<VerticalSeekBar>()
        val tops = ArrayList<TextView>()

        fun save() {
            p.edit().apply {
                for (i in 0 until bands) putFloat("eq_base_$i", base[i])
                putFloat("eq_bassK", bass); putFloat("eq_trebleK", treble); putInt("eq_preset", preset)
            }.apply()
        }

        fun showBar(i: Int, gain: Float) {
            val v = (gain * Q / 2).roundToInt().coerceIn(-Q / 2, Q / 2)
            bars[i].progress = Q / 2 + v
            bars[i].refresh()
            tops[i].text = "$v"
        }

        fun knobTexts() {
            b.textBass.text = activity.getString(R.string.eq_bass_x, (Z / 2 * bass).roundToInt())
            b.textTreble.text = activity.getString(R.string.eq_treble_x, (Z / 2 * treble).roundToInt())
        }

        fun apply() {
            val out = EqCurves.combine(base, bass, treble, hz)
            for (i in 0 until bands) {
                showBar(i, out[i])
                AudioFx.setBandLevel(i, (out[i] * maxLevel).roundToInt())
            }
            knobTexts()
            save()
        }

        // switch
        b.switchEnable.isChecked = AudioFx.enabled
        b.switchEnable.setOnCheckedChangeListener { _, on -> AudioFx.enabled = on }

        // presets
        val names = listOf(activity.getString(R.string.eq_custom)) + EqCurves.presets.map { it.name }
        b.spinnerPresets.adapter = ArrayAdapter(ctx, android.R.layout.simple_spinner_item, names).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        b.spinnerPresets.setSelection(preset + 1, false)
        b.spinnerPresets.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, pos: Int, id: Long) {
                if (loading || pos == 0) { preset = pos - 1; save(); return }
                preset = pos - 1
                val g = EqCurves.sampleAt(EqCurves.presets[preset].points, hz)
                for (i in 0 until bands) base[i] = g[i]
                apply()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        // bars
        for (i in 0 until bands) {
            val bar = DialogEqualizerBarBinding.inflate(inflater, b.linearLayoutBars, false)
            bar.seekBarVolume.max = Q
            bar.txtBarBottom.text = freqLabel(hz[i])
            bar.seekBarVolume.onUserChange = object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(s: SeekBar, value: Int, fromUser: Boolean) {
                    if (!fromUser) return
                    // like 1.2: a manual change becomes "Custom" and the knobs go back to 0
                    val now = EqCurves.combine(base, bass, treble, hz)
                    for (k in 0 until bands) base[k] = now[k]
                    base[i] = (value - Q / 2) / (Q / 2f)
                    bass = 0f; treble = 0f
                    b.seekArcBass.progress = Z / 2; b.seekArcTreble.progress = Z / 2
                    preset = -1
                    b.spinnerPresets.setSelection(0, false)
                    apply()
                }
                override fun onStartTrackingTouch(s: SeekBar) {}
                override fun onStopTrackingTouch(s: SeekBar) {}
            }
            bars += bar.seekBarVolume
            tops += bar.txtBarTop
            b.linearLayoutBars.addView(bar.root)
        }

        // knobs
        b.seekArcBass.max = Z; b.seekArcTreble.max = Z
        b.seekArcBass.progress = Math.round(Z / 2 * bass) + Z / 2
        b.seekArcTreble.progress = Math.round(Z / 2 * treble) + Z / 2
        b.seekArcBass.onChange = { v, _ -> bass = (v - Z / 2) / (Z / 2f); apply() }
        b.seekArcTreble.onChange = { v, _ -> treble = (v - Z / 2) / (Z / 2f); apply() }

        // virtualizer (0..100 in 1.2; Android strength is 0..1000)
        b.seekBarVirtualizer.max = 100
        b.seekBarVirtualizer.progress = AudioFx.virtualizerStrength / 10
        b.seekBarVirtualizer.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(s: SeekBar, value: Int, fromUser: Boolean) {
                if (fromUser) AudioFx.virtualizerStrength = value * 10
            }
            override fun onStartTrackingTouch(s: SeekBar) {}
            override fun onStopTrackingTouch(s: SeekBar) {}
        })

        apply()
        loading = false

        // colours follow the app's colour theme (Blue-White = light dialog with blue controls)
        val accent = android.content.res.ColorStateList.valueOf(t.controlsHighlight)
        for (bar in bars) { bar.progressTintList = accent; bar.thumbTintList = accent }
        b.seekBarVirtualizer.progressTintList = accent
        b.seekBarVirtualizer.thumbTintList = accent
        b.seekArcBass.setColors(0xFFBBBBBB.toInt(), t.controlsHighlight)
        b.seekArcTreble.setColors(0xFFBBBBBB.toInt(), t.controlsHighlight)
        b.switchEnable.thumbTintList = android.content.res.ColorStateList(
            arrayOf(intArrayOf(android.R.attr.state_checked), intArrayOf()),
            intArrayOf(t.controlsHighlight, 0xFFF1F1F1.toInt()))
        return AlertDialog.Builder(activity, style)
            .setView(b.root)
            .create()
            .apply { setCancelable(true); setCanceledOnTouchOutside(true); show() }
    }

    /** Same format as 1.2 ("60Hz", "14.0kHz"). */
    private fun freqLabel(hz: Float): String {
        val milli = (hz * 1000).toInt()
        return when {
            milli < 1000 -> String.format(Locale.US, "%.1fHz", milli * 0.001f)
            milli >= 1_000_000 -> String.format(Locale.US, "%.1fkHz", milli * 1.0e-6f)
            else -> "${milli / 1000}Hz"
        }
    }
}
