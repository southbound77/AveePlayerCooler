package com.southbound.aveecooler

import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.view.MotionEvent
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import com.southbound.aveecooler.databinding.DialogEqualizerBarBinding
import com.southbound.aveecooler.databinding.DialogEqualizerBinding
import com.triggertrap.seekarc.SeekArc
import java.util.Locale
import kotlin.math.roundToInt

/** 1.2's equalizer (DialogFragmentC4503fH), with its own layouts, bars and knobs. */
object EqualizerDialog {
    private const val Q = 30 // bar range
    private const val Z = 30 // knob range

    @SuppressLint("ClickableViewAccessibility")
    fun show(activity: Activity): AlertDialog? {
        if (!AudioFx.available) {
            Toast.makeText(activity, R.string.eq_unavailable, Toast.LENGTH_LONG).show()
            return null
        }
        val p = Prefs.of(activity)
        val b = DialogEqualizerBinding.inflate(activity.layoutInflater)
        val bands = AudioFx.bandCount
        val hz = FloatArray(bands) { AudioFx.bandCenterHz(it) }
        val maxLevel = AudioFx.levelRange.second.coerceAtLeast(1)

        // R, S and T (gains are -1..1)
        val base = FloatArray(bands) { p.getFloat("eq_base_$it", AudioFx.bandLevel(it) / maxLevel.toFloat()) }
        var bass = p.getFloat("eq_bassK", 0f)
        var treble = p.getFloat("eq_trebleK", 0f)
        var loading = true

        val bars = ArrayList<VerticalSeekBar>()
        val tops = ArrayList<TextView>()

        val touch = View.OnTouchListener { v, e ->
            if (e.action == MotionEvent.ACTION_DOWN) {
                b.scrollView1.requestDisallowInterceptTouchEvent(true)
                b.scrollView2.requestDisallowInterceptTouchEvent(true)
            }
            v.onTouchEvent(e)
        }

        /** x() */
        fun showBar(i: Int, value: Int, textOnly: Boolean) {
            val v = value.coerceIn(-Q / 2, Q / 2)
            if (!textOnly) {
                bars[i].progress = Q / 2 + v
                bars[i].a()
            }
            tops[i].text = "$v"
        }

        fun gain(i: Int) = (bars[i].progress - Q / 2) / (Q / 2f)

        /** u() */
        fun update(newBass: Float, newTreble: Float, fromKnob: Boolean, moveBars: Boolean) {
            bass = newBass
            treble = newTreble
            val x = Math.round(Z / 2 * bass)
            val y = Math.round(Z / 2 * treble)
            if (!fromKnob) {
                b.seekArcBass.setProgress(x + Z / 2)
                b.seekArcTreble.setProgress(y + Z / 2)
            }
            b.textBass.text = activity.resources.getQuantityString(R.plurals.audio_bass_x, x, x)
            b.textTreble.text = activity.resources.getQuantityString(R.plurals.audio_treble_x, y, y)
            if (moveBars) EqCurves.combine(base, bass, treble, hz).forEachIndexed { i, g -> showBar(i, Math.round(Q / 2 * g), false) }
        }

        /** v() */
        fun apply() {
            if (loading) return
            AudioFx.enabled = b.switchEnable.isChecked
            p.edit().apply {
                for (i in 0 until bands) putFloat("eq_base_$i", base[i])
                putFloat("eq_bassK", bass)
                putFloat("eq_trebleK", treble)
                putInt("eq_preset", b.spinnerPresets.selectedItemPosition - 1)
            }.apply()
            for (i in 0 until bands) AudioFx.setBandLevel(i, (gain(i) * maxLevel).roundToInt())
            AudioFx.virtualizerStrength = b.seekBarVirtualizer.progress * 10 // 0..100 here, 0..1000 in Android
        }

        b.switchEnable.setOnCheckedChangeListener { _, _ -> apply() }
        b.switchEnable.isChecked = AudioFx.enabled

        val names = listOf(activity.getString(R.string.audio_eqcustom)) + EqCurves.presets.map { it.name }
        b.spinnerPresets.adapter = ArrayAdapter(activity, android.R.layout.simple_spinner_item, names)
        b.spinnerPresets.setSelection((p.getInt("eq_preset", -1) + 1).takeIf { it in names.indices } ?: 0, false)
        var picked = b.spinnerPresets.selectedItemPosition
        b.spinnerPresets.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, pos: Int, id: Long) {
                // the first call only reports what was already chosen; it must not undo the knobs
                if (pos > 0 && pos != picked) {
                    EqCurves.sampleAt(EqCurves.presets[pos - 1].points, hz).copyInto(base)
                    update(0f, 0f, fromKnob = false, moveBars = true)
                }
                picked = pos
                apply()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        fun custom() {
            picked = 0
            b.spinnerPresets.setSelection(0, false)
        }

        for (i in 0 until bands) {
            val bar = DialogEqualizerBarBinding.bind(View.inflate(activity, R.layout.dialog_equalizer_bar, null))
            bar.txtBarBottom.text = label(hz[i])
            bar.seekBarVolume.max = Q
            bar.seekBarVolume.setOnTouchListener(touch)
            bar.seekBarVolume.setOnSeekBarChangeFromUserListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(s: SeekBar, value: Int, fromUser: Boolean) {
                    if (!fromUser) return
                    custom()
                    showBar(i, value - Q / 2, textOnly = true)
                    for (k in 0 until bands) base[k] = gain(k)
                    update(0f, 0f, fromKnob = false, moveBars = false)
                    apply()
                }
                override fun onStartTrackingTouch(s: SeekBar) {}
                override fun onStopTrackingTouch(s: SeekBar) {}
            })
            bars += bar.seekBarVolume
            tops += bar.txtBarTop
            b.linearLayoutBars.addView(bar.root)
        }

        fun knob(k: SeekArc, turned: (Float) -> Unit) {
            k.setOnTouchListener(touch)
            k.setOnSeekArcChangeListener(object : SeekArc.a {
                override fun a(s: SeekArc) {}
                override fun b(s: SeekArc) {}
                override fun c(s: SeekArc, value: Int, fromUser: Boolean) {
                    if (!fromUser) return
                    custom()
                    turned((value - Z / 2) / (Z / 2f))
                    apply()
                }
            })
        }
        knob(b.seekArcBass) { update(it, treble, fromKnob = true, moveBars = true) }
        knob(b.seekArcTreble) { update(bass, it, fromKnob = true, moveBars = true) }

        b.seekBarVirtualizer.max = 100
        b.seekBarVirtualizer.setOnTouchListener(touch)
        b.seekBarVirtualizer.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(s: SeekBar, value: Int, fromUser: Boolean) = apply()
            override fun onStartTrackingTouch(s: SeekBar) {}
            override fun onStopTrackingTouch(s: SeekBar) {}
        })

        update(bass, treble, fromKnob = false, moveBars = true)
        b.seekBarVirtualizer.progress = AudioFx.virtualizerStrength / 10
        loading = false

        return AlertDialog.Builder(activity).setView(b.root).create().apply {
            setCancelable(true)
            setCanceledOnTouchOutside(true)
            show()
        }
    }

    /** s(): "60Hz", "14.0kHz" */
    private fun label(hz: Float): String {
        val i = (hz * 1000f).toInt()
        return when {
            i < 1000 -> String.format(Locale.US, "%.1fHz", i * 0.001f)
            i >= 1000000 -> String.format(Locale.US, "%.1fkHz", i * 1.0E-6f)
            else -> "${i / 1000}Hz"
        }
    }
}
