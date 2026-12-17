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
import com.southbound.aveecooler.databinding.ItemFooterBinding
import com.southbound.aveecooler.databinding.ItemSettingBinding
import com.southbound.aveecooler.databinding.ItemSliderBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.ConcurrentHashMap

sealed class Row {
    /** `line2` is shown under the label (1.2 uses it for the radio directories' web addresses). */
    data class Category(val iconRes: Int, val label: String, val key: String, val line2: String = "", val faded: Boolean = false) : Row()
    /**
     * An album, artist, genre, playlist or folder (1.2's binders in C8868ur, C9712xr, C0467Br, C1100Hr, C1204Ir,
     * C0363Ar, C10270zr). [line2] null = the line is not there; [albumId] = show that album's picture.
     */
    class Item(
        val list: String, val key: String, val label: String, val line2: String?, val count: String,
        val icon: Int = 0, val albumId: Long = -1, val file: String? = null,
        val can: List<ItemAction>, val songs: (android.content.Context) -> List<Song>, val open: (android.content.Context) -> LibList,
    ) : Row()
    /** A song in a list. `queueIndex` is set when the row is part of the play queue. */
    data class SongItem(val song: Song, val index: Int, val queue: List<Song>, val queueIndex: Int = -1, val list: String = "") : Row()
    /** One of 1.2's plain list headers, by its layout. */
    data class Header(val layout: Int) : Row()
    /** 1.2's section_item: a title with a fold button. */
    data class Fold(val title: String, val open: Boolean, val key: String) : Row()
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
    data class Footer(val count: Int, val searching: Boolean = false) : Row()
    /** 1.2's header_songs_item: Play All, Enqueue All, Sort, View, Show Art above a song list. */
    data class SongsHeader(val songs: List<Song>) : Row()
    /** 1.2's header_queue_item: Add by URL, Save Queue, Shuffle, Follow Current, View, Show Art, Clear Queue. */
    object QueueHeader : Row()
    data class Message(val text: String) : Row()

    /** What 1.2 calls the item's identity (list + item), for "N selected"; null for rows that can't be picked. */
    val pickKey: String? get() = when (this) {
        is SongItem -> "$list|s$index"
        is Item -> "$list|$key"
        else -> null
    }

    val actions: List<ItemAction> get() = when (this) {
        is SongItem -> if (queueIndex >= 0) ItemAction.QUEUE_SONG else ItemAction.SONG
        is Item -> can
        else -> emptyList()
    }
}

