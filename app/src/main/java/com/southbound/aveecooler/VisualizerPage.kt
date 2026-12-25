package com.southbound.aveecooler

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.media.AudioManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.OpenableColumns
import android.util.Log
import android.util.Size
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.C
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.common.util.concurrent.ListenableFuture
import com.southbound.aveecooler.databinding.ActivityVisualizerBinding
import com.daaw.avee.comp.Visualizer.VisualizerViewCore
import com.southbound.vizengine.VizTemplates
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale

/**
 * The visualizer page (third page of the main swipe pager, 1.2's PlayerFragment), laid out like Avee 1.2: ☰ / templates grid / edit / export on top,
 * the player bar at the bottom, and Avee's engine drawing the real templates in between.
 * Falls back to the Classic view if the engine fails.
 */
@UnstableApi
class VisualizerPage(
    private val act: MainActivity,
    /** Opens the app's side menu (shared with Library and Queue). */
    private val openMenu: () -> Unit,
) : android.content.ContextWrapper(act), androidx.lifecycle.DefaultLifecycleObserver {

    val b: ActivityVisualizerBinding = ActivityVisualizerBinding.inflate(act.layoutInflater)
    private val layoutInflater get() = act.layoutInflater
    private val lifecycleScope get() = act.lifecycleScope
    private val intent get() = act.intent
    private fun <I, O> registerForActivityResult(c: androidx.activity.result.contract.ActivityResultContract<I, O>, cb: androidx.activity.result.ActivityResultCallback<O>) =
        act.registerForActivityResult(c, cb)

    /** True while this page is (even partly) on screen; the engine only draws then. */
    private var pageVisible = false
    fun setPageVisible(v: Boolean) {
        if (v == pageVisible) return
        pageVisible = v
        updateRunning()
        if (v) { setBarsVisible(true) } else { handler.removeCallbacks(hideBars); showGrid(false); setSystemBarsHidden(false); barsVisible = true; b.visTopBar.run { animate().cancel(); alpha = 1f; visibility = View.VISIBLE } }
    }
    private fun updateRunning() {
        val run = started && pageVisible
        classic?.running = run
        engine?.let { drawing(it, run) }
    }
    /**
     * 1.2 never calls GLSurfaceView's onPause / onResume (PlayerFragment): pausing throws away the graphics context, and the
     * engine then deletes pictures by their old numbers, which by that time belong to new ones. So the context is always
     * kept, like 1.2. Vizee only: nothing is drawn while the page is out of sight (1.2 goes on drawing), to save battery.
     */
    private fun drawing(v: VisualizerViewCore, on: Boolean) {
        LagWatch.drawingAgain()
        v.renderMode = if (on) android.opengl.GLSurfaceView.RENDERMODE_CONTINUOUSLY else android.opengl.GLSurfaceView.RENDERMODE_WHEN_DIRTY
    }
    /** The pager must not take swipes while the editor or the chooser is open. */
    val blocksSwipe get() = editorOpen || chooserOpen
    /** 1.2.252's engine view (VisualizerViewCore), driven by its VisualizerController glue. */
    private var engine: VisualizerViewCore? = null
    /** the visualizer the engine shows (1.2: AppSettings.I) */
    @Volatile private var shownId = DEFAULT_TEMPLATE
    // playback state for the engine thread (1.2: NowPlayingState)
    @Volatile private var playPos = 0L
    @Volatile private var playPosAt = 0L
    @Volatile private var playing = false
    @Volatile private var playDuration = 0L
    private var classic: VisualizerView? = null
    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null
    private var artForId: String? = null
    private var artPath: String = ""
    private var started = false
    private var userSeeking = false
    private var barsVisible = true
    private val handler = Handler(Looper.getMainLooper())
    private val hideBars = Runnable { if (pageVisible && Prefs.bool(this, Prefs.VIS_AUTO_MAXIMIZE)) setBarsVisible(false) }
    private val ticker = object : Runnable {
        override fun run() {
            updateProgress()
            controller?.let { c -> playPos = c.currentPosition; playPosAt = android.os.SystemClock.elapsedRealtime(); playing = c.isPlaying }
            handler.postDelayed(this, 500)
        }
    }
    private val smokeTest by lazy {
        (applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0 &&
            intent.getBooleanExtra("smokeTest", false)
    }


    private val listener = object : Player.Listener {
        override fun onEvents(player: Player, events: Player.Events) = refresh()
    }

    /** Called once by MainActivity from its onCreate (activity-result launchers must exist by then). */
    fun create() {
        act.lifecycle.addObserver(this)
        // 1.2's editor dialog survives rotation on its own; point it at this (new) page
        com.daaw.EditorHost.page = editorHost
        com.daaw.VisualizerChooseDialog.host = chooserHost
        com.daaw.EditorController.install()
        setupBars()

        showTemplate(Prefs.int(this, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE))
    }

    /** The toolbar sits under the status bar whether or not that is showing (1.2: status_bar_height + actionBarSize). */
    fun setTopInset(top: Int) = b.visTopBar.updatePadding(top = top)

    private fun setupBars() {
        b.btnVisMenu.setOnClickListener { openMenu() }
        b.btnVisTemplates.setOnClickListener { Tips.close(); showGrid(true) }
        b.btnVisEdit.setOnClickListener { Tips.close(); openEditor() }
        b.btnVisExport.setOnClickListener { Tips.close(); Tips.seen(Tips.EXPORT); openExport() }

        // tap the visualizer to show/hide the bars
        b.visHost.setOnClickListener { setBarsVisible(!barsVisible) }
    }

    // ---------------------------------------------------------------- video export (1.2's VisualizerVideoExporter)

    private var export: com.daaw.VisualizerVideoExporter? = null
    private val exportHost = object : com.daaw.VisualizerVideoExporter.Host {
        override fun activity(): android.app.Activity = act
        override fun title() = controller?.currentMediaItem?.let { controller?.mediaMetadata?.title?.toString() }
        override fun durationMs() = controller?.duration?.takeIf { it != C.TIME_UNSET } ?: 0L
        override fun setting(key: String) = Prefs.of(act).getString(key, "")!!
        override fun setSetting(key: String, value: String) = Prefs.of(act).edit().putString(key, value).apply()
        override fun globalSession() = glueHost.globalSession()
        override fun audioVisOffsetMs() = glueHost.audioVisOffsetMs()
        override fun playFrom(ms: Long) { PlaybackService.running?.playFrom(ms) }
        override fun pause() { controller?.pause() }
        override fun exporting(on: Boolean) {
            PlaybackService.running?.exporting(on)
            act.requestedOrientation = if (on || Prefs.bool(act, Prefs.LOCK_ORIENTATION)) android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LOCKED
                else android.content.pm.ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
            if (on) act.window.addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            else act.window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
        override fun toast(text: String) = LibraryDialogs.toast(act, text)
    }

    private fun openExport() {
        val eng = engine
        Log.i(TAG, "export button, engine=${eng != null}")
        if (eng == null) return
        val x = export ?: com.daaw.VisualizerVideoExporter.install(exportHost).also { export = it }
        x.e = eng
        com.daaw.VisExportDialog.p()
    }

    /** True while the visualizer is fullscreen (controls hidden). */
    val fullscreen get() = !barsVisible

    /** MainActivity.C1 / D1: the toolbar fades (StatusBarUtils.v / r), the player bar slides. */
    private fun setBarsVisible(show: Boolean) {
        barsVisible = show
        maximizeTimer(show)
        val bar = b.visTopBar
        val ms = resources.getInteger(android.R.integer.config_shortAnimTime).toLong()
        bar.animate().cancel()
        if (show) {
            bar.animate().withEndAction(null)
            bar.visibility = View.VISIBLE
            bar.animate().alpha(1f).setDuration(ms)
        } else bar.animate().withEndAction { bar.visibility = View.INVISIBLE }.alpha(0f).setDuration(ms)
        // 1.2: fullscreen slides the shared player bar away (PlaybackUiController.p(0))
        act.controlsForPage()
        // like 1.2: hiding the controls also hides the phone's status and navigation bars
        setSystemBarsHidden(!show && pageVisible)
    }

    private fun setSystemBarsHidden(hide: Boolean) {
        val c = androidx.core.view.WindowCompat.getInsetsController(act.window, act.window.decorView)
        if (hide) {
            c.systemBarsBehavior = androidx.core.view.WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            c.hide(androidx.core.view.WindowInsetsCompat.Type.systemBars())
        } else {
            c.show(androidx.core.view.WindowInsetsCompat.Type.systemBars())
        }
    }

    /** "Video/Visualizer auto maximize" (MainActivity.v1): every touch starts the wait over. */
    fun maximizeTimer(restart: Boolean = true) {
        if (!Prefs.bool(this, Prefs.VIS_AUTO_MAXIMIZE)) return
        handler.removeCallbacks(hideBars)
        if (restart) handler.postDelayed(hideBars, resources.getInteger(R.integer.video_maximize_timeout).toLong())
    }

    // ---------------------------------------------------------------- template chooser (1.2's VisualizerChooseDialog)

    private val library by lazy { TemplateLibrary(this) }
    private val chooserOpen get() = com.daaw.VisualizerChooseDialog.e()?.dialog?.isShowing == true

    private fun showGrid(show: Boolean) {
        val open = com.daaw.VisualizerChooseDialog.e()?.takeIf { chooserOpen }
        if (show && open == null) com.daaw.VisualizerChooseDialog.d()
        if (!show) open?.dismissAllowingStateLoss()
    }

    /** What 1.2's VisualizerController (C1994e .. C1999j) and ThemePackageIO do for the chooser. */
    private val chooserHost = object : com.daaw.VisualizerChooseDialog.Host {
        private fun again() { com.daaw.VisualizerChooseDialog.e()?.g() }

        override fun list(out: MutableList<com.daaw.ThemeSearchFilter>): Int {
            library.allIds().mapTo(out) { com.daaw.ThemeSearchFilter(it, library.isBuiltIn(it)) }
            return Prefs.int(this@VisualizerPage, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE)
        }
        override fun pictures(of: MutableList<com.daaw.ThemeSearchFilter>, done: com.daaw.Action1) {
            val ids = of.map { it.a }
            ensureThumbs { lifecycleScope.launch { done.invoke(withContext(Dispatchers.IO) { ids.map { loadThumb(it) } }) } }
        }
        override fun use(one: com.daaw.ThemeSearchFilter) {
            Prefs.setInt(this@VisualizerPage, Prefs.VIS_TEMPLATE, one.a)
            showTemplate(one.a)
        }
        override fun removeTapped(one: com.daaw.ThemeSearchFilter?) {
            if (one != null) LibraryDialogs.toast(this@VisualizerPage, getString(R.string.hold_to_remove_vis))
        }
        override fun remove(one: com.daaw.ThemeSearchFilter?) {
            if (one != null && !one.b) { library.remove(one.a); again() }
        }
        override fun duplicate(one: com.daaw.ThemeSearchFilter?) {
            if (one != null) added(library.duplicate(one.a))
        }
        private fun added(id: Int) = when (id) {
            -1 -> LibraryDialogs.toast(this@VisualizerPage, getString(R.string.vis_error_duplicating))
            -2 -> Unit
            else -> again()
        }
        override fun save(one: com.daaw.ThemeSearchFilter?) {
            if (one == null) return
            val at = android.os.SystemClock.elapsedRealtime()
            val ok = library.save(one.a) // right away, like 1.2
            Log.i(TAG, "saved template ${one.a}: $ok, ${android.os.SystemClock.elapsedRealtime() - at} ms")
            LibraryDialogs.toast(this@VisualizerPage, getString(if (ok) R.string.saved_viz_in else R.string.vis_save_failed))
        }
        override fun load(file: Uri) {
            lifecycleScope.launch {
                val id = withContext(Dispatchers.IO) {
                    try { library.load(file) } catch (e: Exception) { Log.w(TAG, "load failed", e); null }
                }
                if (id == null) LibraryDialogs.toast(this@VisualizerPage, getString(R.string.vis_load_failed)) else added(id)
            }
        }
        override fun shown() = Tips.seen(Tips.CHOOSER)
        override fun closed() = Tips.afterChooser()
    }

    private val tilesCount get() = library.allIds().size

    private fun loadThumb(id: Int): Bitmap? {
        val f = library.thumbFile(id)
        return if (f.exists()) BitmapFactory.decodeFile(f.absolutePath) else null
    }

    private var thumbsRendering = false
    private val thumbsWaiting = mutableListOf<() -> Unit>()

    /** Draws every missing tile in one go with 1.2.252's own software renderer (VisualizerController.C1995f), and caches them. */
    private fun ensureThumbs(done: () -> Unit) {
        thumbsWaiting += done
        if (thumbsRendering) return
        fun finish() { thumbsRendering = false; val w = thumbsWaiting.toList(); thumbsWaiting.clear(); w.forEach { it() } }
        thumbsRendering = true
        installGlue()
        lifecycleScope.launch {
            withContext(Dispatchers.Default) {
                for (round in 1..3) { // one may be added while the others are drawn
                    val missing = library.allIds().filter { !library.thumbFile(it).exists() }
                    if (missing.isEmpty()) break
                    val bmps = try {
                        @Suppress("UNCHECKED_CAST")
                        com.daaw.VisualizerController.get()!!.renderThumbnails(missing) as List<Bitmap?>
                    } catch (e: Throwable) { Log.w(TAG, "thumbnails failed", e); emptyList() }
                    bmps.forEachIndexed { i, bmp ->
                        if (bmp != null) runCatching {
                            library.thumbFile(missing[i]).outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
                        }
                    }
                }
            }
            finish()
        }
    }

    // ---------------------------------------------------------------- templates

    private fun showTemplate(id: Int) {
        if (id < 0) {
            useClassic()
            return
        }
        shownId = if (library.exists(id)) id else DEFAULT_TEMPLATE
        val e = engine
        if (e == null) useEngine() else e.k()
        if (!smokeTest) handler.postDelayed({ ensureThumbs { } }, 1500)
    }

    /** What 1.2's AppSettings / NowPlayingState gave the engine. */
    private val glueHost = object : com.daaw.VisualizerController.Host {
        override fun currentVisId() = shownId
        override fun currentTheme(): com.daaw.ThemeData? = com.daaw.VisualizerController.Q(shownId, null)
        override fun prefBool(key: String, def: Boolean) = Prefs.of(this@VisualizerPage).getBoolean(key, def)
        override fun audioVisOffsetMs() = Prefs.int(this@VisualizerPage, Prefs.VIS_AUDIO_OFFSET, 10)
        override fun globalSession() = Prefs.of(this@VisualizerPage).getBoolean("pref_visualizerGlobalSession", true)
        override fun isPlaying() = playing
        override fun durationMs() = playDuration
        override fun positionMs(): Long = if (playing) playPos + (android.os.SystemClock.elapsedRealtime() - playPosAt) else playPos
        override fun workspaceDir(visId: Int): File = library.dir(visId)
        override fun savedThemeJson(visId: Int): String? =
            library.savedJson(visId)
        override fun saveTheme(visId: Int, themeData: com.daaw.ThemeData) {
            runCatching { library.saveJson(visId, themeData.o()) }
        }
    }

    private fun installGlue(): com.daaw.VisualizerController = com.daaw.VisualizerController.install(glueHost)

    private fun useEngine(): VisualizerViewCore {
        engine?.let { return it }
        classic?.let { it.running = false; b.visHost.removeView(it) }
        classic = null
        val glue = installGlue()
        val v = VisualizerViewCore(act, null)
        glue.attach(v)
        // GLSurfaceView swallows taps, so forward them to the show/hide toggle
        v.setOnClickListener { setBarsVisible(!barsVisible) }
        b.visHost.addView(v, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        engine = v
        drawing(v, started && pageVisible)
        pushTrackInfo()
        return v
    }

    private fun useClassic() {
        engine?.let { b.visHost.removeView(it) }
        engine = null
        if (classic == null) {
            val v = VisualizerView(act)
            v.delayMs = 200 + Prefs.int(this, Prefs.VIS_AUDIO_OFFSET, 10)
            v.setOnClickListener { setBarsVisible(!barsVisible) }
            b.visHost.addView(v, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
            classic = v
        }
        classic?.running = started && pageVisible
        artForId = null
        refresh()
    }

    // ---------------------------------------------------------------- editor (pencil)
    // The editor is 1.2.252's own CustomizeVisDialog (com.daaw.*). This page only does what
    // 1.2's VisualizerController / VisualizerViewCore did for it: see com.daaw.EditorHost.

    private val editorOpen get() = com.daaw.CustomizeVisDialog.k()?.let { it.isAdded } == true
    private var editingId = -1
    private var editTheme: com.daaw.ThemeData? = null

    /** Reads the live theme back from the engine, the way 1.2 does (VisualizerController.d / E: VisualizerViewCore.i / h). */
    private fun readLive(eng: VisualizerViewCore, cb: (com.daaw.ThemeData) -> Unit) {
        val t = com.daaw.ThemeData.createDefault()
        eng.i(t, com.daaw.NoopErrorReporter(), com.daaw.Action1 { handler.post { cb(t) } })
    }

    private val editorHost = object : com.daaw.EditorHost.Page {
        // 1.2: VisualizerController.K -> VisualizerViewCore.n (apply), then a0 -> d (read back into the dialog)
        override fun applyAndRead(theme: com.daaw.ThemeData, onLive: com.daaw.Action1) {
            val eng = engine ?: return
            editTheme = theme
            eng.n(theme, com.daaw.Action1 { readLive(eng) { t -> editTheme = t; onLive.invoke(t) } })
        }
        override fun apply(theme: com.daaw.ThemeData) {
            editTheme = theme
            engine?.n(theme, null)
        }
        override fun save(visId: Int, theme: com.daaw.ThemeData) {
            editTheme = theme
            saveEdited(visId, theme)
        }
        override fun resetToTemplate(visId: Int, theme: com.daaw.ThemeData) {
            // VisualizerController.J
            val t = com.daaw.BuiltinThemes.getInstance().b(if (library.isBuiltIn(visId)) visId else theme.h()) ?: return
            applyAndRead(t, com.daaw.Action1 { live ->
                val lt = live as com.daaw.ThemeData
                com.daaw.CustomizeVisDialog.k()?.x(lt, true, -1)
                save(visId, lt)
            })
        }
        // 1.2: VisualizerViewCore.p(3, element _id)
        override fun highlight(index: Int) {
            if (index < 0) return
            engine?.p(3, index)
        }
        override fun workspaceDir(): File = library.dir(curEditId()).apply { mkdirs() }
        @Suppress("DEPRECATION")
        override fun fragmentManager(): android.app.FragmentManager? = if (act.isFinishing) null else act.fragmentManager
        override fun onEditorShown(shown: Boolean) {
            // 1.2 hides the player UI when the editor opens (not again when the screen turns)
            if (shown) { if (editingId >= 0) setBarsVisible(false) } else { onEditorClosed() }
        }
    }

    /** The visualizer being edited; after a rotation 1.2's dialog comes back by itself and knows it. */
    private fun curEditId() = if (editingId >= 0) editingId else (com.daaw.CustomizeVisDialog.k()?.arg1 ?: -1)

    /** VisualizerController.E: 1.2's editor on the visualizer in use, a built-in one included. */
    private fun openEditor() {
        val eng = engine
        if (eng == null || editorOpen) {
            if (eng == null) LibraryDialogs.toast(this, getString(R.string.vis_editor_needs_engine))
            return
        }
        com.daaw.EditorHost.page = editorHost
        com.daaw.EditorController.install()
        val id = shownId
        eng.queueEvent {
            val t = com.daaw.ThemeData.createDefault()
            eng.h(t, com.daaw.NoopErrorReporter())
            handler.post {
                if (editorOpen) return@post
                editingId = id
                editTheme = t
                com.daaw.EditorController.open(id, t, com.daaw.ElementFactory.getTypeNames())
            }
        }
    }

    private fun onEditorClosed() {
        setBarsVisible(true)
        editingId = -1
        editTheme = null
    }

    private fun saveEdited(visId: Int, theme: com.daaw.ThemeData) {
        val id = if (visId >= 0) visId else editingId
        if (id < 0) return
        val json = theme.o()
        // one after the other, so that the last change is the one that stays
        saver.execute { try { library.saveJson(id, json) } catch (e: Exception) { Log.w(TAG, "saving failed", e) } }
    }

    private val saver = java.util.concurrent.Executors.newSingleThreadExecutor()

    // ---------------------------------------------------------------- playback

    override fun onStart(owner: androidx.lifecycle.LifecycleOwner) {
        started = true
        updateRunning()
        handler.post(ticker)
        val future = MediaController.Builder(this, SessionToken(this, ComponentName(this, PlaybackService::class.java))).buildAsync()
        controllerFuture = future
        future.addListener({
            val c = try { future.get() } catch (e: Exception) { return@addListener }
            controller = c
            c.addListener(listener)
            refresh()
        }, ContextCompat.getMainExecutor(this))
    }

    override fun onStop(owner: androidx.lifecycle.LifecycleOwner) {
        started = false
        updateRunning()
        handler.removeCallbacks(ticker)
        handler.removeCallbacks(hideBars)
        controller?.removeListener(listener)
        controller = null
        controllerFuture?.let { MediaController.releaseFuture(it) }
        controllerFuture = null
    }

    override fun onDestroy(owner: androidx.lifecycle.LifecycleOwner) {
        handler.removeCallbacksAndMessages(null)
        saver.shutdown()
    }

    private fun formatTime(ms: Long): String {
        val s = (ms / 1000).coerceAtLeast(0)
        return String.format(Locale.US, "%d:%02d", s / 60, s % 60)
    }

    private fun updateProgress() {}

    /** 1.2: the engine reads the song from NowPlayingState / TrackCollection.TrackInfo (see VisualizerController.Host). */
    private fun pushTrackInfo() {
        val c = controller
        val md = c?.mediaMetadata
        playDuration = c?.duration?.takeIf { it != C.TIME_UNSET } ?: 0L
        playPos = c?.currentPosition ?: 0L
        playPosAt = android.os.SystemClock.elapsedRealtime()
        playing = c?.isPlaying == true
        if (c != null) Tips.playing(playing) // not known yet is not "stopped": the tip would come again after a change of color theme
        val mediaId = c?.currentMediaItem?.mediaId
        val songId = mediaId?.toLongOrNull()
        val song = songId?.let { sid -> MusicLibrary.songs.firstOrNull { it.id == sid } }
        val uri = song?.uri ?: c?.currentMediaItem?.requestMetadata?.mediaUri
        com.daaw.VisualizerController.track = if (c?.currentMediaItem == null) null else com.daaw.VisualizerController.TrackInfo(
            uri, songId ?: -1L,
            md?.title?.toString() ?: "",
            md?.albumTitle?.toString() ?: "",
            md?.artist?.toString() ?: "",
            artPath.ifEmpty { null },
        )
    }

    private fun refresh() {
        pushTrackInfo()
        updateProgress()
        val c = controller ?: return
        val mediaId = c.currentMediaItem?.mediaId
        val artBytes = c.mediaMetadata.artworkData
        // the player reads the song's own picture a moment after it starts, so that counts as a change too
        val id = "$mediaId:${artBytes?.size ?: 0}"
        if (id != artForId) {
            artForId = id
            val songId = mediaId?.toLongOrNull()
            val song = songId?.let { sid -> MusicLibrary.songs.firstOrNull { it.id == sid } }
            val uri = song?.uri ?: c.currentMediaItem?.requestMetadata?.mediaUri
            if (artBytes == null && uri == null) {
                classic?.art = null
                artPath = ""
                pushTrackInfo()
                return
            }
            lifecycleScope.launch {
                val result: Pair<Bitmap, String>? = withContext(Dispatchers.IO) {
                    try {
                        val bmp: Bitmap = artBytes?.let { BitmapFactory.decodeByteArray(it, 0, it.size) }
                            ?: uri?.let { u ->
                                runCatching {
                                    android.media.MediaMetadataRetriever().run {
                                        try { setDataSource(this@VisualizerPage, u); embeddedPicture } finally { release() }
                                    }
                                }.getOrNull()?.let { BitmapFactory.decodeByteArray(it, 0, it.size) }
                            }
                            ?: if (song != null && Build.VERSION.SDK_INT >= 29)
                                contentResolver.loadThumbnail(song.uri, Size(1024, 1024), null)
                            else return@withContext null
                        val f = File(cacheDir, "viz_art_${id.hashCode()}.png")
                        f.outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
                        bmp to f.absolutePath
                    } catch (e: Exception) { null }
                }
                if (artForId != id) return@launch
                if (result == null) {
                    classic?.art = null
                    artPath = ""
                    pushTrackInfo()
                    return@launch
                }
                classic?.art = result.first
                artPath = result.second
                // 1.2: image elements notice the new song's picture themselves (VisualizerViewCore.I -> G3 changes)
                pushTrackInfo()
            }
        }
    }

    // ---------------------------------------------------------------- automatic test

    /** Debug-only: cycles through every built-in template, logging and saving a picture of each. */
    fun runSmokeTemplates() {
        val out = File(getExternalFilesDir(null), "smoke").apply { mkdirs() }
        handler.postDelayed({ showGrid(true) }, 300)
        handler.postDelayed({
            Log.i("SMOKE", "viz grid tiles=$tilesCount")
            com.daaw.VisualizerChooseDialog.e()?.dialog?.window?.decorView?.let { v ->
                try {
                    val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
                    v.draw(android.graphics.Canvas(bmp))
                    File(File(getExternalFilesDir(null), "smoke"), "ui_6_chooser.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 90, it) }
                } catch (e: Exception) { Log.e("SMOKE", "chooser snap failed", e) }
            }
            showGrid(false)
        }, 900)
        val step = 2500L
        for (i in 0 until VizTemplates.BUILT_IN_COUNT) {
            handler.postDelayed({ showTemplate(i) }, 1000 + i * step)
            handler.postDelayed({
                val e = engine
                Log.i("SMOKE", "viz template=$i fps=${runCatching { e?.frameStats?.a() }.getOrNull() ?: -1} frameMs=${e?.frameTimeMs ?: -1}")
                captureEngine(File(out, "viz_%02d.png".format(i)))
            }, 1000 + i * step + step - 300)
        }
        // diagnostic copies of templates 1 and 10 with one feature changed each
        val variants = listOf(
            Triple(9, "orig", { _: org.json.JSONObject -> }),
        )
        val base = 1000 + VizTemplates.BUILT_IN_COUNT * step
        variants.forEachIndexed { k, (tpl, name, change) ->
            handler.postDelayed({
                try {
                    val json = org.json.JSONObject(assets.open("templates/visualizer_$tpl.json").bufferedReader().readText())
                    change(json)
                    useEngine().setThemeElementsUiTh(com.daaw.ThemeData.fromSavedString(json.toString()))
                } catch (e: Exception) {
                    Log.e("SMOKE", "variant $tpl-$name failed to build", e)
                }
            }, base + k * step)
            handler.postDelayed({
                Log.i("SMOKE", "viz variant $tpl-$name")
                captureEngine(File(out, "var_%02d_t%d_%s.png".format(k, tpl, name)))
            }, base + k * step + step - 300)
        }
        val edAt = base + variants.size * step
        handler.postDelayed({ showTemplate(1) }, edAt)
        handler.postDelayed({ openEditor() }, edAt + 1500)
        
        handler.postDelayed({
            Log.i("SMOKE", "viz editor open=$editorOpen")
            try {
                val v = act.window.decorView
                val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
                v.draw(android.graphics.Canvas(bmp))
                File(out, "ui_4_editor.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 90, it) }
            } catch (e: Exception) { Log.e("SMOKE", "editor snap failed", e) }
            captureEngine(File(out, "ui_5_editor_engine.png"))
        }, edAt + 5000)
        handler.postDelayed({ com.daaw.CustomizeVisDialog.k()?.dismissAllowingStateLoss() }, edAt + 6000)
        // chooser again once its tiles have been drawn
        handler.postDelayed({ showGrid(true) }, edAt + 6500)
        handler.postDelayed({
            com.daaw.VisualizerChooseDialog.e()?.dialog?.window?.decorView?.let { v ->
                try {
                    val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
                    v.draw(android.graphics.Canvas(bmp))
                    File(out, "ui_7_tiles.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 90, it) }
                } catch (e: Exception) { Log.e("SMOKE", "tiles snap failed", e) }
            }
            Log.i("SMOKE", "tiles rendered=${library.allIds().count { library.thumbFile(it).exists() }}")
            showGrid(false)
        }, edAt + 24000)
        // landscape: like 1.2 the screen is not rebuilt, it just lays out again
        handler.postDelayed({
            Log.i("SMOKE", "viz templates done")
            act.requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
            handler.postDelayed({ runSmokeLandscape() }, 3000)
        }, edAt + 25000)
    }

    /** Test helper: copies what the engine's surface shows into a PNG. */
    private fun captureEngine(file: File) {
        val v = engine ?: return
        if (v.width <= 0 || v.height <= 0 || Build.VERSION.SDK_INT < 24) return
        val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
        try {
            android.view.PixelCopy.request(v, bmp, { r ->
                if (r == android.view.PixelCopy.SUCCESS) lifecycleScope.launch(Dispatchers.IO) {
                    runCatching { file.outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) } }
                } else Log.e("SMOKE", "capture failed $r")
            }, handler)
        } catch (e: Exception) { Log.e("SMOKE", "capture failed", e) }
    }

    /** Smoke test, after rotating: the page, the Library page, then the editor with an element open. */
    fun runSmokeLandscape() {
        val out = File(getExternalFilesDir(null), "smoke").apply { mkdirs() }
        fun snap(name: String) = try {
            val v = act.window.decorView
            val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
            v.draw(android.graphics.Canvas(bmp))
            File(out, name).outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 90, it) }
        } catch (e: Exception) { Log.e("SMOKE", "$name failed", e) }
        handler.post { snap("ui_8_landscape.png") }
        handler.postDelayed({ openEditor() }, 1500)
        handler.postDelayed({ Log.i("SMOKE", "landscape page=$pageVisible engine=${engine != null} editor=$editorOpen") }, 2500)
        handler.postDelayed({ snap("ui_9_landscape_editor.png") }, 4500)
        handler.postDelayed({ com.daaw.CustomizeVisDialog.k()?.dismissAllowingStateLoss(); act.smokeShowLibrary() }, 5500)
        handler.postDelayed({ snap("ui_10_landscape_library.png"); Log.i("SMOKE", "landscape done") }, 7500)
    }

    companion object {
        private const val TAG = "VisualizerPage"
        // 1.2.252: AppSettings sets the visualizer in use to 14 on a fresh install (e0(I, 14))
        private const val DEFAULT_TEMPLATE = 14
    }
}
