package com.southbound.aveecooler

import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import java.io.File
import java.util.Locale
import kotlin.random.Random

/**
 * Playlists the way 1.2 keeps them: the phone's own ("Playlists", ported from AbstractC1848Ow0) and playlist
 * files ("Playlist Files", C1225Iw0 with the M3U reader/writer C1053Hf0 / C0949Gf0).
 */
@Suppress("DEPRECATION")
object AveePlaylists {
    private val EXTERNAL: Uri = MediaStore.Audio.Playlists.EXTERNAL_CONTENT_URI

    // ---- "id:value;id:value" lists (AppSettings) ----

    fun parse(s: String): List<Pair<String, String>> = s.split(";").mapNotNull {
        val i = it.indexOf(':')
        if (i < 0) null else it.substring(0, i) to it.substring(i + 1)
    }

    fun newId(taken: List<Pair<String, String>>): String {
        while (true) { val id = "${Random.nextInt(1000000)}"; if (taken.none { it.first == id }) return id }
    }

    // ---- the phone's playlists ----

    /** AbstractC1454Lb1.c */
    fun system(c: Context): List<Pair<Long, String>> {
        val out = ArrayList<Pair<Long, String>>()
        MusicLibrary.query(c, EXTERNAL, arrayOf("_id", "name"), "name != ''", null, "name")?.use {
            while (it.moveToNext()) out += it.getLong(0) to (it.getString(1) ?: "unnamed")
        }
        return out
    }

    /** a(): adds songs at the end (or in place of what is there); how many went in. */
    fun add(c: Context, id: Long, songs: List<Song>, overwrite: Boolean): Int {
        val members = MediaStore.Audio.Playlists.Members.getContentUri("external", id)
        return try {
            if (overwrite) c.contentResolver.delete(members, null, null)
            val count = MusicLibrary.query(c, members, arrayOf("_id"), null, null, null)?.use { it.count } ?: return 0
            insert(c, members, songs, count)
        } catch (e: Exception) { 0 }
    }

    /** b(): -1 when the name is taken, else how many songs went in. */
    fun create(c: Context, name: String, songs: List<Song>?): Int {
        if (system(c).any { it.second == name }) return -1
        val uri = try { c.contentResolver.insert(EXTERNAL, ContentValues(1).apply { put("name", name) }) } catch (e: Exception) { null }
        if (uri == null || songs == null) return 0
        // 1.2 writes the songs to the new playlist's own address; its members list is what Android takes them in
        return try { insert(c, MediaStore.Audio.Playlists.Members.getContentUri("external", ContentUris.parseId(uri)), songs, 0) } catch (e: Exception) { 0 }
    }

    private fun insert(c: Context, to: Uri, songs: List<Song>, start: Int): Int {
        val ids = songs.filter { it.id > 0 && it.ownUri == null }.map { it.id }
        var n = 0
        for (from in ids.indices step 1000) {
            n += c.contentResolver.bulkInsert(to, ids.subList(from, minOf(from + 1000, ids.size)).mapIndexed { i, id ->
                ContentValues().apply { put("play_order", start + from + i); put("audio_id", id) }
            }.toTypedArray())
        }
        return n
    }

    fun rename(c: Context, id: Long, name: String) {
        try { c.contentResolver.update(EXTERNAL, ContentValues(1).apply { put("name", name) }, "_id=?", arrayOf("$id")) } catch (e: Exception) { }
    }

    fun delete(c: Context, id: Long): Boolean =
        try { c.contentResolver.delete(ContentUris.withAppendedId(EXTERNAL, id), null, null) > 0 } catch (e: Exception) { false }

    /** Playlists saved by older Vizee versions (its own file) move over to the phone's playlists, once each. */
    fun moveOld(c: Context) {
        for (p in Playlists.all(c)) {
            val songs = p.songIds.mapNotNull { MusicLibrary.song(it) }
            if (songs.isNotEmpty() && create(c, p.name, songs) > 0) Playlists.delete(c, p.name)
        }
    }

    // ---- playlist files ----

