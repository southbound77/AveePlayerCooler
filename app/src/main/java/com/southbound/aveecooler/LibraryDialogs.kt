package com.southbound.aveecooler

import android.app.AlertDialog
import android.content.Context
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.ListView
import android.widget.Spinner
import android.widget.TabHost
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import java.io.File

/** The Library's dialogs, ported from 1.2's DialogFragments on their own layouts. */
object LibraryDialogs {

    // ---- View Details (KU0 + AbstractC2392Tw0.d) ----

    fun details(c: Context, song: Song) {
        val root = View.inflate(c, R.layout.dialog_song_details, null)
        val v = arrayOfNulls<String>(10)
        val r = MediaMetadataRetriever()
        try {
            r.setDataSource(c, song.uri)
            fun t(k: Int) = r.extractMetadata(k)
            fun n(k: Int) = t(k)?.trim()?.toIntOrNull() ?: 0
            fun num(k: Int) = n(k).let { if (it <= 0) "" else "$it" }
            v[0] = num(MediaMetadataRetriever.METADATA_KEY_CD_TRACK_NUMBER)
            v[1] = num(MediaMetadataRetriever.METADATA_KEY_DISC_NUMBER)
            v[2] = t(MediaMetadataRetriever.METADATA_KEY_TITLE)
            v[3] = t(MediaMetadataRetriever.METADATA_KEY_ARTIST)
            v[4] = t(MediaMetadataRetriever.METADATA_KEY_ALBUM)
            v[5] = t(MediaMetadataRetriever.METADATA_KEY_ALBUMARTIST)
            v[6] = num(MediaMetadataRetriever.METADATA_KEY_YEAR)
            v[7] = t(MediaMetadataRetriever.METADATA_KEY_COMPOSER)
            n(MediaMetadataRetriever.METADATA_KEY_BITRATE).let { if (it > 0) v[8] = "${it / 1000}kbps" }
            val w = n(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)
            val h = n(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)
            if (w > 0 && h > 0) v[9] = "${w}x$h"
        } catch (e: Exception) {
        } finally {
            try { r.release() } catch (e: Exception) { }
        }
        root.findViewById<TextView>(R.id.txt0).text = Uri.decode(song.uri.toString())
        val file = song.uri.takeIf { it.scheme == "file" }?.path // 1.2 only knows it for files opened by path
        root.findViewById<View>(R.id.row01).visibility = if (file.isNullOrEmpty()) View.GONE else View.VISIBLE
        root.findViewById<TextView>(R.id.txt01).text = file
        val rows = intArrayOf(R.id.row1, R.id.row2, R.id.row3, R.id.row4, R.id.row5, R.id.row6, R.id.row7, R.id.row8, R.id.row9, R.id.row10)
        val texts = intArrayOf(R.id.txt1, R.id.txt2, R.id.txt3, R.id.txt4, R.id.txt5, R.id.txt6, R.id.txt7, R.id.txt8, R.id.txt9, R.id.txt10)
        for (i in v.indices) {
            root.findViewById<TableRow>(rows[i]).visibility = if (v[i].isNullOrEmpty()) View.GONE else View.VISIBLE
            root.findViewById<TextView>(texts[i]).text = v[i]
        }
        val art: ImageView = root.findViewById(R.id.imgArtwork)
        val px = (200 * c.resources.displayMetrics.density).toInt()
        val thumb = if (Build.VERSION.SDK_INT >= 29) try {
            c.contentResolver.loadThumbnail(song.uri, android.util.Size(200, 200), null) // E3.r asks for 200x200 here
        } catch (e: Exception) { null } else null
        art.setImageBitmap(thumb ?: com.daaw.AlbumArtLoader.s(song.uri.toString(), song.artName(), px, px, 0, -1))
        AlertDialog.Builder(c).setView(root).setNegativeButton(R.string.dialog_close, null).show()
    }

    // ---- Add to Playlist / Save Queue (DialogFragmentC1536Lw0) ----

