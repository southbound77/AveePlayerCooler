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
import android.widget.SeekBar
import androidx.recyclerview.widget.RecyclerView
import com.southbound.aveecooler.databinding.ItemCategoryBinding
import com.southbound.aveecooler.databinding.ItemFooterBinding
import com.southbound.aveecooler.databinding.ItemSettingBinding
import com.southbound.aveecooler.databinding.ItemSliderBinding
import com.southbound.aveecooler.databinding.ItemSongBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.ConcurrentHashMap

sealed class Row {
    /** `line2` is shown under the label (1.2 uses it for the radio directories' web addresses). */
    data class Category(val iconRes: Int, val label: String, val key: String, val line2: String = "") : Row()
    data class Group(val label: String, val songs: List<Song>) : Row()
    /** A song in a list. `queueIndex` is set when the row is part of the play queue. */
    data class SongItem(val song: Song, val index: Int, val queue: List<Song>, val queueIndex: Int = -1) : Row()
    data class Setting(val key: String, val title: String, val value: String) : Row()
    /** Checkbox setting, like Avee's preference rows. */
    data class Toggle(val key: String, val title: String, val summary: String, val on: Boolean) : Row()
    /** Tappable setting row with a summary line. */
    data class Action(val key: String, val title: String, val summary: String) : Row()
    data class Slider(
        val key: String, val label: String, val value: Int, val min: Int, val max: Int,
        val format: (Int) -> String,
    ) : Row()
    data class Section(val title: String) : Row()
    data class Footer(val text: String) : Row()
    /** 1.2's header_songs_item: Play All, Enqueue All, Sort, View, Show Art above a song list. */
    data class SongsHeader(val songs: List<Song>) : Row()
    /** 1.2's header_queue_item: Add by URL, Save Queue, Shuffle, Follow Current, View, Show Art, Clear Queue. */
    object QueueHeader : Row()
    data class Message(val text: String) : Row()
}

