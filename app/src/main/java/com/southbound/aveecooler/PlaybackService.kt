package com.southbound.aveecooler

import android.animation.ValueAnimator
import android.app.PendingIntent
import android.content.ContentUris
import android.content.Context
import android.content.Intent
import android.media.AudioDeviceCallback
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.ForwardingPlayer
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.common.audio.AudioProcessor
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.audio.AudioSink
import androidx.media3.exoplayer.audio.DefaultAudioSink
import androidx.media3.exoplayer.audio.TeeAudioProcessor
import androidx.media3.exoplayer.analytics.AnalyticsListener
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import com.google.common.util.concurrent.Futures
import com.google.common.util.concurrent.ListenableFuture

/**
 * Background playback. Media3 takes care of the notification, lock screen controls,
 * headset buttons and audio focus. On top of that it adds Avee's behaviour settings.
 */
@UnstableApi
class PlaybackService : MediaSessionService() {

    private var session: MediaSession? = null
    /** 1.2's two engines (MediaPlaybackService.v0): 1 = Exo, 0 = Native. Exo is always there; Native once it is wanted. */
    private var exo: ExoPlayer? = null
    private var native: NativePlayer? = null
    /** the one that plays */
    private var player: Player? = null
    val engine get() = if (player != null && player === native) 0 else 1
    private val handler = Handler(Looper.getMainLooper())
    private var pausedByUnplug = false
    private var devicesReady = false

    private val deviceCallback = object : AudioDeviceCallback() {
        override fun onAudioDevicesAdded(added: Array<out AudioDeviceInfo>) {
            if (!devicesReady) return // first call lists devices already connected
            val headset = added.any {
                it.isSink && it.type in setOf(
                    AudioDeviceInfo.TYPE_WIRED_HEADPHONES, AudioDeviceInfo.TYPE_WIRED_HEADSET,
                    AudioDeviceInfo.TYPE_BLUETOOTH_A2DP, AudioDeviceInfo.TYPE_USB_HEADSET,
                )
            }
            if (headset && pausedByUnplug && Prefs.bool(this@PlaybackService, Prefs.HEADSET_RESUME)) {
                pausedByUnplug = false
                player?.play()
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        BalanceProcessor.setBalance(Prefs.int(this, Prefs.BALANCE, 0))
        BalanceProcessor.setMuted(Prefs.bool(this, Prefs.MUTED))
        // renderers whose audio output also feeds a copy to the visualizer (AudioTap)
        val renderers = object : DefaultRenderersFactory(this) {
            override fun buildAudioSink(
                context: Context,
                enableFloatOutput: Boolean,
                enableAudioTrackPlaybackParams: Boolean,
            ): AudioSink = DefaultAudioSink.Builder(context)
                .setAudioProcessors(arrayOf<AudioProcessor>(TeeAudioProcessor(AudioTap), BalanceProcessor()))
                .setEnableFloatOutput(enableFloatOutput)
                .setEnableAudioTrackPlaybackParams(enableAudioTrackPlaybackParams)
                .build()

            // 1.2.252's renderer tap (Jm0) in place of the stock audio renderer, so the 1.2 engine gets timed PCM
            override fun buildAudioRenderers(
                context: Context,
                extensionRendererMode: Int,
                mediaCodecSelector: androidx.media3.exoplayer.mediacodec.MediaCodecSelector,
                enableDecoderFallback: Boolean,
                audioSink: AudioSink,
                eventHandler: android.os.Handler,
                eventListener: androidx.media3.exoplayer.audio.AudioRendererEventListener,
                out: ArrayList<androidx.media3.exoplayer.Renderer>,
            ) {
                super.buildAudioRenderers(context, extensionRendererMode, mediaCodecSelector, enableDecoderFallback, audioSink, eventHandler, eventListener, out)
                val i = out.indexOfFirst { it.javaClass == androidx.media3.exoplayer.audio.MediaCodecAudioRenderer::class.java }
                if (i >= 0) out[i] = AveeAudioRenderer(context, codecAdapterFactory, mediaCodecSelector, enableDecoderFallback, eventHandler, eventListener, audioSink)
            }
        }
        val made = ExoPlayer.Builder(this, renderers)
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(C.USAGE_MEDIA)
                    .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
                    .build(),
                /* handleAudioFocus = */ true,
            )
            .setHandleAudioBecomingNoisy(true)
            .setWakeMode(C.WAKE_MODE_LOCAL)
            .build()
        exo = made
        running = this
        val first: Player = if (Prefs.int(this, Prefs.ENGINE, 1) == 0) nativePlayer().also { it.setInUse(true) } else made
        player = first

        // equalizer follows the player's audio session
        AudioFx.attach(this, sessionOf(first))
        made.addAnalyticsListener(object : AnalyticsListener {
            override fun onAudioSessionIdChanged(eventTime: AnalyticsListener.EventTime, audioSessionId: Int) {
                if (engine == 1) AudioFx.attach(this@PlaybackService, audioSessionId)
            }
        })

        // like 1.2: reopen the last queue and song, paused where it was left
        first.addListener(openedListener)
        QueueStore.restore(this, first)
        first.addListener(stateListener)

        val audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager
        audioManager.registerAudioDeviceCallback(deviceCallback, handler)
        handler.postDelayed({ devicesReady = true }, 1500)

        val fading = FadingPlayer(first)
        AudioFx.bindPlayer(fading)

        val openApp = PendingIntent.getActivity(
            this, 0, Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )

        session = MediaSession.Builder(this, fading)
            .setSessionActivity(openApp)
            .setCallback(object : MediaSession.Callback {
                // Media URIs are stripped when items travel from the UI to the service,
                // so rebuild them from the MediaStore id.
                override fun onAddMediaItems(
                    mediaSession: MediaSession,
                    controller: MediaSession.ControllerInfo,
                    mediaItems: MutableList<MediaItem>,
                ): ListenableFuture<MutableList<MediaItem>> {
                    val resolved = mediaItems.map { item ->
                        val uri = item.requestMetadata.mediaUri
                            ?: item.mediaId.toLongOrNull()?.let {
                                ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, it)
                            }
                        if (uri != null) item.buildUpon().setUri(uri).build() else item
                    }.toMutableList()
                    return Futures.immediateFuture(resolved)
                }
            })
            .build()
    }

