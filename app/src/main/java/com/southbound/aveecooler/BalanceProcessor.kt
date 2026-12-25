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
        @Volatile private var muted = false
        private var balL = 1f
        private var balR = 1f

        fun setBalance(percent: Int) {
            val p = percent.coerceIn(-100, 100) / 100f
            balL = if (p > 0) 1f - p else 1f
            balR = if (p < 0) 1f + p else 1f
            apply()
        }

        /** 1.2's own mute (the speaker button in the volume pop-up, AppSettings bool 4): silences the player only. */
        fun setMuted(m: Boolean) { muted = m; apply() }

        private fun apply() {
            left = if (muted) 0f else balL
            right = if (muted) 0f else balR
            onChange?.invoke()
        }

        /** The same for the Native engine, which has no processors: its left and right volume. */
        val leftGain get() = left
        val rightGain get() = right
        var onChange: (() -> Unit)? = null
    }

    override fun onConfigure(inputAudioFormat: AudioProcessor.AudioFormat): AudioProcessor.AudioFormat {
        if (inputAudioFormat.encoding != C.ENCODING_PCM_16BIT && inputAudioFormat.encoding != C.ENCODING_PCM_FLOAT) {
            throw AudioProcessor.UnhandledAudioFormatException(inputAudioFormat)
        }
        return inputAudioFormat
    }

    override fun queueInput(inputBuffer: ByteBuffer) {
        val size = inputBuffer.remaining()
        if (size == 0) return
        val out = replaceOutputBuffer(size)
        val l = left
        val r = right
        val inBuf = inputBuffer.order(ByteOrder.nativeOrder())
        if (inputAudioFormat.channelCount != 2) {
            // balance is stereo only; mute applies to everything
            val g = if (muted) 0f else 1f
            if (inputAudioFormat.encoding == C.ENCODING_PCM_16BIT) {
                while (inBuf.remaining() >= 2) out.putShort((inBuf.short * g).toInt().toShort())
            } else {
                while (inBuf.remaining() >= 4) out.putFloat(inBuf.float * g)
            }
        } else if (inputAudioFormat.encoding == C.ENCODING_PCM_16BIT) {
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