    /** [queue]: opened from Save Queue, where the list can take the place of what is in the playlist. */
    fun pickPlaylist(c: Context, songs: List<Song>, queue: Boolean, done: () -> Unit) {
        val root = View.inflate(c, R.layout.dialog_choose_playlist, null)
        val tabs: TabHost = root.findViewById(R.id.tabHost)
        tabs.setup()
        tabs.addTab(tabs.newTabSpec("Tab One").setContent(R.id.tab1).setIndicator(c.getString(R.string.section_playlist_system)))
        tabs.addTab(tabs.newTabSpec("Tab Two").setContent(R.id.tab2).setIndicator(c.getString(R.string.section_playlist_standalone)))
        val overwrite: CheckBox = root.findViewById(R.id.checkBoxOverwrite)
        val relative: CheckBox = root.findViewById(R.id.checkBoxRelative)
        relative.isChecked = true
        overwrite.visibility = if (queue) View.VISIBLE else View.GONE
        overwrite.isChecked = queue
        val system = AveePlaylists.system(c)
        val files = AveePlaylists.files(c)
        fun fill(id: Int, names: List<String>) = root.findViewById<ListView>(id).apply {
            isTextFilterEnabled = true
            adapter = ArrayAdapter(c, R.layout.bgreco_list_item, names.ifEmpty { listOf(c.getString(R.string.nothing_to_show)) })
        }
        val one = fill(R.id.listViewPlaylist1, system.map { it.second })
        val two = fill(R.id.listViewPlaylist2, files.map { it.second.substringAfterLast('/').substringBeforeLast('.') })
        val dialog = AlertDialog.Builder(c)
            .setTitle(R.string.dialog_send_to_playlist_title)
            .setView(root)
            .setPositiveButton(R.string.dialog_send_to_playlist_add_to_new) { _, _ -> createPlaylist(c, songs, done) }
            .setNegativeButton(R.string.dialog_cancel, null)
            .create()
        one.setOnItemClickListener { _, _, i, _ ->
            val p = system.getOrNull(i) ?: return@setOnItemClickListener
            dialog.dismiss()
            val over = queue && overwrite.isChecked
            val n = AveePlaylists.add(c, p.first, songs, over)
            toast(c, c.resources.getQuantityString(if (over) R.plurals.x_items_saved_in_playlist else R.plurals.x_items_added_to_playlist, n, n))
            done()
        }
        two.setOnItemClickListener { _, _, i, _ ->
            val p = files.getOrNull(i) ?: return@setOnItemClickListener
            dialog.dismiss()
            writeFile(c, p.second, songs, queue && overwrite.isChecked, relative.isChecked)
            done()
        }
        dialog.show()
    }

    private fun writeFile(c: Context, path: String, songs: List<Song>, fresh: Boolean, relative: Boolean): Boolean {
        if (!AveePlaylists.canUse(path)) { toast(c, c.getString(R.string.playlist_type_not_yet)); return false }
        return try {
            val n = AveePlaylists.writeFile(path, songs, fresh, relative)
            if (n > 0) toast(c, c.resources.getQuantityString(if (fresh) R.plurals.x_items_saved_in_playlist else R.plurals.x_items_added_to_playlist, n, n))
            true
        } catch (e: Exception) { toast(c, "File Output: ${e.message}"); false }
    }

    // ---- Create Playlist (DialogFragmentC4121du) ----

