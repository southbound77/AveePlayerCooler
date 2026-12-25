package com.southbound.aveecooler

import android.content.Context
import android.media.MediaFormat
import android.os.Handler
import androidx.media3.common.C
import androidx.media3.common.Format
import androidx.media3.exoplayer.audio.AudioRendererEventListener
import androidx.media3.exoplayer.audio.AudioSink
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector
import com.daaw.AveeAudio
import java.nio.ByteBuffer

/**
 * Port of 1.2.252's audio renderer tap (com.daaw.Jm0, a MediaCodecAudioRenderer subclass): every decoded PCM buffer
 * goes to the visualizer's sample queue with its presentation time, while the renderer is enabled.
 * Same conditions as Jm0.k0: not skipped, not codec config, index in [0, 8192), buffer present.
 */
@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
class AveeAudioRenderer(
    context: Context,
    codecAdapterFactory: MediaCodecAdapter.Factory,
    selector: MediaCodecSelector,
    enableDecoderFallback: Boolean,
    handler: Handler?,
    listener: AudioRendererEventListener?,
    sink: AudioSink,
) : MediaCodecAudioRenderer(context, codecAdapterFactory, selector, enableDecoderFallback, handler, listener, sink) {
    private var sampleRate = 44100
    private var channelCount = 2
    private var bits = 16
    private var started = false

    override fun onEnabled(joining: Boolean, mayRenderStartOfStream: Boolean) {
        // 1.2 empties the sample queue whenever it opens a song (ExoPlayerBackend.x -> U.b()). Media3 turns the renderer
        // off and on when the player jumps to another song, and starts its clock over; without this the visualizer would
        // read the old song's samples at the same times. Seeking inside a song or playing on into the next keeps it on.
        AveeAudio.reset()
        AveeAudio.setEnabled(true)
        super.onEnabled(joining, mayRenderStartOfStream)
    }

    override fun onDisabled() {
        AveeAudio.setEnabled(false)
        super.onDisabled()
    }

    override fun onPositionReset(positionUs: Long, joining: Boolean) {
        AveeAudio.exportJump()
        super.onPositionReset(positionUs, joining)
    }

    override fun onStarted() {
        super.onStarted()
        started = true
    }

    override fun onStopped() {
        started = false
        super.onStopped()
    }

    // Jm0.g0: sample rate / channel count from the decoder's output format (Jm0.f0: bits per sample, 16 by default)
    override fun onOutputFormatChanged(format: Format, mediaFormat: MediaFormat?) {
        sampleRate = 44100
        channelCount = 2
        if (mediaFormat != null) {
            if (mediaFormat.containsKey(MediaFormat.KEY_SAMPLE_RATE)) sampleRate = mediaFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE)
            if (mediaFormat.containsKey(MediaFormat.KEY_CHANNEL_COUNT)) channelCount = mediaFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT)
        } else {
            if (format.sampleRate != Format.NO_VALUE) sampleRate = format.sampleRate
            if (format.channelCount != Format.NO_VALUE) channelCount = format.channelCount
        }
        // With a decoder, what counts is what the decoder puts out: 16 bits unless it says otherwise. The song's own format
        // can't be used there: Media3 gives a 24-bit FLAC's as 24 bits, although Android decodes it to 16.
        val encoding = when {
            mediaFormat == null -> format.pcmEncoding // raw PCM file, no decoder
            mediaFormat.containsKey(MediaFormat.KEY_PCM_ENCODING) -> mediaFormat.getInteger(MediaFormat.KEY_PCM_ENCODING)
            else -> C.ENCODING_PCM_16BIT
        }
        bits = when (encoding) {
            C.ENCODING_PCM_8BIT -> 8
            C.ENCODING_PCM_24BIT -> 24
            C.ENCODING_PCM_32BIT -> 32
            else -> 16
        }
        super.onOutputFormatChanged(format, mediaFormat)
    }

    override fun render(positionUs: Long, elapsedRealtimeUs: Long) {
        super.render(positionUs, elapsedRealtimeUs)
        AveeAudio.setPosition(positionUs / 1000, started)
    }

    override fun processOutputBuffer(
        positionUs: Long,
        elapsedRealtimeUs: Long,
        codec: MediaCodecAdapter?,
        buffer: ByteBuffer?,
        bufferIndex: Int,
        bufferFlags: Int,
        sampleCount: Int,
        bufferPresentationTimeUs: Long,
        isDecodeOnlyBuffer: Boolean,
        isLastBuffer: Boolean,
        format: Format,
    ): Boolean {
        // Jm0.k0's test, plus Media3's "bypass" path for raw PCM files (no decoder: codec == null, index -1),
        // which 1.2's ExoPlayer did not have; there the whole batch is passed, like a decoder buffer.
        val indexOk = if (codec == null) true else bufferIndex in 0 until 8192
        if (!isDecodeOnlyBuffer && (bufferFlags and android.media.MediaCodec.BUFFER_FLAG_CODEC_CONFIG) == 0 &&
            indexOk && buffer != null
        ) {
            AveeAudio.onBuffer(buffer, bufferPresentationTimeUs, bufferIndex, sampleRate, channelCount, bits,
                // 1.2's store takes the time as the end of the buffer (for its decoders' small ones that hardly shows); raw
                // files, which 1.2 played through a decoder too, come in tenths of a second here, so they get the real end
                bufferPresentationTimeUs - outputStreamOffsetUs +
                    if (codec == null) buffer.remaining() * 1_000_000L / (sampleRate.toLong() * channelCount * (bits / 8)).coerceAtLeast(1) else 0L)
        }
        return super.processOutputBuffer(
            positionUs, elapsedRealtimeUs, codec, buffer, bufferIndex, bufferFlags, sampleCount,
            bufferPresentationTimeUs, isDecodeOnlyBuffer, isLastBuffer, format,
        )
    }
}
