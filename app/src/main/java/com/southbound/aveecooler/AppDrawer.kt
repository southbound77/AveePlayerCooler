package com.southbound.aveecooler

import android.app.Activity
import android.content.pm.ActivityInfo
import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout

/** Avee 1.2's side menu, shared by the main screen and the visualizer (so it opens over either one). */
object AppDrawer {
    enum class Dest { LIBRARY, QUEUE, VISUALIZER, EQUALIZER, SETTINGS }

    /** Wires up 1.2's NavigationView (menu drawer_main_menu, switches drawer_layout_switch*). */
    fun build(act: Activity, nav: com.google.android.material.navigation.NavigationView, onPick: (Dest) -> Unit) {
        fun switchOf(id: Int) = nav.menu.findItem(id)?.actionView?.findViewById<androidx.appcompat.widget.SwitchCompat>(R.id.drawer_switch)
        fun refresh() {
            switchOf(R.id.menu_sleep_timer)?.isChecked = SleepTimer.on
            switchOf(R.id.menu_lock_orient)?.isChecked = Prefs.bool(act, Prefs.LOCK_ORIENTATION)
        }
        for (id in listOf(R.id.menu_sleep_timer, R.id.menu_lock_orient)) switchOf(id)?.apply {
            isClickable = false; isFocusable = false
        }
        refresh()
        SleepTimer.onChange = { refresh() }
        nav.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_lib -> onPick(Dest.LIBRARY)
                R.id.menu_queue -> onPick(Dest.QUEUE)
                R.id.menu_visual -> onPick(Dest.VISUALIZER)
                R.id.menu_sleep_timer -> SleepTimer.toggle(act)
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
}
