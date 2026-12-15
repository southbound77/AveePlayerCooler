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
import android.widget.Toast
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
import com.daaw.avee.comp.Visualizer.CustomScene
import com.google.common.util.concurrent.ListenableFuture
import com.southbound.aveecooler.databinding.ActivityVisualizerBinding
import com.southbound.vizengine.VizGLView
import com.southbound.vizengine.VizHost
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
    /** Leaves this page (back press with nothing open, or "Queue" in the ⋯ menu). */
    private val leave: () -> Unit,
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
        if (v) { setBarsVisible(true) } else { handler.removeCallbacks(hideBars); showGrid(false); setSystemBarsHidden(false) }
    }
    private fun updateRunning() {
        val run = started && pageVisible
        classic?.running = run
        if (run) engine?.onResume() else engine?.onPause()
    }
    /** The pager must not take swipes while the editor or the chooser is open. */
    val blocksSwipe get() = editor != null || chooser != null
    private var engine: VizGLView? = null
    private var classic: VisualizerView? = null
    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null
    private var artForId: String? = null
    private var artPath: String = ""
    private var started = false
    private var userSeeking = false
    private var barsVisible = true
    private val handler = Handler(Looper.getMainLooper())
    private val hideBars = Runnable { setBarsVisible(false) }
    private val ticker = object : Runnable {
        override fun run() {
            updateProgress()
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

    private val pickTemplate = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) importCustom(uri)
    }

    /** Called once by MainActivity from its onCreate (activity-result launchers must exist by then). */
    fun create() {
        act.lifecycle.addObserver(this)

        ViewCompat.setOnApplyWindowInsetsListener(b.visRoot) { _, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            b.visTopBar.updatePadding(top = bars.top, left = bars.left + dp(8), right = bars.right + dp(8))
            b.visBottomBar.updatePadding(bottom = bars.bottom, left = bars.left + dp(4), right = bars.right + dp(4))
            insets
        }

        applyTheme()
        setupBars()


        showTemplate(Prefs.int(this, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE))
    }

    /** Back press while this page is showing; false = not handled here. */
    fun onBack(): Boolean {
        val ed = editor
        when {
            ed != null -> ed.onBack()
            chooser != null -> showGrid(false)
            else -> return false
        }
        return true
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    /** Player bar colours follow the app's colour theme, like in Avee. */
    private fun applyTheme() {
        val t = AveeTheme.current(this)
        val text = Color.WHITE
        val secondary = 0xB3FFFFFF.toInt()
        val accent = if (t.controlsHighlight == Color.WHITE || t.controlsHighlight == t.controlsBackground) Color.WHITE else t.controlsHighlight
        b.txtVisTitle.setTextColor(text)
        b.txtVisCurrent.setTextColor(secondary)
        b.txtVisDuration.setTextColor(secondary)
        val icons = ColorStateList.valueOf(text)
        for (v in listOf(b.btnVisVolume, b.btnVisPrev, b.btnVisPlay, b.btnVisNext, b.btnVisMore)) v.imageTintList = icons
        b.imgVisPlayRing.imageTintList = ColorStateList.valueOf(0x66FFFFFF)
        b.seekVis.progressTintList = ColorStateList.valueOf(accent)
        b.seekVis.progressBackgroundTintList = ColorStateList.valueOf(0x40FFFFFF)
    }

    private fun setupBars() {
        b.btnVisMenu.setOnClickListener { openMenu() }
        b.btnVisTemplates.setOnClickListener { showGrid(chooser == null) }
        b.btnVisEdit.setOnClickListener { openEditor() }
        b.btnVisExport.setOnClickListener { Toast.makeText(this, R.string.vis_export_soon, Toast.LENGTH_SHORT).show() }

        b.btnVisVolume.setOnClickListener { keepBars(VolumePopup(b.btnVisVolume) { EqualizerDialog.show(act) }) }
        b.btnVisPrev.setOnClickListener { controller?.seekToPrevious(); scheduleHide() }
        b.btnVisNext.setOnClickListener { controller?.seekToNext(); scheduleHide() }
        b.btnVisPlay.setOnClickListener {
            controller?.let { if (it.isPlaying) it.pause() else it.play() }
            scheduleHide()
        }
        b.btnVisMore.setOnClickListener { showMoreMenu() }
        b.txtVisTitle.isSelected = true // marquee

        b.seekVis.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    val d = controller?.duration ?: return
                    if (d > 0) b.txtVisCurrent.text = formatTime(d * progress / 1000)
                }
            }
            override fun onStartTrackingTouch(seekBar: SeekBar) { userSeeking = true; handler.removeCallbacks(hideBars) }
            override fun onStopTrackingTouch(seekBar: SeekBar) {
                userSeeking = false
                val c = controller
                if (c != null && c.duration > 0) c.seekTo(c.duration * seekBar.progress / 1000)
                scheduleHide()
            }
        })

        // tap the visualizer to show/hide the bars
        b.visHost.setOnClickListener { setBarsVisible(!barsVisible) }
    }

    /** 1.2's overflow grid (Native/Exo, video fit, switch to video, repeat). */
    private fun showMoreMenu() = keepBars(OverflowPopup(b.btnVisMore, controller))

    /** Bars stay up while a pop-up is open. */
    private fun keepBars(p: android.widget.PopupWindow) {
        handler.removeCallbacks(hideBars)
        p.setOnDismissListener { scheduleHide() }
    }

    private fun setBarsVisible(show: Boolean) {
        barsVisible = show
        val v = if (show) View.VISIBLE else View.GONE
        b.visTopBar.visibility = v
        b.visBottomBar.visibility = v
        // like 1.2: hiding the controls also hides the phone's status and navigation bars
        setSystemBarsHidden(!show && pageVisible)
        if (show) scheduleHide()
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

    /** "Video/Visualizer auto maximize": hide the bars after a few seconds. */
    private fun scheduleHide() {
        handler.removeCallbacks(hideBars)
        if (Prefs.bool(this, Prefs.VIS_AUTO_MAXIMIZE)) handler.postDelayed(hideBars, 4000)
    }

    // ---------------------------------------------------------------- template chooser (1.2's VisualizerChooseDialog)

    private val library by lazy { TemplateLibrary(this) }
    private var chooser: android.app.Dialog? = null
    private var chooserSelected = -1

    private val exportTemplate = registerForActivityResult(ActivityResultContracts.CreateDocument("application/octet-stream")) { uri ->
        if (uri == null) return@registerForActivityResult
        val id = chooserSelected
        lifecycleScope.launch {
            val ok = withContext(Dispatchers.IO) {
                try { contentResolver.openOutputStream(uri)!!.use { library.export(id, it) }; true } catch (e: Exception) { false }
            }
            Toast.makeText(this@VisualizerPage, if (ok) R.string.vis_saved_to_file else R.string.vis_load_failed, Toast.LENGTH_SHORT).show()
        }
    }

    private fun showGrid(show: Boolean) {
        if (!show) { chooser?.dismiss(); chooser = null; return }
        if (chooser != null) return
        val v = layoutInflater.inflate(R.layout.dialog_choose_vizstyle, null)
        val grid = v.findViewById<android.widget.GridLayout>(R.id.gridLayoutElements)
        val removeGroup = v.findViewById<androidx.constraintlayout.widget.Group>(R.id.btnRemove)
        val removeTxt = v.findViewById<TextView>(R.id.btnRemoveTxt)
        val removeIcon = v.findViewById<ImageView>(R.id.btnRemoveIcon)
        val selectedView = arrayOf<View?>(null)
        chooserSelected = Prefs.int(this, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE)

        fun markSelected(tile: View, id: Int) {
            selectedView[0]?.isSelected = false
            tile.isSelected = true
            selectedView[0] = tile
            chooserSelected = id
            val builtIn = library.isBuiltIn(id)
            removeGroup.isEnabled = !builtIn
            removeTxt.alpha = if (builtIn) 0.5f else 1f
            removeIcon.alpha = if (builtIn) 0.5f else 1f
        }

        fun fill() {
            grid.removeAllViews()
            val ids = library.allIds()
            val buttons = ids.map { id ->
                val cell = layoutInflater.inflate(R.layout.dialog_choose_vizstyle_element, grid, false)
                val btn = cell.findViewById<ImageButton>(R.id.btnElement)
                btn.setOnClickListener {
                    markSelected(btn, id)
                    Prefs.setInt(this, Prefs.VIS_TEMPLATE, id)
                    showTemplate(id)
                }
                if (id == chooserSelected) markSelected(btn, id)
                grid.addView(cell)
                btn
            }
            // like 1.2: every tile appears together
            ensureThumbs { lifecycleScope.launch {
                val bmps = withContext(Dispatchers.IO) { ids.map { loadThumb(it) } }
                bmps.forEachIndexed { i, bmp -> if (bmp != null) buttons[i].setImageBitmap(bmp) }
            } }
        }
        fill()

        v.findViewById<androidx.constraintlayout.widget.Group>(R.id.btnSaveToFile).setOnClickListener {
            exportTemplate.launch("template_${chooserSelected}.viz")
        }
        v.findViewById<androidx.constraintlayout.widget.Group>(R.id.btnLoadFromFile).setOnClickListener {
            pickTemplate.launch(arrayOf("*/*"))
        }
        v.findViewById<androidx.constraintlayout.widget.Group>(R.id.btnDuplicate).setOnClickListener {
            val nid = library.duplicate(chooserSelected)
            chooserSelected = nid
            Prefs.setInt(this, Prefs.VIS_TEMPLATE, nid)
            showTemplate(nid)
            fill()
        }
        removeGroup.setOnClickListener {
            val id = chooserSelected
            if (library.isBuiltIn(id)) {
                Toast.makeText(this, R.string.vis_remove_builtin, Toast.LENGTH_SHORT).show(); return@setOnClickListener
            }
            library.remove(id)
            chooserSelected = DEFAULT_TEMPLATE
            Prefs.setInt(this, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE)
            showTemplate(DEFAULT_TEMPLATE)
            fill()
        }

        val d = android.app.Dialog(act, android.R.style.Theme_Translucent_NoTitleBar)
        d.setContentView(v)
        d.setCanceledOnTouchOutside(true)
        d.window?.let { w ->
            w.setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            w.setGravity(Gravity.CENTER)
            w.setDimAmount(0.3f)
            w.addFlags(android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND)
        }
        d.setOnDismissListener { chooser = null; scheduleHide() }
        chooser = d
        handler.removeCallbacks(hideBars)
        d.show()
    }

    private val tilesCount get() = library.allIds().size

    private fun loadThumb(id: Int): Bitmap? {
        val f = library.thumbFile(id)
        return if (f.exists()) BitmapFactory.decodeFile(f.absolutePath) else null
    }

    private var thumbsRendering = false
    private val thumbsWaiting = mutableListOf<() -> Unit>()

    /** Draws every missing tile in one go, the way 1.2 does (see VizGLView.renderThumbnails), and caches them. */
    private fun ensureThumbs(done: () -> Unit) {
        thumbsWaiting += done
        if (thumbsRendering) return
        val eng = engine
        fun finish() { thumbsRendering = false; val w = thumbsWaiting.toList(); thumbsWaiting.clear(); w.forEach { it() } }
        thumbsRendering = true
        lifecycleScope.launch {
            val missing = withContext(Dispatchers.IO) {
                library.allIds().filter { !library.thumbFile(it).exists() }
                    .mapNotNull { id -> runCatching { id to library.previewScene(id) }.getOrNull() }
            }
            if (missing.isEmpty() || eng == null) { finish(); return@launch }
            eng.renderThumbnails(missing.map { it.second }) { bmps ->
                lifecycleScope.launch {
                    withContext(Dispatchers.IO) {
                        bmps.forEachIndexed { i, bmp ->
                            if (bmp != null) runCatching {
                                library.thumbFile(missing[i].first).outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
                            }
                        }
                    }
                    finish()
                }
            }
        }
    }

    // ---------------------------------------------------------------- templates

    /** "Load from File": adds a .viz/.json to your templates and shows it. */
    private fun importCustom(uri: Uri) {
        lifecycleScope.launch {
            val id = withContext(Dispatchers.IO) {
                try { contentResolver.openInputStream(uri)!!.use { library.import(it) } } catch (e: Exception) {
                    Log.w(TAG, "import failed", e); null
                }
            }
            if (id == null) {
                Toast.makeText(this@VisualizerPage, R.string.vis_load_failed, Toast.LENGTH_LONG).show()
                return@launch
            }
            Prefs.setInt(this@VisualizerPage, Prefs.VIS_TEMPLATE, id)
            showTemplate(id)
            if (chooser != null) { showGrid(false); showGrid(true) }
        }
    }

    private fun showTemplate(id: Int) {
        if (id < 0) {
            useClassic()
            return
        }
        lifecycleScope.launch {
            val loaded: Pair<CustomScene, File>? = withContext(Dispatchers.IO) {
                try {
                    library.load(if (library.exists(id)) id else DEFAULT_TEMPLATE)
                } catch (e: Exception) {
                    Log.w(TAG, "template $id failed to load", e)
                    null
                }
            }
            if (loaded == null) {
                Toast.makeText(this@VisualizerPage, R.string.vis_load_failed, Toast.LENGTH_LONG).show()
                useClassic()
                return@launch
            }
            useEngine().setScene(loaded.first, loaded.second)
            if (!smokeTest) handler.postDelayed({ ensureThumbs { } }, 1500)
        }
    }

    private fun useEngine(): VizGLView {
        engine?.let { return it }
        classic?.let { it.running = false; b.visHost.removeView(it) }
        classic = null
        val v = VizGLView(act)
        v.host.setPcmSource(object : VizHost.PcmSource {
            override fun sampleRate() = AudioTap.sampleRate
            override fun read(out: FloatArray, offsetMs: Int) {
                val delay = 200 + Prefs.int(this@VisualizerPage, Prefs.VIS_AUDIO_OFFSET, 10) + offsetMs
                if (out.size > 30000) { out.fill(0f); return }
                AudioTap.read(out, delay.coerceAtLeast(0))
            }
        })
        v.setErrorListener { msg ->
            Log.e(TAG, "engine error: $msg")
            if (!smokeTest) handler.post {
                Toast.makeText(this, getString(R.string.vis_engine_failed), Toast.LENGTH_LONG).show()
                Prefs.setInt(this, Prefs.VIS_TEMPLATE, CLASSIC)
                useClassic()
            }
        }
        // GLSurfaceView swallows taps, so forward them to the show/hide toggle
        v.setOnClickListener { setBarsVisible(!barsVisible) }
        b.visHost.addView(v, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        engine = v
        if (!(started && pageVisible)) v.onPause()
        pushTrackInfo()
        return v
    }

    private fun useClassic() {
        engine?.let { it.onPause(); b.visHost.removeView(it) }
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

    private var editor: com.southbound.aveecooler.editor.VizEditor? = null
    private var pickImageResult: ((String) -> Unit)? = null
    private val pickImage = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        val cb = pickImageResult ?: return@registerForActivityResult
        pickImageResult = null
        if (uri == null) return@registerForActivityResult
        lifecycleScope.launch {
            val name = withContext(Dispatchers.IO) {
                try {
                    var display = "image_${System.currentTimeMillis()}.png"
                    contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
                        if (it.moveToFirst()) display = it.getString(0) ?: display
                    }
                    val ws = library.dir(editingId).apply { mkdirs() }
                    contentResolver.openInputStream(uri)!!.use { input -> File(ws, display).outputStream().use { input.copyTo(it) } }
                    display
                } catch (e: Exception) { null }
            }
            if (name != null) cb("local:$name")
        }
    }

    private var editingId = -1
    private var editingFrom = -1
    private var editingOriginal = ""
    private var lastSaved = ""

    /** Opens 1.2's editor. Editing a built-in template works on your own copy of it. */
    private fun openEditor() {
        val eng = engine
        if (eng == null || editor != null) {
            if (eng == null) Toast.makeText(this, R.string.vis_editor_needs_engine, Toast.LENGTH_SHORT).show()
            return
        }
        val current = Prefs.int(this, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE).let { if (library.exists(it)) it else DEFAULT_TEMPLATE }
        lifecycleScope.launch {
            val opened = withContext(Dispatchers.IO) {
                try {
                    val id = if (library.isBuiltIn(current)) library.duplicate(current) else current
                    val (scene, ws) = library.load(id)
                    if (library.isBuiltIn(current)) scene.setBasedOnTemplate(current)
                    Triple(id, scene, ws)
                } catch (e: Exception) { null }
            } ?: return@launch
            editingId = opened.first
            editingFrom = current
            editingOriginal = opened.second.serialize()
            lastSaved = ""
            Prefs.setInt(this@VisualizerPage, Prefs.VIS_TEMPLATE, editingId)
            setBarsVisible(false)
            handler.removeCallbacks(hideBars)
            editor = com.southbound.aveecooler.editor.VizEditor(
                activity = act,
                container = b.visRoot,
                engine = eng,
                workspace = opened.third,
                startScene = opened.second,
                onSave = { edited -> saveEdited(edited) },
                onPickImage = { cb -> pickImageResult = cb; pickImage.launch(arrayOf("image/*")) },
                onClose = { closeEditor() },
            )
        }
    }

    private fun closeEditor() {
        editor?.dismiss()
        editor = null
        setBarsVisible(true)
        // opened a built-in and changed nothing: drop the copy and go back to the built-in
        if (library.isBuiltIn(editingFrom) && (lastSaved.isEmpty() || lastSaved == editingOriginal)) {
            library.remove(editingId)
            Prefs.setInt(this, Prefs.VIS_TEMPLATE, editingFrom)
            showTemplate(editingFrom)
        }
        editingId = -1
    }

    private fun saveEdited(scene: CustomScene) {
        val id = editingId
        if (id < 0) return
        val json = scene.serialize()
        lastSaved = json
        if (json == editingOriginal) return
        lifecycleScope.launch(Dispatchers.IO) {
            try { library.save(id, scene) } catch (e: Exception) { Log.w(TAG, "saving edited template failed", e) }
        }
    }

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
    }

    private fun formatTime(ms: Long): String {
        val s = (ms / 1000).coerceAtLeast(0)
        return String.format(Locale.US, "%d:%02d", s / 60, s % 60)
    }

    private fun updateProgress() {
        val c = controller ?: return
        val d = c.duration.takeIf { it != C.TIME_UNSET && it > 0 } ?: 0L
        b.txtVisDuration.text = formatTime(d)
        if (!userSeeking) {
            b.txtVisCurrent.text = formatTime(c.currentPosition)
            b.seekVis.progress = if (d > 0) (c.currentPosition * 1000 / d).toInt() else 0
        }
    }

    private fun pushTrackInfo() {
        val e = engine ?: return
        val c = controller
        val md = c?.mediaMetadata
        val duration = c?.duration?.takeIf { it != C.TIME_UNSET } ?: 0L
        e.host.setTrack(
            if (smokeTest) "" else md?.title?.toString() ?: "",
            md?.artist?.toString() ?: "",
            md?.albumTitle?.toString() ?: "",
            duration,
            artPath,
        )
        e.host.setPlayback(c?.isPlaying == true, c?.currentPosition ?: 0L)
    }

    private fun refresh() {
        pushTrackInfo()
        updateProgress()
        val c = controller ?: return
        b.txtVisTitle.text = c.mediaMetadata.title ?: getString(R.string.nothing_playing)
        b.btnVisPlay.setImageResource(if (c.isPlaying) R.drawable.ic_ctrl_pause_s else R.drawable.ic_ctrl_play_s)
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
                pushTrackInfo()
                // reload so album-art elements pick up the new picture
                val t = Prefs.int(this@VisualizerPage, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE)
                if (engine != null && !smokeTest) showTemplate(t)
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
            chooser?.window?.decorView?.let { v ->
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
                Log.i("SMOKE", "viz template=$i frames=${e?.frameCount ?: -1} failed=${e?.hasFailed() ?: true} gles=${e?.glesVersion}")
                e?.captureNextFrame(File(out, "viz_%02d.png".format(i)))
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
                    useEngine().setScene(CustomScene.deserialize(json.toString()), File(cacheDir, "viz_builtin_ws").apply { mkdirs() })
                } catch (e: Exception) {
                    Log.e("SMOKE", "variant $tpl-$name failed to build", e)
                }
            }, base + k * step)
            handler.postDelayed({
                Log.i("SMOKE", "viz variant $tpl-$name")
                engine?.captureNextFrame(File(out, "var_%02d_t%d_%s.png".format(k, tpl, name)))
            }, base + k * step + step - 300)
        }
        val edAt = base + variants.size * step
        handler.postDelayed({ showTemplate(1) }, edAt)
        handler.postDelayed({ openEditor() }, edAt + 1500)
        handler.postDelayed({ editor?.debugSelectAndOpen(0, 0) }, edAt + 3500)
        handler.postDelayed({
            Log.i("SMOKE", "viz editor open=${editor != null}")
            try {
                val v = act.window.decorView
                val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
                v.draw(android.graphics.Canvas(bmp))
                File(out, "ui_4_editor.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 90, it) }
            } catch (e: Exception) { Log.e("SMOKE", "editor snap failed", e) }
            engine?.captureNextFrame(File(out, "ui_5_editor_engine.png"))
        }, edAt + 5000)
        handler.postDelayed({ closeEditor() }, edAt + 6000)
        // chooser again once its tiles have been drawn
        handler.postDelayed({ showGrid(true) }, edAt + 6500)
        handler.postDelayed({
            chooser?.window?.decorView?.let { v ->
                try {
                    val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
                    v.draw(android.graphics.Canvas(bmp))
                    File(out, "ui_7_tiles.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 90, it) }
                } catch (e: Exception) { Log.e("SMOKE", "tiles snap failed", e) }
            }
            Log.i("SMOKE", "tiles rendered=${library.allIds().count { library.thumbFile(it).exists() }}")
            showGrid(false)
        }, edAt + 24000)
        // landscape, like the 1.2 video: the page, then the editor with an element open
        handler.postDelayed({ act.requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE }, edAt + 25000)
        fun snap(name: String) = try {
            val v = act.window.decorView
            val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
            v.draw(android.graphics.Canvas(bmp))
            File(out, name).outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 90, it) }
        } catch (e: Exception) { Log.e("SMOKE", "$name failed", e) }
        handler.postDelayed({ setBarsVisible(true); snap("ui_8_landscape.png") }, edAt + 29000)
        handler.postDelayed({ openEditor() }, edAt + 29500)
        handler.postDelayed({ editor?.debugSelectAndOpen(0, 0) }, edAt + 31500)
        handler.postDelayed({ snap("ui_9_landscape_editor.png") }, edAt + 33500)
        handler.postDelayed({
            closeEditor()
            act.requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
            Log.i("SMOKE", "viz templates done")
        }, edAt + 34500)
    }

    /** Test helper: sets a property on the first element of [type] in composition [comp]. */
    private fun setProp(json: org.json.JSONObject, comp: Int, type: String, key: String, value: Any) {
        val elems = json.getJSONArray("compositions").getJSONObject(comp).getJSONArray("elements")
        for (i in 0 until elems.length()) {
            val e = elems.getJSONObject(i)
            if (e.optString("objType") != type) continue
            val prop = e.opt(key)
            if (prop is org.json.JSONObject) prop.put("v", value) else e.put(key, value)
            return
        }
    }

    companion object {
        private const val TAG = "VisualizerPage"
        private const val CUSTOM = 100
        private const val CLASSIC = -1
        private const val DEFAULT_TEMPLATE = 1
    }
}
