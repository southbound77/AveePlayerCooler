package com.southbound.aveecooler

import android.content.ContentUris
import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.os.Build
import android.provider.MediaStore

data class Song(
    val id: Long,
    val title: String,
    val artist: String,
    val album: String,
    val albumId: Long,
    val durationMs: Long,
    val dateAdded: Long,
    val folder: String,
    val genre: String,
    /** The file's path, when Android tells it. */
    val path: String = "",
    /** Set for what isn't in Android's audio list: videos, and files found by name in Folders. */
    val ownUri: Uri? = null,
) {
    val uri: Uri
        get() = ownUri ?: ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, id)

    val albumArtUri: Uri
        get() = ContentUris.withAppendedId(Uri.parse("content://media/external/audio/albumart"), albumId)
}

/** 1.2's TrackInfo.b(): the words on a song's letter tile — its artist, or the title up to " - ". */
fun Song.artName(): String {
    if (artist.length > 1) return artist
    var i = title.indexOf('-')
    if (i < 3) i = title.indexOf("_-_")
    if (i < 3) i = if (title.indexOf(' ') >= 0) title.indexOf('_') else title.indexOf("__")
    if (i < 3) return title
    if (title[i - 1] == ' ') i--
    return title.substring(0, i)
}

/** Reads every audio file Android knows about (like Avee's "Everything"). */
object MusicLibrary {

    private var byId: Map<Long, Song> = emptyMap()
    private var byPath: Map<String, Song> = emptyMap()

    fun song(id: Long): Song? = byId[id]
    fun song(path: String): Song? = byPath[path]

    // ---- 1.2's MediaStoreQueries ----

    /** MediaStoreQueries.e: a query that gives null instead of crashing. */
    fun query(c: Context, uri: Uri, cols: Array<String>, sel: String?, args: Array<String>?, order: String?): Cursor? =
        try { c.contentResolver.query(uri, cols, sel, args, order) } catch (e: Exception) { null }

    /** MediaStoreQueries.c/d: the order for the Sort setting; [def] is used for "Default". */
    fun order(c: Context, def: Int): String? {
        val mode = Prefs.int(c, Prefs.SORT_MODE, 8).let { if (it == 8) def else it }
        var desc = Prefs.int(c, Prefs.SORT_FLAGS, 0) and 1 != 0
        val col = when (mode) {
            0 -> "title"
            1 -> "artist"
            2 -> "album"
            3 -> "_data"
            4, 5 -> { desc = !desc; "date_added" }
            6 -> { desc = !desc; "duration" }
            7 -> { desc = !desc; "_size" }
            else -> return null
        }
        return if (desc) "$col DESC" else col
    }

    /** AbstractC1454Lb1.f: the songs a query lists, in its order. */
    fun songs(cur: Cursor?): List<Song> {
        val out = ArrayList<Song>()
        cur?.use {
            var i = it.getColumnIndex("audio_id")
            if (i == -1) i = it.getColumnIndex("_id")
            if (i != -1) while (it.moveToNext()) byId[it.getLong(i)]?.let(out::add)
        }
        return out
    }

    @Volatile
    var songs: List<Song> = emptyList()
        private set

    fun load(context: Context): List<Song> {
        val projection = mutableListOf(
            MediaStore.Audio.Media._ID,
            MediaStore.Audio.Media.TITLE,
            MediaStore.Audio.Media.ARTIST,
            MediaStore.Audio.Media.ALBUM,
            MediaStore.Audio.Media.ALBUM_ID,
            MediaStore.Audio.Media.DURATION,
            MediaStore.Audio.Media.DATE_ADDED,
            MediaStore.Audio.Media.DISPLAY_NAME,
            MediaStore.Audio.Media.DATA,
        )
        if (Build.VERSION.SDK_INT >= 29) projection += MediaStore.Audio.Media.RELATIVE_PATH
        if (Build.VERSION.SDK_INT >= 30) projection += MediaStore.Audio.Media.GENRE

        val result = ArrayList<Song>()
        context.contentResolver.query(
            MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
            projection.toTypedArray(),
            null,
            null,
            "title",
        )?.use { c ->
            val iId = c.getColumnIndexOrThrow(MediaStore.Audio.Media._ID)
            val iTitle = c.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE)
            val iArtist = c.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST)
            val iAlbum = c.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM)
            val iAlbumId = c.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM_ID)
            val iDuration = c.getColumnIndexOrThrow(MediaStore.Audio.Media.DURATION)
            val iDate = c.getColumnIndexOrThrow(MediaStore.Audio.Media.DATE_ADDED)
            val iName = c.getColumnIndexOrThrow(MediaStore.Audio.Media.DISPLAY_NAME)
            val iData = c.getColumnIndexOrThrow(MediaStore.Audio.Media.DATA)
            val iRel = c.getColumnIndex("relative_path")
            val iGenre = c.getColumnIndex("genre")
            while (c.moveToNext()) {
                val name = c.getString(iName) ?: ""
                val title = c.getString(iTitle)?.takeIf { it.isNotBlank() } ?: name
                val artist = c.getString(iArtist)?.takeIf { it.isNotBlank() && it != "<unknown>" } ?: ""
                val folder = if (iRel >= 0 && !c.isNull(iRel)) {
                    c.getString(iRel).trimEnd('/')
                } else {
                    (c.getString(iData) ?: "").substringBeforeLast('/', "").substringAfterLast('/')
                }
                result += Song(
                    id = c.getLong(iId),
                    title = title,
                    artist = artist,
                    album = c.getString(iAlbum) ?: "",
                    albumId = c.getLong(iAlbumId),
                    durationMs = c.getLong(iDuration),
                    dateAdded = c.getLong(iDate),
                    folder = folder,
                    genre = if (iGenre >= 0) c.getString(iGenre) ?: "" else "",
                    path = c.getString(iData) ?: "",
                )
            }
        }
        byId = result.associateBy { it.id }
        byPath = result.associateBy { it.path }
        songs = result
        return result
    }
}
