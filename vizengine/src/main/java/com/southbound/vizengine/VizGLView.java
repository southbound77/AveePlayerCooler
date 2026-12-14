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
}
