package com.southbound.aveecooler

import android.content.ContentUris
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.os.Parcelable
import android.os.storage.StorageManager
import android.provider.MediaStore
import java.io.File

/**
 * What a row's ⋮ menu and the "N selected" menu can do, ported from 1.2's ItemAction classes
 * (AbstractC4157e20, AbstractC3879d20, AbstractC3600c20, AbstractC3322b20): place in the menu, text,
 * and whether it is offered for one item and for several.
 */
enum class ItemAction(val order: Int, val text: Int, val single: Boolean = true, val multi: Boolean = true) {
    PLAY(1, R.string.libItemAction_play, multi = false),
    PLAY_QUEUE(1, R.string.libItemAction_playQueue, multi = false),
    PLAY_ALL(2, R.string.libItemAction_playAll, multi = false),
    PLAY_ALL_MULTI(2, R.string.libItemAction_playAllMulti, single = false),
    ENQUEUE(3, R.string.libItemAction_enqueue),
    ENQUEUE_NEXT(3, R.string.libItemAction_enqueueNext),
    ADD_TO_PLAYLIST(4, R.string.libItemAction_sendTo),
    ADD_TO_FOLDERS(4, R.string.libItemAction_addToFolders),
    REMOVE_FOLDER(4, R.string.libItemAction_removeFolder, multi = false),
    DELETE_PLAYLIST(4, R.string.libItemAction_deletePlaylist, multi = false),
    RENAME_PLAYLIST(4, R.string.libItemAction_rename, multi = false),
    REMOVE_PLAYLIST_FILE(4, R.string.libItemAction_removeStandalonePlaylist),
    REMOVE_FROM_QUEUE(5, R.string.libItemAction_removeQueueItem),
    HOW_TO_REORDER(5, R.string.libItemAction_tipReorder),
    DETAILS(6, R.string.libItemAction_details, multi = false),
    RINGTONE(7, R.string.libItemAction_setAsRingtone, multi = false);

    companion object {
        private val GROUP = listOf(PLAY, PLAY_ALL_MULTI, ENQUEUE, ENQUEUE_NEXT, ADD_TO_PLAYLIST)
        /** C2267Sr.L */
        val SONG = listOf(PLAY_ALL, PLAY_ALL_MULTI, ENQUEUE, ENQUEUE_NEXT, ADD_TO_PLAYLIST, DETAILS, RINGTONE)
        /** C2267Sr.N */
        val QUEUE_SONG = listOf(PLAY_QUEUE, PLAY_ALL_MULTI, ENQUEUE, ENQUEUE_NEXT, ADD_TO_PLAYLIST, REMOVE_FROM_QUEUE, HOW_TO_REORDER, DETAILS, RINGTONE)
        val ALBUM = GROUP
        val PLAYLIST = GROUP + RENAME_PLAYLIST + DELETE_PLAYLIST
        val PLAYLIST_FILE = GROUP + REMOVE_PLAYLIST_FILE
        val FOLDER = GROUP + ADD_TO_FOLDERS
        val ADDED_FOLDER = GROUP + REMOVE_FOLDER
        val STORAGE = GROUP
    }
}

/**
 * One level of the Library path, like 1.2's containers (AbstractC9991yr and its children). Each list is
 * asked for again whenever it is shown, so Sort, a search or a new playlist show up by themselves.
 */
abstract class LibList(val title: String, val path: String) {
    /** The search field's hint; null where 1.2 has no search (the Library's own list and the Folders list). */
    open val searchHint: Int? = null
    var query = ""
    /** The row it was opened from. */
    var key = ""
    var scroll: Parcelable? = null

    abstract fun rows(c: Context): List<Row>

    protected fun like() = if (query.isEmpty()) null else arrayOf("%$query%")
}

/** 1.2's C2267Sr: a list of songs. */
open class SongList(title: String, path: String, private val get: (Context) -> List<Song>) : LibList(title, path) {
    override val searchHint: Int? = R.string.libContainer_Songs_search