    private val openedListener = object : Player.Listener {
        override fun onPlaybackStateChanged(state: Int) { if (state != Player.STATE_IDLE) QueueStore.opened = true }
    }

    private val stateListener = object : Player.Listener {
        override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) = saveState()
        override fun onTimelineChanged(timeline: androidx.media3.common.Timeline, reason: Int) {
            if (reason == Player.TIMELINE_CHANGE_REASON_PLAYLIST_CHANGED) saveState()
        }
        override fun onIsPlayingChanged(isPlaying: Boolean) {
            handler.removeCallbacks(saveTicker)
            if (isPlaying) handler.postDelayed(saveTicker, 5000) else saveState()
        }
        override fun onRepeatModeChanged(repeatMode: Int) = saveState()
        override fun onShuffleModeEnabledChanged(shuffleModeEnabled: Boolean) = saveState()

        override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {
            pausedByUnplug = !playWhenReady && reason == Player.PLAY_WHEN_READY_CHANGE_REASON_AUDIO_BECOMING_NOISY
        }

        override fun onPlaybackSuppressionReasonChanged(reason: Int) {
            // "Resume when call ends" off: turn a temporary interruption into a real pause
            if (reason == Player.PLAYBACK_SUPPRESSION_REASON_TRANSIENT_AUDIO_FOCUS_LOSS &&
                !Prefs.bool(this@PlaybackService, Prefs.RESUME_AFTER_CALL)
            ) player?.pause()
        }
    }

    // ---- playback engine

    private fun nativePlayer() = native ?: NativePlayer(this).also { native = it }

    private fun sessionOf(p: Player) = (p as? NativePlayer)?.audioSessionId ?: exo!!.audioSessionId

    /** 1.2's MediaPlaybackService.v0: the other engine goes on with the same song, where this one was. */
    fun setEngine(which: Int, remember: Boolean = true) {
        if (remember) Prefs.setInt(this, Prefs.ENGINE, which)
        val from = player ?: return
        if (which == engine) return
        val s = session ?: return
        val to: Player = if (which == 0) nativePlayer() else exo!!
        saveState()
        val items = (0 until from.mediaItemCount).map { from.getMediaItemAt(it) }
        val t = from.currentTimeline
        val order = ArrayList<Int>(items.size)
        var i = t.getFirstWindowIndex(true)
        while (i != C.INDEX_UNSET) { order += i; i = t.getNextWindowIndex(i, Player.REPEAT_MODE_OFF, true) }
        val index = from.currentMediaItemIndex
        val at = from.currentPosition.coerceAtLeast(0)
        val play = from.playWhenReady
        val state = from.playbackState

        (s.player as? FadingPlayer)?.stopFade()
        from.removeListener(stateListener)
        from.removeListener(openedListener)
        from.playWhenReady = false
        from.stop()
        from.clearMediaItems()
        from.volume = 1f
        native?.setInUse(which == 0)

        to.volume = 1f
        to.repeatMode = from.repeatMode
        to.shuffleModeEnabled = from.shuffleModeEnabled
        if (items.isNotEmpty()) to.setMediaItems(items, index.coerceIn(items.indices), at)
        if (order.size == items.size) {
            val o = androidx.media3.exoplayer.source.ShuffleOrder.DefaultShuffleOrder(order.toIntArray(), 0)
            if (to is NativePlayer) to.setShuffleOrder(o) else if (items.isNotEmpty()) exo!!.setShuffleOrder(o)
        }
        player = to
        to.addListener(openedListener)
        to.addListener(stateListener)
        if (state != Player.STATE_IDLE && items.isNotEmpty()) to.prepare()
        val fading = FadingPlayer(to)
        s.player = fading
        AudioFx.attach(this, sessionOf(to))
        AudioFx.bindPlayer(fading)
        if (play && state != Player.STATE_ENDED) to.play()
    }

    private var backToNative = false

    /**
     * Video export: the player stays on this song. 1.2's exporter only gets usable sound from Exo (Native hands it the
     * phone's 8-bit capture, half a second late for every frame), so here Exo takes over for as long as it lasts.
     */
    fun exporting(on: Boolean) {
        exo?.pauseAtEndOfMediaItems = on
        if (on) {
            backToNative = engine == 0
            if (backToNative) setEngine(1, remember = false)
        } else if (backToNative) {
            backToNative = false
            setEngine(0)
        }
    }

    /** For the exporter. Asked of the player itself: a MediaController's seek is refused while a song is still being opened. */
    fun playFrom(ms: Long) {
        val p = player ?: return
        (session?.player as? FadingPlayer)?.stopFade()
        p.volume = 1f
        p.seekTo(ms)
        if (p.playbackState == Player.STATE_IDLE) p.prepare()
        p.play()
    }

    companion object {
        /** the service is in the app's own process */
        var running: PlaybackService? = null
            private set

        /** The song 1.2 goes to from the current one; past either end it is the first of the (shuffled) order. */
        fun neighbour(p: Player, next: Boolean): Int {
            val t = p.currentTimeline
            if (t.isEmpty) return C.INDEX_UNSET
            val shuffled = p.shuffleModeEnabled
            val i = if (next) t.getNextWindowIndex(p.currentMediaItemIndex, Player.REPEAT_MODE_OFF, shuffled)
            else t.getPreviousWindowIndex(p.currentMediaItemIndex, Player.REPEAT_MODE_OFF, shuffled)
            return if (i == C.INDEX_UNSET) t.getFirstWindowIndex(shuffled) else i
        }
    }

    /** Fades the volume in/out on play/pause when "Fade audio" is on (Avee's default). */
    private inner class FadingPlayer(private val p: Player) : ForwardingPlayer(p) {
        private var animator: ValueAnimator? = null

        private fun fadeOn() = Prefs.bool(this@PlaybackService, Prefs.FADE_AUDIO)

        /** Drops a running fade. Its end must not run any more: a fade-out's end pauses, also the song started since. */
        fun stopFade() {
            animator?.run { removeAllListeners(); cancel() }
            animator = null
        }

        private fun ramp(from: Float, to: Float, end: () -> Unit) {
            stopFade()
            animator = ValueAnimator.ofFloat(from, to).apply {
                duration = 250
                addUpdateListener { p.volume = it.animatedValue as Float }
                addListener(object : android.animation.AnimatorListenerAdapter() {
                    override fun onAnimationEnd(animation: android.animation.Animator) = end()
                })
                start()
            }
        }

        override fun play() {
            if (!fadeOn() || p.isPlaying) {
                stopFade(); p.volume = 1f; super.play(); return
            }
            p.volume = 0f
            super.play()
            ramp(0f, 1f) {}
        }

        override fun pause() {
            if (!fadeOn() || !p.isPlaying) {
                stopFade(); p.volume = 1f; super.pause(); return
            }
            ramp(p.volume, 0f) {
                p.pause()
                p.volume = 1f
            }
        }

        // 1.2's next / previous (PlaybackQueueManager.t / H -> C9732xv0.a), for the app, the notification and headsets:
        // the other song always plays, also when paused, from its start and without a fade. Next after the last song is
        // the first; previous always is the song before (the first one stays), however far this one has played.
        private fun change(index: Int) {
            if (index == C.INDEX_UNSET) return
            stopFade()
            p.volume = 1f
            p.seekTo(index, 0L)
            if (p.playbackState == Player.STATE_IDLE) p.prepare()
            p.play()
        }
        override fun seekToNext() = change(neighbour(p, next = true))
        override fun seekToNextMediaItem() = seekToNext()
        override fun seekToPrevious() = change(neighbour(p, next = false))
        override fun seekToPreviousMediaItem() = seekToPrevious()
    }

    /** 1.2: MediaPlaybackService.r0 / PlaybackQueueManager.N */
    private fun saveState() { player?.let { QueueStore.save(this, it) } }
    private val saveTicker = object : Runnable {
        override fun run() { saveState(); if (player?.isPlaying == true) handler.postDelayed(this, 5000) }
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? = session

    /** Called when the app is swiped away from the recent apps screen. */
    override fun onTaskRemoved(rootIntent: Intent?) {
        val current = session?.player
        val keepPlaying = Prefs.bool(this, Prefs.KEEP_PLAYING_WHEN_CLOSED)
        saveState()
        if (!keepPlaying || current == null || !current.playWhenReady || current.mediaItemCount == 0) {
            player?.stop() // stop right away, no fade
            pauseAllPlayersAndStopSelf()
        }
    }

    override fun onDestroy() {
        handler.removeCallbacks(saveTicker)
        saveState()
        (getSystemService(Context.AUDIO_SERVICE) as AudioManager).unregisterAudioDeviceCallback(deviceCallback)
        AudioFx.bindPlayer(null)
        AudioFx.release()
        session?.run {
            exo?.release()
            native?.release()
            release()
        }
        session = null
        player = null
        native = null
        exo = null
        if (running === this) running = null
        super.onDestroy()
    }
}
