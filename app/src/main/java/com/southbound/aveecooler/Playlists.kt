package com.southbound.aveecooler

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/** App playlists, saved as JSON in the app's private storage. */
object Playlists {
    data class Playlist(val name: String, val songIds: List<Long>)

    private fun file(context: Context) = File(context.filesDir, "playlists.json")

    fun all(context: Context): List<Playlist> = try {
        val arr = JSONArray(file(context).readText())
        (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            val ids = o.getJSONArray("ids")
            Playlist(o.getString("name"), (0 until ids.length()).map { ids.getLong(it) })
        }
    } catch (e: Exception) {
        emptyList()
    }

    private fun write(context: Context, list: List<Playlist>) {
        val arr = JSONArray()
        list.forEach { p ->
            arr.put(JSONObject().put("name", p.name).put("ids", JSONArray(p.songIds)))
        }
        file(context).writeText(arr.toString())
    }

    fun save(context: Context, name: String, songIds: List<Long>) {
        val list = all(context).filter { it.name != name } + Playlist(name, songIds)
        write(context, list.sortedBy { it.name.lowercase() })
    }

    fun delete(context: Context, name: String) = write(context, all(context).filter { it.name != name })
}