    override fun rows(c: Context): List<Row> {
        var songs = get(c)
        // C5379iO0: the artist or the title has the text in it
        val q = query.lowercase()
        if (q.isNotEmpty()) songs = songs.filter { it.artist.lowercase().contains(q) || it.title.lowercase().contains(q) }
        return listOf(Row.SongsHeader(songs)) + songs.mapIndexed { i, s -> Row.SongItem(s, i, songs, list = path) } + Row.Footer(songs.size)
    }
}

/** 1.2's C9154vr */
class EverythingList(c: Context, path: String) : SongList(c.getString(R.string.cat_everything), path, ::all) {
    companion object {
        fun all(c: Context): List<Song> = MusicLibrary.songs(
            MusicLibrary.query(c, MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, arrayOf("_id"), null, null, MusicLibrary.order(c, 0)))
    }
}

/** 1.2's C1308Jr: the last week's songs; if there are none, two weeks, three… up to eight. */
class RecentList(c: Context, path: String) : SongList(c.getString(R.string.cat_recent), path, { ctx ->
    var weeks = 1 // 1.2's AppSettings.H
    var out: List<Song>
    do {
        val since = System.currentTimeMillis() / 1000 - 604800L * weeks
        out = MusicLibrary.songs(MusicLibrary.query(ctx, MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, arrayOf("_id", "_data"),
            "date_added>$since", null, MusicLibrary.order(ctx, 4)))
        weeks++
    } while (weeks <= 8 && out.isEmpty())
    out
})

/** 1.2's C8868ur */
class AlbumsList(c: Context, path: String) : LibList(c.getString(R.string.cat_albums), path) {
    override val searchHint = R.string.libContainer_Albums_search

    override fun rows(c: Context): List<Row> {
        val rows = ArrayList<Row>()
        rows += Row.Header(R.layout.header_albums_item)
        MusicLibrary.query(c, MediaStore.Audio.Albums.EXTERNAL_CONTENT_URI, arrayOf("_id", "album", "numsongs", "album_art", "artist"),
            if (query.isEmpty()) null else "album LIKE ?", like(), null)?.use {
            while (it.moveToNext()) {
                val id = it.getLong(0)
                val name = it.getString(1) ?: ""
                val songs = { ctx: Context -> songsOf(ctx, "album_id=?", id) }
                rows += Row.Item(path, "$id", name, it.getString(3) ?: "", it.getString(2) ?: "", albumId = id,
                    can = ItemAction.ALBUM, songs = songs, open = { _ -> SongList(name, "$path/$id", songs) })
            }
        }
        return rows + Row.Footer(rows.size - 1)
    }

    companion object {
        /** C8868ur.Y: the song whose picture stands for the album — the first Android lists, in no special order. */
        fun artSong(c: Context, id: Long): Song? = MusicLibrary.songs(
            MusicLibrary.query(c, MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, arrayOf("_id"), "album_id=?", arrayOf("$id"), null)).firstOrNull()

        fun songsOf(c: Context, sel: String, id: Long): List<Song> = MusicLibrary.songs(
            MusicLibrary.query(c, MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, arrayOf("_id", "_data"), sel, arrayOf("$id"), MusicLibrary.order(c, 0)))
    }
}

/** 1.2's C9712xr */
class ArtistsList(c: Context, path: String) : LibList(c.getString(R.string.cat_artists), path) {
    override val searchHint = R.string.libContainer_Artists_search