    fun createPlaylist(c: Context, songs: List<Song>?, done: () -> Unit) {
        val root = View.inflate(c, R.layout.dialog_create_playlist, null)
        val name: EditText = root.findViewById(R.id.editTxtPlaylistName)
        name.setText(R.string.dialog_add_playlist_default_value)
        val type: Spinner = root.findViewById(R.id.spinnerType)
        type.adapter = ArrayAdapter(c, android.R.layout.simple_spinner_item, listOf(c.getString(R.string.playlist_system_name)) + AveePlaylists.TYPES.map { it.first })
        root.findViewById<TextView>(R.id.txtInfo).apply {
            visibility = if (songs == null) View.GONE else View.VISIBLE
            if (songs != null) text = c.resources.getQuantityString(R.plurals.x_items_about_to_added, songs.size, songs.size)
        }
        AlertDialog.Builder(c)
            .setTitle(R.string.dialog_add_playlist_title)
            .setView(root)
            .setPositiveButton(R.string.dialog_create) { _, _ ->
                val n = name.text.toString()
                val k = type.selectedItemPosition
                if (n.isEmpty() || k < 0) return@setPositiveButton
                if (k == 0) {
                    val put = AveePlaylists.create(c, n, songs)
                    if (put > 0) toast(c, c.resources.getQuantityString(R.plurals.x_items_saved_in_playlist, put, put))
                } else {
                    val dir = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), "Playlists")
                    val file = File(dir, n + "." + AveePlaylists.TYPES[k - 1].second).path
                    if (writeFile(c, file, songs ?: emptyList(), true, true)) AveePlaylists.keep(c, listOf(file))
                }
                done()
            }
            .setNegativeButton(R.string.dialog_cancel, null)
            .show()
    }

    // ---- Rename (TG0) ----

    fun rename(c: Context, id: Long, old: String, done: () -> Unit) {
        val root = View.inflate(c, R.layout.dialog_rename_playlist, null)
        val name: EditText = root.findViewById(R.id.editTxtPlaylistName)
        name.setText(old)
        AlertDialog.Builder(c)
            .setTitle(R.string.dialog_rename_playlist_title)
            .setView(root)
            .setPositiveButton(R.string.dialog_rename) { _, _ -> AveePlaylists.rename(c, id, name.text.toString()); done() }
            .setNegativeButton(R.string.dialog_cancel, null)
            .show()
    }

    // ---- How to Reorder? (DialogFragmentC3611c41) ----

    fun tipReorder(c: Context) {
        AlertDialog.Builder(c)
            .setTitle(R.string.dialog_tip)
            .setView(View.inflate(c, R.layout.dialog_tip_reorder, null))
            .setPositiveButton(R.string.dialog_hideTip) { _, _ -> Prefs.setBool(c, Prefs.TIP_REORDER, false) }
            .show()
    }

    // ---- Scan Playlist Files (DialogFragmentC7338pN0, C2600Vw0.l) ----

    /** 1.2's X2: "Add by URL". Tapping the examples fills them in, one after the other. */
    fun addLink(c: Context, add: (String) -> Unit) {
        val root = View.inflate(c, R.layout.dialog_add_link, null)
        val edit = root.findViewById<android.widget.EditText>(R.id.editTxtFolderName)
        edit.setText(R.string.dialog_add_link_default_value)
        var next = 0
        root.findViewById<View>(R.id.txtUnder).setOnClickListener {
            when (next) {
                0 -> edit.setText(R.string.dialog_add_link_sample_0)
                1 -> edit.setText(R.string.dialog_add_link_sample_1)
                2 -> edit.setText(R.string.dialog_add_link_sample_2)
                3 -> edit.setText(R.string.dialog_add_link_sample_3)
                4 -> edit.setText("http://yt-dash-mse-test.commondatastorage.googleapis.com/media/oops-20120802-manifest.mpd")
                5 -> edit.setText("http://wams.edgesuite.net/media/MPTExpressionData02/BigBuckBunny_1080p24_IYUV_2ch.ism/manifest(format=mpd-time-csf)")
                6 -> edit.setText("http://playready.directtaps.net/smoothstreaming/TTLSS720VC1/To_The_Limit_720.ism/Manifest")
                7 -> edit.setText("http://playready.directtaps.net/smoothstreaming/TTLSS720VC1/To_The_Limit_720_688.ismv")
                8 -> edit.setText("http://techslides.com/demos/sample-videos/small.flv")
            }
            next = (next + 1) % 9
        }
        AlertDialog.Builder(c)
            .setView(root)
            .setTitle(R.string.dialog_add_link_title)
            .setPositiveButton(R.string.dialog_add) { _, _ -> edit.text.toString().trim().takeIf { it.isNotEmpty() }?.let(add) }
            .setNegativeButton(R.string.dialog_cancel, null)
            .show()
    }

    /** The "Scanning…" dialog; [onCancel] stops the search. Returns how to show the current folder, and the dialog. */
    fun scanning(c: Context, onCancel: () -> Unit): Pair<TextView, AlertDialog> {
        val root = View.inflate(c, R.layout.dialog_scan_playlists, null)
        val d = AlertDialog.Builder(c)
            .setTitle(R.string.dialog_scan_playlists)
            .setView(root)
            .setNegativeButton(R.string.dialog_cancel) { _, _ -> onCancel() }
            .show()
        d.setOnCancelListener { onCancel() }
        return root.findViewById<TextView>(R.id.txtInfo) to d
    }

    fun scanDone(c: Context, found: List<String>, done: () -> Unit) {
        val have = AveePlaylists.files(c).map { it.second }.toSet()
        val new = found.filter { it !in have }
        AlertDialog.Builder(c)
            .setTitle(R.string.dialog_playlist_scan_completed)
            .setMessage(c.resources.getQuantityString(R.plurals.x_items_found_playlist_scan, new.size, new.size))
            .setPositiveButton(R.string.dialog_ok) { _, _ -> AveePlaylists.keep(c, new); done() }
            .show()
    }

    // ---- Add Folder (DirectoryPickerDialog) ----

    fun pickFolder(c: Context, onPick: (String) -> Unit) {
        val root = View.inflate(c, R.layout.bgreco_chooser_list, null)
        val name: EditText = root.findViewById(R.id.txtName)
        val adapter = ArrayAdapter<String>(c, R.layout.bgreco_list_item)
        var here = Environment.getExternalStorageDirectory()
        var inside: List<File> = emptyList()
        fun show(dir: File?) {
            here = when { dir == null -> Environment.getExternalStorageDirectory(); dir.isDirectory -> dir; else -> return }
            inside = (here.listFiles() ?: emptyArray()).filter { it.isDirectory && !it.isHidden }.sorted()
            adapter.clear()
            adapter.addAll(inside.map { it.name }.ifEmpty { listOf(c.getString(R.string.dialog_dir_empty_placeholder)) })
            name.setText(try { here.canonicalPath } catch (e: Exception) { "" }.ifEmpty { "/" })
        }
        fun place(id: Int, dir: File?) = root.findViewById<View>(id).apply {
            visibility = if (dir == null) View.GONE else View.VISIBLE
            setOnClickListener { show(dir) }
        }
        place(R.id.group1, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS))
        place(R.id.group2, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES))
        place(R.id.group5, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC))
        place(R.id.group3, Environment.getExternalStorageDirectory())
        place(R.id.group4, c.getExternalFilesDirs("external").drop(1).filterNotNull().firstOrNull()?.path
            ?.substringBefore("/Android/data")?.let(::File)) // the SD card, if there is one
        root.findViewById<Button>(R.id.btnNavigateBack).setOnClickListener { here.parentFile?.let { show(it) } }
        root.findViewById<ListView>(R.id.list).apply {
            isTextFilterEnabled = true
            this.adapter = adapter
            setOnItemClickListener { _, _, i, _ -> inside.getOrNull(i)?.let { show(it) } }
        }
        show(null)
        AlertDialog.Builder(c)
            .setTitle(R.string.dialog_add_folder_title)
            .setView(root)
            .setPositiveButton(R.string.dialog_choose) { _, _ -> onPick(name.text.toString()) }
            .setNegativeButton(R.string.dialog_cancel, null)
            .show()
    }

    private var shown: Toast? = null

    /** 1.2's Boast, as its messages use it: long, and a new one takes the last one's place. */
    @JvmStatic
    fun toast(c: Context, s: String) {
        shown?.cancel()
        shown = Toast.makeText(c.applicationContext, s, Toast.LENGTH_LONG).apply { show() }
    }
}
