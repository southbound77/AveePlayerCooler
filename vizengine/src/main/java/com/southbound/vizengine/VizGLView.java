package com.southbound.vizengine;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.Log;
import com.daaw.avee.Common.Events.WeakEventR1;
import com.daaw.avee.PlayerCore;
import com.daaw.avee.comp.AppPreferences.AppPreferences;
import com.daaw.avee.comp.Visualizer.CustomScene;
import com.daaw.avee.comp.Visualizer.Elements.Composition;
import com.daaw.avee.comp.Visualizer.Graphic.RendererCore;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/** A GLSurfaceView that runs the Avee visualizer engine. */
public class VizGLView extends GLSurfaceView {
    private static final String TAG = "VizGLView";

    /** Reports problems (bad template, GL error) back to the UI, on the GL thread. */
    public interface ErrorListener { void onVizError(String message); }

    private final VizHost host = new VizHost();
    private final List<Object> listenerHolders = new ArrayList<>();
    private RendererCore core;
    private CustomScene pendingScene;
    private File pendingWorkspace;
    private ErrorListener errorListener;
    private long lastFrameNs = 0;
    private volatile boolean failed = false;
    private volatile long frameCount = 0;
    private final int glesVersion;
    private volatile File captureTo;
    private int surfaceW = 1, surfaceH = 1;