class LibraryAdapter(
    private val scope: CoroutineScope,
    private val onClick: (Row) -> Unit,
    private val onSlide: (Row.Slider, Int) -> Unit = { _, _ -> },
    private val onLongClick: (Row) -> Unit = {},
    /** a header tool button: "playAll", "enqueueAll", "sort", "view", "showArt", "addLink", "save", "shuffle", "follow", "clear" */
    private val onHeaderAction: (Row, String) -> Unit = { _, _ -> },
    /** ⋮ on a row (1.2 opens the item's action menu from it) */
    private val onMore: (Row, View) -> Unit = { r, _ -> onLongClick(r) },
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    /** Header tool buttons show their names (Settings → "Tool button texts"). */
    var toolTexts = true
        set(value) { field = value; notifyDataSetChanged() }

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

    /** "Show Art" in the list headers: songs show their picture (or 1.2's generated tile). */
    var showQueueArt = true
        set(value) { field = value; notifyDataSetChanged() }

    /** "View": 0 small (28dp), 1 medium (56dp), 2 large (112dp) — 1.2's C0612Db0.u(). */
    var listSize = 1
        set(value) { field = value.coerceIn(0, 2); notifyDataSetChanged() }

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
        is Row.Footer -> TYPE_FOOTER_12
        is Row.SongsHeader -> TYPE_SONGS_HEADER
        is Row.QueueHeader -> TYPE_QUEUE_HEADER
        is Row.Section -> TYPE_FOOTER
        is Row.Toggle, is Row.Action -> TYPE_SETTING
        is Row.Slider -> TYPE_SLIDER
        else -> TYPE_CATEGORY
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inf = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_SONG, TYPE_CATEGORY -> ListItemVH(inf.inflate(R.layout.list_item, parent, false))
            TYPE_FOOTER_12 -> Footer12VH(inf.inflate(R.layout.footer_item, parent, false))
            TYPE_SONGS_HEADER -> HeaderVH(inf.inflate(R.layout.header_songs_item, parent, false))
            TYPE_QUEUE_HEADER -> HeaderVH(inf.inflate(R.layout.header_queue_item, parent, false))
            TYPE_FOOTER -> FooterVH(ItemFooterBinding.inflate(inf, parent, false))
            TYPE_SETTING -> SettingVH(ItemSettingBinding.inflate(inf, parent, false))
            TYPE_SLIDER -> SliderVH(ItemSliderBinding.inflate(inf, parent, false))
            else -> CategoryVH(ItemCategoryBinding.inflate(inf, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val row = rows[position]
        when (holder) {
            is ListItemVH -> holder.bind(row)
            is Footer12VH -> holder.bind(row as Row.Footer)
            is HeaderVH -> holder.bind(row)
            is CategoryVH -> holder.bind(row)
            is SongVH -> holder.bind(row as Row.SongItem)
            is FooterVH -> holder.bind(row)
            is SettingVH -> holder.bind(row)
            is SliderVH -> holder.bind(row as Row.Slider)
        }
    }


    /**
     * 1.2's list row (list_item + com.daaw.ls): art or icon on the left, two lines, duration, ⋮.
     * Bound like 1.2's binders (Lr for the library list, ur/Db0 for songs and the queue).
     */
    inner class ListItemVH(v: View) : RecyclerView.ViewHolder(v) {
        private val bg: View = v.findViewById(R.id.viewItemBg)
        private val art: android.widget.ImageView = v.findViewById(R.id.imgArt)
        private val num: android.widget.TextView = v.findViewById(R.id.txtNum)
        private val line1: android.widget.TextView = v.findViewById(R.id.txtItemLine1)
        private val line2: android.widget.TextView = v.findViewById(R.id.txtItemLine2)
        private val dur: android.widget.TextView = v.findViewById(R.id.txtItemDuration)
        private val more: android.widget.ImageButton = v.findViewById(R.id.btnItemMore)
        private val fg = themeColor(v, R.attr.containerFG)

        /** ls.d0(): row height and the square art cell; line 2 only from 56dp up. */
        private fun size(dp: Int): Boolean {
            val px = (dp * itemView.resources.displayMetrics.density).toInt()
            bg.layoutParams = bg.layoutParams.apply { height = px }
            art.layoutParams = art.layoutParams.apply { width = px }
            return dp >= 56
        }

        fun bind(row: Row) {
            itemView.setOnClickListener { onClick(row) }
            itemView.setOnLongClickListener { onLongClick(row); true }
            num.visibility = View.GONE
            more.visibility = View.GONE
            bg.isSelected = false
            bg.isActivated = false
            art.tag = null
            when (row) {
                is Row.Category -> {
                    size(56)
                    art.visibility = View.VISIBLE
                    art.setImageResource(row.iconRes)
                    art.imageTintList = ColorStateList.valueOf(fg)
                    line1.text = row.label
                    line2.text = row.line2
                    line2.visibility = if (row.line2.isEmpty()) View.GONE else View.VISIBLE
                    dur.text = ""
                }
                is Row.Group -> {
                    size(56)
                    art.visibility = View.VISIBLE
                    art.imageTintList = null
                    art.setImageBitmap(textTile(row.label))
                    line1.text = row.label
                    line2.visibility = View.GONE
                    dur.text = row.songs.size.toString()
                }
                is Row.Setting -> {
                    size(56); art.visibility = View.GONE
                    line1.text = row.title; line2.visibility = View.GONE; dur.text = row.value
                }
                is Row.Message -> {
                    size(56); art.visibility = View.GONE
                    line1.text = row.text; line2.visibility = View.GONE; dur.text = ""
                }
                is Row.SongItem -> bindSong(row)
                else -> Unit
            }
        }

        private fun bindSong(row: Row.SongItem) {
            val song = row.song
            val tall = size(when (listSize) { 0 -> 28; 2 -> 112; else -> 56 })
            bg.isActivated = song.id == currentSongId // 1.2: playing = activated, picked = selected
            more.visibility = View.VISIBLE
            more.setOnClickListener { onMore(row, it) }
            line1.text = song.title
            // Db0.w(): artist, and " | album" when there is one
            val l2 = if (song.album.isNotBlank() && song.artist.isNotBlank()) "${song.artist}   |   ${song.album}" else song.artist
            line2.text = l2
            line2.visibility = if (tall && l2.isNotBlank()) View.VISIBLE else View.GONE
            bindDuration(song)
            if (!showQueueArt) {
                art.visibility = View.GONE
                art.setImageDrawable(null)
                return
            }
            art.visibility = View.VISIBLE
            art.imageTintList = null
            art.setImageBitmap(textTile(song.artist.ifBlank { song.title })) // 1.2: TrackInfo.b()
            art.tag = song.id
            if (Build.VERSION.SDK_INT < 29 || ArtCache.misses.contains(song.id)) return
            ArtCache.bitmaps.get(song.id)?.let { art.setImageBitmap(it); return }
            val ctx = itemView.context.applicationContext
            scope.launch {
                val bmp: Bitmap? = withContext(Dispatchers.IO) {
                    try { ctx.contentResolver.loadThumbnail(song.uri, Size(160, 160), null) } catch (e: Exception) { null }
                }
                if (bmp == null) ArtCache.misses.add(song.id) else ArtCache.bitmaps.put(song.id, bmp)
                if (bmp != null && art.tag == song.id) art.setImageBitmap(bmp)
            }
        }

        private fun bindDuration(song: Song) {
            // some files have no length in Android's media database: read it from the file once
            dur.tag = song.id
            val known = if (song.durationMs > 0) song.durationMs else Durations.cache[song.id] ?: 0L
            dur.text = formatDuration(known)
            if (known > 0 || Durations.failed.contains(song.id)) return
            val ctx = itemView.context.applicationContext
            scope.launch {
                val ms = withContext(Dispatchers.IO) {
                    try {
                        MediaMetadataRetriever().run {
                            try {
                                setDataSource(ctx, song.uri)
                                extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
                            } finally { release() }
                        }
                    } catch (e: Exception) { 0L }
                }
                if (ms > 0) Durations.cache[song.id] = ms else Durations.failed.add(song.id)
                if (ms > 0 && dur.tag == song.id) dur.text = formatDuration(ms)
            }
        }
    }

    /** 1.2's header_songs_item / header_queue_item tool rows. */
    inner class HeaderVH(v: View) : RecyclerView.ViewHolder(v) {
        fun bind(row: Row) {
            val actions = if (row is Row.QueueHeader)
                mapOf(1 to "addLink", 3 to "save", 4 to "shuffle", 5 to "follow", 7 to "view", 6 to "showArt", 2 to "clear")
            else mapOf(1 to "playAll", 2 to "enqueueAll", 5 to "sort", 7 to "view", 6 to "showArt")
            val res = itemView.resources
            for ((n, action) in actions) {
                val g = itemView.findViewById<View>(res.getIdentifier("group$n", "id", itemView.context.packageName)) ?: continue
                g.setOnClickListener { onHeaderAction(row, action) }
                itemView.findViewById<View>(res.getIdentifier("txt$n", "id", itemView.context.packageName))
                    ?.visibility = if (toolTexts) View.VISIBLE else View.GONE
            }
        }
    }

    /** 1.2's footer_item: "N items" on the right, with room under it for the player bar. */
    inner class Footer12VH(v: View) : RecyclerView.ViewHolder(v) {
        private val items: android.widget.TextView = v.findViewById(R.id.textInfoItems)
        fun bind(row: Row.Footer) { items.text = row.text }
    }

    private fun themeColor(v: View, attr: Int): Int {
        val tv = android.util.TypedValue()
        v.context.theme.resolveAttribute(attr, tv, true)
        return if (tv.resourceId != 0) androidx.core.content.ContextCompat.getColor(v.context, tv.resourceId) else tv.data
    }

    /** 1.2's generated tile (E3.s + XS0): the name on a two-tone colour picked from its first letter. */
    private fun textTile(text: String): Bitmap? {
        val t = text.trim().ifEmpty { return null }
        TileCache.bitmaps.get(t)?.let { return it }
        val hue = com.daaw.avee.comp.AlbumArt.SimpleTextAlbumArtCreator.valueInAlphabet(t[0]) * 360f
        val txt = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(hue, 0.2f, 1f))
        val c0 = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(hue, 0.9f, 0.6f))
        val c1 = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf((hue.toInt() + 30) % 360f, 0.9f, 0.4f))
        val bmp = try {
            com.daaw.avee.comp.AlbumArt.SimpleTextAlbumArtCreator.textAsBitmap(160, 160, t, txt, c0, c1, null as android.graphics.drawable.Drawable?)
        } catch (e: Exception) { null }
        if (bmp != null) TileCache.bitmaps.put(t, bmp)
        return bmp
    }

    private object TileCache {
        val bitmaps = LruCache<String, Bitmap>(200)
    }

    inner class CategoryVH(val b: ItemCategoryBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(row: Row) {
            b.root.setOnClickListener { onClick(row) }
            b.root.setOnLongClickListener { onLongClick(row); true }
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
            b.row.setOnLongClickListener { onLongClick(row); true }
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

            val density = b.root.resources.displayMetrics.density
            val rowDp = when (listSize) { 0 -> 44; 2 -> 68; else -> 56 }
            b.row.layoutParams = b.row.layoutParams.apply { height = (rowDp * density).toInt() }
            val tile = b.tileText.parent as View
            tile.layoutParams = tile.layoutParams.apply { val px = ((rowDp - 12) * density).toInt(); width = px; height = px }
            b.subtitle.visibility = if (listSize == 0 || song.artist.isBlank()) View.GONE else View.VISIBLE

            // queue rows show the track number unless "Show Art" is on (Avee 1.2 behaviour)
            if (row.queueIndex >= 0 && !showQueueArt) {
                b.tileText.text = "${row.queueIndex + 1}"
                b.tileText.textSize = 14f
                b.tileText.setTextColor(theme.textSecondary)
                b.tileText.setBackgroundColor(0)
                b.art.setImageDrawable(null)
                b.art.tag = null
                return
            }
            b.tileText.textSize = 9f
            b.tileText.setTextColor(android.graphics.Color.WHITE)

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

    inner class SettingVH(val b: ItemSettingBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(row: Row) {
            b.settingRow.setOnClickListener { onClick(row) }
            b.settingTitle.setTextColor(theme.text)
            b.settingSummary.setTextColor(theme.textSecondary)
            b.divider.setBackgroundColor(theme.divider)
            b.settingCheck.buttonTintList = ColorStateList.valueOf(theme.text)
            when (row) {
                is Row.Toggle -> {
                    b.settingTitle.text = row.title
                    b.settingSummary.text = row.summary
                    b.settingCheck.visibility = View.VISIBLE
                    b.settingCheck.isChecked = row.on
                }
                is Row.Action -> {
                    b.settingTitle.text = row.title
                    b.settingSummary.text = row.summary
                    b.settingSummary.visibility = if (row.summary.isBlank()) View.GONE else View.VISIBLE
                    b.settingCheck.visibility = View.GONE
                    return
                }
                else -> Unit
            }
            b.settingSummary.visibility = View.VISIBLE
        }
    }

    inner class SliderVH(val b: ItemSliderBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(row: Row.Slider) {
            b.sliderLabel.setTextColor(theme.text)
            b.sliderValue.setTextColor(theme.textSecondary)
            b.slider.progressTintList = ColorStateList.valueOf(theme.highlight)
            b.slider.thumbTintList = ColorStateList.valueOf(theme.highlight)
            b.sliderLabel.text = row.label
            b.sliderValue.text = row.format(row.value)
            b.slider.setOnSeekBarChangeListener(null)
            b.slider.max = row.max - row.min
            b.slider.progress = row.value - row.min
            b.slider.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
                    if (!fromUser) return
                    val v = progress + row.min
                    b.sliderValue.text = row.format(v)
                    onSlide(row, v)
                }
                override fun onStartTrackingTouch(seekBar: SeekBar) {}
                override fun onStopTrackingTouch(seekBar: SeekBar) {}
            })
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
        private const val TYPE_SETTING = 3
        private const val TYPE_SLIDER = 4
        private const val TYPE_FOOTER_12 = 5
        private const val TYPE_SONGS_HEADER = 6
        private const val TYPE_QUEUE_HEADER = 7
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
