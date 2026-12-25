package com.southbound.aveecooler

import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.util.Locale

/** 1.2's kinds of playlist files, ported from its readers and writers (C1225Iw0 tries them in this order). */
enum class PlaylistFormat(private vararg val names: String) {
    /** C1828Or0 / C1724Nr0: iRiver. Blocks of 512 bytes: a head with the number of songs, then one path each. */
    PLA("pla") {
        override fun read(i: InputStream): List<Entry>? {
            val b = ByteArray(512)
            require(fill(i, b) && String(b, 4, 14, Charsets.US_ASCII) == "iriver UMS PLA")
            val n = (0..3).fold(0) { v, k -> (v shl 8) or (b[k].toInt() and 255) }
            val out = ArrayList<Entry>()
            repeat(n) {
                if (!fill(i, b)) return null
                out += Entry(String(b, 2, 510, Charsets.UTF_16BE).substringBefore('\u0000'))
            }
            return out
        }
        override fun write(o: OutputStream, l: List<Entry>) {
            val head = ByteArray(512)
            for (k in 0..3) head[k] = (l.size ushr (24 - 8 * k)).toByte()
            "iriver UMS PLA".toByteArray(Charsets.US_ASCII).copyInto(head, 4)
            o.write(head)
            for (e in l) {
                val at = e.at ?: continue
                val b = ByteArray(512)
                val name = maxOf(at.lastIndexOf('/'), at.lastIndexOf('\\')) + 2 // where the file's name starts, from 1
                b[0] = (name shr 8).toByte(); b[1] = name.toByte()
                val text = at.toByteArray(Charsets.UTF_16BE)
                require(text.size <= 510) { "path too long for a PLA playlist" }
                text.copyInto(b, 2)
                o.write(b)
            }
        }
        private fun fill(i: InputStream, b: ByteArray): Boolean {
            var n = 0
            while (n < b.size) { val r = i.read(b, n, b.size - n); if (r < 0) return false; n += r }
            return true
        }
    },
    /** C2268Sr0 / C2162Rr0: Winamp */
    PLS("pls") {
        override fun read(i: InputStream): List<Entry>? {
            val out = ArrayList<Entry>()
            var head = false
            var count = -1
            fun at(n: String): Entry? {
                val k = n.toIntOrNull()?.takeIf { it in 1..MOST } ?: return null
                while (out.size < k) out += Entry()
                return out[k - 1]
            }
            for (l in lines(i, Charsets.UTF_8)) {
                if (!head) { require(l.equals("[playlist]", true)); head = true; continue }
                val k = l.indexOf('=')
                if (k <= 0) return null
                val key = l.substring(0, k).trim().lowercase(Locale.ENGLISH)
                val value = l.substring(k + 1).trim()
                when {
                    key == "numberofentries" -> value.toIntOrNull()?.let { if (it < 0 || (count >= 0 && count != it)) return null; count = it }
                    key.startsWith("file") -> at(key.substring(4))?.at = value.replace('\\', '/')
                    key.startsWith("title") -> at(key.substring(5))?.title = value.ifEmpty { null }
                    key.startsWith("length") -> value.toLongOrNull()?.let { at(key.substring(6))?.seconds = maxOf(it, -1) }
                    key == "version" -> if (value != "2") return null
                }
            }
            return if (count >= 0) out.take(count) else out
        }
        override fun write(o: OutputStream, l: List<Entry>) = text(o, Charsets.UTF_8, "\n") { line ->
            line("[Playlist]"); line("NumberOfEntries=${l.size}")
            l.forEachIndexed { k, e ->
                line("File${k + 1}=${e.at}")
                e.title?.let { line("Title${k + 1}=$it") }
                if (e.seconds >= 0) line("Length${k + 1}=${e.seconds}")
            }
            line("Version=2")
        }
    },
    /** C1365Kf0 / C1261Jf0: Media Player Classic */
    MPCPL("mpcpl") {
        override fun read(i: InputStream): List<Entry>? {
            val out = ArrayList<Entry>()
            var head = false
            for (l in lines(i, Charsets.UTF_8)) {
                if (!head) { require(l.equals("MPCPLAYLIST", true)); head = true; continue }
                val p = l.split(',', limit = 3)
                if (p.size < 3 || p[0].isEmpty() || p[1].isEmpty()) return null
                val k = p[0].trim().toIntOrNull()?.takeIf { it in 1..MOST } ?: return null
                while (out.size < k) out += Entry()
                when (p[1].trim().lowercase(Locale.ENGLISH)) {
                    "filename" -> out[k - 1].at = p[2].trim()
                    "type" -> out[k - 1].type = p[2].trim()
                    "subtitle" -> out[k - 1].subtitle = p[2].trim()
                }
            }
            return out
        }
        override fun write(o: OutputStream, l: List<Entry>) = text(o, Charsets.UTF_8, "\n") { line ->
            line("MPCPLAYLIST")
            l.forEachIndexed { k, e ->
                line("${k + 1},type,${e.type}"); line("${k + 1},filename,${e.at}")
                e.subtitle?.let { line("${k + 1},subtitle,$it") }
            }
        }
    },
    /** C2058Qr0 / C1932Pr0: Sansa */
    PLP("plp") {
        override fun read(i: InputStream): List<Entry>? {
            val out = ArrayList<Entry>()
            var n = 0
            var disk: String? = null
            for (l in lines(i, Charsets.UTF_16LE)) when (n++) {
                0 -> require(l == "PLP PLAYLIST")
                1 -> if (l != "VERSION 1.20") return null
                else -> {
                    val k = l.indexOf(',')
                    if (k <= 0) return null
                    val d = l.substring(0, k).trim()
                    if (disk != null && disk != d) return null
                    disk = d
                    out += Entry(l.substring(k + 1).trim(), disk = d)
                }
            }
            return out
        }
        override fun write(o: OutputStream, l: List<Entry>) = text(o, Charsets.UTF_16LE, "\r\n") { line ->
            line("PLP PLAYLIST"); line("VERSION 1.20"); line("")
            val disk = l.firstNotNullOfOrNull { it.disk } ?: "HARP"
            for (e in l) line("$disk, ${e.at}")
        }
    },
    /** C1053Hf0 / C0949Gf0 */
    M3U("m3u", "m3u8", "m4u", "ram") {
        override fun read(i: InputStream): List<Entry>? {
            val out = ArrayList<Entry>()
            var title: String? = null
            var seconds = -1L
            for (l in lines(i, Charsets.UTF_8)) {
                require(l[0] != '<' && l[0] != '[')
                if (l[0] == '#') {
                    if (l.uppercase(Locale.ENGLISH).startsWith("#EXTINF") && ',' in l) {
                        title = l.substring(l.indexOf(',') + 1).trim().ifEmpty { null }
                        seconds = l.substring(0, l.indexOf(',')).substringAfter(':', "").trim().toLongOrNull() ?: -1
                    }
                    continue
                }
                out += Entry(l.replace('\\', '/'), title, maxOf(seconds, -1))
                title = null; seconds = -1
            }
            return out
        }
        override fun write(o: OutputStream, l: List<Entry>) = text(o, Charsets.UTF_8, "\n") { line ->
            line("#EXTM3U")
            for (e in l) { line("#EXTINF:${e.seconds},${e.title ?: e.at}"); line(e.at ?: "") }
        }
    };

