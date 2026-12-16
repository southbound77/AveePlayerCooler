package com.southbound.aveecooler

import android.app.Activity
import android.content.pm.ActivityInfo
import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog

/** Avee 1.2's side menu, shared by the main screen and the visualizer (so it opens over either one). */
object AppDrawer {
    enum class Dest { LIBRARY, QUEUE, VISUALIZER, EQUALIZER, SETTINGS }

    /** Wires up 1.2's NavigationView (menu drawer_main_menu, switches drawer_layout_switch*). */
    fun build(act: Activity, nav: com.google.android.material.navigation.NavigationView, onPick: (Dest) -> Unit) {
        fun switchOf(id: Int) = nav.menu.findItem(id)?.actionView?.findViewById<androidx.appcompat.widget.SwitchCompat>(R.id.drawer_switch)
        fun refresh() {
            switchOf(R.id.menu_sleep_timer)?.isChecked = AudioFx.sleepTimerOn
            switchOf(R.id.menu_lock_orient)?.isChecked = Prefs.bool(act, Prefs.LOCK_ORIENTATION)
        }
        for (id in listOf(R.id.menu_sleep_timer, R.id.menu_lock_orient)) switchOf(id)?.apply {
            isClickable = false; isFocusable = false
        }
        refresh()
        nav.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_lib -> onPick(Dest.LIBRARY)
                R.id.menu_queue -> onPick(Dest.QUEUE)
                R.id.menu_visual -> onPick(Dest.VISUALIZER)
                R.id.menu_sleep_timer -> showSleepTimer(act) { refresh() }
                R.id.menu_lock_orient -> {
                    Prefs.setBool(act, Prefs.LOCK_ORIENTATION, !Prefs.bool(act, Prefs.LOCK_ORIENTATION))
                    applyOrientationLock(act)
                    refresh()
                }
                R.id.menu_equalizer -> onPick(Dest.EQUALIZER)
                R.id.menu_settings -> onPick(Dest.SETTINGS)
            }
            false
        }
    }

    fun applyOrientationLock(act: Activity) {
        act.requestedOrientation = if (Prefs.bool(act, Prefs.LOCK_ORIENTATION)) ActivityInfo.SCREEN_ORIENTATION_LOCKED
        else ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
    }

    fun showSleepTimer(act: Activity, after: () -> Unit) {
        val options = listOf(5, 10, 15, 20, 30, 45, 60, 90, 120)
        val labels = options.map { act.getString(R.string.minutes, it) }.toMutableList()
        if (AudioFx.sleepTimerOn) labels.add(0, act.getString(R.string.sleep_timer_off))
        AlertDialog.Builder(act)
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