    override fun rows(c: Context): List<Row> {
        val rows = ArrayList<Row>()
        rows += Row.Header(R.layout.header_albums_item) // header_artists_item is the same file
        MusicLibrary.query(c, MediaStore.Audio.Artists.EXTERNAL_CONTENT_URI, arrayOf("_id", "artist", "number_of_tracks", "number_of_albums"),
            if (query.isEmpty()) null else "artist LIKE ?", like(), null)?.use {
            while (it.moveToNext()) {
                val id = it.getLong(0)
                val name = it.getString(1) ?: ""
                val n = it.getInt(3)
                val songs = { ctx: Context -> AlbumsList.songsOf(ctx, "artist_id=?", id) }
                rows += Row.Item(path, "$id", name, c.resources.getQuantityString(R.plurals.albums_count, n, n), it.getString(2) ?: "",
                    can = ItemAction.ALBUM, songs = songs, open = { _ -> SongList(name, "$path/$id", songs) })
            }
        }
        return rows + Row.Footer(rows.size - 1)
    }
}

/** 1.2's C0467Br */
class GenresList(c: Context, path: String) : LibList(c.getString(R.string.cat_genres), path) {
    override val searchHint = R.string.libContainer_Genres_search

    override fun rows(c: Context): List<Row> {
        val rows = ArrayList<Row>()
        rows += Row.Header(R.layout.header_albums_item) // header_genres_item is the same file
        MusicLibrary.query(c, MediaStore.Audio.Genres.EXTERNAL_CONTENT_URI, arrayOf("_id", "name"),
            if (query.isEmpty()) null else "name LIKE ?", like(), null)?.use {
            while (it.moveToNext()) {
                val id = it.getLong(0)
                val raw = it.getString(1) ?: ""
                val songs = { ctx: Context ->
                    MusicLibrary.songs(MusicLibrary.query(ctx, MediaStore.Audio.Genres.Members.getContentUri("external", id),
                        arrayOf("_id", "audio_id", "_data"), "genre_id=?", arrayOf("$id"), MusicLibrary.order(ctx, 0)))
                }
                rows += Row.Item(path, "$id", raw.ifEmpty { c.getString(R.string.unnamed_title) }, null, "",
                    can = ItemAction.ALBUM, songs = songs, open = { _ -> SongList(raw, "$path/$id", songs) })
            }
        }
        return rows + Row.Footer(rows.size - 1)
    }
}

/** 1.2's Playlists page: C1100Hr (the phone's playlists) over C1204Ir (playlist files). */
class PlaylistsList(c: Context, path: String) : LibList(c.getString(R.string.cat_playlists), path) {
    override val searchHint = R.string.libContainer_Playlists_search

    override fun rows(c: Context): List<Row> {
        val system = ArrayList<Row>()
        MusicLibrary.query(c, MediaStore.Audio.Playlists.EXTERNAL_CONTENT_URI, arrayOf("_id", "name", "_data"),
            if (query.isEmpty()) null else "name LIKE ?", like(), "name")?.use {
            while (it.moveToNext()) {
                val id = it.getLong(0)
                val name = it.getString(1) ?: ""
                val songs = { ctx: Context ->
                    MusicLibrary.songs(MusicLibrary.query(ctx, MediaStore.Audio.Playlists.Members.getContentUri("external", id),
                        arrayOf("_id", "audio_id", "_data"), "playlist_id=?", arrayOf("$id"), MusicLibrary.order(ctx, 10)))
                }
                system += Row.Item(path, "$id", name, null, "", R.drawable.ic_playlist4, can = ItemAction.PLAYLIST,
                    songs = songs, open = { _ -> SongList(name, "$path/$id", songs) })
            }
        }
        val files = AveePlaylists.files(c).map { (id, file) ->
            // C1204Ir.c0: only "Descending" matters here, it turns the file's order around
            val songs = { ctx: Context -> AveePlaylists.readFile(file).let { if (Prefs.int(ctx, Prefs.SORT_FLAGS, 0) and 1 != 0) it.reversed() else it } }
            val name = file.substringAfterLast('/').substringBeforeLast('.')
            Row.Item(path, "f$id", name, file, "", R.drawable.ic_playlist4_file, can = ItemAction.PLAYLIST_FILE,
                songs = songs, open = { _ -> SongList(name, "$path/f$id", songs) })
        }
        val sOpen = Prefs.bool(c, Prefs.PLAYLISTS_OPEN)
        val fOpen = Prefs.bool(c, Prefs.PLAYLIST_FILES_OPEN)
        return buildList {
            add(Row.Header(R.layout.header_playlists_item))
            add(Row.Fold(c.getString(R.string.section_playlist_system), sOpen, Prefs.PLAYLISTS_OPEN))
            if (sOpen) addAll(system)
            add(Row.Fold(c.getString(R.string.section_playlist_standalone), fOpen, Prefs.PLAYLIST_FILES_OPEN))
            if (fOpen) addAll(files)
            add(Row.Footer(system.size + files.size))
        }
    }
}

