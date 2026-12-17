package com.southbound.aveecooler

import android.content.res.Configuration
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.DrawableCompat
import com.daaw.C2951Zg
import com.daaw.C3500bh
import com.daaw.InterfaceC3778ch
import java.lang.ref.WeakReference

/** 1.2's NavigationDrawerController (X61): which first-time tip comes up when. Its Premium reminder is left out. */
object Tips {
    const val EDITOR = "pref_hasSeenEditor7"
    const val EXPORT = "pref_hasSeenExport7"
    const val LIBRARY = "pref_hasSeenLibrary7"
    const val VISUALIZER = "pref_hasSeenVisualizer7"
    const val CHOOSER = "pref_hasSeenVisualizerChooser7"

    private var screen = WeakReference<MainActivity>(null)
    private val act get() = screen.get()?.takeIf { !it.isFinishing && !it.isDestroyed }
    private val handler = Handler(Looper.getMainLooper())
    private var bubble: C2951Zg? = null
    private var drawerOpen = false
    private var playing = false
    private var page = -1
    private var towardsOpen = false

    private fun has(key: String) = act?.let { Prefs.of(it).getBoolean(key, false) } ?: true
    fun seen(key: String) { act?.let { Prefs.setBool(it, key, true) } }

    // ---- what happens in the app

    fun created(a: MainActivity) {
        screen = WeakReference(a)
        bubble = null
        drawerOpen = false
        towardsOpen = false
    }

    /** x(): the main screen came to the front */
    fun resumed() { if (page == 0 && !has(LIBRARY)) handler.post { library() } }

    /** The Library's rows are new ones now; a tip that was pointing at an old one starts over. */
    fun libraryFilled() {
        if (page != 0 || has(LIBRARY)) return
        close()
        resumed()
    }

    /** y() */
    fun page(p: Int) {
        page = p
        if (p == 2 && playing) visualizer()
    }

    /** w() */
    fun playing(on: Boolean) {
        if (on == playing) return
        playing = on
        if (!on) return
        if (page == 2) { if (!has(VISUALIZER)) visualizer() } else handler.post { if (!has(VISUALIZER)) menu() }
    }

    /** t(): the template chooser was closed */
    fun afterChooser() { if (!has(EDITOR)) handler.post(::editor) }

    /** v(): the editor opened */
    fun editorShown() { seen(EDITOR); close() }

    /** A(): the editor was closed */
    fun afterEditor() { if (!has(EXPORT)) handler.post(::export) }

    /** c: the side menu's listener */
    fun drawerMoved() {
        if (!playing) return
        val opening = !drawerOpen
        if (opening == towardsOpen) return
        towardsOpen = opening
        close()
        if (opening) visualizerRow()
    }
    fun drawerOpened() { drawerOpen = true }
    fun drawerClosed() { drawerOpen = false }

    /** u(): the phone was turned */
    fun turned(@Suppress("UNUSED_PARAMETER") c: Configuration) { bubble?.run { j(); E() } }

    /** M(): true if there was one */
    fun close(): Boolean {
        val b = bubble ?: return false
        b.j()
        bubble = null
        return true
    }

    // ---- the tips

    /** N() */
    private fun visualizer() {
        seen(VISUALIZER)
        when {
            !has(CHOOSER) -> handler.postDelayed(::templates, 3000)
            !has(EDITOR) -> handler.postDelayed(::editor, 2000)
            !has(EXPORT) -> handler.postDelayed(::export, 2000)
        }
    }

    private fun library(tries: Int = 10) {
        if (has(LIBRARY) || page != 0) return
        val row = act?.tipLibraryRow()
        // the list may not be laid out yet
        if (row != null) show(row, R.string.showcase_library) { if (tries > 0) handler.postDelayed({ library(tries - 1) }, 300) }
        else if (tries > 0) handler.postDelayed({ library(tries - 1) }, 200)
    }
    private fun menu() { if (drawerOpen) visualizerRow() else show(act?.tipMenuButton(), R.string.showcase_drawer_menu) }
    private fun templates() { if (!has(CHOOSER)) show(act?.findViewById(R.id.btnVisTemplates), R.string.showcase_templates) }
    private fun editor() { if (!has(EDITOR)) show(act?.findViewById(R.id.btnVisEdit), R.string.showcase_editor) }
    private fun export() { if (!has(EXPORT)) show(act?.findViewById(R.id.btnVisExport), R.string.showcase_export) }
    private fun visualizerRow() { if (!has(VISUALIZER)) show(act?.findViewById(R.id.menu_visual), R.string.showcase_visualizer) }

    /** K() */
    private fun show(target: View?, text: Int, lost: () -> Unit = {}) {
        val a = act ?: return
        if (!Prefs.bool(a, Prefs.TIPS)) return
        if (target == null || bubble != null || drawerOpen || dialogOpen(a)) return
        val cross = ContextCompat.getDrawable(a, R.drawable.ic_close)?.let { d ->
            DrawableCompat.unwrap<android.graphics.drawable.Drawable>(DrawableCompat.wrap(d).also { DrawableCompat.setTint(it, -16777216) })
        }
        bubble = C3500bh(a).E(a.getString(text)).C(target).c(-1).D(-16777216).e(cross).z(object : InterfaceC3778ch {
            override fun a(b: C2951Zg) {}
            override fun b(b: C2951Zg) = gone(b)
            override fun c(b: C2951Zg) = gone(b)
            override fun d(b: C2951Zg) { gone(b); target.performClick() }
            private fun gone(b: C2951Zg) { b.j(); bubble = null }
        }).A()
        bubble?.let { b -> b.lost = Runnable { if (bubble === b) { bubble = null; lost() } } }
    }

    /** a.b() */
    @Suppress("DEPRECATION")
    private fun dialogOpen(a: MainActivity) = a.fragmentManager.fragments.any {
        it.javaClass.name.contains("Dialog") && (it.isVisible || (it as? android.app.DialogFragment)?.dialog?.isShowing == true)
    }
}
