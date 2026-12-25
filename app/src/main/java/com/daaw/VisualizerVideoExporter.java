package com.daaw;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.widget.TextView;
import com.daaw.avee.comp.Visualizer.VisualizerViewCore;
import com.daaw.avee.comp.playback.AudioSampleBuffer;
import com.southbound.aveecooler.R;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedList;
import java.util.List;

/**
 * 1.2.252's video export (com.daaw.VisualizerVideoExporter). The field and method names, the frame loop and its numbers
 * are 1.2's; what differs is the wiring: its player / settings / screen events go through {@link Host}. Pro limits and
 * ads are gone (the presets are the ones Pro has).
 */
public class VisualizerVideoExporter {
    /** What 1.2 asked of its player, settings and main screen. */
    public interface Host {
        Activity activity();

        /** title of the song that is on, or null */
        String title();

        long durationMs();

        String setting(String key);

        void setSetting(String key, String value);

        boolean globalSession();

        int audioVisOffsetMs();

        /** PlaybackCommands.f(1), i(ms) */
        void playFrom(long ms);

        /** PlaybackCommands.f(2) */
        void pause();

        /** exporting starts / ends: keep the screen on and the way it is turned, stay on this song */
        void exporting(boolean on);

        void toast(String text);
    }

    public static volatile boolean T = false;
    public static volatile long U = 0;
    public static volatile long V = 0;
    public static volatile long W = 0;
    private static VisualizerVideoExporter instance;

    public Host host;
    public volatile VideoRecorder H;
    public VisExportDialog.f M;
    public AudioSampleBuffer i;
    public AudioSampleBuffer j;
    public volatile C7349pQ u;
    public volatile File w;
    public volatile OutputStream x;
    public final List a = new LinkedList();
    public VisualizerViewCore e;
    public volatile boolean k = true;
    public volatile int l = 30;
    public volatile long m = 33333;
    public volatile float n = 8.0f;
    public volatile boolean o = true;
    public volatile float p = 320.0f;
    public volatile int q = 2;
    public volatile String r = "";
    public volatile String s = "";
    public volatile int t = 0;
    public final AudioSampleBuffer.g v = new AudioSampleBuffer.g();
    public volatile int y = 0;
    public volatile int z = 0;
    public volatile boolean B = false;
    public VisExportDialog.d D = null;
    public long E = 0;
    public long F = 0;
    public long G = 0;
    public final Handler I = new Handler(Looper.getMainLooper());
    public volatile int J = 0;
    public int K = 0;
    private int gaveUpAt = Integer.MIN_VALUE;
    public int L = 0;
    public C7378pX0 O = new C7378pX0();

    public static VisualizerVideoExporter install(Host host) {
        if (instance == null) {
            instance = new VisualizerVideoExporter(host);
        } else {
            instance.j0(false, new C7378pX0(), false);
            instance.host = host;
        }
        return instance;
    }

    public static VisualizerVideoExporter get() {
        return instance;
    }

    private VisualizerVideoExporter(Host host) {
        this.host = host;
        // d
        VisualizerViewCore.Q.subscribe(new EventFunc0.Listener() {
            @Override
            public Object invoke() {
                return T ? 0 : -1;
            }
        }, this.a);
        // g: the size and time of the frame to draw
        VisualizerViewCore.N.subscribe(new EventFunc0.Listener() {
            @Override
            public Object invoke() {
                if (T) {
                    return VisualizerVideoExporter.this.u;
                }
                VisualizerVideoExporter.this.B = true;
                X(null);
                return null;
            }
        }, this.a);
        // h: a frame has been drawn
        VisualizerViewCore.R.subscribe(new EventAction3.Listener() {
            @Override
            public void invoke(Object texture, Object loading, Object message) {
                frame((GlTexture) texture, (Boolean) loading, (String) message);
            }
        }, this.a);
    }

    public static long Z() {
        return W;
    }

    public static long a0() {
        return V;
    }

    public static boolean b0() {
        return T;
    }

