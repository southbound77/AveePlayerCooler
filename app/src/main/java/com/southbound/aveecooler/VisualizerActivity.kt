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
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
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
 * Visualizer screen laid out like Avee 1.2: ☰ / templates grid / edit / export on top,
 * the player bar at the bottom, and Avee's engine drawing the real templates in between.
 * Falls back to the Classic view if the engine fails.
 */
@UnstableApi
class VisualizerActivity : AppCompatActivity() {

    private lateinit var b: ActivityVisualizerBinding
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

    private val customFile get() = File(filesDir, "custom_template.viz")
    private val customWorkspace get() = File(filesDir, "viz_workspace")
    private val builtInWorkspace get() = File(cacheDir, "viz_builtin_ws").apply { mkdirs() }
    private val thumbDir get() = File(filesDir, "viz_thumbs").apply { mkdirs() }

    private val listener = object : Player.Listener {
        override fun onEvents(player: Player, events: Player.Events) = refresh()
    }

    private val pickTemplate = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) importCustom(uri)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        b = ActivityVisualizerBinding.inflate(layoutInflater)
        setContentView(b.root)

        ViewCompat.setOnApplyWindowInsetsListener(b.visRoot) { _, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            b.visTopBar.updatePadding(top = bars.top, left = bars.left + dp(8), right = bars.right + dp(8))
            b.visBottomBar.updatePadding(bottom = bars.bottom, left = bars.left + dp(4), right = bars.right + dp(4))
            b.visGrid.updatePadding(top = bars.top + dp(8), bottom = bars.bottom + dp(8))
            insets
        }

        applyTheme()
        setupBars()
        setupGrid()

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val ed = editor
                when {
                    ed != null -> ed.onBack()
                    b.visGridOverlay.visibility == View.VISIBLE -> showGrid(false)
                    else -> finish()
                }
            }
        })

        showTemplate(Prefs.int(this, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE))
        scheduleHide()
        if (smokeTest) runSmokeTemplates()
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
        b.btnVisMenu.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                .putExtra(EXTRA_OPEN_DRAWER, true))
            finish()
        }
        b.btnVisTemplates.setOnClickListener { showGrid(b.visGridOverlay.visibility != View.VISIBLE) }
        b.btnVisEdit.setOnClickListener { openEditor() }
        b.btnVisExport.setOnClickListener { Toast.makeText(this, R.string.vis_export_soon, Toast.LENGTH_SHORT).show() }

        b.btnVisVolume.setOnClickListener {
            (getSystemService(Context.AUDIO_SERVICE) as AudioManager)
                .adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_SAME, AudioManager.FLAG_SHOW_UI)
            scheduleHide()
        }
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

    private fun showMoreMenu() {
        val c = controller ?: return
        PopupMenu(this, b.btnVisMore).apply {
            val repeatLabel = when (c.repeatMode) {
                Player.REPEAT_MODE_ALL -> R.string.repeat_all
                Player.REPEAT_MODE_ONE -> R.string.repeat_one
                else -> R.string.repeat_off
            }
            menu.add(0, 1, 0, repeatLabel)
            menu.add(0, 2, 1, if (c.shuffleModeEnabled) R.string.shuffle_on else R.string.shuffle_off)
            menu.add(0, 3, 2, R.string.menu_queue)
            setOnMenuItemClickListener {
                when (it.itemId) {
                    1 -> c.repeatMode = when (c.repeatMode) {
                        Player.REPEAT_MODE_OFF -> Player.REPEAT_MODE_ALL
                        Player.REPEAT_MODE_ALL -> Player.REPEAT_MODE_ONE
                        else -> Player.REPEAT_MODE_OFF
                    }
                    2 -> c.shuffleModeEnabled = !c.shuffleModeEnabled
                    3 -> { finish() }
                }
                true
            }
        }.show()
    }

    private fun setBarsVisible(show: Boolean) {
        barsVisible = show
        val v = if (show) View.VISIBLE else View.GONE
        b.visTopBar.visibility = v
        b.visBottomBar.visibility = v
        if (show) scheduleHide()
    }

    /** "Video/Visualizer auto maximize": hide the bars after a few seconds. */
    private fun scheduleHide() {
        handler.removeCallbacks(hideBars)
        if (Prefs.bool(this, Prefs.VIS_AUTO_MAXIMIZE)) handler.postDelayed(hideBars, 4000)
    }

    // ---------------------------------------------------------------- template grid

    private data class Tile(val id: Int)

    private val gridAdapter = object : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
        var tiles: List<Tile> = emptyList()
        var selected = 0

        override fun getItemCount() = tiles.size

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
            val size = tileSize()
            val frame = FrameLayout(parent.context).apply {
                layoutParams = RecyclerView.LayoutParams(size, size)
                setPadding(dp(1), dp(1), dp(1), dp(1))
            }
            val img = ImageView(parent.context).apply {
                scaleType = ImageView.ScaleType.CENTER_CROP
                setBackgroundColor(Color.BLACK)
                tag = "img"
            }
            val label = TextView(parent.context).apply {
                setTextColor(Color.WHITE)
                textSize = 12f
                gravity = Gravity.CENTER
                setShadowLayer(4f, 0f, 0f, Color.BLACK)
                tag = "label"
            }
            frame.addView(img, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
            frame.addView(label, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
            return object : RecyclerView.ViewHolder(frame) {}
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
            val tile = tiles[position]
            val frame = holder.itemView as FrameLayout
            val img = frame.findViewWithTag<ImageView>("img")
            val label = frame.findViewWithTag<TextView>("label")
            frame.background = GradientDrawable().apply {
                setColor(Color.BLACK)
                setStroke(if (tile.id == selected) dp(3) else dp(1), if (tile.id == selected) Color.WHITE else 0xFF444444.toInt())
                cornerRadius = dp(2).toFloat()
            }
            img.setImageBitmap(null)
            label.text = when (tile.id) {
                ADD -> "+\n" + getString(R.string.vis_add_template)
                CLASSIC -> getString(R.string.vis_classic)
                else -> ""
            }
            img.tag = "img"
            if (tile.id >= 0) {
                val key = thumbKey(tile.id)
                frame.setTag(R.id.visGrid, key)
                lifecycleScope.launch {
                    val bmp = withContext(Dispatchers.IO) { loadThumb(tile.id) }
                    if (frame.getTag(R.id.visGrid) == key) {
                        img.setImageBitmap(bmp)
                        if (bmp == null) label.text = if (tile.id == CUSTOM) getString(R.string.vis_custom, "") else "${tile.id + 1}"
                    }
                }
            } else {
                frame.setTag(R.id.visGrid, null)
            }
            frame.setOnClickListener {
                when (tile.id) {
                    ADD -> pickTemplate.launch(arrayOf("*/*"))
                    else -> {
                        Prefs.setInt(this@VisualizerActivity, Prefs.VIS_TEMPLATE, tile.id)
                        showTemplate(tile.id)
                        showGrid(false)
                    }
                }
            }
        }
    }

    private fun gridColumns(): Int {
        val w = resources.displayMetrics.widthPixels
        val h = resources.displayMetrics.heightPixels
        return if (w > h) 5 else 4
    }

    private fun tileSize(): Int {
        val w = resources.displayMetrics.widthPixels
        val h = resources.displayMetrics.heightPixels
        val cols = gridColumns()
        val byWidth = (w - dp(16)) / cols
        return if (w > h) minOf(byWidth, dp(110)) else byWidth
    }

    private fun setupGrid() {
        b.visGrid.layoutManager = GridLayoutManager(this, gridColumns())
        b.visGrid.adapter = gridAdapter
        b.visGrid.layoutParams = (b.visGrid.layoutParams as FrameLayout.LayoutParams).apply {
            width = tileSize() * gridColumns()
        }
        b.visGridOverlay.setOnClickListener { showGrid(false) }
    }

    private fun showGrid(show: Boolean) {
        if (show) {
            val tiles = mutableListOf<Tile>()
            for (i in 0 until VizTemplates.BUILT_IN_COUNT) tiles += Tile(i)
            if (customFile.exists()) tiles += Tile(CUSTOM)
            tiles += Tile(CLASSIC)
            tiles += Tile(ADD)
            gridAdapter.tiles = tiles
            gridAdapter.selected = Prefs.int(this, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE)
            @Suppress("NotifyDataSetChanged")
            gridAdapter.notifyDataSetChanged()
            b.visGridOverlay.visibility = View.VISIBLE
            handler.removeCallbacks(hideBars)
        } else {
            b.visGridOverlay.visibility = View.GONE
            scheduleHide()
        }
    }

    private fun thumbKey(id: Int) = if (id == CUSTOM) "custom" else "visualizer_$id"

    /** A picture taken on this phone (with your music) first, then the bundled one. */
    private fun loadThumb(id: Int): Bitmap? {
        val opts = BitmapFactory.Options().apply { inSampleSize = 2 }
        val f = File(thumbDir, thumbKey(id) + ".png")
        if (f.exists()) {
            val full = BitmapFactory.decodeFile(f.absolutePath, opts)
            if (full != null) {
                // saved pictures are full-screen; keep the centre square like Avee's grid
                val side = minOf(full.width, full.height)
                return Bitmap.createBitmap(full, (full.width - side) / 2, (full.height - side) / 2, side, side)
            }
        }
        if (id == CUSTOM) return null
        return try {
            assets.open("thumbs/${thumbKey(id)}.png").use { BitmapFactory.decodeStream(it) }
        } catch (_: Exception) { null }
    }

    /** Saves a picture of the template for the grid while it plays (only when music is playing). */
    private fun scheduleThumbCapture(id: Int) {
        handler.postDelayed({
            if (Prefs.int(this, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE) != id || smokeTest) return@postDelayed
            if (controller?.isPlaying != true) return@postDelayed
            engine?.captureNextFrame(File(thumbDir, thumbKey(id) + ".png"))
        }, 4000)
    }

    // ---------------------------------------------------------------- templates

    /** Copies a picked .viz/.json into app storage so it keeps working later. */
    private fun importCustom(uri: Uri) {
        lifecycleScope.launch {
            val name = withContext(Dispatchers.IO) {
                try {
                    var display = "template"
                    contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
                        if (it.moveToFirst()) display = it.getString(0) ?: display
                    }
                    val tmp = File(filesDir, "custom_template.tmp")
                    contentResolver.openInputStream(uri)!!.use { input -> tmp.outputStream().use { input.copyTo(it) } }
                    // check it loads before replacing the old one
                    tmp.inputStream().use { VizTemplates.loadFromStream(it, File(cacheDir, "viz_check_ws")) }
                    tmp.renameTo(customFile)
                    File(thumbDir, thumbKey(CUSTOM) + ".png").delete()
                    display
                } catch (e: Exception) {
                    Log.w(TAG, "import failed", e)
                    null
                }
            }
            if (name == null) {
                Toast.makeText(this@VisualizerActivity, R.string.vis_load_failed, Toast.LENGTH_LONG).show()
                return@launch
            }
            Prefs.of(this@VisualizerActivity).edit().putString(Prefs.VIS_CUSTOM_NAME, name).apply()
            Prefs.setInt(this@VisualizerActivity, Prefs.VIS_TEMPLATE, CUSTOM)
            showTemplate(CUSTOM)
            showGrid(false)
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
                    if (id == CUSTOM) {
                        customFile.inputStream().use { VizTemplates.loadFromStream(it, customWorkspace) } to customWorkspace
                    } else {
                        VizTemplates.loadBuiltIn(this@VisualizerActivity, id) to builtInWorkspace
                    }
                } catch (e: Exception) {
                    Log.w(TAG, "template $id failed to load", e)
                    null
                }
            }
            if (loaded == null) {
                Toast.makeText(this@VisualizerActivity, R.string.vis_load_failed, Toast.LENGTH_LONG).show()
                useClassic()
                return@launch
            }
            useEngine().setScene(loaded.first, loaded.second)
            scheduleThumbCapture(id)
        }
    }

    private fun useEngine(): VizGLView {
        engine?.let { return it }
        classic?.let { it.running = false; b.visHost.removeView(it) }
        classic = null
        val v = VizGLView(this)
        v.host.setPcmSource(object : VizHost.PcmSource {
            override fun sampleRate() = AudioTap.sampleRate
            override fun read(out: FloatArray, offsetMs: Int) {
                val delay = 200 + Prefs.int(this@VisualizerActivity, Prefs.VIS_AUDIO_OFFSET, 10) + offsetMs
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
        pushTrackInfo()
        return v
    }

    private fun useClassic() {
        engine?.let { it.onPause(); b.visHost.removeView(it) }
        engine = null
        if (classic == null) {
            val v = VisualizerView(this)
            v.delayMs = 200 + Prefs.int(this, Prefs.VIS_AUDIO_OFFSET, 10)
            v.setOnClickListener { setBarsVisible(!barsVisible) }
            b.visHost.addView(v, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
            classic = v
        }
        classic?.running = started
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
                    customWorkspace.mkdirs()
                    contentResolver.openInputStream(uri)!!.use { input -> File(customWorkspace, display).outputStream().use { input.copyTo(it) } }
                    display
                } catch (e: Exception) { null }
            }
            if (name != null) cb("local:$name")
        }
    }

    /** Opens 1.2's editor on the current template. Edits are saved as your own template. */
    private fun openEditor() {
        val eng = engine
        if (eng == null || editor != null) {
            if (eng == null) Toast.makeText(this, R.string.vis_editor_needs_engine, Toast.LENGTH_SHORT).show()
            return
        }
        val current = Prefs.int(this, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE)
        lifecycleScope.launch {
            val scene = withContext(Dispatchers.IO) {
                try {
                    if (current == CUSTOM) customFile.inputStream().use { VizTemplates.loadFromStream(it, customWorkspace) }
                    else VizTemplates.loadBuiltIn(this@VisualizerActivity, current).also { it.setBasedOnTemplate(current) }
                } catch (e: Exception) { null }
            } ?: return@launch
            setBarsVisible(false)
            handler.removeCallbacks(hideBars)
            editor = com.southbound.aveecooler.editor.VizEditor(
                activity = this@VisualizerActivity,
                container = b.visRoot,
                engine = eng,
                workspace = customWorkspace,
                startScene = scene,
                onSave = { edited -> saveEdited(edited, current) },
                onPickImage = { cb -> pickImageResult = cb; pickImage.launch(arrayOf("image/*")) },
                onClose = { closeEditor() },
            )
        }
    }

    private fun closeEditor() {
        editor?.dismiss()
        editor = null
        setBarsVisible(true)
    }

    /** Saves the edited scene as the "Your file" template (an edited built-in becomes your own copy). */
    private fun saveEdited(scene: CustomScene, from: Int) {
        val json = scene.serializePretty()
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                customFile.writeText(json)
                if (from != CUSTOM) {
                    Prefs.of(this@VisualizerActivity).edit()
                        .putString(Prefs.VIS_CUSTOM_NAME, getString(R.string.vis_edited_name, from + 1))
                        .putInt(Prefs.VIS_TEMPLATE, CUSTOM).apply()
                }
                File(thumbDir, thumbKey(CUSTOM) + ".png").delete()
            } catch (e: Exception) {
                Log.w(TAG, "saving edited template failed", e)
            }
        }
    }

    // ---------------------------------------------------------------- playback

    override fun onStart() {
        super.onStart()
        started = true
        classic?.running = true
        engine?.onResume()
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

    override fun onStop() {
        started = false
        classic?.running = false
        engine?.onPause()
        handler.removeCallbacks(ticker)
        handler.removeCallbacks(hideBars)
        controller?.removeListener(listener)
        controller = null
        controllerFuture?.let { MediaController.releaseFuture(it) }
        controllerFuture = null
        super.onStop()
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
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
        val id = c.currentMediaItem?.mediaId
        if (id != artForId) {
            artForId = id
            classic?.art = null
            artPath = ""
            pushTrackInfo()
            val songId = id?.toLongOrNull() ?: return
            if (Build.VERSION.SDK_INT < 29) return
            val song = MusicLibrary.songs.firstOrNull { it.id == songId } ?: return
            lifecycleScope.launch {
                val result: Pair<Bitmap, String>? = withContext(Dispatchers.IO) {
                    try {
                        val bmp = contentResolver.loadThumbnail(song.uri, Size(512, 512), null)
                        val f = File(cacheDir, "viz_art_$songId.png")
                        f.outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
                        bmp to f.absolutePath
                    } catch (e: Exception) { null }
                }
                if (artForId != id || result == null) return@launch
                classic?.art = result.first
                artPath = result.second
                pushTrackInfo()
                // reload so album-art elements pick up the new picture
                val t = Prefs.int(this@VisualizerActivity, Prefs.VIS_TEMPLATE, DEFAULT_TEMPLATE)
                if (engine != null && !smokeTest) showTemplate(t)
            }
        }
    }

    // ---------------------------------------------------------------- automatic test

    /** Debug-only: cycles through every built-in template, logging and saving a picture of each. */
    private fun runSmokeTemplates() {
        val out = File(getExternalFilesDir(null), "smoke").apply { mkdirs() }
        handler.postDelayed({ showGrid(true) }, 300)
        handler.postDelayed({
            Log.i("SMOKE", "viz grid tiles=${gridAdapter.itemCount}")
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
                    useEngine().setScene(CustomScene.deserialize(json.toString()), builtInWorkspace)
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
                val v = window.decorView
                val bmp = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
                v.draw(android.graphics.Canvas(bmp))
                File(out, "ui_4_editor.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 90, it) }
            } catch (e: Exception) { Log.e("SMOKE", "editor snap failed", e) }
            engine?.captureNextFrame(File(out, "ui_5_editor_engine.png"))
        }, edAt + 5000)
        handler.postDelayed({ closeEditor(); Log.i("SMOKE", "viz templates done") }, edAt + 6000)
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
        private const val TAG = "VisualizerActivity"
        private const val CUSTOM = 100
        private const val CLASSIC = -1
        private const val ADD = -2
        private const val DEFAULT_TEMPLATE = 1
    }
}