    public VizGLView(Context context) {
        super(context);
        PlayerCore.init(context);
        host.setDensityDpi(context.getResources().getDisplayMetrics().densityDpi);
        // No watermark: every composition is "allowed".
        Composition.onRequest.subscribeWeak((WeakEventR1.Handler<Object, Boolean>) c -> true, listenerHolders);
        // Avee's engine expects OpenGL ES 3 (mipmapped blur buffers of any size); ES 2 only as a fallback.
        android.app.ActivityManager am = (android.app.ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        glesVersion = am != null && am.getDeviceConfigurationInfo().reqGlEsVersion >= 0x30000 ? 3 : 2;
        host.setHighQualityBlur(glesVersion >= 3);
        setEGLContextClientVersion(glesVersion);
        setEGLConfigChooser(8, 8, 8, 8, 0, 0);
        setPreserveEGLContextOnPause(true);
        setRenderer(new Renderer() {
            @Override
            public void onSurfaceCreated(GL10 gl, EGLConfig config) {
                try {
                    if (core == null) {
                        core = new RendererCore(getContext(), getContext().getResources(), host);
                    }
                    core.onSurfaceCreated(gl, config);
                    thumbCore = null; // new GL context: thumbnail resources must be made again
                    thumbFbo = 0;
                } catch (Throwable t) {
                    fail("Engine start failed", t);
                }
            }

            @Override
            public void onSurfaceChanged(GL10 gl, int width, int height) {
                surfaceW = Math.max(1, width);
                surfaceH = Math.max(1, height);
                if (failed || core == null) return;
                try {
                    core.onSurfaceChanged(gl, width, height);
                } catch (Throwable t) {
                    fail("Resize failed", t);
                }
            }

            @Override
            public void onDrawFrame(GL10 gl) {
                if (failed || core == null) {
                    android.opengl.GLES20.glClearColor(0f, 0f, 0f, 1f);
                    android.opengl.GLES20.glClear(android.opengl.GLES20.GL_COLOR_BUFFER_BIT);
                    return;
                }
                try {
                    CustomScene scene;
                    File ws;
                    synchronized (VizGLView.this) {
                        scene = pendingScene;
                        ws = pendingWorkspace;
                        pendingScene = null;
                    }
                    if (scene != null) {
                        if (ws != null) AppPreferences.setActiveWorkspaceFolder(ws);
                        core.setThemeElements(scene);
                    }
                    long now = System.nanoTime();
                    float dt = lastFrameNs == 0 ? 0.016f : Math.min(0.25f, (now - lastFrameNs) / 1e9f);
                    lastFrameNs = now;
                    host.tickFrame(dt, core.getFrameStats());
                    core.onDrawFrame(gl);
                    frameCount++;
                    File cap = captureTo;
                    if (cap != null) {
                        captureTo = null;
                        capture(cap);
                    }
                    stepThumbnail(gl);
                } catch (Throwable t) {
                    fail("Render failed", t);
                }
            }
        });
        setRenderMode(RENDERMODE_CONTINUOUSLY);
    }

    private void fail(String what, Throwable t) {
        failed = true;
        Log.e(TAG, what, t);
        ErrorListener l = errorListener;
        if (l != null) l.onVizError(what + ": " + t);
    }

    public VizHost getHost() { return host; }

    // ---------------------------------------------------------------- editing (used by the editor)

    /** Called on the main thread with the live scene, which includes every property's type and group. */
    public interface SceneCallback { void onScene(CustomScene liveScene); }

    private final android.os.Handler main = new android.os.Handler(android.os.Looper.getMainLooper());

    private void readLive(CustomScene fallback, SceneCallback cb) {
        CustomScene out = CustomScene.Create();
        core.readThemeCustomizationData(out, name -> {});
        if (fallback != null) {
            out.setVersionId(fallback.getVersionId());
            out.setTypeId(fallback.getTypeId());
            out.setBasedOnTemplate(fallback.getBasedOnTemplate());
        }
        main.post(() -> cb.onScene(out));
    }

    /** Rebuilds all elements from [scene] (after adding/removing/moving) and returns the live scene. */
    public void rebuildForEditing(CustomScene scene, File workspace, SceneCallback cb) {
        final CustomScene copy = scene.createClone();
        queueEvent(() -> {
            if (core == null) return;
            try {
                if (workspace != null) AppPreferences.setActiveWorkspaceFolder(workspace);
                core.setThemeElements(copy);
                readLive(copy, cb);
            } catch (Throwable t) {
                fail("Editor rebuild failed", t);
            }
        });
    }

    /** Applies changed property values without rebuilding (fast, for sliders). */
    public void applyCustomization(CustomScene scene) {
        final CustomScene copy = scene.createClone();
        queueEvent(() -> {
            if (core == null) return;
            try {
                core.setThemeCustomizationData(copy);
            } catch (Throwable t) {
                fail("Editor update failed", t);
            }
        });
    }

    /** Applies values that change which settings exist (e.g. a child type) and returns the live scene. */
    public void applyAndRead(CustomScene scene, SceneCallback cb) {
        final CustomScene copy = scene.createClone();
        queueEvent(() -> {
            if (core == null) return;
            try {
                core.setThemeCustomizationData(copy);
                readLive(copy, cb);
            } catch (Throwable t) {
                fail("Editor update failed", t);
            }
        });
    }

    /** Briefly highlights the selected element, like 1.2's editor. */
    public void highlight(int compIdx, int elemIdx) {
        queueEvent(() -> { if (core != null) core.triggerHighlightByIndices(compIdx, elemIdx); });
    }

    public long getFrameCount() { return frameCount; }

    public int getGlesVersion() { return glesVersion; }

    public boolean hasFailed() { return failed; }

    /** Saves the next frame as a PNG (used by the automatic test). */
    public void captureNextFrame(File png) { captureTo = png; }

    private void capture(File png) {
        final int w = surfaceW, h = surfaceH;
        java.nio.ByteBuffer buf = java.nio.ByteBuffer.allocateDirect(w * h * 4).order(java.nio.ByteOrder.nativeOrder());
        android.opengl.GLES20.glBindFramebuffer(android.opengl.GLES20.GL_FRAMEBUFFER, 0);
        android.opengl.GLES20.glReadPixels(0, 0, w, h, android.opengl.GLES20.GL_RGBA, android.opengl.GLES20.GL_UNSIGNED_BYTE, buf);
        new Thread(() -> {
            try {
                android.graphics.Bitmap bmp = android.graphics.Bitmap.createBitmap(w, h, android.graphics.Bitmap.Config.ARGB_8888);
                buf.rewind();
                bmp.copyPixelsFromBuffer(buf);
                android.graphics.Matrix flip = new android.graphics.Matrix();
                flip.preScale(1f, -1f);
                android.graphics.Bitmap out = android.graphics.Bitmap.createBitmap(bmp, 0, 0, w, h, flip, false);
                png.getParentFile().mkdirs();
                try (java.io.FileOutputStream fos = new java.io.FileOutputStream(png)) {
                    out.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, fos);
                }
            } catch (Throwable t) {
                Log.e(TAG, "capture failed", t);
            }
        }).start();
    }