class LibraryAdapter(
    private val scope: CoroutineScope,
    private val onClick: (Row) -> Unit,
    private val onSlide: (Row.Slider, Int) -> Unit = { _, _ -> },
    private val onLongClick: (Row) -> Unit = {},
    /** a header tool button: "playAll", "enqueueAll", "sort", "view", "showArt", "addLink", "save", "shuffle", "follow", "clear" */
    private val onHeaderAction: (Row, String, View) -> Unit = { _, _, _ -> },
    /** ⋮ on a row (1.2 opens the item's action menu from it) */
    private val onMore: (Row, View) -> Unit = { r, _ -> onLongClick(r) },
    /** holding ⋮ in the queue starts moving the row (1.2: C6363ls.d) */
    private val onDrag: (RecyclerView.ViewHolder) -> Unit = {},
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
            if (!moving) notifyDataSetChanged()
        }
    private var moving = false

    /** A row dragged to another place (the queue itself follows when it is let go). */
    fun move(from: Int, to: Int) {
        moving = true
        rows = rows.toMutableList().apply { add(to, removeAt(from)) }
        moving = false
        notifyItemMoved(from, to)
    }

    /** "Show Art" in the list headers: songs show their picture (or 1.2's generated tile). */
    var showQueueArt = true
        set(value) { field = value; notifyDataSetChanged() }

    /** The queue header's lit buttons: Shuffle and Follow Current (C4569fV.a0 / c0). */
    var shuffleOn = false
        set(value) { if (field != value) { field = value; notifyItemChanged(0) } }
    var followOn = false
        set(value) { if (field != value) { field = value; notifyItemChanged(0) } }

    /** The picked rows ("N selected"), by [Row.pickKey]. */
    var picked: Set<String> = emptySet()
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
        is Row.Header -> (rows[position] as Row.Header).layout
        is Row.Fold -> TYPE_FOLD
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
            TYPE_FOLD -> FoldVH(inf.inflate(R.layout.section_item, parent, false))
            else -> HeaderVH(inf.inflate(viewType, parent, false)) // Row.Header: the type is the layout
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val row = rows[position]
        when (holder) {
            is ListItemVH -> holder.bind(row)
            is Footer12VH -> holder.bind(row as Row.Footer)
            is HeaderVH -> holder.bind(row)
            is FoldVH -> holder.bind(row as Row.Fold)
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
            more.setOnLongClickListener(null)
            more.isLongClickable = false
            bg.isSelected = row.pickKey?.let { it in picked } == true
            bg.isActivated = false
            art.tag = null
            line1.setTextColor(fg)
            when (row) {
                is Row.Category -> {
                    size(56)
                    art.visibility = View.VISIBLE
                    art.setImageResource(row.iconRes)
                    // Lr.X: "More…" uses the paler colour for its icon and text
                    val colour = if (row.faded) themeColor(itemView, R.attr.containerFGw) else fg
                    art.imageTintList = ColorStateList.valueOf(colour)
                    line1.setTextColor(colour)
                    line1.text = row.label
                    line2.text = row.line2
                    line2.visibility = if (row.line2.isEmpty()) View.GONE else View.VISIBLE
                    dur.text = ""
                }
                is Row.Item -> bindItem(row)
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

        private fun bindItem(row: Row.Item) {
            val tall = size(rowDp())
            more.visibility = View.VISIBLE
            more.setOnClickListener { onMore(row, it) }
            line1.text = row.label
            line2.text = row.line2 ?: ""
            line2.visibility = if (tall && row.line2 != null) View.VISIBLE else View.GONE
            dur.tag = null
            dur.text = row.count
            art.setImageDrawable(null)
            when {
                row.icon != 0 -> {
                    art.visibility = View.VISIBLE
                    art.imageTintList = ColorStateList.valueOf(fg)
                    art.setImageResource(row.icon)
                }
                row.albumId >= 0 -> {
                    art.visibility = View.VISIBLE
                    art.imageTintList = null
                    val key = "a${row.albumId}/${px()}"
                    art.tag = key
                    ArtCache.bitmaps.get(key)?.let { art.setImageBitmap(it); return }
                    val ctx = itemView.context.applicationContext
                    val size = px()
                    scope.launch {
                        // C8868ur.Y + E3.r: the picture of the album's first song
                        val bmp = withContext(Dispatchers.IO) { AlbumsList.artSong(ctx, row.albumId)?.let { picture(ctx, it, size) } } ?: return@launch
                        ArtCache.bitmaps.put(key, bmp)
                        if (art.tag == key) art.setImageBitmap(bmp)
                    }
                }
                else -> art.visibility = View.GONE
            }
        }

        private fun rowDp() = when (listSize) { 0 -> 28; 2 -> 112; else -> 56 }

        /** Pictures are asked for at the cell's size (small rows use the normal one, scaled down). */
        private fun px() = maxOf(160, (rowDp() * itemView.resources.displayMetrics.density).toInt())

        private fun bindSong(row: Row.SongItem) {
            val song = row.song
            val tall = size(rowDp())
            bg.isActivated = song.id == currentSongId // 1.2: playing = activated, picked = selected
            more.visibility = View.VISIBLE
            more.setOnClickListener { onMore(row, it) }
            if (row.queueIndex >= 0) more.setOnLongClickListener { onDrag(this); true }
            line1.text = song.title
            // Db0.w(): artist, and " | album" when there is one
            val l2 = if (song.album.isNotBlank() && song.artist.isNotBlank()) "${song.artist}   |   ${song.album}" else song.artist
            line2.text = l2
            line2.visibility = if (tall && l2.isNotBlank()) View.VISIBLE else View.GONE
            bindDuration(song)
            if (!showQueueArt) {
                // C2267Sr.g0: without pictures the row has its number instead
                num.visibility = View.VISIBLE
                num.text = "${row.index + 1}."
                art.visibility = View.GONE
                art.setImageDrawable(null)
                return
            }
            val size = px()
            val key = "${song.uri}/$size"
            art.visibility = View.VISIBLE
            art.imageTintList = null
            art.setImageBitmap(textTile(song.artName(), size))
            art.tag = key
            if (key in ArtCache.misses) return
            ArtCache.bitmaps.get(key)?.let { art.setImageBitmap(it); return }
            val ctx = itemView.context.applicationContext
            scope.launch {
                val bmp: Bitmap? = withContext(Dispatchers.IO) { picture(ctx, song, size) }
                if (bmp == null) ArtCache.misses.add(key) else ArtCache.bitmaps.put(key, bmp)
                if (bmp != null && art.tag == key) art.setImageBitmap(bmp)
            }
        }

        /** E3.r (Android 10+), or the song's albumart address on older phones (TrackInfo.c). */
        private fun picture(ctx: android.content.Context, song: Song, size: Int): Bitmap? = try {
            if (Build.VERSION.SDK_INT >= 29) ctx.contentResolver.loadThumbnail(song.uri, Size(size, size), null)
            else ctx.contentResolver.openInputStream(android.net.Uri.parse("content://media/external/audio/media/${song.id}/albumart"))
                ?.use { android.graphics.BitmapFactory.decodeStream(it) }
        } catch (e: Exception) { null }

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
            val actions = if (row is Row.Header) when (row.layout) {
                R.layout.header_playlists_item -> mapOf(1 to "createPlaylist", 2 to "scanPlaylists", 7 to "view")
                R.layout.header_folder_item -> mapOf(1 to "addFolder", 7 to "view")
                else -> emptyMap()
            } else if (row is Row.QueueHeader)
                mapOf(1 to "addLink", 3 to "save", 4 to "shuffle", 5 to "follow", 7 to "view", 6 to "showArt", 2 to "clear")
            else mapOf(1 to "playAll", 2 to "enqueueAll", 5 to "sort", 7 to "view", 6 to "showArt")
            val res = itemView.resources
            val lit = when (row) {
                is Row.QueueHeader -> mapOf(R.id.btn4 to shuffleOn, R.id.btn5 to followOn, R.id.btn6 to showQueueArt)
                is Row.SongsHeader -> mapOf(R.id.btn6 to showQueueArt)
                else -> emptyMap()
            }
            for ((id, on) in lit) itemView.findViewById<android.widget.ImageView>(id)
                ?.setColorFilter(themeColor(itemView, if (on) R.attr.containerHighLight else R.attr.containerFG))
            for ((n, action) in actions) {
                val g = itemView.findViewById<View>(res.getIdentifier("group$n", "id", itemView.context.packageName)) ?: continue
                g.setOnClickListener { onHeaderAction(row, action, it) }
                if (action == "clear") g.setOnLongClickListener { onHeaderAction(row, "clearNow", it); true }
                itemView.findViewById<View>(res.getIdentifier("txt$n", "id", itemView.context.packageName))
                    ?.visibility = if (toolTexts) View.VISIBLE else View.GONE
            }
        }
    }

    /** 1.2's footer_item (UO.S): "N items" on the right, or "Nothing to show", with room for the player bar. */
    inner class Footer12VH(v: View) : RecyclerView.ViewHolder(v) {
        private val info: android.widget.TextView = v.findViewById(R.id.textInfo)
        private val items: android.widget.TextView = v.findViewById(R.id.textInfoItems)
        fun bind(row: Row.Footer) {
            val n = itemView.resources.getQuantityString(R.plurals.showing_x_of_y_items3_item_count, row.count, row.count)
            info.setText(if (row.searching) R.string.searching else if (row.count == 0) R.string.nothing_to_show else R.string.dialog_add_playlist_default_value)
            items.text = if (row.count == 0 && !row.searching) "" else n
        }
    }

    /** 1.2's section_item (C9301wO0). */
    inner class FoldVH(v: View) : RecyclerView.ViewHolder(v) {
        private val title: android.widget.TextView = v.findViewById(R.id.txtTitle)
        private val fold: android.widget.ImageButton = v.findViewById(R.id.btnCollapse)
        fun bind(row: Row.Fold) {
            title.text = row.title
            fold.setImageResource(if (row.open) R.drawable.ic_minus else R.drawable.ic_expand2)
            fold.setOnClickListener { onHeaderAction(row, "fold", it) }
        }
    }

    private fun themeColor(v: View, attr: Int): Int {
        val tv = android.util.TypedValue()
        v.context.theme.resolveAttribute(attr, tv, true)
        return if (tv.resourceId != 0) androidx.core.content.ContextCompat.getColor(v.context, tv.resourceId) else tv.data
    }

    /** 1.2's generated tile (E3.s + XS0): the name on a two-tone colour picked from its first letter. */
    private fun textTile(text: String, size: Int = 160): Bitmap? {
        val t = text.trim().ifEmpty { return null }
        TileCache.bitmaps.get("$t/$size")?.let { return it }
        val hue = com.daaw.avee.comp.AlbumArt.SimpleTextAlbumArtCreator.valueInAlphabet(t[0]) * 360f
        val txt = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(hue, 0.2f, 1f))
        val c0 = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf(hue, 0.9f, 0.6f))
        val c1 = androidx.core.graphics.ColorUtils.HSLToColor(floatArrayOf((hue.toInt() + 30) % 360f, 0.9f, 0.4f))
        val bmp = try {
            com.daaw.avee.comp.AlbumArt.SimpleTextAlbumArtCreator.textAsBitmap(size, size, t, txt, c0, c1, null as android.graphics.drawable.Drawable?)
        } catch (e: Exception) { null }
        if (bmp != null) TileCache.bitmaps.put("$t/$size", bmp)
        return bmp
    }

    private object TileCache {
        val bitmaps = LruCache<String, Bitmap>(100)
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
        val bitmaps = LruCache<String, Bitmap>(120)
        val misses: MutableSet<String> = ConcurrentHashMap.newKeySet()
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
        private const val TYPE_FOLD = 8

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