    /** C1121Hw0.d: name, extension. */
    val TYPES = listOf("PLA Playlist" to "pla", "PLS Playlist" to "pls", "MPCPL Playlist" to "mpcpl",
        "PLP Playlist" to "plp", "M3U Playlist" to "m3u", "M3U8 Playlist" to "m3u8")
    private val EXTENSIONS = setOf("pla", "pls", "mpcpl", "plp", "m3u", "m3u8", "m4u", "ram")

    /** AppSettings.H */
    fun files(c: Context): List<Pair<String, String>> =
        parse(Prefs.of(c).getString(Prefs.LIB_PLAYLIST_FILES, "") ?: "").filter { File(it.second).exists() }

    private fun saveFiles(c: Context, l: List<Pair<String, String>>) =
        Prefs.of(c).edit().putString(Prefs.LIB_PLAYLIST_FILES, l.joinToString(";") { "${it.first}:${it.second}" }).apply()

    fun keep(c: Context, paths: List<String>) {
        val l = files(c).toMutableList()
        for (p in paths) if (";" !in p && ":" !in p && l.none { it.second == p }) l += newId(l) to p
        saveFiles(c, l)
    }

    fun forget(c: Context, id: String) = saveFiles(c, files(c).filter { it.first != id })

    /** AsyncTaskC7617qN0: looks through every folder of the phone. */
    fun scan(at: File = File("/storage/"), out: MutableList<String> = ArrayList(), onFolder: (String) -> Unit): List<String> {
        for (f in try { at.listFiles() } catch (e: Exception) { null } ?: return out) {
            if (Thread.interrupted()) throw InterruptedException()
            val p = try { f.canonicalPath } catch (e: Exception) { continue }
            if (f.isDirectory) { onFolder(p); scan(f, out, onFolder) }
            else if (p.substringAfterLast('.', "").lowercase(Locale.ENGLISH) in EXTENSIONS) out += p
        }
        return out
    }

    /** C1225Iw0.e with AbstractC1017Gw0: the kind of file is told by what is in it, not by its name. */
    fun readFile(path: String): List<Song> =
        PlaylistFormat.open(File(path))?.second.orEmpty().filter { !it.at.isNullOrEmpty() }.map { songAt(where(it.at!!, path), it.title) }

    private fun where(line: String, playlist: String): String {
        if (line.startsWith("/") || line.startsWith("\\") || (":" in line && !line.startsWith(".."))) return line
        val f = File(File(playlist).parentFile, line)
        return if (f.exists()) try { f.canonicalPath } catch (e: Exception) { f.absolutePath } else line
    }

    /** The library's song at that path, or the file or address itself. */
    fun songAt(path: String, title: String? = null): Song {
        val p = path.removePrefix("file://")
        MusicLibrary.song(p)?.let { return it }
        val uri = Uri.parse(path).takeIf { it.scheme != null } ?: Uri.fromFile(File(p))
        return Song(-1L - (path.hashCode().toLong() and 0x7fffffff), title ?: path.substringAfterLast('/'), "", "", 0, 0, 0, "", "", path = p, ownUri = uri)
    }

    /** C1225Iw0.b with AbstractC1329Jw0: adds the songs to what is there, unless [fresh]; how many went in. */
    fun writeFile(path: String, songs: List<Song>, fresh: Boolean, relative: Boolean): Int {
        val file = File(path)
        val dir = file.parentFile
        val there = if (file.exists()) PlaylistFormat.open(file) else null
        if (there == null && file.exists() && !fresh) return 0
        // a file that is there keeps its kind, a new one goes by its name
        val format = there?.first ?: PlaylistFormat.byName(path) ?: return 0
        val entries = (if (fresh) emptyList() else there?.second.orEmpty()) + songs.map { s ->
            val at = s.path.ifEmpty { s.uri.toString() }.removePrefix("file://")
            PlaylistFormat.Entry(if (relative && dir != null && File(at).exists()) File(at).relativeTo(dir).path else at, s.title, s.durationMs / 1000)
        }
        dir?.mkdirs()
        val bytes = java.io.ByteArrayOutputStream().also { format.write(it, entries) }.toByteArray() // whole or not at all
        file.writeBytes(bytes)
        return songs.size
    }
}
