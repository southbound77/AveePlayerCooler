package com.southbound.aveecooler

import android.content.ComponentName
import android.graphics.Bitmap
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Size
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.ListenableFuture
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Full-screen visualizer. Tap to show/hide the controls. */
@UnstableApi
class VisualizerActivity : AppCompatActivity() {

    private lateinit var vis: VisualizerView
    private lateinit var titleView: TextView
    private lateinit var controls: LinearLayout
    private lateinit var playBtn: ImageButton
    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null
    private var artForId: String? = null
    private val handler = Handler(Looper.getMainLooper())
    private val hideControls = Runnable { setControlsVisible(false) }

    private val listener = object : Player.Listener {
        override fun onEvents(player: Player, events: Player.Events) = refresh()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val density = resources.displayMetrics.density
        fun dp(v: Int) = (v * density).toInt()

        val root = FrameLayout(this).apply { setBackgroundColor(Color.BLACK) }
        vis = VisualizerView(this)
        root.addView(vis, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))

        titleView = TextView(this).apply {
            setTextColor(Color.WHITE)
            textSize = 18f
            gravity = Gravity.CENTER
            setPadding(dp(24), 0, dp(24), 0)
            isSingleLine = true
            ellipsize = android.text.TextUtils.TruncateAt.MARQUEE
            isSelected = true
        }
        root.addView(titleView, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.BOTTOM
            bottomMargin = dp(150)
        })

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
        root.addView(controls, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.BOTTOM
            bottomMargin = dp(56)
        })

        root.setOnClickListener {
            setControlsVisible(controls.visibility != View.VISIBLE)
        }
        setContentView(root)

        // immersive full screen
        WindowCompat.getInsetsController(window, root).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
        vis.delayMs = 200 + Prefs.int(this, Prefs.VIS_AUDIO_OFFSET, 10)
        scheduleHide()
    }

    private fun setControlsVisible(show: Boolean) {
        controls.visibility = if (show) View.VISIBLE else View.GONE
        titleView.visibility = controls.visibility
        if (show) scheduleHide()
    }

    /** "Video/Visualizer auto maximize": hide the controls after a few seconds. */
    private fun scheduleHide() {
        handler.removeCallbacks(hideControls)
        if (Prefs.bool(this, Prefs.VIS_AUTO_MAXIMIZE)) handler.postDelayed(hideControls, 4000)
    }

    override fun onStart() {
        super.onStart()
        vis.running = true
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
        vis.running = false
        handler.removeCallbacks(hideControls)
        controller?.removeListener(listener)
        controller = null
        controllerFuture?.let { MediaController.releaseFuture(it) }
        controllerFuture = null
        super.onStop()
    }

    private fun refresh() {
        val c = controller ?: return
        titleView.text = c.mediaMetadata.title ?: getString(R.string.nothing_playing)
        playBtn.setImageResource(if (c.isPlaying) R.drawable.ic_ctrl_pause_s else R.drawable.ic_ctrl_play_s)
        val id = c.currentMediaItem?.mediaId
        if (id != artForId) {
            artForId = id
            vis.art = null
            val songId = id?.toLongOrNull() ?: return
            if (Build.VERSION.SDK_INT < 29) return
            val song = MusicLibrary.songs.firstOrNull { it.id == songId } ?: return
            lifecycleScope.launch {
                val bmp: Bitmap? = withContext(Dispatchers.IO) {
                    try { contentResolver.loadThumbnail(song.uri, Size(512, 512), null) } catch (e: Exception) { null }
                }
                if (artForId == id) vis.art = bmp
            }
        }
    }
}
