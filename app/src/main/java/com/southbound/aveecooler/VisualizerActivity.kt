package com.southbound.aveecooler

import android.content.ComponentName
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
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
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.C
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.daaw.avee.comp.Visualizer.CustomScene
import com.google.common.util.concurrent.ListenableFuture
import com.southbound.vizengine.VizGLView
import com.southbound.vizengine.VizHost
import com.southbound.vizengine.VizTemplates
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/**
 * Full-screen visualizer running the Avee engine with real Avee templates.
 * Tap to show/hide the controls. Falls back to the Classic view if the engine fails.
 */
@UnstableApi
class VisualizerActivity : AppCompatActivity() {

    private lateinit var root: FrameLayout
    private var engine: VizGLView? = null
    private var classic: VisualizerView? = null
    private lateinit var titleView: TextView
    private lateinit var controls: LinearLayout
    private lateinit var templateBtn: TextView
    private lateinit var playBtn: ImageButton
    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null
    private var artForId: String? = null
    private var artPath: String = ""
    private val handler = Handler(Looper.getMainLooper())
    private val hideControls = Runnable { setControlsVisible(false) }
    private val smokeTest by lazy {
        (applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0 &&
            intent.getBooleanExtra("smokeTest", false)
    }

    private val customFile get() = File(filesDir, "custom_template.viz")
    private val customWorkspace get() = File(filesDir, "viz_workspace")
    private val builtInWorkspace get() = File(cacheDir, "viz_builtin_ws").apply { mkdirs() }

    private val listener = object : Player.Listener {
        override fun onEvents(player: Player, events: Player.Events) = refresh()
    }

    private val pickTemplate = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) importCustom(uri)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val density = resources.displayMetrics.density
        fun dp(v: Int) = (v * density).toInt()

        root = FrameLayout(this).apply { setBackgroundColor(Color.BLACK) }

        titleView = TextView(this).apply {
            setTextColor(Color.WHITE)
            textSize = 18f
            gravity = Gravity.CENTER
            setPadding(dp(24), 0, dp(24), 0)
            isSingleLine = true
            ellipsize = android.text.TextUtils.TruncateAt.MARQUEE
            isSelected = true
            setShadowLayer(6f, 0f, 0f, Color.BLACK)
        }

        controls = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        fun button(icon: Int, desc: Int, action: () -> Unit) = ImageButton(this).apply {
            setImageResource(icon)
            setColorFilter(Color.WHITE)
            background = null
            scaleType = android.widget.ImageView.ScaleType.FIT_CENTER
            setPadding(dp(14), dp(14), dp(14), dp(14))
            contentDescription = getString(desc)
            setOnClickListener { action(); scheduleHide() }
        }.also { controls.addView(it, LinearLayout.LayoutParams(dp(68), dp(68))) }
        button(R.drawable.ic_ctrl_fb_s, R.string.previous) { controller?.seekToPrevious() }
        playBtn = button(R.drawable.ic_ctrl_play_s, R.string.play_pause) {
            controller?.let { if (it.isPlaying) it.pause() else it.play() }
        }
        button(R.drawable.ic_ctrl_ff_s, R.string.next) { controller?.seekToNext() }

        templateBtn = TextView(this).apply {
            text = getString(R.string.vis_templates)
            setTextColor(Color.WHITE)
            textSize = 14f
            setPadding(dp(16), dp(8), dp(16), dp(8))
            background = GradientDrawable().apply {
                cornerRadius = dp(18).toFloat()
                setColor(0x66000000)
                setStroke(dp(1), 0x88FFFFFF.toInt())
            }
            setOnClickListener { showTemplatePicker(); scheduleHide() }
        }

        setContentView(root)
        showTemplate(Prefs.int(this, Prefs.VIS_TEMPLATE, 0))

        root.setOnClickListener { setControlsVisible(controls.visibility != View.VISIBLE) }

