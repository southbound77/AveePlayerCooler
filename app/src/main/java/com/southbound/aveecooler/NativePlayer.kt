package com.southbound.aveecooler

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.PowerManager
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.SimpleBasePlayer
import androidx.media3.common.Timeline
import androidx.media3.common.Tracks
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.source.ShuffleOrder
import com.daaw.AveeAudio
import com.daaw.NativeAudio
import com.google.common.util.concurrent.Futures
import com.google.common.util.concurrent.ListenableFuture

/**
 * 1.2.252's "Native" engine: Android's own MediaPlayer (NativeMediaPlayerBackend), with the visualizer listening through
 * Android's Visualizer effect ([NativeAudio]). 1.2's queue and service around it are Media3 here, so this is that engine
 * as a Media3 player. As in 1.2 the next song is opened when the one before has ended.
 */
@UnstableApi
class NativePlayer(private val context: Context) : SimpleBasePlayer(Looper.getMainLooper()) {
    private class Entry(val item: MediaItem) { val uid = Any() }

    private val entries = ArrayList<Entry>()
    private var order: ShuffleOrder = ShuffleOrder.DefaultShuffleOrder(0)
    private var index = 0
    /** where the song starts once it is ready, or where a seek is going to */
    private var pendingMs: Long? = null
    private var state = Player.STATE_IDLE
    private var wantPlay = false
    private var wantPlayReason = Player.PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST
    private var suppressed = false
    private var repeat = Player.REPEAT_MODE_OFF
    private var shuffle = false
    private var volumeNow = 1f
    private var error: PlaybackException? = null

    private var mp: MediaPlayer? = null
    private var prepared = false
    private var durationMs = C.TIME_UNSET
    private val audio = NativeAudio(context.applicationContext)
    private val handler = Handler(Looper.getMainLooper())
    private val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    val audioSessionId: Int = audioManager.generateAudioSessionId()

    private val attributes = AudioAttributes.Builder().setUsage(C.USAGE_MEDIA).setContentType(C.AUDIO_CONTENT_TYPE_MUSIC).build()

    // ---------------------------------------------------------------- the MediaPlayer

    private fun closePlayer() {
        mp?.run { setOnPreparedListener(null); setOnCompletionListener(null); setOnErrorListener(null); setOnSeekCompleteListener(null); release() }
        mp = null
        prepared = false
        durationMs = C.TIME_UNSET
        publish()
    }

    /** NativeMediaPlayerBackend.F / b.onPrepared */
    private fun open(at: Int, positionMs: Long) {
        closePlayer()
        index = at
        pendingMs = positionMs.coerceAtLeast(0)
        error = null
        val uri: Uri? = entries.getOrNull(at)?.item?.localConfiguration?.uri
        state = Player.STATE_BUFFERING
        val p = MediaPlayer()
        mp = p
        try {
            if (uri == null) throw java.io.IOException("no address")
            p.setAudioAttributes(attributes.audioAttributesV21.audioAttributes)
            p.audioSessionId = audioSessionId
            p.setWakeMode(context, PowerManager.PARTIAL_WAKE_LOCK)
            p.setOnPreparedListener {
                prepared = true
                durationMs = p.duration.toLong().takeIf { it > 0 } ?: C.TIME_UNSET
                state = Player.STATE_READY
                val from = pendingMs ?: 0
                if (from > 0) p.seekTo(from, MediaPlayer.SEEK_CLOSEST) else pendingMs = null
                run()
                invalidateState()
            }
            p.setOnSeekCompleteListener { pendingMs = null; invalidateState() }
            p.setOnCompletionListener { ended() }
            p.setOnErrorListener { _, what, extra -> failed("Error: $what,$extra", null); true }
            p.setDataSource(context, uri)
            setGains()
            p.prepareAsync()
        } catch (e: Exception) {
            failed("Failed open media source", e)
        }
    }

    private fun failed(text: String, e: Exception?) {
        val at = position()
        closePlayer()
        pendingMs = at
        state = Player.STATE_IDLE
        error = PlaybackException(text, e, PlaybackException.ERROR_CODE_IO_UNSPECIFIED)
        invalidateState()
    }

    private fun ended() {
        if (repeat == Player.REPEAT_MODE_ONE) {
            mp?.seekTo(0, MediaPlayer.SEEK_CLOSEST)
            pendingMs = 0
            run()
        } else {
            val next = timeline().getNextWindowIndex(index, repeat, shuffle)
            if (next == C.INDEX_UNSET) state = Player.STATE_ENDED else open(next, 0)
        }
        publish()
        invalidateState()
    }

