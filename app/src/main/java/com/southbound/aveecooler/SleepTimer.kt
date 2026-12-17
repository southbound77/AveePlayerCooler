package com.southbound.aveecooler

import android.app.Activity
import android.app.AlertDialog
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.TextView
import com.shawnlin.numberpicker.NumberPicker
import java.util.Calendar
import java.util.Date
import java.util.Timer
import java.util.TimerTask

/** 1.2's SleepTimer: pauses the music at a time of day. */
object SleepTimer {
    var on = false
        private set
    var at = Date()
        private set
    private var timer: Timer? = null

    /** The side menu's switch. */
    var onChange: (() -> Unit)? = null

    /** SleepTimer.b() */
    fun set(on: Boolean, date: Date) {
        this.on = on
        at = date
        timer?.cancel()
        timer = null
        if (on) timer = Timer().apply {
            schedule(object : TimerTask() {
                override fun run() { Handler(Looper.getMainLooper()).post { done(this@apply) } }
            }, date)
        }
        onChange?.invoke()
    }

    /** SleepTimer.d() */
    private fun done(t: Timer) {
        if (timer !== t) return
        set(false, at)
        AudioFx.pausePlayer()
    }

    /** KT0: the menu's switch opens the dialog, or turns the timer off. */
    fun toggle(act: Activity) = if (on) set(false, at) else show(act)

    /** 1.2's LT0: which hour and minute to stop at. */
    private fun show(act: Activity) {
        val root = View.inflate(act, R.layout.dialog_sleep_timer, null)
        val minute = root.findViewById<NumberPicker>(R.id.numberPickerM)
        val hour = root.findViewById<NumberPicker>(R.id.numberPickerH)
        val status = root.findViewById<TextView>(R.id.txtStatus)
        val colour = status.currentTextColor
        var stop = at

        // f(): the next time the clock shows this
        fun read() {
            val c = Calendar.getInstance()
            c.set(Calendar.HOUR_OF_DAY, hour.value)
            c.set(Calendar.MINUTE, minute.value)
            c.set(Calendar.SECOND, 0)
            if (c.before(Calendar.getInstance())) c.add(Calendar.HOUR_OF_DAY, 24)
            stop = Date(c.timeInMillis)
        }

        val start = Calendar.getInstance().apply { time = stop }
        minute.maxValue = 59
        minute.minValue = 0
        minute.value = start.get(Calendar.MINUTE)
        hour.maxValue = 23
        hour.minValue = 0
        hour.value = start.get(Calendar.HOUR_OF_DAY)
        for (p in listOf(hour, minute)) {
            p.setDividerColor(colour)
            p.setSelectedTextColor(colour)
            p.setTextColor(colour)
            p.setOnValueChangedListener { _, _, _ -> read() }
        }
        val tick = object : Runnable {
            override fun run() {
                val left = ((stop.time - Date().time) / 1000).toInt()
                status.text = "${status.resources.getText(R.string.dialog_timer_remaining)} ${two(left / 3600)}:${two(left % 3600 / 60)}:${two(left % 60)}"
                status.postDelayed(this, 1000)
            }
        }
        AlertDialog.Builder(act)
            .setView(root)
            .setTitle(R.string.dialog_sleep_timer_title)
            .setPositiveButton(R.string.dialog_set_timer) { _, _ -> read(); set(true, stop) }
            .setNegativeButton(R.string.dialog_cancel_timer) { _, _ -> read(); set(false, stop) }
            .setOnDismissListener { status.removeCallbacks(tick); onChange?.invoke() }
            .show()
        tick.run()
    }

    /** AbstractC0405Bb1.H */
    private fun two(i: Int) = if (i / 10 != 0) "$i" else "0$i"
}