    /** VisualizerVideoExporter.e (V9.c): the song's samples for the frame being drawn. */
    public AudioSampleBuffer samples(int count) {
        if (this.j == null) {
            this.j = new AudioSampleBuffer();
        }
        if (!T) {
            this.B = true;
            return null;
        }
        int frame = this.J - this.y;
        if (frame < 0 || this.J > this.z) {
            return null;
        }
        boolean last = frame >= this.z - 1;
        this.v.g = U;
        this.v.c = (long) Math.ceil(1000000.0d / ((double) this.l));
        this.v.d = count;
        AudioSampleBuffer got = AveeAudio.readExport(this.j, this.v);
        if ((got == null || !got.k) && !last) {
            int tries = 0;
            // Vizee: one frame can ask several times (once for each spectrum); after one wait in vain the others don't wait again
            while (tries < 10 && T && this.gaveUpAt != this.J) {
                if (got != null) {
                    this.j = got;
                }
                got = AveeAudio.readExport(this.j, this.v);
                if (got != null && got.k) {
                    break;
                }
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused) {
                }
                tries++;
            }
            if (tries >= 10) {
                this.gaveUpAt = this.J;
                this.O.d("warning: failed to get audio data for frame");
            }
        }
        if (got != null) {
            this.j = got;
        }
        this.i = got;
        return got;
    }

    /** VisualizerVideoExporter.h */
    private void frame(GlTexture glTexture, boolean loading, final String message) {
        if (!T) {
            this.B = true;
            return;
        }
        if (loading && this.L < 600) {
            this.L++;
            if (this.L % 30 == 0) {
                this.I.post(new Runnable() {
                    @Override
                    public void run() {
                        if (!T) {
                            return;
                        }
                        if (M == null) {
                            M = new VisExportDialog.f();
                        }
                        M.a = true;
                        M.b = true;
                        M.d = 1;
                        M.c = 0;
                        M.e = message;
                        VisExportDialog.K(M);
                    }
                });
            }
            return;
        }
        if (this.L >= 600) {
            this.O.d("loading resources timeout");
        }
        if (this.u == null || this.u.d) {
            return;
        }
        if (this.J == this.y) {
            this.O.g();
            if (this.H == null) {
                int rate = this.i != null ? this.i.f : 44100;
                if (this.i == null) {
                    this.O.c("failed to get audio sampleRate");
                }
                String error = U(glTexture.getWidth(), glTexture.getHeight(), rate, this.w, this.x);
                if (error != null) {
                    this.O.a(error);
                }
            }
        }
        if (this.J >= this.y && this.J <= this.z && this.H != null && !this.O.f()) {
            this.H.f();
            if (!this.H.a(glTexture, V, this.K)) {
                this.O.d("failed to add video frame");
            }
            if (this.i != null) {
                this.i.n = V;
                this.H.b(this.i.g(this.H.g(), this.i.c()), this.i.n);
            }
        }
        if ((this.J == this.z || this.O.f()) && this.H != null) {
            this.H.p(this.O);
        }
        if (this.J == this.z + 30 || this.O.f()) {
            X(this.O);
            T = false;
            final C7378pX0 result = new C7378pX0(this.O);
            this.I.post(new Runnable() {
                @Override
                public void run() {
                    j0(true, result, true);
                }
            });
        } else if ((this.J + 10) % 20 == 0) {
            this.I.post(new Runnable() {
                @Override
                public void run() {
                    if (!T) {
                        return;
                    }
                    if (M == null) {
                        M = new VisExportDialog.f();
                    }
                    M.a = true;
                    M.b = false;
                    M.d = Math.max(z - y, 1);
                    M.c = Math.max(Math.min(J - y, M.d), 0);
                    VisExportDialog.K(M);
                }
            });
        }
        f0(this.J + 1);
    }

    /** VisualizerVideoExporter.u: what the dialog starts with. */
    public VisExportDialog.d options() {
        VisExportDialog.d options = new VisExportDialog.d();
        options.a = new VisExportDialog.e[]{
            new VisExportDialog.e(0, 2160, 1080, 60, 21.0f, true, 1), new VisExportDialog.e(0, 1920, 1080, 60, 18.0f, true, 1),
            new VisExportDialog.e(1, 1920, 1080, 60, 18.0f, true, 0), new VisExportDialog.e(1, 1920, 1080, 30, 12.0f, true, 1),
            new VisExportDialog.e(1, 1920, 1080, 30, 12.0f, true, 0), new VisExportDialog.e(0, 1280, 720, 60, 12.0f, true, 0),
            new VisExportDialog.e(1, 1280, 720, 30, 7.5f, true, 0)};
        options.b = 2;
        options.c = options.d(options.b);
        int[] codec = {0};
        options.d = HG.a(codec);
        options.e = codec[0];
        options.f = Y("/");
        String title = this.host.title();
        options.g = title != null ? AbstractC0934Gb1.n(title + " exported") : AbstractC0934Gb1.n("exported");
        options.l = true;
        options.m = false;
        options.k = false;
        options.h = true;
        options.i = 0;
        options.j = (int) this.host.durationMs();
        options.b(this.host.setting("visExportOptions"));
        options.c.b(this.host.setting("visExportPreset"));
        options.b = -1;
        return options;
    }

    /** VisualizerVideoExporter.p: Export / Export preview. */
    public void export(Fragment fragment, VisExportDialog.d options, boolean preview) {
        long duration = this.host.durationMs();
        this.host.setSetting("visExportOptions", options.g());
        this.host.setSetting("visExportPreset", options.c.f());
        if (!preview) {
            i0(fragment, options, options.i, options.j, duration);
        } else if (duration < 30000) {
            i0(fragment, options, 0L, 15000L, duration);
        } else {
            i0(fragment, options, duration / 5, duration / 5 + 15000, duration);
        }
    }

    /** VisualizerVideoExporter.s: the place picked when the folder can't be written to. */
    public void picked(Activity activity, int request, Intent intent) {
        if (request != 54 || intent == null || intent.getData() == null || this.D == null) {
            return;
        }
        OutputStream out = null;
        try {
            out = activity.getContentResolver().openOutputStream(intent.getData());
        } catch (FileNotFoundException | SecurityException e) {
            AbstractC0441Bk1.b(e, "");
        }
        h0(this.D, null, out, this.E, this.F, this.G);
    }

    public final String U(int width, int height, int sampleRate, File file, OutputStream outputStream) {
        X(null);
        this.H = new VideoRecorder();
        File target = file;
        if (file == null && outputStream != null) {
            try {
                target = File.createTempFile("aveeexport", null);
            } catch (IOException unused) {
            }
        }
        if (target == null) {
            return "Failed to create file";
        }
        String error = this.H.l(target, outputStream, this.l, width, height, this.n, this.o, this.p, this.q, sampleRate, this.r, this.s, this.t);
        if (error == null) {
            return null;
        }
        error = "Failed to initialize encoder: " + error + (this.l > 40 ? " Try lower value for Fps?" : "");
        AbstractC0441Bk1.c(error);
        return error;
    }

    public File W(String folder, String name, String extension, int number) {
        File file = new File(folder, AbstractC0934Gb1.n(name + " " + number + extension));
        File parent = file.getParentFile();
        if (parent != null && !parent.isDirectory()) {
            parent.mkdirs();
        }
        return (!file.exists() || number >= 1000) ? file : W(folder, name, extension, number + 1);
    }

    public void X(C7378pX0 errors) {
        if (this.H != null) {
            // Vizee: 1.2 lets go of a canceled export without ending it, which leaves the encoders running and a file that
            // can't be opened. After a finished one this does nothing.
            this.H.p(new C7378pX0());
            this.H.e(errors);
            this.H.m();
            this.H = null;
        }
    }

    public final String Y(String fallback) {
        try {
            return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getCanonicalPath();
        } catch (Exception unused) {
            return fallback;
        }
    }

    public void e0() {
        if (this.e != null) {
            this.e.m();
        }
    }

    public final void f0(int frame) {
        this.J = frame;
        this.K = this.J - this.y;
        V = VideoRecorder.c(this.K, this.l);
        U = Math.max(0L, VideoRecorder.c(this.J, this.l));
    }

    public void h0(VisExportDialog.d options, File file, OutputStream outputStream, long fromMs, long toMs, long durationMs) {
        if (T) {
            return;
        }
        this.O.g();
        long from = Math.max(Math.min(fromMs, toMs), 0L);
        long to = Math.min(Math.max(from, toMs), durationMs - 50);
        this.l = Math.max(options.c.e, 1);
        this.m = 1000000 / ((long) this.l);
        this.n = options.c.f;
        this.k = options.l;
        this.o = options.h;
        this.p = options.c.h;
        this.q = options.c.g;
        HG.a codec = options.f(options.e);
        this.r = codec == null ? null : codec.b();
        this.s = codec == null ? null : codec.a();
        this.t = options.c.i;
        int width = Math.min(8192, Math.max(16, options.c.c));
        int height = Math.min(8192, Math.max(16, options.c.d));
        if (this.k) {
            width = VideoRecorder.i(width);
            height = VideoRecorder.h(height);
        }
        C7349pQ size = new C7349pQ();
        size.d = false;
        size.c = (int) (this.m / 1000);
        size.a = width;
        size.b = height;
        this.u = size;
        this.v.a = this.q;
        this.v.e = this.host.globalSession();
        this.v.g = -1L;
        this.v.b = this.host.audioVisOffsetMs();
        this.y = (int) (from * 1000 / this.m);
        this.z = (int) (to * 1000 / this.m);
        this.z = Math.max(this.y + 1, this.z);
        W = ((long) (this.z - this.y)) * this.m;
        f0(this.y - 60);
        this.L = 0;
        this.gaveUpAt = Integer.MIN_VALUE;
        this.i = null;
        this.w = file;
        this.x = outputStream;
        VisExportDialog.f progress = new VisExportDialog.f();
        if (file == null && outputStream == null) {
            this.host.toast(this.host.activity().getString(R.string.vis_export_failed_create_file));
            progress.a = false;
            VisExportDialog.K(progress);
            return;
        }
        progress.a = true;
        progress.c = 0;
        progress.d = 100;
        VisExportDialog.K(progress);
        this.host.exporting(true);
        AveeAudio.exportStart(durationMs * 1000);
        this.host.playFrom(Math.max(0L, from - 300)); // c0
        T = true;
        e0();
    }

    public void i0(Fragment fragment, VisExportDialog.d options, long fromMs, long toMs, long durationMs) {
        if (options.f == null || options.f.length() < 1) {
            options.f = "/";
        }
        if (options.g == null || options.g.length() < 1) {
            options.g = "exported";
        }
        String name = AbstractC0934Gb1.l(options.g);
        this.D = options;
        this.E = fromMs;
        this.F = toMs;
        this.G = durationMs;
        File file = W(options.f, name, VideoRecorder.j(), 0);
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        if (file.canWrite()) {
            h0(options, file, null, fromMs, toMs, durationMs);
            return;
        }
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(VideoRecorder.k());
        intent.putExtra("android.intent.extra.TITLE", name);
        fragment.startActivityForResult(intent, 54);
    }

    public final void j0(boolean finished, C7378pX0 errors, boolean always) {
        if (!always && !T) {
            return;
        }
        this.B = false;
        T = false;
        int waited = 0;
        while (!this.B && waited < 50) {
            waited++;
            if (this.e != null) {
                this.e.requestRender(); // Vizee draws only while the page shows
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
        }
        AveeAudio.exportEnd();
        this.M = null;
        this.host.pause();
        this.host.exporting(false);
        VisExportDialog.f progress = new VisExportDialog.f();
        progress.a = false;
        VisExportDialog.K(progress);
        Activity activity = this.host.activity();
        if (this.w != null) {
            AbstractC0934Gb1.r(activity, this.w.getAbsolutePath());
        }
        if (!finished) {
            this.host.toast(activity.getString(R.string.vis_export_canceled));
        } else {
            String text = errors != null ? errors.e() : "";
            if (text == null || text.length() == 0) {
                this.host.toast(activity.getString(R.string.vis_export_finished));
            } else if (!activity.isFinishing()) {
                AlertDialog dialog = new AlertDialog.Builder(activity).setMessage(text).setTitle(R.string.vis_export_errors_title)
                    .setPositiveButton(android.R.string.ok, null).show();
                TextView view = dialog.findViewById(android.R.id.message);
                if (view != null) {
                    view.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14.0f);
                }
            }
        }
        this.u = null;
        this.w = null;
        this.x = null;
        e0();
    }
}