    /** Starts or pauses, whichever should be the case now. */
    private fun run() {
        val p = mp
        if (p != null && prepared) {
            val on = wantPlay && !suppressed && state == Player.STATE_READY
            if (on != p.isPlaying) if (on) p.start() else p.pause()
        }
        publish()
    }

    private val watch = object : Runnable {
        override fun run() { audio.releaseIfUnused(); handler.postDelayed(this, 1000) }
    }

    /** What the visualizer's thread needs to know. */
    private fun publish() {
        audio.ready = prepared
        audio.playing = prepared && wantPlay && !suppressed && state == Player.STATE_READY
        audio.sessionId = audioSessionId
    }

    /** NativeMediaPlayerBackend.b.o */
    private fun setGains() {
        mp?.setVolume(volumeNow * BalanceProcessor.leftGain, volumeNow * BalanceProcessor.rightGain)
    }

    private fun position(): Long = pendingMs ?: when {
        state == Player.STATE_ENDED && durationMs != C.TIME_UNSET -> durationMs
        prepared -> mp?.currentPosition?.toLong() ?: 0
        else -> 0
    }

    // ---------------------------------------------------------------- other apps' sound, unplugged headphones

    private var focused = false
    private val focusRequest = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
        .setAudioAttributes(attributes.audioAttributesV21.audioAttributes)
        .setOnAudioFocusChangeListener({ change ->
            when (change) {
                AudioManager.AUDIOFOCUS_GAIN -> { suppressed = false; run(); invalidateState() }
                AudioManager.AUDIOFOCUS_LOSS -> {
                    focused = false; suppressed = false
                    pauseFor(Player.PLAY_WHEN_READY_CHANGE_REASON_AUDIO_FOCUS_LOSS)
                }
                AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> { suppressed = true; run(); invalidateState() }
            }
        }, handler)
        .build()

    private fun takeFocus(): Boolean {
        if (!focused) focused = audioManager.requestAudioFocus(focusRequest) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
        return focused
    }

    private fun dropFocus() {
        if (focused) audioManager.abandonAudioFocusRequest(focusRequest)
        focused = false
        suppressed = false
    }

    private fun pauseFor(reason: Int) {
        wantPlay = false
        wantPlayReason = reason
        run()
        invalidateState()
    }

    private val noisy = object : BroadcastReceiver() {
        override fun onReceive(c: Context, i: Intent) {
            if (wantPlay) pauseFor(Player.PLAY_WHEN_READY_CHANGE_REASON_AUDIO_BECOMING_NOISY)
        }
    }

    init {
        val filter = IntentFilter(AudioManager.ACTION_AUDIO_BECOMING_NOISY)
        if (Build.VERSION.SDK_INT >= 33) context.registerReceiver(noisy, filter, Context.RECEIVER_NOT_EXPORTED)
        else context.registerReceiver(noisy, filter)
    }

    /** The service switches between the engines: only the one in use is heard by the visualizer. */
    fun setInUse(on: Boolean) {
        handler.removeCallbacks(watch)
        if (on) {
            BalanceProcessor.onChange = { setGains() }
            AveeAudio.nativeAudio = audio
            handler.post(watch)
        } else {
            BalanceProcessor.onChange = null
            if (AveeAudio.nativeAudio === audio) AveeAudio.nativeAudio = null
            audio.release()
        }
    }

    /** The queue's shuffled order, handed over when the engine is changed. */
    fun setShuffleOrder(o: ShuffleOrder) { if (o.length == entries.size) { order = o; invalidateState() } }

    // ---------------------------------------------------------------- Media3

    private inner class Queue(
        private val list: List<Entry>, private val order: ShuffleOrder,
        private val at: Int, private val atDurationUs: Long,
    ) : Timeline() {
        private fun durationUs(i: Int) = if (i == at) atDurationUs else C.TIME_UNSET
        override fun getWindowCount() = list.size
        override fun getPeriodCount() = list.size
        override fun getWindow(i: Int, w: Window, projection: Long): Window = w.set(
            list[i].uid, list[i].item, null, C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET,
            /* isSeekable = */ true, /* isDynamic = */ false, null, 0, durationUs(i), i, i, 0,
        )
        override fun getPeriod(i: Int, p: Period, setIds: Boolean): Period = p.set(list[i].uid, list[i].uid, i, durationUs(i), 0)
        override fun getIndexOfPeriod(uid: Any) = list.indexOfFirst { it.uid === uid }
        override fun getUidOfPeriod(i: Int): Any = list[i].uid
        override fun getFirstWindowIndex(shuffled: Boolean) =
            if (list.isEmpty()) C.INDEX_UNSET else if (shuffled) order.firstIndex else 0
        override fun getLastWindowIndex(shuffled: Boolean) =
            if (list.isEmpty()) C.INDEX_UNSET else if (shuffled) order.lastIndex else list.size - 1
        override fun getNextWindowIndex(i: Int, repeat: Int, shuffled: Boolean): Int = when {
            repeat == Player.REPEAT_MODE_ONE -> i
            i == getLastWindowIndex(shuffled) -> if (repeat == Player.REPEAT_MODE_ALL) getFirstWindowIndex(shuffled) else C.INDEX_UNSET
            shuffled -> order.getNextIndex(i)
            else -> i + 1
        }
        override fun getPreviousWindowIndex(i: Int, repeat: Int, shuffled: Boolean): Int = when {
            repeat == Player.REPEAT_MODE_ONE -> i
            i == getFirstWindowIndex(shuffled) -> if (repeat == Player.REPEAT_MODE_ALL) getLastWindowIndex(shuffled) else C.INDEX_UNSET
            shuffled -> order.getPreviousIndex(i)
            else -> i - 1
        }
    }

