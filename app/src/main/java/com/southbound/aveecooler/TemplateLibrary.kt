package com.southbound.aveecooler

import android.content.ContentValues
import android.content.Context
import android.media.MediaScannerConnection
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.daaw.ThemeData
import com.southbound.vizengine.VizTemplates
import java.io.File
import java.io.OutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

/**
 * The visualizer templates as 1.2.252 keeps them (VisualizerController.L / Q, AppSettings.o / W, ThemePackageIO):
 * the 18 built-ins, which can be edited in place, then the list of your own ones. Every template has a folder for
 * its pictures ("local:" names); what was changed in the editor is kept there too, as scene.json.
 */
class TemplateLibrary(private val context: Context) {
    private val root = File(context.filesDir, "vis_templates").apply { mkdirs() }

    fun isBuiltIn(id: Int) = id in 0 until VizTemplates.BUILT_IN_COUNT

    /** AppSettings.a(id) */
    fun dir(id: Int) = File(root, "u$id")

    /** AppSettings.o() */
    fun userIds(): List<Int> {
        val saved = Prefs.of(context).getString(Prefs.VIS_LIST, null)
            ?: (root.listFiles() ?: emptyArray()) // before this list was kept
                .mapNotNull { f -> f.name.removePrefix("u").toIntOrNull()?.takeIf { !isBuiltIn(it) && File(f, SCENE).exists() } }
                .sorted().joinToString(";").also { keep(it) }
        return saved.split(";").mapNotNull { it.toIntOrNull() }
    }

    private fun keep(list: String) = Prefs.of(context).edit().putString(Prefs.VIS_LIST, list).apply()

    fun allIds(): List<Int> = (0 until VizTemplates.BUILT_IN_COUNT).toList() + userIds()

    fun exists(id: Int) = isBuiltIn(id) || File(dir(id), SCENE).exists()

    /** AppSettings.m(id): the saved text, null for a built-in that was never edited. */
    fun savedJson(id: Int): String? = runCatching { File(dir(id), SCENE).readText() }.getOrNull()?.takeIf { it.isNotEmpty() }

    /** AppSettings.W(id, theme): as 1.2.252 writes it (ThemeData.o()). */
    fun saveJson(id: Int, json: String) {
        File(dir(id).apply { mkdirs() }, SCENE).writeText(json)
        thumbFile(id).delete()
    }

    /** VisualizerController.L: -1 when the list is full. */
    private fun add(theme: ThemeData, from: Int): Int {
        val list = userIds()
        val id = generateSequence(VizTemplates.BUILT_IN_COUNT) { it + 1 }.first { it !in list }
        if (id > MAX_ID) return -1
        if (theme.h() < 0 && from > 0) theme.q(from)
        // 1.2 leaves the pictures behind, so a copy there loses them
        if (from != id) {
            dir(id).deleteRecursively()
            if (from >= 0) dir(from).listFiles()?.forEach { f -> if (f.isFile && f.name != SCENE) f.copyTo(File(dir(id).apply { mkdirs() }, f.name), overwrite = true) }
        }
        saveJson(id, theme.o())
        keep((list + id).joinToString(";"))
        return id
    }

    fun duplicate(id: Int): Int = com.daaw.VisualizerController.Q(id, null)?.let { add(it, id) } ?: -2

    /** VisualizerController.C1998i: only off the list; if it is the one in use, it goes on showing. */
    fun remove(id: Int) = keep((userIds() - id).joinToString(";"))

    /** ThemePackageIO.k + e (a .viz or .zip) and l (plain text). */
    fun load(file: Uri): Int {
        val zip = context.contentResolver.openInputStream(file)!!.use { val b = ByteArray(2); it.read(b) == 2 && b[0] == 80.toByte() && b[1] == 75.toByte() }
        if (!zip) {
            val text = context.contentResolver.openInputStream(file)!!.use { it.reader().readText() }
            org.json.JSONObject(text) // anything else isn't a visualizer
            return add(ThemeData.fromJson(text), -1)
        }
        val files = LinkedHashMap<String, ByteArray>()
        ZipInputStream(context.contentResolver.openInputStream(file)!!.buffered()).use { z ->
            while (true) {
                val e = z.nextEntry ?: break
                if (!e.isDirectory) files[File(e.name).name] = z.readBytes()
            }
        }
        val scene = files[SCENE] ?: files.entries.lastOrNull { it.key.lowercase().endsWith(".json") }?.value ?: throw IllegalArgumentException("no scene")
        val id = add(ThemeData.fromJson(String(scene)), -1)
        if (id >= 0) for ((name, data) in files) if (name.isNotEmpty() && name != SCENE) File(dir(id), name).writeBytes(data)
        return id
    }

    /** ThemePackageIO.a + f: "visualizer_N.viz" in Downloads. */
    fun save(id: Int): Boolean {
        val json = com.daaw.VisualizerController.Q(id, null)?.p() ?: return false
        val downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        downloads.mkdirs()
        val file = (0 until 100).map { File(downloads, "visualizer_$id" + (if (it == 0) "" else "($it)") + ".viz") }.firstOrNull { !it.exists() } ?: return false
        try {
            file.outputStream().use { write(id, json, it) }
            MediaScannerConnection.scanFile(context, arrayOf(file.path), null, null)
            return true
        } catch (e: Exception) {
            if (Build.VERSION.SDK_INT < 29) return false
        }
        // where Android doesn't let the app write there by path (Android 10, or a name another app has taken)
        return try {
            val uri = context.contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, ContentValues().apply {
                put("_display_name", file.name); put("mime_type", "application/octet-stream")
            })!!
            context.contentResolver.openOutputStream(uri)!!.use { write(id, json, it) }
            true
        } catch (e: Exception) { false }
    }

    private fun write(id: Int, json: String, out: OutputStream) = ZipOutputStream(out).use { zip ->
        zip.putNextEntry(ZipEntry(SCENE)); zip.write(json.toByteArray()); zip.closeEntry()
        dir(id).listFiles()?.filter { it.isFile && it.name != SCENE }?.forEach { f ->
            zip.putNextEntry(ZipEntry(f.name)); f.inputStream().use { it.copyTo(zip) }; zip.closeEntry()
        }
    }

    /** The chooser tile picture (192x192, drawn like 1.2 draws them). */
    fun thumbFile(id: Int): File = File(File(context.filesDir, "vis_tiles12").apply { mkdirs() }, "$id.png")

    companion object {
        const val SCENE = "scene.json"
        /** AppSettings.s0 .. t0: room for 100 */
        private const val MAX_ID = 100 + VizTemplates.BUILT_IN_COUNT
    }
}