    public void setErrorListener(ErrorListener l) { this.errorListener = l; }

    /** Shows a scene; [workspace] is the folder holding its local: images (null for built-ins). */
    public synchronized void setScene(CustomScene scene, File workspace) {
        failed = false;
        pendingScene = scene;
        pendingWorkspace = workspace;
    }

    // ---------------------------------------------------------------- template thumbnails
    // 1.2 (VisualizerController + SoftwareRenderTarget): each template is drawn once into a
    // 192x192 transparent bitmap, fed a short built-in audio clip, with no album art and no
    // track text, and the bitmaps are cached. Same recipe here, drawn by this engine offscreen.

    public static final int THUMB_SIZE = 192;
    public interface ThumbCallback { void onThumb(android.graphics.Bitmap bmp); }
    private static final class ThumbJob {
        final CustomScene scene; final ThumbCallback cb; int frames;
        ThumbJob(CustomScene s, ThumbCallback c) { scene = s; cb = c; }
    }
    private final java.util.ArrayDeque<ThumbJob> thumbJobs = new java.util.ArrayDeque<>();
    private ThumbJob thumbJob;
    private RendererCore thumbCore;
    private VizHost thumbHost;
    private int thumbFbo, thumbTex;
    private static short[] previewPcm;

    /** Draws [scene] as a chooser tile; [cb] runs on the main thread (null bitmap on failure). */
    public void renderThumbnail(CustomScene scene, ThumbCallback cb) {
        synchronized (thumbJobs) { thumbJobs.add(new ThumbJob(scene.createClone(), cb)); }
    }

    public void cancelThumbnails() {
        synchronized (thumbJobs) { thumbJobs.clear(); }
    }

    private static short[] loadPreviewPcm(Context ctx) {
        if (previewPcm != null) return previewPcm;
        try (java.io.InputStream in = ctx.getResources().openRawResource(com.daaw.avee.R.raw.preview_pcm)) {
            byte[] b = new byte[4096];
            java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream();
            int n; while ((n = in.read(b)) > 0) bo.write(b, 0, n);
            java.nio.ShortBuffer sb = java.nio.ByteBuffer.wrap(bo.toByteArray()).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer();
            short[] a = new short[sb.remaining()]; sb.get(a);
            previewPcm = a;
        } catch (Exception e) {
            previewPcm = new short[]{0};
        }
        return previewPcm;
    }

