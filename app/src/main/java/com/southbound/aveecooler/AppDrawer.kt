package com.southbound.aveecooler

import android.app.Activity
import android.content.pm.ActivityInfo
import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.Toast
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.southbound.aveecooler.databinding.ItemDrawerBinding

/** Avee 1.2's side menu, shared by the main screen and the visualizer (so it opens over either one). */
object AppDrawer {
    enum class Dest { LIBRARY, QUEUE, VISUALIZER, EQUALIZER, SETTINGS }

    fun build(act: Activity, box: LinearLayout, theme: AveeTheme, onPick: (Dest) -> Unit) {
        box.removeAllViews()
        val inflater = LayoutInflater.from(act)
        val d = act.resources.displayMetrics.density
        fun item(icon: Int, label: Int, switchOn: Boolean? = null, action: () -> Unit) {
            val row = ItemDrawerBinding.inflate(inflater, box, false)
            row.drawerIcon.setImageResource(icon)
            row.drawerIcon.imageTintList = ColorStateList.valueOf(theme.text)
            row.drawerLabel.setText(label)
            row.drawerLabel.setTextColor(theme.text)
            if (switchOn != null) {
                row.drawerSwitch.visibility = View.VISIBLE
                row.drawerSwitch.isChecked = switchOn
            }
            row.root.setOnClickListener { action() }
            box.addView(row.root)
        }
        fun divider() {
            box.addView(View(act).apply {
                setBackgroundColor(theme.divider)
                layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, (d + 0.5f).toInt()).apply {
                    topMargin = (6 * d).toInt(); bottomMargin = (6 * d).toInt()
                }
            })
        }
        val rebuild = { build(act, box, theme, onPick) }
        item(R.drawable.ic_library_2_s, R.string.menu_library) { onPick(Dest.LIBRARY) }
        item(R.drawable.ic_playlist4, R.string.menu_queue) { onPick(Dest.QUEUE) }
        item(R.drawable.ic_visual2, R.string.menu_visualizer) { onPick(Dest.VISUALIZER) }
        divider()
        item(R.drawable.ic_timer3, R.string.menu_sleep_timer, switchOn = AudioFx.sleepTimerOn) { showSleepTimer(act, rebuild) }
        item(R.drawable.ic_lock_rot3, R.string.menu_lock_orientation, switchOn = Prefs.bool(act, Prefs.LOCK_ORIENTATION)) {
            Prefs.setBool(act, Prefs.LOCK_ORIENTATION, !Prefs.bool(act, Prefs.LOCK_ORIENTATION))
            applyOrientationLock(act)
            rebuild()
        }
        item(R.drawable.ic_eq, R.string.menu_equalizer) { onPick(Dest.EQUALIZER) }
        item(R.drawable.ic_settings, R.string.menu_settings) { onPick(Dest.SETTINGS) }
    }

    fun applyOrientationLock(act: Activity) {
        act.requestedOrientation = if (Prefs.bool(act, Prefs.LOCK_ORIENTATION)) ActivityInfo.SCREEN_ORIENTATION_LOCKED
        else ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
    }

    fun showSleepTimer(act: Activity, after: () -> Unit) {
        val options = listOf(5, 10, 15, 20, 30, 45, 60, 90, 120)
        val labels = options.map { act.getString(R.string.minutes, it) }.toMutableList()
        if (AudioFx.sleepTimerOn) labels.add(0, act.getString(R.string.sleep_timer_off))
        MaterialAlertDialogBuilder(act)
            .setTitle(R.string.sleep_timer_title)
            .setItems(labels.toTypedArray()) { _, which ->
                val offset = if (AudioFx.sleepTimerOn) 1 else 0
                if (which < offset) {
                    AudioFx.cancelSleepTimer()
                    Toast.makeText(act, R.string.sleep_timer_cancelled, Toast.LENGTH_SHORT).show()
                } else {
                    val min = options[which - offset]
                    AudioFx.startSleepTimer(min)
                    Toast.makeText(act, act.getString(R.string.sleep_timer_set, min), Toast.LENGTH_SHORT).show()
                }
                after()
            }
            .show()
    }
}
