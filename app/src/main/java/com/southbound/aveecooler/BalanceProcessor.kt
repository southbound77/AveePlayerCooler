package com.southbound.aveecooler

import androidx.media3.common.C
import androidx.media3.common.audio.AudioProcessor
import androidx.media3.common.audio.BaseAudioProcessor
import androidx.media3.common.util.UnstableApi
import java.nio.ByteBuffer
import java.nio.ByteOrder

/** L/R balance from the volume pop-up (1.2's "L/R"): turns one side down; −100 = left only, +100 = right only. */
@UnstableApi
class BalanceProcessor : BaseAudioProcessor() {
    companion object {
        @Volatile private var left = 1f
        @Volatile private var right = 1f

        fun setBalance(percent: Int) {
            val p = percent.coerceIn(-100, 100) / 100f
            left = if (p > 0) 1f - p else 1f
            right = if (p < 0) 1f + p else 1f
        }
    }

    override fun onConfigure(inputAudioFormat: AudioProcessor.AudioFormat): AudioProcessor.AudioFormat {
        if (inputAudioFormat.encoding != C.ENCODING_PCM_16BIT && inputAudioFormat.encoding != C.ENCODING_PCM_FLOAT) {
            throw AudioProcessor.UnhandledAudioFormatException(inputAudioFormat)
        }
        // only stereo needs it; mono or multichannel passes straight through
        return if (inputAudioFormat.channelCount == 2) inputAudioFormat else AudioProcessor.AudioFormat.NOT_SET
    }

    override fun queueInput(inputBuffer: ByteBuffer) {
        val size = inputBuffer.remaining()
        if (size == 0) return
        val out = replaceOutputBuffer(size)
        val l = left
        val r = right
        val inBuf = inputBuffer.order(ByteOrder.nativeOrder())
        if (inputAudioFormat.encoding == C.ENCODING_PCM_16BIT) {
            while (inBuf.remaining() >= 4) {
                out.putShort((inBuf.short * l).toInt().toShort())
                out.putShort((inBuf.short * r).toInt().toShort())
            }
        } else {
            while (inBuf.remaining() >= 8) {
                out.putFloat(inBuf.float * l)
                out.putFloat(inBuf.float * r)
            }
        }
        while (inBuf.hasRemaining()) out.put(inBuf.get())
        out.flip()
    }
}
