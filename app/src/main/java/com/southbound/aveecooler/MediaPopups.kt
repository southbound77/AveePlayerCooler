package com.southbound.aveecooler

import android.content.Context
import android.graphics.Point
import android.media.AudioManager
import android.view.Gravity
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.PopupWindow
import android.widget.SeekBar
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.media3.common.Player
import kotlin.math.roundToInt

/**
 * The visualizer page's two pop-ups, ported from 1.2:
 *  - [VolumePopup]   = com.daaw.Zf1 (popup_media_controls_volume)
 *  - [OverflowPopup] = com.daaw.s31 (popup_media_controls_overflow)
 * Both open above the button they belong to, at its left edge, like 1.2's showAtLocation(BOTTOM|START).
 */
private fun PopupWindow.showAbove(anchor: View) {
    val loc = IntArray(2)
    anchor.getLocationInWindow(loc)
    val size = Point()
    @Suppress("DEPRECATION")
    anchor.display.getRealSize(size)
    showAtLocation(anchor, Gravity.BOTTOM or Gravity.START, loc[0], size.y - loc[1])
}

private fun fg(c: Context) = ContextCompat.getColor(c, R.color.white_alpha_1)
private fun hl(c: Context) = ContextCompat.getColor(c, R.color.media_controls_highlight)