/** 1.2's C0363Ar: the phone's storage, then the folders the user keeps here. */
class FoldersList(c: Context, path: String) : LibList(c.getString(R.string.cat_folders), path) {

    override fun rows(c: Context): List<Row> {
        val rows = ArrayList<Row>()
        rows += Row.Header(R.layout.header_folder_item)
        for ((id, dir, label) in storages(c) + added(c).map { Triple(it.first, it.second, it.second.substringAfterLast('/')) }) {
            val icon = when {
                id == "-01" -> R.drawable.ic_usb
                id == "-03" -> R.drawable.ic_phone
                id.startsWith("-02") -> R.drawable.ic_sd_card
                else -> R.drawable.ic_folder4
            }
            rows += Row.Item(path, id, label, dir, "", icon, file = dir,
                can = if (id.startsWith("-")) ItemAction.STORAGE else ItemAction.ADDED_FOLDER,
                songs = { ctx -> FolderList.songsIn(ctx, File(dir)) }, open = { _ -> FolderList(File(dir), "$path/$id") })
        }
        return rows + Row.Footer(rows.size - 1)
    }

    companion object {
        /** AppSettings.s: id, path and name of each mounted storage. */
        private fun storages(c: Context): List<Triple<String, String, String>> {
            val out = ArrayList<Triple<String, String, String>>()
            var i = 0
            for (v in c.getSystemService(StorageManager::class.java).storageVolumes) {
                if (v.state != Environment.MEDIA_MOUNTED && v.state != Environment.MEDIA_MOUNTED_READ_ONLY) continue
                val dir = (if (Build.VERSION.SDK_INT >= 30) v.directory?.path
                    else try { v.javaClass.getMethod("getPath").invoke(v) as? String } catch (e: Exception) { null })
                    ?: if (v.isPrimary) Environment.getExternalStorageDirectory().path else continue
                val name = v.getDescription(c)
                val id = when {
                    v.isPrimary || "Internal shared storage".equals(name, true) -> "-03"
                    !v.isRemovable -> name
                    name.uppercase().contains("USB") || dir.uppercase().contains("USB") -> "-01"
                    else -> "-02$i"
                }
                out += Triple(id, dir, name)
                i++
            }
            return out
        }

        /** AppSettings.j: the folders 1.2 starts with. */
        private fun defaults(): List<Pair<String, String>> = listOf("001" to "/storage") + listOf(
            "002" to Environment.DIRECTORY_DCIM, "003" to Environment.DIRECTORY_MOVIES,
            "004" to Environment.DIRECTORY_MUSIC, "005" to Environment.DIRECTORY_DOWNLOADS,
        ).mapNotNull { (id, d) -> try { id to Environment.getExternalStoragePublicDirectory(d).canonicalPath } catch (e: Exception) { null } }

        fun added(c: Context): List<Pair<String, String>> {
            val s = Prefs.of(c).getString(Prefs.LIB_FOLDERS, "") ?: ""
            return if (s.isEmpty()) defaults() else AveePlaylists.parse(s)
        }

        /** AppSettings.D */
        fun add(c: Context, dirs: List<String>) {
            val list = added(c).toMutableList()
            for (d in dirs) if (";" !in d && ":" !in d) list += AveePlaylists.newId(list) to d
            save(c, list)
        }

        /** AppSettings.I */
        fun remove(c: Context, id: String) = save(c, added(c).filter { it.first != id })

        private fun save(c: Context, l: List<Pair<String, String>>) =
            Prefs.of(c).edit().putString(Prefs.LIB_FOLDERS, l.joinToString(";") { "${it.first}:${it.second}" }).apply()
    }
}

