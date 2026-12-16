package com.southbound.aveecooler

import android.content.Context
import com.daaw.avee.comp.Visualizer.CustomScene
import com.southbound.vizengine.VizTemplates
import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/**
 * Visualizer templates, like Avee 1.2's template list: the 18 built-ins (ids 0..17, can't be removed)
 * followed by your own (ids 100+), each kept in its own folder as scene.json plus its images.
 */
class TemplateLibrary(private val context: Context) {
    private val root = File(context.filesDir, "vis_templates").apply { mkdirs() }

    init { migrateOldSingleSlot() }

    fun isBuiltIn(id: Int) = id in 0 until VizTemplates.BUILT_IN_COUNT

    fun dir(id: Int) = File(root, "u$id")

    fun userIds(): List<Int> =
        (root.listFiles() ?: emptyArray())
            .mapNotNull { f -> f.name.removePrefix("u").toIntOrNull()?.takeIf { File(f, SCENE).exists() } }
            .sorted()

    fun allIds(): List<Int> = (0 until VizTemplates.BUILT_IN_COUNT).toList() + userIds()

    fun exists(id: Int) = isBuiltIn(id) || File(dir(id), SCENE).exists()

    /** Scene plus the folder its "local:" images live in. */
    fun load(id: Int): Pair<CustomScene, File> {
        if (isBuiltIn(id)) {
            val ws = File(context.cacheDir, "viz_builtin_ws").apply { mkdirs() }
            return VizTemplates.loadBuiltIn(context, id).also { it.setBasedOnTemplate(id) } to ws
        }
        val d = dir(id)
        return File(d, SCENE).inputStream().use { VizTemplates.loadFromStream(it, null) } to d
    }

    private fun newId(): Int = (userIds().maxOrNull() ?: (FIRST_USER_ID - 1)) + 1

    fun save(id: Int, scene: CustomScene) {
        val d = dir(id).apply { mkdirs() }
        File(d, SCENE).writeText(scene.serializePretty())
        thumbFile(id).delete()
    }

    /** Saves a theme as 1.2.252 writes it (ThemeData.o()), not re-serialized. */
    fun saveJson(id: Int, json: String) {
        val d = dir(id).apply { mkdirs() }
        File(d, SCENE).writeText(json)
        thumbFile(id).delete()
    }

    private fun builtInRaw(id: Int): Int = context.resources.getIdentifier("visualizer_$id", "raw", context.packageName)

    /** "Duplicate": copies a template (and its images) into a new one of yours. */
    fun duplicate(id: Int): Int {
        val nid = newId()
        val d = dir(nid).apply { mkdirs() }
        if (isBuiltIn(id)) {
            // 1.2.252's own text of the built-in (res/raw/visualizer_N, same as BuiltinThemes reads)
            File(d, SCENE).writeText(context.resources.openRawResource(builtInRaw(id)).bufferedReader().use { it.readText() })
        } else {
            dir(id).listFiles()?.forEach { f -> if (f.isFile && f.name != THUMB) f.copyTo(File(d, f.name), overwrite = true) }
        }
        return nid
    }

    /** "Load from File": a .viz (zip) or .json becomes a new template of yours. */
    fun import(input: InputStream): Int {
        val nid = newId()
        val d = dir(nid).apply { mkdirs() }
        try {
            val scene = VizTemplates.loadFromStream(input, d) // unpacks the images into d
            File(d, SCENE).writeText(scene.serializePretty())
            return nid
        } catch (e: Exception) {
            d.deleteRecursively()
            throw e
        }
    }

    /** "Save to File": writes a .viz (zip of scene.json + images) that Avee can open too. */
    fun export(id: Int, out: OutputStream) {
        ZipOutputStream(out).use { zip ->
            if (isBuiltIn(id)) {
                zip.putNextEntry(ZipEntry(SCENE)); zip.write(load(id).first.serializePretty().toByteArray()); zip.closeEntry()
            } else {
                dir(id).listFiles()?.filter { it.isFile && it.name != THUMB }?.forEach { f ->
                    zip.putNextEntry(ZipEntry(f.name)); f.inputStream().use { it.copyTo(zip) }; zip.closeEntry()
                }
            }
        }
    }

    fun remove(id: Int) {
        if (!isBuiltIn(id)) dir(id).deleteRecursively()
        thumbFile(id).delete()
    }

    /** The chooser tile picture (192x192, drawn like 1.2 draws them). */
    // tiles drawn by 1.2.252's software renderer (the old folder held AveeCraft-engine tiles)
    fun thumbFile(id: Int): File = File(File(context.filesDir, "vis_tiles12").apply { mkdirs() }, "$id.png")

    /** The scene with its "local:" images pointed at this template's own folder, for drawing a tile. */
    fun previewScene(id: Int): CustomScene {
        val (scene, ws) = load(id)
        if (isBuiltIn(id)) return scene
        val json = scene.serialize().replace("\"local:", "\"" + ws.absolutePath + "/")
        return CustomScene.deserialize(json)
    }

    /** Earlier builds kept one "Your file" template; move it into the library as the first of yours. */
    private fun migrateOldSingleSlot() {
        val old = File(context.filesDir, "custom_template.viz")
        if (!old.exists()) return
        try {
            val d = dir(FIRST_USER_ID).apply { mkdirs() }
            val oldWs = File(context.filesDir, "viz_workspace")
            oldWs.listFiles()?.forEach { it.copyTo(File(d, it.name), overwrite = true) }
            val scene = old.inputStream().use { VizTemplates.loadFromStream(it, d) }
            File(d, SCENE).writeText(scene.serializePretty())
            val p = Prefs.of(context)
            if (p.getInt(Prefs.VIS_TEMPLATE, 1) == FIRST_USER_ID) Unit // same id, nothing to change
            old.delete()
            oldWs.deleteRecursively()
        } catch (_: Exception) {}
    }

    companion object {
        const val FIRST_USER_ID = 100
        const val SCENE = "scene.json"
        const val THUMB = "thumb.png"
    }
}