@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
class VolumePopup(anchor: View, private val openEq: () -> Unit, private val onChanged: () -> Unit = {}) :
    PopupWindow(anchor.context, null, 0, R.style.MyListPopupWindowDarkStyle) {
    private val ctx = anchor.context
    private val am = ctx.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    private val root: View = View.inflate(ctx, R.layout.popup_media_controls_volume, null)
    private val btnMute: ImageButton = root.findViewById(R.id.btnVolumeMute)
    private val btnExpand: ImageButton = root.findViewById(R.id.btnExpand)
    private val expandable: View = root.findViewById(R.id.layoutExpandable)
    private val seekVolume: SeekBar = root.findViewById(R.id.seekBarVolume)
    private val txtVolume: TextView = root.findViewById(R.id.txtVolume)
    private val seekBalance: SeekBar = root.findViewById(R.id.seekBarVolumeBalance)
    private val txtBalance: TextView = root.findViewById(R.id.txtVolumeBalanceStatus)
    private val seekCrossfade: SeekBar = root.findViewById(R.id.seekBarCrossfade)
    private val txtCrossfade: TextView = root.findViewById(R.id.txtCrossfadeStatus)

    init {
        // volume: the phone's music volume (1.2's PlaybackCommands.p / k)
        val max = am.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
        setVolume(am.getStreamVolume(AudioManager.STREAM_MUSIC), max, false)
        seekVolume.setOnSeekBarChangeListener(listener { p -> setVolume(p, max, true) })
        // 1.2: the speaker button toggles the player's own mute (AppSettings bool 4), not the phone's
        btnMute.setOnClickListener {
            val m = !Prefs.bool(ctx, Prefs.MUTED)
            Prefs.setBool(ctx, Prefs.MUTED, m)
            BalanceProcessor.setMuted(m)
            updateMute()
            onChanged()
        }
        updateMute()

        // expand arrow (remembered, like 1.2's AppSettings.z)
        setExpanded(Prefs.bool(ctx, Prefs.VOL_EXPANDED), instant = true)
        btnExpand.setOnClickListener {
            val open = expandable.visibility != View.VISIBLE
            setExpanded(open, instant = false)
            Prefs.setBool(ctx, Prefs.VOL_EXPANDED, open)
        }

        // L/R balance: 0..10, middle 5, stored as (p-5)*20 percent (1.2's AppSettings.O)
        setBalance(Prefs.int(ctx, Prefs.BALANCE, 0) / 20 + 5, 10, false)
        seekBalance.setOnSeekBarChangeListener(listener { p -> setBalance(p, 10, true) })

        // cross fade: 0 Off, 1 Gapless, n = (n-1) sec; stored as (n-1)*1000 ms (1.2's AppSettings.P)
        setCrossfade(Prefs.int(ctx, Prefs.CROSSFADE_MS, 0) / 1000 + 1, 10, false)
        seekCrossfade.setOnSeekBarChangeListener(listener { p -> setCrossfade(p, 10, true) })

        root.findViewById<ImageButton>(R.id.btnEq).apply {
            setColorFilter(if (AudioFx.enabled) hl(ctx) else fg(ctx))
            setOnClickListener { dismiss(); openEq() }
        }

        val accent = android.content.res.ColorStateList.valueOf(AveeTheme.current(ctx).controlsHighlight)
        val track = android.content.res.ColorStateList.valueOf(0x55FFFFFF)
        for (sb in listOf(seekVolume, seekBalance, seekCrossfade)) {
            sb.progressTintList = accent
            sb.thumbTintList = accent
            sb.progressBackgroundTintList = track
        }

        contentView = root
        width = android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        height = android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        isOutsideTouchable = true
        isFocusable = true
        showAbove(anchor)
    }

    private fun listener(onChange: (Int) -> Unit) = object : SeekBar.OnSeekBarChangeListener {
        override fun onProgressChanged(s: SeekBar, p: Int, fromUser: Boolean) { if (fromUser) onChange(p) }
        override fun onStartTrackingTouch(s: SeekBar) {}
        override fun onStopTrackingTouch(s: SeekBar) {}
    }

    private fun setVolume(i: Int, max: Int, apply: Boolean) {
        val pct = if (max > 0) (i.toFloat() / max * 100f).roundToInt() else 0
        txtVolume.text = ctx.resources.getQuantityString(R.plurals.audio_volume_x, pct, pct)
        if (apply) {
            am.setStreamVolume(AudioManager.STREAM_MUSIC, i, 0)
            updateMute()
        } else {
            seekVolume.max = max
            seekVolume.progress = i
        }
    }

    private fun updateMute() {
        val muted = Prefs.bool(ctx, Prefs.MUTED)
        btnMute.setColorFilter(if (muted) hl(ctx) else fg(ctx))
    }

    private fun setBalance(i: Int, max: Int, apply: Boolean) {
        val pct = (((i - max / 2).toFloat() / (max / 2)) * 100f).roundToInt()
        txtBalance.text = ctx.resources.getQuantityString(R.plurals.audio_stereo_balance_x, pct, pct)
        if (apply) {
            Prefs.setInt(ctx, Prefs.BALANCE, (i - 5) * 20)
            BalanceProcessor.setBalance((i - 5) * 20)
            onChanged()
        } else {
            seekBalance.max = max
            seekBalance.progress = i
        }
    }

    private fun setCrossfade(i: Int, max: Int, apply: Boolean) {
        txtCrossfade.text = when (i) {
            0 -> ctx.getString(R.string.playback_crossfade_off)
            1 -> ctx.getString(R.string.playback_gapless)
            else -> { val sec = (i - 1) * 1f; ctx.resources.getQuantityString(R.plurals.playback_crossFade_x_sec, sec.toInt(), sec) }
        }
        if (apply) Prefs.setInt(ctx, Prefs.CROSSFADE_MS, (i - 1) * 1000)
        else { seekCrossfade.max = max; seekCrossfade.progress = i }
    }

    private fun setExpanded(open: Boolean, instant: Boolean) {
        btnExpand.animate().rotation(if (open) 90f else 0f).setDuration(if (instant) 0 else 200).start()
        expandable.visibility = if (open) View.VISIBLE else View.GONE
    }
}