        // immersive full screen
        WindowCompat.getInsetsController(window, root).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
        scheduleHide()
        if (smokeTest) runSmokeTemplates()
    }

    /** Puts the overlays (title, buttons) on top of whichever visualizer view is showing. */
    private fun addOverlays() {
        val density = resources.displayMetrics.density
        fun dp(v: Int) = (v * density).toInt()
        for (v in listOf<View>(titleView, controls, templateBtn)) (v.parent as? ViewGroup)?.removeView(v)
        root.addView(titleView, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.BOTTOM
            bottomMargin = dp(150)
        })
        root.addView(controls, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.BOTTOM
            bottomMargin = dp(56)
        })
        root.addView(templateBtn, FrameLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.TOP or Gravity.END
            topMargin = dp(40)
            marginEnd = dp(16)
        })
        templateBtn.visibility = controls.visibility
        titleView.visibility = controls.visibility
    }

    // ---------------------------------------------------------------- templates

    private fun templateName(id: Int): String = when {
        id < 0 -> getString(R.string.vis_classic)
        id == CUSTOM -> getString(R.string.vis_custom, Prefs.of(this).getString(Prefs.VIS_CUSTOM_NAME, "") ?: "")
        else -> getString(R.string.vis_builtin, id + 1)
    }

    private fun showTemplatePicker() {
        val ids = mutableListOf(-1)
        ids += 0 until VizTemplates.BUILT_IN_COUNT
        if (customFile.exists()) ids += CUSTOM
        val current = Prefs.int(this, Prefs.VIS_TEMPLATE, 0)
        val names = ids.map { templateName(it) }.toMutableList()
        names += getString(R.string.vis_load_file)
        AlertDialog.Builder(this)
            .setTitle(R.string.vis_templates)
            .setSingleChoiceItems(names.toTypedArray(), ids.indexOf(current)) { d, which ->
                d.dismiss()
                if (which == ids.size) {
                    pickTemplate.launch(arrayOf("*/*"))
                } else {
                    Prefs.setInt(this, Prefs.VIS_TEMPLATE, ids[which])
                    showTemplate(ids[which])
                }
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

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
        }
    }

    private fun useEngine(): VizGLView {
        engine?.let { return it }
        classic?.let { it.running = false; root.removeView(it) }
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
                Prefs.setInt(this, Prefs.VIS_TEMPLATE, -1)
                useClassic()
            }
        }
        root.addView(v, 0, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        engine = v
        addOverlays()
        pushTrackInfo()
        return v
    }

    private fun useClassic() {
        engine?.let { it.onPause(); root.removeView(it) }
        engine = null
        if (classic == null) {
            val v = VisualizerView(this)
            v.delayMs = 200 + Prefs.int(this, Prefs.VIS_AUDIO_OFFSET, 10)
            root.addView(v, 0, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
            classic = v
            addOverlays()
        }
        classic?.running = started
        artForId = null
        refresh()
    }

    // ---------------------------------------------------------------- controls

    private fun setControlsVisible(show: Boolean) {
        controls.visibility = if (show) View.VISIBLE else View.GONE
        titleView.visibility = controls.visibility
        templateBtn.visibility = controls.visibility
        if (show) scheduleHide()
    }

    /** "Video/Visualizer auto maximize": hide the controls after a few seconds. */
    private fun scheduleHide() {
        handler.removeCallbacks(hideControls)
        if (Prefs.bool(this, Prefs.VIS_AUTO_MAXIMIZE)) handler.postDelayed(hideControls, 4000)
    }

    private var started = false

    override fun onStart() {
        super.onStart()
        started = true
        classic?.running = true
        engine?.onResume()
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
        handler.removeCallbacks(hideControls)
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

    private fun pushTrackInfo() {
        val e = engine ?: return
        val c = controller
        val md = c?.mediaMetadata
        val duration = c?.duration?.takeIf { it != C.TIME_UNSET } ?: 0L
        e.host.setTrack(
            md?.title?.toString() ?: "",
            md?.artist?.toString() ?: "",
            md?.albumTitle?.toString() ?: "",
            duration,
            artPath,
        )
        e.host.setPlayback(c?.isPlaying == true, c?.currentPosition ?: 0L)
    }

    private fun refresh() {
        pushTrackInfo()
        val c = controller ?: return
        titleView.text = c.mediaMetadata.title ?: getString(R.string.nothing_playing)
        playBtn.setImageResource(if (c.isPlaying) R.drawable.ic_ctrl_pause_s else R.drawable.ic_ctrl_play_s)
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
                        val f = File(cacheDir, "viz_art.png")
                        f.outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
                        bmp to f.absolutePath
                    } catch (e: Exception) { null }
                }
                if (artForId != id || result == null) return@launch
                classic?.art = result.first
                artPath = result.second
                pushTrackInfo()
                // reload so album-art elements pick up the new picture
                val t = Prefs.int(this@VisualizerActivity, Prefs.VIS_TEMPLATE, 0)
                if (engine != null && !smokeTest) showTemplate(t)
            }
        }
    }

    // ---------------------------------------------------------------- automatic test

    /** Debug-only: cycles through every built-in template, logging and saving a picture of each. */
    private fun runSmokeTemplates() {
        val out = File(getExternalFilesDir(null), "smoke").apply { deleteRecursively(); mkdirs() }
        val step = 2500L
        for (i in 0 until VizTemplates.BUILT_IN_COUNT) {
            handler.postDelayed({ showTemplate(i) }, 1000 + i * step)
            handler.postDelayed({
                val e = engine
                Log.i("SMOKE", "viz template=$i frames=${e?.frameCount ?: -1} failed=${e?.hasFailed() ?: true}")
                e?.captureNextFrame(File(out, "viz_%02d.png".format(i)))
            }, 1000 + i * step + step - 300)
        }
        handler.postDelayed({ Log.i("SMOKE", "viz templates done") }, 1000 + VizTemplates.BUILT_IN_COUNT * step + 500)
    }

    companion object {
        private const val TAG = "VisualizerActivity"
        private const val CUSTOM = 100
    }
}