    private var lastQueue: Queue? = null
    private fun timeline(): Timeline = lastQueue ?: Queue(ArrayList(entries), order, index,
        if (durationMs == C.TIME_UNSET) C.TIME_UNSET else durationMs * 1000).also { lastQueue = it }

    override fun getState(): State {
        lastQueue = null
        return State.Builder()
            .setAvailableCommands(COMMANDS)
            .setPlayWhenReady(wantPlay, wantPlayReason)
            .setPlaybackSuppressionReason(if (suppressed) Player.PLAYBACK_SUPPRESSION_REASON_TRANSIENT_AUDIO_FOCUS_LOSS else Player.PLAYBACK_SUPPRESSION_REASON_NONE)
            .setPlaybackState(if (entries.isEmpty() && state != Player.STATE_IDLE) Player.STATE_ENDED else state)
            .setPlayerError(if (state == Player.STATE_IDLE) error else null)
            .setRepeatMode(repeat)
            .setShuffleModeEnabled(shuffle)
            .setVolume(volumeNow)
            .setAudioAttributes(attributes)
            .setPlaylist(timeline(), Tracks.EMPTY, entries.getOrNull(index)?.item?.mediaMetadata)
            .apply {
                if (entries.isNotEmpty()) {
                    setCurrentMediaItemIndex(index)
                    setContentPositionMs { position() }
                }
            }
            .build()
    }

    private fun done(): ListenableFuture<*> { lastQueue = null; publish(); return Futures.immediateVoidFuture() }

    override fun handleSetPlayWhenReady(playWhenReady: Boolean): ListenableFuture<*> {
        wantPlay = playWhenReady && takeFocus()
        wantPlayReason = Player.PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST
        if (!playWhenReady) dropFocus()
        run()
        return done()
    }

    override fun handlePrepare(): ListenableFuture<*> {
        if (state == Player.STATE_IDLE) if (entries.isEmpty()) state = Player.STATE_ENDED else open(index, position())
        return done()
    }

    override fun handleStop(): ListenableFuture<*> {
        pendingMs = position()
        closePlayer()
        state = Player.STATE_IDLE
        dropFocus()
        return done()
    }

    override fun handleRelease(): ListenableFuture<*> {
        setInUse(false)
        closePlayer()
        dropFocus()
        runCatching { context.unregisterReceiver(noisy) }
        return done()
    }

    override fun handleSetRepeatMode(repeatMode: Int): ListenableFuture<*> { repeat = repeatMode; return done() }
    override fun handleSetShuffleModeEnabled(shuffleModeEnabled: Boolean): ListenableFuture<*> { shuffle = shuffleModeEnabled; return done() }
    override fun handleSetVolume(volume: Float): ListenableFuture<*> { volumeNow = volume; setGains(); return done() }

    /** Goes to a song: opens it, or only remembers it while the player is stopped. */
    private fun goTo(at: Int, positionMs: Long) {
        val ms = if (positionMs == C.TIME_UNSET) 0 else positionMs
        if (state == Player.STATE_IDLE) { index = at; pendingMs = ms } else open(at, ms)
    }

    override fun handleSeek(mediaItemIndex: Int, positionMs: Long, seekCommand: Int): ListenableFuture<*> {
        if (mediaItemIndex !in entries.indices) return done()
        val p = mp
        if (mediaItemIndex == index && prepared && p != null) {
            val ms = if (positionMs == C.TIME_UNSET) 0 else positionMs
            pendingMs = ms
            state = Player.STATE_READY
            p.seekTo(ms, MediaPlayer.SEEK_CLOSEST)
            run()
        } else goTo(mediaItemIndex, positionMs)
        return done()
    }