    /** One song of a playlist file; what a kind of file has no room for is left out. */
    class Entry(var at: String? = null, var title: String? = null, var seconds: Long = -1, var type: String = "0", var subtitle: String? = null, val disk: String? = null)

    /** Null: this kind, but broken. Throws when it is another kind. */
    abstract fun read(i: InputStream): List<Entry>?
    abstract fun write(o: OutputStream, l: List<Entry>)

    companion object {
        private const val MOST = 100000 // a number in a broken file must not fill the memory

        /** C1225Iw0.g: the first kind that can make sense of the file. */
        fun open(f: File): Pair<PlaylistFormat, List<Entry>>? {
            for (k in values()) try {
                f.inputStream().buffered().use { i -> k.read(i) }?.let { return k to it }
                return null
            } catch (e: Exception) { }
            return null
        }
        /** C1225Iw0.d */
        fun byName(path: String): PlaylistFormat? = path.substringAfterLast('.', "").lowercase(Locale.ENGLISH).let { x -> values().firstOrNull { x in it.names } }

        private fun lines(i: InputStream, c: java.nio.charset.Charset) =
            i.bufferedReader(c).lineSequence().map { it.removePrefix("\uFEFF").trim() }.filter { it.isNotEmpty() }

        private fun text(o: OutputStream, c: java.nio.charset.Charset, end: String, body: ((String) -> Unit) -> Unit) {
            val w = o.bufferedWriter(c)
            body { w.write(it); w.write(end) }
            w.flush()
        }
    }
}
