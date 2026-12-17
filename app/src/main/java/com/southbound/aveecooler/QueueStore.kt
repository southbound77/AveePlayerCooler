package com.southbound.aveecooler

import android.content.Context
import android.net.Uri
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import org.json.JSONArray
import org.json.JSONObject

/**
 * Remembers the queue between launches, like 1.2: PlaybackQueueManager.N/K save and reload
 * "queue", "curpos" and "shufflemode"; MediaPlaybackService.r0/k0 save and reload "seekpos",
 * "repeatmode" and the open track, which is reopened paused where it was left.
 * (1.2 stores its own track strings; here each entry is the item's id, address and names.)
 */
object QueueStore {
    private const val FILE = "playback_state"

    /**
     * False until a song has been opened. 1.2 fills an empty queue with Everything at start without opening
     * a song; until then its player bar says "unknown" and its toolbar keeps the app's name.
     */
    @Volatile
    var opened = false

    fun save(context: Context, p: Player) {
        val arr = JSONArray()
        for (i in 0 until p.mediaItemCount) {
            val item = p.getMediaItemAt(i)
            val uri = item.localConfiguration?.uri ?: item.requestMetadata.mediaUri ?: continue
            val m = item.mediaMetadata
            arr.put(JSONObject().apply {
                put("id", item.mediaId)
                put("uri", uri.toString())
                m.title?.let { put("title", it.toString()) }
                m.artist?.let { put("artist", it.toString()) }
                m.albumTitle?.let { put("album", it.toString()) }
                m.artworkUri?.let { put("art", it.toString()) }
            })
        }
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit()
            .putString("queue", arr.toString())
            .putBoolean("open", opened)
            .putInt("curpos", p.currentMediaItemIndex)
            .putLong("seekpos", p.currentPosition.coerceAtLeast(0))
            .putInt("repeatmode", p.repeatMode)
            .putBoolean("shufflemode", p.shuffleModeEnabled)
            .apply()
    }

    /** Loads the saved queue into [p], paused at the saved place. Does nothing if there is none. */
    fun restore(context: Context, p: Player) {
        val sp = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
        val arr = try { JSONArray(sp.getString("queue", "[]")) } catch (e: Exception) { return }
        if (arr.length() == 0) return
        val items = ArrayList<MediaItem>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.optJSONObject(i) ?: continue
            val uriStr = o.optString("uri")
            if (uriStr.isEmpty()) continue
            val uri = Uri.parse(uriStr)
            items += MediaItem.Builder()
                .setMediaId(o.optString("id"))
                .setUri(uri)
                .setRequestMetadata(MediaItem.RequestMetadata.Builder().setMediaUri(uri).build())
                .setMediaMetadata(
                    MediaMetadata.Builder()
                        .setTitle(o.optString("title").ifEmpty { null })
                        .setArtist(o.optString("artist").ifEmpty { null })
                        .setAlbumTitle(o.optString("album").ifEmpty { null })
                        .setArtworkUri(o.optString("art").ifEmpty { null }?.let(Uri::parse))
                        .build()
                )
                .build()
        }
        if (items.isEmpty()) return
        val index = sp.getInt("curpos", 0).coerceIn(0, items.size - 1)
        p.repeatMode = sp.getInt("repeatmode", Player.REPEAT_MODE_OFF)
        p.shuffleModeEnabled = sp.getBoolean("shufflemode", false)
        p.setMediaItems(items, index, sp.getLong("seekpos", 0L))
        p.playWhenReady = false
        if (sp.getBoolean("open", true)) p.prepare()
    }
}
