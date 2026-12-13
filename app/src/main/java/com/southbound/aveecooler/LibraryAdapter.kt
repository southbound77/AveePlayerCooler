package com.southbound.aveecooler

import android.content.res.ColorStateList
import android.graphics.Bitmap
import android.media.MediaMetadataRetriever
import android.os.Build
import android.util.LruCache
import android.util.Size
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.southbound.aveecooler.databinding.ItemCategoryBinding
import com.southbound.aveecooler.databinding.ItemFooterBinding
import com.southbound.aveecooler.databinding.ItemSongBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.ConcurrentHashMap

sealed class Row {
    data class Category(val iconRes: Int, val label: String, val key: String) : Row()
    data class Group(val label: String, val songs: List<Song>) : Row()
    /** A song in a list. `queueIndex` is set when the row is part of the play queue. */
    data class SongItem(val song: Song, val index: Int, val queue: List<Song>, val queueIndex: Int = -1) : Row()
    data class Setting(val key: String, val title: String, val value: String) : Row()
    data class Section(val title: String) : Row()
    data class Footer(val text: String) : Row()
    data class Message(val text: String) : Row()
}

class LibraryAdapter(
    private val scope: CoroutineScope,
    private val onClick: (Row) -> Unit,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    var theme: AveeTheme = AveeTheme.ALL.first { it.id == 0 }
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    var rows: List<Row> = emptyList()
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    /** MediaStore id of the song that is playing, highlighted like in Avee. */
    var currentSongId: Long = -1
        set(value) {
            if (field == value) return
            field = value
            notifyDataSetChanged()
        }

    override fun getItemCount() = rows.size

    override fun getItemViewType(position: Int) = when (rows[position]) {
        is Row.SongItem -> TYPE_SONG
        is Row.Footer, is Row.Section -> TYPE_FOOTER
        else -> TYPE_CATEGORY
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inf = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_SONG -> SongVH(ItemSongBinding.inflate(inf, parent, false))
            TYPE_FOOTER -> FooterVH(ItemFooterBinding.inflate(inf, parent, false))
            else -> CategoryVH(ItemCategoryBinding.inflate(inf, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val row = rows[position]
        when (holder) {
            is CategoryVH -> holder.bind(row)
            is SongVH -> holder.bind(row as Row.SongItem)
            is FooterVH -> holder.bind(row)
        }
    }

    inner class CategoryVH(val b: ItemCategoryBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(row: Row) {
            b.root.setOnClickListener { onClick(row) }
            b.label.setTextColor(theme.text)
            b.count.setTextColor(theme.textSecondary)
            b.icon.imageTintList = ColorStateList.valueOf(theme.text)
            b.divider.setBackgroundColor(theme.divider)
            b.icon.visibility = View.GONE
            b.count.text = ""
            when (row) {
                is Row.Category -> {
                    b.icon.visibility = View.VISIBLE
                    b.icon.setImageResource(row.iconRes)
                    b.label.text = row.label
                }
                is Row.Group -> {
                    b.label.text = row.label
                    b.count.text = row.songs.size.toString()
                }
                is Row.Setting -> {
                    b.label.text = row.title
                    b.count.text = row.value
                }
                is Row.Message -> b.label.text = row.text
                else -> Unit
            }
        }
    }

    inner class SongVH(val b: ItemSongBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(row: Row.SongItem) {
            val song = row.song
            val playing = song.id == currentSongId
            b.row.setOnClickListener { onClick(row) }
            b.root.setBackgroundColor(if (playing) theme.highlight else 0)
            b.title.setTextColor(theme.text)
            b.subtitle.setTextColor(theme.textSecondary)
            b.duration.setTextColor(theme.textSecondary)
            b.divider.setBackgroundColor(theme.divider)

            b.title.text = song.title
            b.subtitle.text = song.artist
            b.subtitle.visibility = if (song.artist.isBlank()) View.GONE else View.VISIBLE

            // some files have no length in Android's media database: read it from the file once
            b.duration.tag = song.id
            val known = if (song.durationMs > 0) song.durationMs else Durations.cache[song.id] ?: 0L
            b.duration.text = formatDuration(known)
            if (known <= 0 && !Durations.failed.contains(song.id)) {
                val ctx = b.root.context.applicationContext
                scope.launch {
                    val ms = withContext(Dispatchers.IO) {
                        try {
                            MediaMetadataRetriever().run {
                                try {
                                    setDataSource(ctx, song.uri)
                                    extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
                                } finally {
                                    release()
                                }
                            }
                        } catch (e: Exception) {
                            0L
                        }
                    }
                    if (ms > 0) Durations.cache[song.id] = ms else Durations.failed.add(song.id)
                    if (ms > 0 && b.duration.tag == song.id) b.duration.text = formatDuration(ms)
                }
            }

            // Avee-style coloured tile with the name, replaced by album art when there is some
            b.tileText.text = song.title.take(24)
            b.tileText.setBackgroundColor(TILE_COLORS[(song.title.hashCode() and 0x7fffffff) % TILE_COLORS.size])
            b.art.setImageDrawable(null)
            b.art.tag = song.id
            if (Build.VERSION.SDK_INT < 29 || ArtCache.misses.contains(song.id)) return
            ArtCache.bitmaps.get(song.id)?.let { b.art.setImageBitmap(it); return }
            val ctx = b.root.context.applicationContext
            scope.launch {
                val bmp: Bitmap? = withContext(Dispatchers.IO) {
                    try {
                        ctx.contentResolver.loadThumbnail(song.uri, Size(160, 160), null)
                    } catch (e: Exception) {
                        null
                    }
                }
                if (bmp == null) ArtCache.misses.add(song.id) else ArtCache.bitmaps.put(song.id, bmp)
                if (bmp != null && b.art.tag == song.id) b.art.setImageBitmap(bmp)
            }
        }
    }

    inner class FooterVH(val b: ItemFooterBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(row: Row) {
            b.footer.setTextColor(theme.textSecondary)
            when (row) {
                is Row.Footer -> {
                    b.footer.text = row.text
                    b.footer.textAlignment = View.TEXT_ALIGNMENT_VIEW_END
                    b.footer.setBackgroundColor(0)
                }
                is Row.Section -> {
                    b.footer.text = row.title
                    b.footer.textAlignment = View.TEXT_ALIGNMENT_VIEW_START
                    b.footer.setBackgroundColor(theme.divider)
                }
                else -> Unit
            }
        }
    }

    private object ArtCache {
        val bitmaps = LruCache<Long, Bitmap>(120)
        val misses: MutableSet<Long> = ConcurrentHashMap.newKeySet()
    }

    private object Durations {
        val cache = ConcurrentHashMap<Long, Long>()
        val failed: MutableSet<Long> = ConcurrentHashMap.newKeySet()
    }

    companion object {
        private const val TYPE_CATEGORY = 0
        private const val TYPE_SONG = 1
        private const val TYPE_FOOTER = 2
        private val TILE_COLORS = intArrayOf(
            0xFF2196F3.toInt(), 0xFF26C6DA.toInt(), 0xFF42A5F5.toInt(),
            0xFF7E57C2.toInt(), 0xFF29B6F6.toInt(), 0xFF00ACC1.toInt(),
        )

        fun formatDuration(ms: Long): String {
            if (ms <= 0) return "0:00"
            val total = ms / 1000
            val h = total / 3600
            val m = (total % 3600) / 60
            val s = total % 60
            return if (h > 0) "%d:%02d:%02d".format(h, m, s) else "%d:%02d".format(m, s)
        }
    }
}