/** 1.2's C10270zr: what is inside one folder — its folders, then its songs. */
class FolderList(private val dir: File, path: String) : LibList(dir.name, path) {
    override val searchHint = R.string.libContainer_Folders_search

    override fun rows(c: Context): List<Row> {
        if (query.isNotEmpty()) {
            val found = ArrayList<Song>()
            find(dir, query.lowercase(), found)
            return listOf(Row.SongsHeader(found)) + found.mapIndexed { i, s -> Row.SongItem(s, i, found, list = path) } + Row.Footer(found.size)
        }
        val dirs = (try { dir.listFiles() } catch (e: Exception) { null } ?: emptyArray()).filter { it.isDirectory }.sortedBy { it.name.lowercase() }
        val songs = songsIn(c, dir)
        return buildList {
            add(Row.SongsHeader(songs))
            for (d in dirs) add(Row.Item(path, "d${d.name}", d.name, null, "${d.listFiles()?.size ?: 0}", R.drawable.ic_folder4,
                file = d.path, can = ItemAction.FOLDER, songs = { ctx -> songsIn(ctx, d) }, open = { _ -> FolderList(d, "$path/${d.name}") }))
            songs.forEachIndexed { i, s -> add(Row.SongItem(s, i, songs, list = path)) }
            add(Row.Footer(dirs.size + songs.size))
        }
    }

    companion object {
        private class F(val name: String, val ms: Long, val song: Song)

        /** C10270zr.a0 + QK: the songs and videos right inside [dir], sorted by the Sort setting. */
        fun songsIn(c: Context, dir: File): List<Song> {
            val out = ArrayList<F>()
            for (base in listOf(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, MediaStore.Video.Media.EXTERNAL_CONTENT_URI)) {
                MusicLibrary.query(c, base, arrayOf("_id", "_display_name", "duration", "title", "artist"), "_data LIKE ? AND _data NOT LIKE ?",
                    arrayOf("${dir.path}%", "${dir.path}/%/%"), null)?.use {
                    while (it.moveToNext()) {
                        val id = it.getLong(0)
                        val name = it.getString(1) ?: ""
                        out += F(name, it.getLong(2), MusicLibrary.song(id) ?: Song(id, it.getString(3) ?: name,
                            it.getString(4)?.takeIf { a -> a != "<unknown>" } ?: "", "", 0, it.getLong(2), 0, "", "", ownUri = ContentUris.withAppendedId(base, id)))
                    }
                }
            }
            var desc = Prefs.int(c, Prefs.SORT_FLAGS, 0) and 1 != 0
            val by: Comparator<F>? = when (Prefs.int(c, Prefs.SORT_MODE, 8)) {
                0, 1, 2 -> compareBy { it.name }
                3 -> compareBy { it.song.uri.toString() }
                6, 7 -> { desc = !desc; compareBy { it.ms } }
                else -> null
            }
            if (by != null) out.sortWith(if (desc) by.reversed() else by)
            return out.map { it.song }
        }

        /** AsyncTaskC5100hO0.e: every file under [dir] with the text in its name. */
        private fun find(dir: File, text: String, out: MutableList<Song>) {
            if (Thread.interrupted()) return
            for (f in try { dir.listFiles() } catch (e: Exception) { null } ?: return) {
                if (f.isDirectory) find(f, text, out)
                else if (f.name.lowercase().contains(text)) out += AveePlaylists.songAt(f.path)
            }
        }
    }
}