class OverflowPopup(anchor: View, private val player: Player?) :
    PopupWindow(anchor.context, null, 0, R.style.MyListPopupWindowDarkStyle) {
    private val ctx = anchor.context
    private val root: View = View.inflate(ctx, R.layout.popup_media_controls_overflow, null)
    private val btnEngine0: ImageView = root.findViewById(R.id.btnPlaybackEngine0)
    private val btnEngine1: ImageView = root.findViewById(R.id.btnPlaybackEngine1)
    private val btnVideoFit: ImageView = root.findViewById(R.id.btnVideoFit)
    private val btnSwitch: ImageView = root.findViewById(R.id.btnSwitchScreen)
    private val btnRepeatOnce: ImageView = root.findViewById(R.id.btnRepeatOnce)
    private val btnRepeatAll: ImageView = root.findViewById(R.id.btnRepeatAll)

    init {
        // playback engine: 0 = Native, 1 = Exo
        showEngine(Prefs.int(ctx, Prefs.ENGINE, 1))
        root.findViewById<View>(R.id.groupPlaybackEngine0).setOnClickListener { setEngine(0) }
        root.findViewById<View>(R.id.groupPlaybackEngine1).setOnClickListener { setEngine(1) }

        // video fit cycles Fit -> Crop -> Stretch, with 1.2's toasts
        showVideoFit(Prefs.int(ctx, Prefs.VIDEO_FIT, 2))
        root.findViewById<View>(R.id.groupVideoFit).setOnClickListener {
            val next = Prefs.int(ctx, Prefs.VIDEO_FIT, 2) % 3 + 1
            Prefs.setInt(ctx, Prefs.VIDEO_FIT, next)
            showVideoFit(next)
            LibraryDialogs.toast(ctx, ctx.getString(when (next) {
                1 -> R.string.video_scaling_fit
                2 -> R.string.video_scaling_crop
                else -> R.string.video_scaling_stretch
            }))
        }
        btnSwitch.setColorFilter(fg(ctx))
        root.findViewById<View>(R.id.groupSwitchScreen).setOnClickListener {
            LibraryDialogs.toast(ctx, ctx.getString(R.string.no_video_yet))
        }

        // repeat: 1 = current song, 2 = all, tapping the lit one turns it off (1.2's e0 / d0)
        showRepeat(repeatMode())
        root.findViewById<View>(R.id.groupRepeatOnce).setOnClickListener { setRepeat(if (repeatMode() != 1) 1 else 0) }
        root.findViewById<View>(R.id.groupRepeatAll).setOnClickListener { setRepeat(if (repeatMode() != 2) 2 else 0) }

        contentView = root
        width = android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        height = android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        isOutsideTouchable = true
        isFocusable = true
        showAbove(anchor)
    }

    private fun repeatMode(): Int = when (player?.repeatMode) {
        Player.REPEAT_MODE_ONE -> 1
        Player.REPEAT_MODE_ALL -> 2
        else -> 0
    }

    private fun setRepeat(m: Int) {
        val p = player ?: return
        p.repeatMode = when (m) { 1 -> Player.REPEAT_MODE_ONE; 2 -> Player.REPEAT_MODE_ALL; else -> Player.REPEAT_MODE_OFF }
        showRepeat(m)
        LibraryDialogs.toast(ctx, ctx.getString(when (m) {
            1 -> R.string.playback_repeat_current
            2 -> R.string.playback_repeat_all
            else -> R.string.playback_repeat_off
        }))
    }

    private fun setEngine(i: Int) {
        // Android only lets the visualizer hear the Native engine with this permission (1.2 asks for it at the first start)
        if (i == 0) act(ctx)?.let {
            if (it.checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) != android.content.pm.PackageManager.PERMISSION_GRANTED)
                it.requestPermissions(arrayOf(android.Manifest.permission.RECORD_AUDIO), 72)
        }
        PlaybackService.running?.setEngine(i) ?: Prefs.setInt(ctx, Prefs.ENGINE, i)
        showEngine(i)
    }

    private fun act(c: android.content.Context): android.app.Activity? =
        c as? android.app.Activity ?: (c as? android.content.ContextWrapper)?.baseContext?.let { act(it) }

    private fun showEngine(i: Int) {
        btnEngine0.setColorFilter(if (i == 0) hl(ctx) else fg(ctx))
        btnEngine1.setColorFilter(if (i == 0) fg(ctx) else hl(ctx))
    }

    private fun showRepeat(m: Int) {
        btnRepeatOnce.setColorFilter(if (m == 1) hl(ctx) else fg(ctx))
        btnRepeatAll.setColorFilter(if (m == 2) hl(ctx) else fg(ctx))
    }

    private fun showVideoFit(i: Int) {
        btnVideoFit.setImageResource(when (i) { 1 -> R.drawable.ic_vis_fit3; 3 -> R.drawable.ic_vis_stretch3; else -> R.drawable.ic_vis_fit_crop3 })
        btnVideoFit.setColorFilter(fg(ctx))
    }
}
