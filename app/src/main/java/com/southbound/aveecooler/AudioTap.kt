package com.southbound.aveecooler

import androidx.media3.common.C
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.audio.TeeAudioProcessor
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Receives a copy of the decoded audio on its way to the speaker (the audio itself is untouched)
 * and keeps the last ~0.7 s as mono samples for the visualizer.
 */
@UnstableApi
object AudioTap : TeeAudioProcessor.AudioBufferSink {
    private const val SIZE = 32768
    private val ring = FloatArray(SIZE)
    private var writePos = 0
    private var channels = 2
    private var encoding = C.ENCODING_PCM_16BIT

    @Volatile
    var sampleRate = 44100
        private set

    @Volatile
    var lastWriteMs = 0L
        private set

    @Synchronized
    override fun flush(sampleRateHz: Int, channelCount: Int, encoding: Int) {
        sampleRate = sampleRateHz
        channels = channelCount.coerceAtLeast(1)
        this.encoding = encoding
    }

    @Synchronized
    override fun handleBuffer(buffer: ByteBuffer) {
        val buf = buffer.duplicate().order(ByteOrder.nativeOrder())
        when (encoding) {
            C.ENCODING_PCM_16BIT -> {
                val frames = buf.remaining() / (2 * channels)
                for (f in 0 until frames) {
                    var sum = 0f
                    for (c in 0 until channels) sum += buf.short / 32768f
                    ring[writePos] = sum / channels
                    writePos = (writePos + 1) % SIZE
                }
            }
            C.ENCODING_PCM_FLOAT -> {
                val frames = buf.remaining() / (4 * channels)
                for (f in 0 until frames) {
                    var sum = 0f
                    for (c in 0 until channels) sum += buf.float
                    ring[writePos] = sum / channels
                    writePos = (writePos + 1) % SIZE
                }
            }
            else -> return // other formats: skip
        }
        lastWriteMs = System.currentTimeMillis()
    }

    /**
     * Copies the samples that are playing "now": the newest ones minus [delayMs],
     * because audio is handed to the speaker a little ahead of when it is heard.
     */
    @Synchronized
    fun read(out: FloatArray, delayMs: Int) {
        val delay = (sampleRate.toLong() * delayMs.coerceIn(0, 600) / 1000).toInt()
        var start = writePos - delay - out.size
        while (start < 0) start += SIZE
        for (i in out.indices) out[i] = ring[(start + i) % SIZE]
    }
}
