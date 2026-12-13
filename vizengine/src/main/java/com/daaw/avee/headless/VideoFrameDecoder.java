package com.daaw.avee.headless;

import com.daaw.avee.comp.Visualizer.Graphic.RenderState;
import com.daaw.avee.comp.Visualizer.Graphic.VFrameBuffer;
import java.util.Locale;

/**
 * Android placeholder for AveeCraft's ffmpeg-based video decoder.
 * Video elements render nothing for now (callers already handle a null frame).
 * TODO: implement with MediaCodec + SurfaceTexture.
 */
public class VideoFrameDecoder {
    private final String rawPath;

    public VideoFrameDecoder(String path) {
        this.rawPath = path != null ? path : "";
    }

    public static boolean isVideoPath(String path) {
        if (path == null) return false;
        String lower = path.trim().toLowerCase(Locale.ROOT);
        return lower.endsWith(".mp4") || lower.endsWith(".mkv") || lower.endsWith(".webm")
                || lower.endsWith(".mov") || lower.endsWith(".m4v") || lower.endsWith(".avi")
                || lower.endsWith(".flv") || lower.endsWith(".3gp") || lower.endsWith(".mpeg")
                || lower.endsWith(".mpg");
    }

    public int getWidth() { return 0; }

    public int getHeight() { return 0; }

    public VFrameBuffer getFrameAtTime(RenderState renderState, long targetTimeUs, boolean loop) {
        return null;
    }

    public void release() {}
}
