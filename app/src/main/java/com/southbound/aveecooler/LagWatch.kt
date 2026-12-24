package com.southbound.aveecooler

import android.os.Handler
import android.os.Looper
import android.os.SystemClock

/**
 * Test-build helper (Vizee only, not in Avee): notes where the visualizer's drawing thread and the
 * screen's main thread get stuck for more than 120 ms, so a report can be copied from Settings.
 */
object LagWatch {
    @Volatile private var glThread: Thread? = null
    @Volatile private var lastFrameEnd = 0L
    @Volatile private var mainPingAt = 0L
    @Volatile private var mainAnsweredAt = 0L
    private val stalls = ArrayDeque<String>()
    private val counts = HashMap<String, Int>()
    private var frames = 0L
    private var started = false

    /** How fast each visualizer was drawn: frames, their time, time spent drawing them, frames slower than 50 ms. */
    private class Speed { var frames = 0L; var ms = 0L; var drawMs = 0L; var slow = 0L }
    private val speeds = java.util.TreeMap<Int, Speed>()
    private var frameFrom = 0L

    @JvmStatic fun frameStart() { glThread = Thread.currentThread(); frameFrom = SystemClock.elapsedRealtime() }
    @JvmStatic fun frameEnd() {
        val now = SystemClock.elapsedRealtime()
        val gap = now - lastFrameEnd
        if (lastFrameEnd > 0 && gap < 1000) synchronized(speeds) {
            speeds.getOrPut(com.daaw.VisualizerController.host?.currentVisId() ?: -1) { Speed() }
                .run { frames++; ms += gap; drawMs += now - frameFrom; if (gap > 50) slow++ }
        }
        lastFrameEnd = now; frames++
    }
    /** The visualizer starts or stops drawing on purpose: the time in between is no freeze. */
    fun drawingAgain() { lastFrameEnd = 0L }

    fun start() {
        if (started) return
        started = true
        val main = Handler(Looper.getMainLooper())
        Thread({
            var glStallFrom = 0L; val glSamples = HashMap<String, Int>()
            var mainStallFrom = 0L; val mainSamples = HashMap<String, Int>()
            while (true) {
                Thread.sleep(30)
                val now = SystemClock.elapsedRealtime()
                // drawing thread
                val gl = glThread
                if (gl != null && lastFrameEnd > 0 && now - lastFrameEnd > 120 && busy(gl)) {
                    if (glStallFrom == 0L) glStallFrom = lastFrameEnd
                    sample(gl, glSamples)
                } else if (glStallFrom != 0L) {
                    note("drawing", lastFrameEnd - glStallFrom, glSamples); glStallFrom = 0L; glSamples.clear()
                }
                // main thread
                if (mainAnsweredAt >= mainPingAt) {
                    mainPingAt = now; main.post { mainAnsweredAt = SystemClock.elapsedRealtime() }
                    if (mainStallFrom != 0L) { note("screen", mainAnsweredAt - mainStallFrom, mainSamples); mainStallFrom = 0L; mainSamples.clear() }
                } else if (now - mainPingAt > 120) {
                    if (mainStallFrom == 0L) mainStallFrom = mainPingAt
                    sample(Looper.getMainLooper().thread, mainSamples)
                }
            }
        }, "lag-watch").apply { isDaemon = true; priority = Thread.MAX_PRIORITY }.start()
    }

    private fun busy(t: Thread): Boolean {
        val top = t.stackTrace.take(6).joinToString { it.className + "." + it.methodName }
        return !(top.contains("GLSurfaceView\$GLThread.guardedRun") && top.contains("Object.wait"))
    }

    private fun sample(t: Thread, into: HashMap<String, Int>) {
        val st = t.stackTrace.filter { !it.className.startsWith("java.lang.Thread") }.take(14)
            .joinToString("\n") { "    ${it.className.substringAfterLast('.')}.${it.methodName}:${it.lineNumber}" }
        into[st] = (into[st] ?: 0) + 1
    }

    @Synchronized private fun note(what: String, ms: Long, samples: Map<String, Int>) {
        if (ms < 120) return
        val top = samples.entries.sortedByDescending { it.value }.take(2)
        val line = "$what stuck ${ms} ms at ${SystemClock.elapsedRealtime() / 1000} s, samples ${samples.values.sum()}\n" +
            top.joinToString("\n") { "  ${it.value}x\n${it.key}" }
        android.util.Log.i("VizeeLag", line)
        stalls.addLast(line); while (stalls.size > 25) stalls.removeFirst()
        val key = what + (top.firstOrNull()?.key?.lineSequence()?.take(3)?.joinToString(" < ") ?: "")
        counts[key] = (counts[key] ?: 0) + 1
    }

    @Synchronized fun report(): String = buildString {
        append("Vizee lag report, ${android.os.Build.MANUFACTURER} ${android.os.Build.MODEL}, Android ${android.os.Build.VERSION.RELEASE}, frames drawn $frames\n\n")
        append("Speed per visualizer:\n")
        synchronized(speeds) {
            for ((id, s) in speeds) if (s.ms > 0) append("$id: ${s.frames * 1000 / s.ms} fps, drawing ${s.drawMs / s.frames} ms a frame, ${100 * s.slow / s.frames}% slow, ${s.frames} frames\n")
        }
        append("\nMost common:\n")
        counts.entries.sortedByDescending { it.value }.take(8).forEach { append("${it.value}x ${it.key.replace("\n", " ")}\n") }
        append("\nLast ones:\n")
        stalls.reversed().forEach { append(it).append("\n\n") }
    }
}