    override fun handleSetMediaItems(mediaItems: MutableList<MediaItem>, startIndex: Int, startPositionMs: Long): ListenableFuture<*> {
        entries.clear()
        mediaItems.mapTo(entries) { Entry(it) }
        order = ShuffleOrder.DefaultShuffleOrder(entries.size)
        if (entries.isEmpty()) {
            closePlayer(); index = 0; pendingMs = null
            if (state != Player.STATE_IDLE) state = Player.STATE_ENDED
        } else goTo(startIndex.takeIf { it in entries.indices } ?: if (shuffle) order.firstIndex else 0, startPositionMs)
        return done()
    }

    override fun handleAddMediaItems(index: Int, mediaItems: MutableList<MediaItem>): ListenableFuture<*> {
        val first = entries.isEmpty()
        entries.addAll(index, mediaItems.map { Entry(it) })
        order = order.cloneAndInsert(index, mediaItems.size)
        if (first) { if (entries.isNotEmpty()) goTo(0, 0) } else if (index <= this.index) this.index += mediaItems.size
        return done()
    }

    override fun handleMoveMediaItems(fromIndex: Int, toIndex: Int, newIndex: Int): ListenableFuture<*> {
        val current = entries.getOrNull(index)
        val moved = ArrayList(entries.subList(fromIndex, toIndex))
        entries.subList(fromIndex, toIndex).clear()
        entries.addAll(newIndex, moved)
        order = order.cloneAndRemove(fromIndex, toIndex).cloneAndInsert(newIndex, moved.size)
        index = entries.indexOf(current).coerceAtLeast(0)
        return done()
    }

    override fun handleRemoveMediaItems(fromIndex: Int, toIndex: Int): ListenableFuture<*> {
        entries.subList(fromIndex, toIndex).clear()
        order = order.cloneAndRemove(fromIndex, toIndex)
        when {
            index >= toIndex -> index -= toIndex - fromIndex
            index < fromIndex -> Unit
            fromIndex < entries.size -> goTo(fromIndex, 0) // the song that was on is gone: the one after it
            else -> {
                closePlayer(); index = 0; pendingMs = null
                if (state != Player.STATE_IDLE) if (entries.isEmpty()) state = Player.STATE_ENDED else open(0, 0).also { wantPlay = false }
            }
        }
        return done()
    }

    override fun handleReplaceMediaItems(fromIndex: Int, toIndex: Int, mediaItems: MutableList<MediaItem>): ListenableFuture<*> {
        val same = index in fromIndex until toIndex && mediaItems.getOrNull(index - fromIndex)?.localConfiguration?.uri == entries[index].item.localConfiguration?.uri
        val at = index
        if (!same) { handleAddMediaItems(toIndex, mediaItems); return handleRemoveMediaItems(fromIndex, toIndex) }
        entries.subList(fromIndex, toIndex).clear()
        entries.addAll(fromIndex, mediaItems.map { Entry(it) })
        order = order.cloneAndRemove(fromIndex, toIndex).cloneAndInsert(fromIndex, mediaItems.size)
        index = at
        return done()
    }

    private companion object {
        val COMMANDS: Player.Commands = Player.Commands.Builder().addAll(
            Player.COMMAND_PLAY_PAUSE, Player.COMMAND_PREPARE, Player.COMMAND_STOP, Player.COMMAND_RELEASE,
            Player.COMMAND_SEEK_TO_DEFAULT_POSITION, Player.COMMAND_SEEK_IN_CURRENT_MEDIA_ITEM, Player.COMMAND_SEEK_TO_MEDIA_ITEM,
            Player.COMMAND_SEEK_TO_NEXT, Player.COMMAND_SEEK_TO_NEXT_MEDIA_ITEM, Player.COMMAND_SEEK_TO_PREVIOUS, Player.COMMAND_SEEK_TO_PREVIOUS_MEDIA_ITEM,
            Player.COMMAND_SEEK_BACK, Player.COMMAND_SEEK_FORWARD,
            Player.COMMAND_SET_REPEAT_MODE, Player.COMMAND_SET_SHUFFLE_MODE, Player.COMMAND_SET_MEDIA_ITEM, Player.COMMAND_CHANGE_MEDIA_ITEMS,
            Player.COMMAND_GET_CURRENT_MEDIA_ITEM, Player.COMMAND_GET_TIMELINE, Player.COMMAND_GET_METADATA, Player.COMMAND_GET_TRACKS,
            Player.COMMAND_GET_AUDIO_ATTRIBUTES, Player.COMMAND_GET_VOLUME, Player.COMMAND_SET_VOLUME,
        ).build()
    }
}