    private void stepThumbnail(GL10 gl) {
        if (thumbJob == null) {
            synchronized (thumbJobs) { thumbJob = thumbJobs.poll(); }
            if (thumbJob == null) return;
        }
        final ThumbJob job = thumbJob;
        final int S = THUMB_SIZE;
        try {
            if (thumbFbo == 0) {
                int[] ids = new int[1];
                android.opengl.GLES20.glGenTextures(1, ids, 0);
                thumbTex = ids[0];
                android.opengl.GLES20.glBindTexture(android.opengl.GLES20.GL_TEXTURE_2D, thumbTex);
                android.opengl.GLES20.glTexImage2D(android.opengl.GLES20.GL_TEXTURE_2D, 0, android.opengl.GLES20.GL_RGBA, S, S, 0,
                        android.opengl.GLES20.GL_RGBA, android.opengl.GLES20.GL_UNSIGNED_BYTE, null);
                android.opengl.GLES20.glTexParameteri(android.opengl.GLES20.GL_TEXTURE_2D, android.opengl.GLES20.GL_TEXTURE_MIN_FILTER, android.opengl.GLES20.GL_LINEAR);
                android.opengl.GLES20.glTexParameteri(android.opengl.GLES20.GL_TEXTURE_2D, android.opengl.GLES20.GL_TEXTURE_MAG_FILTER, android.opengl.GLES20.GL_LINEAR);
                android.opengl.GLES20.glBindTexture(android.opengl.GLES20.GL_TEXTURE_2D, 0);
                android.opengl.GLES20.glGenFramebuffers(1, ids, 0);
                thumbFbo = ids[0];
                android.opengl.GLES20.glBindFramebuffer(android.opengl.GLES20.GL_FRAMEBUFFER, thumbFbo);
                android.opengl.GLES20.glFramebufferTexture2D(android.opengl.GLES20.GL_FRAMEBUFFER, android.opengl.GLES20.GL_COLOR_ATTACHMENT0,
                        android.opengl.GLES20.GL_TEXTURE_2D, thumbTex, 0);
            }
            com.daaw.avee.comp.Visualizer.Graphic.ScreenTarget.fbo = thumbFbo;
            android.opengl.GLES20.glBindFramebuffer(android.opengl.GLES20.GL_FRAMEBUFFER, thumbFbo);
            android.opengl.GLES20.glViewport(0, 0, S, S);
            if (thumbCore == null) {
                final short[] pcm = loadPreviewPcm(getContext());
                thumbHost = new VizHost();
                thumbHost.setNoAlbumArt(true);
                thumbHost.setDensityDpi(getContext().getResources().getDisplayMetrics().densityDpi);
                thumbHost.setHighQualityBlur(glesVersion >= 3);
                thumbHost.setPlayback(true, 0);
                thumbHost.setPcmSource(new VizHost.PcmSource() {
                    @Override public int sampleRate() { return 44100; }
                    @Override public void read(float[] out, int offsetMs) {
                        for (int i = 0; i < out.length; i++) out[i] = pcm[i % pcm.length] / 32768f;
                    }
                });
                thumbCore = new RendererCore(getContext(), getContext().getResources(), thumbHost);
                thumbCore.setTransparentBackground(true);
                thumbCore.onSurfaceCreated(gl, null);
                thumbCore.onSurfaceChanged(gl, S, S);
            }
            if (job.frames == 0) thumbCore.setThemeElements(job.scene);
            thumbHost.tickFrame(0.016f, thumbCore.getFrameStats());
            com.daaw.avee.comp.Visualizer.Graphic.ScreenTarget.fbo = thumbFbo;
            android.opengl.GLES20.glBindFramebuffer(android.opengl.GLES20.GL_FRAMEBUFFER, thumbFbo);
            thumbCore.onDrawFrame(gl);
            job.frames++;
            // a few frames so images the template uses have finished loading
            if (job.frames >= 24) {
                java.nio.ByteBuffer buf = java.nio.ByteBuffer.allocateDirect(S * S * 4).order(java.nio.ByteOrder.nativeOrder());
                android.opengl.GLES20.glBindFramebuffer(android.opengl.GLES20.GL_FRAMEBUFFER, thumbFbo);
                android.opengl.GLES20.glReadPixels(0, 0, S, S, android.opengl.GLES20.GL_RGBA, android.opengl.GLES20.GL_UNSIGNED_BYTE, buf);
                thumbJob = null;
                android.graphics.Bitmap bmp = android.graphics.Bitmap.createBitmap(S, S, android.graphics.Bitmap.Config.ARGB_8888);
                buf.rewind();
                bmp.copyPixelsFromBuffer(buf);
                android.graphics.Matrix flip = new android.graphics.Matrix();
                flip.preScale(1f, -1f);
                final android.graphics.Bitmap out = android.graphics.Bitmap.createBitmap(bmp, 0, 0, S, S, flip, false);
                main.post(() -> job.cb.onThumb(out));
            }
        } catch (Throwable t) {
            Log.e(TAG, "thumbnail failed", t);
            thumbJob = null;
            thumbCore = null;
            main.post(() -> job.cb.onThumb(null));
        } finally {
            com.daaw.avee.comp.Visualizer.Graphic.ScreenTarget.fbo = 0;
            android.opengl.GLES20.glBindFramebuffer(android.opengl.GLES20.GL_FRAMEBUFFER, 0);
            android.opengl.GLES20.glViewport(0, 0, surfaceW, surfaceH);
        }
    }
}
