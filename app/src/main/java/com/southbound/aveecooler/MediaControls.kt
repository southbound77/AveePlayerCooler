package com.southbound.aveecooler

import android.content.res.ColorStateList
import android.content.res.Configuration
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.text.TextUtils
import android.view.View
import android.view.animation.LinearInterpolator
import android.view.animation.RotateAnimation
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import androidx.media3.common.Player

/**
 * The one player bar shared by Library, Queue and the visualizer — a port of 1.2's
 * MediaControlsView + PlaybackUiController (com.daaw.oi0), on 1.2's own layouts
 * (media_controls_view, media_controls, layout-land/media_controls, media_controls_narrow).
 *
 * Modes, as in PlaybackUiController.p(): 0 hidden (visualizer fullscreen), 1 narrow
 * (Library page, portrait only), 2 full. Landscape has no narrow bar (t(): orientation == 2).
 */
class MediaControls(
    root: View,
    private val player: () -> Player?,
    private val openEq: () -> Unit,
    /** a pop-up opened from the bar (keeps the visualizer's controls up while it shows) */
) {
    private val full: View = root.findViewById(R.id.layoutMediaControls)            // x
    private val container: View = root.findViewById(R.id.layoutMediaControlsContainer) // y
    private val narrowView: View = root.findViewById(R.id.layoutMediaControlsNarrow)
    private val landscape = root.resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    private val narrow: View? = if (landscape) null else narrowView                  // z
    private val bg: View = root.findViewById(R.id.viewMediaControlsBg)
    private val narrowHeight = root.resources.getDimension(R.dimen.design_height_0)  // w

    private val txtCurrent: TextView = full.findViewById(R.id.txtSongCurrentTime)    // h
    private val txtDuration: TextView = full.findViewById(R.id.txtSongDuration)      // i
    private val seek: SeekBar = full.findViewById(R.id.seekBarSongProgress)          // j
    private val txtTitle: TextView = full.findViewById(R.id.txtSongTitle)            // k
    private val txtDetail: TextView? = full.findViewById(R.id.txtSongDetailInfo)     // l
    private val txtDetail0: TextView? = full.findViewById(R.id.txtSongDetailInfo0)   // m
    private val btnPause: ImageButton? = full.findViewById(R.id.btnPause)            // d
    private val ringPause: ImageView? = full.findViewById(R.id.viewOverlayPause)     // g
    private val btnVolume: ImageButton = full.findViewById(R.id.btnVolume)           // e
    private val btnOverflow: ImageButton = full.findViewById(R.id.btnMediaControlsOverflow)
    private val btnPauseS: ImageButton? = (narrow ?: full).findViewById(R.id.btnPauseS)       // o
    private val ringPauseS: ImageView? = (narrow ?: full).findViewById(R.id.viewOverlayPauseS) // n
    private val seekN: SeekBar? = narrow?.findViewById(R.id.seekBarSongProgress)     // q
    private val titleN: TextView? = narrow?.findViewById(R.id.txtSongTitle)          // r
    private val btnVolumeN: ImageButton? = narrow?.findViewById(R.id.btnVolume)      // p

    private val spin = RotateAnimation(0f, 360f, 1, 0.5f, 1, 0.5f).apply {
        interpolator = LinearInterpolator(); duration = 6000; repeatCount = -1
    }
    private val spinS = RotateAnimation(0f, 360f, 1, 0.5f, 1, 0.5f).apply {
        interpolator = LinearInterpolator(); duration = 6000; repeatCount = -1
    }
    private var durationMs = 1000L   // s
    private var seekingTo = -1L      // t
    private var lastSeekSent = 0L    // u
    private var mode = -1            // v
    private var fg = 0xDEFFFFFF.toInt()
    private var highlight = 0xFF00ACEC.toInt()
    private val handler = Handler(Looper.getMainLooper())
    private val tick = Runnable { schedule(updateTime()) }

    /** 1.2: next / previous always play (PlaybackService.change). Media3 won't pass on "next" at the last song, so go there from here. */
    private fun skip(next: Boolean) {
        val p = player() ?: return
        if (p.isCommandAvailable(if (next) Player.COMMAND_SEEK_TO_NEXT else Player.COMMAND_SEEK_TO_PREVIOUS)) {
            if (next) p.seekToNext() else p.seekToPrevious()
            return
        }
        val i = PlaybackService.neighbour(p, next)
        if (i == androidx.media3.common.C.INDEX_UNSET) return
        p.seekTo(i, 0L)
        if (p.playbackState == Player.STATE_IDLE) p.prepare()
        p.play()
    }

    init {
        if (landscape) narrowView.visibility = View.GONE
        val seekListener = object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(s: SeekBar, i: Int, fromUser: Boolean) {
                if (!fromUser) return
                seekingTo = durationMs * i / 1000
                val now = SystemClock.elapsedRealtime()
                if (now - lastSeekSent > 250) { lastSeekSent = now; player()?.seekTo(seekingTo) }
            }
            override fun onStartTrackingTouch(s: SeekBar) { lastSeekSent = 0 }
            override fun onStopTrackingTouch(s: SeekBar) {
                if (seekingTo >= 0) player()?.seekTo(seekingTo)
                seekingTo = -1
            }
        }
        seek.setOnSeekBarChangeListener(seekListener)
        seekN?.setOnSeekBarChangeListener(seekListener)
        full.findViewById<View>(R.id.btnPrev)?.setOnClickListener { skip(next = false) }
        full.findViewById<View>(R.id.btnNext)?.setOnClickListener { skip(next = true) }
        val playPause = View.OnClickListener {
            player()?.let {
                if (it.isPlaying) it.pause() else {
                    if (it.playbackState == Player.STATE_IDLE) it.prepare()
                    it.play()
                }
            }
        }
        btnPause?.setOnClickListener(playPause)
        btnPauseS?.setOnClickListener(playPause)
        val volume = View.OnClickListener { v -> VolumePopup(v, { refreshVolumeIcon(); openEq() }, { refreshVolumeIcon() }).setOnDismissListener { refreshVolumeIcon() } }
        btnVolume.setOnClickListener(volume)
        btnVolumeN?.setOnClickListener(volume)
        val overflow = View.OnClickListener { v -> OverflowPopup(v, player()) }
        btnOverflow.setOnClickListener(overflow)
        narrow?.findViewById<View>(R.id.btnMediaControlsOverflow)?.setOnClickListener(overflow)
        txtDetail?.text = ""
        txtDetail0?.text = ""
        setMode(2, animate = false)
        refresh()
    }

    /** Colours from the app theme (1.2 takes them from ?attr/mediaControls*). */
    fun applyTheme(t: AveeTheme) {
        fg = t.controlsText
        highlight = t.controlsHighlight
        bg.setBackgroundColor(t.controlsBackground)
        val fgList = ColorStateList.valueOf(fg)
        for (v in listOf(full, narrowView)) tintAll(v, fgList)
        for (tv in listOfNotNull(txtCurrent, txtDuration, txtDetail, txtDetail0)) tv.setTextColor(t.controlsTextSecondary)
        for (tv in listOfNotNull(txtTitle, titleN)) tv.setTextColor(fg)
        refreshVolumeIcon()
    }

    private fun tintAll(v: View, c: ColorStateList) {
        if (v is ImageView) v.imageTintList = c
        if (v is android.view.ViewGroup) for (i in 0 until v.childCount) tintAll(v.getChildAt(i), c)
    }

    /** PlaybackUiController.p(): 0 hidden, 1 narrow, 2 full, sliding between them. */
    fun setMode(m: Int, animate: Boolean = true) {
        val i = if (m == 1 && narrow == null) 2 else m
        if (i == mode) return
        mode = i
        val dur = if (animate) full.resources.getInteger(android.R.integer.config_shortAnimTime).toLong() else 0L
        val h = full.resources.getDimension(R.dimen.player_controls_height)
        val z = narrow
        when (i) {
            0 -> {
                container.animate().cancel()
                container.animate().translationY(h).alpha(0f).setDuration(dur)
                full.animate().cancel()
                full.animate().withEndAction { full.visibility = View.INVISIBLE }.translationY(h).alpha(0f).setDuration(dur)
                z?.animate()?.cancel()
                z?.animate()?.withEndAction { z.visibility = View.INVISIBLE }?.translationY(narrowHeight)?.alpha(0f)?.setDuration(dur)
            }
            1 -> {
                container.animate().translationY(h - narrowHeight).alpha(1f).setDuration(dur)
                full.animate().cancel()
                full.animate().withEndAction { full.visibility = View.INVISIBLE }.translationY(h).alpha(0f).setDuration(dur)
                z?.animate()?.cancel()
                z?.animate()?.withEndAction(null)
                z?.visibility = View.VISIBLE
                z?.animate()?.translationY(0f)?.alpha(1f)?.setDuration(dur)
            }
            else -> {
                container.animate().translationY(0f).alpha(1f).setDuration(dur)
                full.animate().cancel()
                full.visibility = View.VISIBLE
                full.animate().withEndAction(null)
                full.animate().translationY(0f).alpha(1f).setDuration(dur)
                z?.animate()?.cancel()
                z?.animate()?.withEndAction { z.visibility = View.INVISIBLE }?.translationY(-narrowHeight)?.alpha(0f)?.setDuration(dur)
            }
        }
    }

    /** Height the bar takes up in the current mode (for list padding). */
    fun visibleHeight(): Int = when (mode) {
        0 -> 0
        1 -> narrowHeight.toInt()
        else -> full.resources.getDimension(R.dimen.player_controls_height).toInt()
    }

    /** Title, duration, play state (G + D in PlaybackUiController). */
    fun refresh() {
        val p = player()
        val title = if (!QueueStore.opened) "unknown" /* 1.2's empty TrackInfo */ else p?.mediaMetadata?.title?.toString()
            ?: p?.currentMediaItem?.mediaMetadata?.title?.toString()
            ?: p?.currentMediaItem?.mediaMetadata?.displayTitle?.toString()
            ?: p?.currentMediaItem?.requestMetadata?.mediaUri?.lastPathSegment?.substringAfterLast('/')
            ?: ""
        durationMs = p?.duration?.takeIf { it > 0 } ?: 1000L
        txtDuration.text = fmt(durationMs)
        txtTitle.text = title
        txtTitle.isSelected = true
        txtTitle.ellipsize = TextUtils.TruncateAt.END
        titleN?.text = title
        titleN?.isSelected = true
        titleN?.ellipsize = TextUtils.TruncateAt.MARQUEE
        txtDetail0?.text = if (QueueStore.opened) p?.mediaMetadata?.artist ?: "" else ""
        showPlaying(p?.isPlaying == true, p?.currentMediaItem != null)
        refreshVolumeIcon()
        schedule(100)
    }

    /** D(): the spinning ring around play/pause while playing. */
    private fun showPlaying(playing: Boolean, hasTrack: Boolean) {
        if (!playing) {
            ringPause?.clearAnimation(); ringPause?.visibility = View.INVISIBLE
            btnPause?.setImageResource(R.drawable.ic_ctrl_play_s)
            ringPauseS?.clearAnimation(); ringPauseS?.visibility = View.INVISIBLE
            btnPauseS?.setImageResource(R.drawable.ic_ctrl_play_s)
            return
        }
        ringPause?.let { if (it.animation == null || !it.animation.hasStarted()) it.startAnimation(spin); it.visibility = View.VISIBLE }
        btnPause?.setImageResource(R.drawable.ic_ctrl_pause_s)
        ringPauseS?.let { if (it.animation == null || !it.animation.hasStarted()) it.startAnimation(spinS); it.visibility = View.VISIBLE }
        btnPauseS?.setImageResource(R.drawable.ic_ctrl_pause_vs)
    }

    /** 1.2 PlaybackUiController.C(muted, balanced): the player's own mute -> ic_mute_s (highlight colour);
     *  L/R balance not centred -> ic_speaker_asterisk_s; otherwise ic_speaker_s. */
    private fun refreshVolumeIcon() {
        val ctx = full.context
        val muted = Prefs.bool(ctx, Prefs.MUTED)
        val star = Prefs.int(ctx, Prefs.BALANCE, 0) != 0
        val icon = if (muted) R.drawable.ic_mute_s else if (star) R.drawable.ic_speaker_asterisk_s else R.drawable.ic_speaker_s
        for (b in listOfNotNull(btnVolume, btnVolumeN)) {
            b.setImageResource(icon)
            b.imageTintList = ColorStateList.valueOf(if (muted) highlight else fg)
        }
    }

    /** B(): position text/seek bar; the time blinks while paused. Returns the next delay. */
    private fun updateTime(): Long {
        val p = player() ?: return 500
        var pos = p.currentPosition
        if (seekingTo >= 0) pos = seekingTo
        if (pos < 0 || durationMs < 0) {
            txtCurrent.text = "--:--"; seek.progress = 1000; seekN?.progress = 1000
            return 500
        }
        txtCurrent.text = fmt(pos)
        val prog = (pos * 1000 / durationMs.coerceAtLeast(1)).toInt()
        seek.progress = prog
        seekN?.progress = prog
        if (!p.isPlaying) {
            txtCurrent.visibility = if (txtCurrent.visibility != View.INVISIBLE) View.INVISIBLE else View.VISIBLE
            return 500
        }
        txtCurrent.visibility = View.VISIBLE
        val toNextSecond = 1000 - pos % 1000
        val perPixel = durationMs / (seek.width.takeIf { it > 0 } ?: 320)
        return when {
            perPixel > toNextSecond -> toNextSecond
            perPixel < 20 -> 20
            else -> perPixel
        }
    }

    private fun schedule(ms: Long) {
        handler.removeCallbacks(tick)
        handler.postDelayed(tick, ms)
    }

    fun stop() = handler.removeCallbacks(tick)
    fun start() = schedule(100)

    private fun fmt(ms: Long): String {
        val s = (ms / 1000).toInt()
        return if (s >= 3600) "%d:%02d:%02d".format(s / 3600, s / 60 % 60, s % 60) else "%d:%02d".format(s / 60, s % 60)
    }
}
