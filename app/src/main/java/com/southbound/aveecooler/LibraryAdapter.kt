package com.southbound.aveecooler

import android.graphics.Bitmap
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

sealed class Row {
    data class Category(val iconRes: Int, val label: String, val key: String) : Row()
    data class Group(val label: String, val songs: List<Song>) : Row()
    data class SongItem(val song: Song, val index: Int, val queue: List<Song>) : Row()
    data class Footer(val text: String) : Row()
    data class Message(val text: String) : Row()
}

class LibraryAdapter(
    private val scope: CoroutineScope,
    private val onClick: (Row) -> Unit,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    var rows: List<Row> = emptyList()
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    override fun getItemCount() = rows.size

    override fun getItemViewType(position: Int) = when (rows[position]) {
        is Row.SongItem -> TYPE_SONG
        is Row.Footer -> TYPE_FOOTER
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
            is FooterVH -> holder.b.footer.text = (row as Row.Footer).text
        }
    }

    inner class CategoryVH(val b: ItemCategoryBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(row: Row) {
            b.root.setOnClickListener { onClick(row) }
            when (row) {
                is Row.Category -> {
                    b.icon.visibility = View.VISIBLE
                    b.icon.setImageResource(row.iconRes)
                    b.label.text = row.label
                    b.count.text = ""
                }
                is Row.Group -> {
                    b.icon.visibility = View.GONE
                    b.label.text = row.label
                    b.count.text = row.songs.size.toString()
                }
                is Row.Message -> {
                    b.icon.visibility = View.GONE
                    b.label.text = row.text
                    b.count.text = ""
                }
                else -> Unit
            }
        }
    }

    inner class SongVH(val b: ItemSongBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(row: Row.SongItem) {
            val song = row.song
            b.row.setOnClickListener { onClick(row) }
            b.title.text = song.title
            b.subtitle.text = song.artist
            b.duration.text = formatDuration(song.durationMs)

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

    class FooterVH(val b: ItemFooterBinding) : RecyclerView.ViewHolder(b.root)

    private object ArtCache {
        val bitmaps = LruCache<Long, Bitmap>(120)
        val misses: MutableSet<Long> = java.util.Collections.synchronizedSet(HashSet())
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
