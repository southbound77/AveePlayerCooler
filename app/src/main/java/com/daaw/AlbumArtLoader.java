package com.daaw;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Album art for the engine's image elements (VisualizerViewCore.J -> 1.2.252's E3.q).
 * 1.2.252 fetches and decodes the picture with the Glide library, which is not Avee's code and is not in this app;
 * that one step is done here with Android's own decoder instead. Everything Avee decides itself is kept:
 * E3.q's size rules, and E3.s (embedded art from the file, else the generated letter art from XS0 with E3's colours).
 */
public final class AlbumArtLoader {
    private static final ExecutorService pool = Executors.newSingleThreadExecutor();
    private static final Handler main = new Handler(Looper.getMainLooper());

    private AlbumArtLoader() {
    }

    /**
     * E3.q (minimum sizes) then E3.n, in the order its bytecode has (jadx could not decompile it):
     * the song's own thumbnail (E3.r), else an "internalres:" picture from the app (e10.a), else the picture
     * the path points at, else the generated letter art (E3.s). The result always reaches cb.b, empty if there is none.
     * Like E3.n, only the pictures after the thumbnail go through the colour key (Zm.d).
     */
    public static void q(final Uri uri, final String artPath, final String name, final InterfaceC7381pY cb, int i, int i2, final int flags, final int color, final C6265lY key) {
        int iMax = i2;
        int iMax2 = i;
        if (iMax2 < 2) {
            iMax2 = Math.max(2, Math.max(i, i2));
        }
        final int w = iMax2;
        if (iMax < 2) {
            iMax = Math.max(2, Math.max(w, iMax));
        }
        final int h = iMax;
        pool.execute(new Runnable() {
            @Override
            public void run() {
                String uriText = uri == null ? "" : Uri.decode(uri.toString());
                BitmapRef ref = null;
                try {
                    Bitmap bmp = r(uri, w, h);
                    if (bmp != null) {
                        ref = new BitmapRef(bmp);
                    } else {
                        String path = (flags & 4) != 0 ? "file://" : artPath;
                        int res = AbstractC4152e10.a(path);
                        if (res > 0) {
                            ref = resource(res, w, h, key);
                        } else {
                            bmp = decode(path, w, h);
                            if (bmp == null) {
                                bmp = s(uriText, name, w, h, flags, color);
                            }
                            ref = bmp == null ? null : new BitmapRef(AbstractC2975Zm.d(bmp, key, new C7027oF0(null), new C7027oF0(null)));
                        }
                    }
                } catch (Throwable t) {
                    AbstractC0441Bk1.c("album art: " + t.getMessage());
                }
                android.util.Log.i("SMOKE", "albumart path=" + artPath + " name=" + name + " " + w + "x" + h + " got=" + (ref != null));
                cb.b(ref == null ? new BitmapRef(null) : ref, uriText, artPath);
            }
        });
    }

    /** A picture that ships with the app; an animated one (the logo) hands out its frames like Avee's tY. */
    private static BitmapRef resource(int res, int w, int h, final C6265lY key) {
        Context ctx = com.daaw.avee.a.k();
        if (ctx == null) {
            return null;
        }
        BitmapFactory.Options o = new BitmapFactory.Options();
        o.inScaled = false;
        o.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(ctx.getResources(), res, o);
        if ("image/gif".equals(o.outMimeType)) {
            final android.graphics.Movie movie = ctx.getResources().getMovie(res);
            if (movie != null && movie.duration() > 0) {
                // Avee reads the frames with Glide's decoder; this is Android's own, at the GIF's frame rate
                final int frames = Math.max(1, movie.duration() / GIF_FRAME_MS);
                final int[] next = {0};
                InterfaceC6408m2 none = () -> { };
                return new C8496tY(frame(movie, 0), () -> frames, () -> next[0] = 0, () -> next[0]++,
                        () -> AbstractC2975Zm.d(frame(movie, Math.max(0, next[0] - 1) % frames * GIF_FRAME_MS), key, new C7027oF0(null), new C7027oF0(null)), none);
            }
        }
        o.inJustDecodeBounds = false;
        o.inSampleSize = 1;
        while (o.outWidth / (o.inSampleSize * 2) >= w && o.outHeight / (o.inSampleSize * 2) >= h) {
            o.inSampleSize *= 2;
        }
        Bitmap bmp = BitmapFactory.decodeResource(ctx.getResources(), res, o);
        return bmp == null ? null : new BitmapRef(AbstractC2975Zm.d(bmp, key, new C7027oF0(null), new C7027oF0(null)));
    }

    private static final int GIF_FRAME_MS = 30;

    private static synchronized Bitmap frame(android.graphics.Movie movie, int ms) {
        Bitmap b = Bitmap.createBitmap(movie.width(), movie.height(), Bitmap.Config.ARGB_8888);
        movie.setTime(ms);
        movie.draw(new android.graphics.Canvas(b), 0.0f, 0.0f);
        return b;
    }

    private static Bitmap decode(String path, int w, int h) throws Exception {
        if (path == null || path.length() == 0) {
            return null;
        }
        Context ctx = com.daaw.avee.a.k();
        if (ctx == null) {
            return null;
        }
        // "local:<name>": a file in the visualizer's own folder (1.2: AppSettings.a(visId), passed to E3 as the last argument)
        String local = AbstractC1353Kc0.a(path);
        if (local != null) {
            java.io.File dir = VisualizerController.host == null ? null : VisualizerController.host.workspaceDir(VisualizerController.host.currentVisId());
            if (dir == null) {
                return null;
            }
            path = new java.io.File(dir, local).getAbsolutePath();
        }
        Uri u = Uri.parse(path);
        BitmapFactory.Options o = new BitmapFactory.Options();
        o.inJustDecodeBounds = true;
        if (!open(ctx, u, path, o)) {
            return null;
        }
        int sample = 1;
        while (o.outWidth / (sample * 2) >= w && o.outHeight / (sample * 2) >= h) {
            sample *= 2;
        }
        BitmapFactory.Options o2 = new BitmapFactory.Options();
        o2.inSampleSize = sample;
        Bitmap[] out = new Bitmap[1];
        InputStream in = stream(ctx, u, path);
        if (in == null) {
            return null;
        }
        try {
            out[0] = BitmapFactory.decodeStream(in, null, o2);
        } finally {
            in.close();
        }
        return out[0];
    }

    private static boolean open(Context ctx, Uri u, String path, BitmapFactory.Options o) throws Exception {
        InputStream in = stream(ctx, u, path);
        if (in == null) {
            return false;
        }
        try {
            BitmapFactory.decodeStream(in, null, o);
        } finally {
            in.close();
        }
        return o.outWidth > 0 && o.outHeight > 0;
    }

    private static InputStream stream(Context ctx, Uri u, String path) {
        try {
            if (u.getScheme() == null || "file".equals(u.getScheme())) {
                return new java.io.FileInputStream(u.getScheme() == null ? path : u.getPath());
            }
            return ctx.getContentResolver().openInputStream(u);
        } catch (Exception e) {
            return null;
        }
    }

    /** E3.r: Android 10+'s own thumbnail of the song (what 1.2 asks for when the albumart path has nothing). */
    private static Bitmap r(Uri uri, int i, int i2) {
        if (uri == null || android.os.Build.VERSION.SDK_INT < 29) {
            return null;
        }
        Context ctx = com.daaw.avee.a.k();
        if (ctx == null) {
            return null;
        }
        boolean z = i < 1;
        boolean z2 = i2 < 1;
        if (z2 || z) {
            AbstractC0441Bk1.c("Dimensions were too small");
        }
        if (z) {
            i = 200;
        }
        if (z2) {
            i2 = 200;
        }
        try {
            return ctx.getContentResolver().loadThumbnail(uri, new android.util.Size(i, i2), null);
        } catch (Exception e) {
            return null;
        }
    }

    /** Lm0.a(path, 3): the picture embedded in the audio file. */
    private static Bitmap embedded(String path) {
        if (path == null) {
            return null;
        }
        MediaMetadataRetriever r = new MediaMetadataRetriever();
        try {
            Context ctx = com.daaw.avee.a.k();
            Uri u = Uri.parse(path);
            if (u.getScheme() != null && !"file".equals(u.getScheme()) && ctx != null) {
                r.setDataSource(ctx, u);
            } else {
                r.setDataSource(u.getScheme() == null ? path : u.getPath());
            }
            byte[] b = r.getEmbeddedPicture();
            return b == null ? null : BitmapFactory.decodeByteArray(b, 0, b.length);
        } catch (Exception e) {
            return null;
        } finally {
            try {
                r.release();
            } catch (Exception ignored) {
            }
        }
    }

    /** 1.2.252's E3.s, as-is apart from the embedded-art read. */
    public static Bitmap s(String str, String str2, int i, int i2, int i3, int i4) {
        Bitmap bitmapA;
        Uri uri = str == null ? null : Uri.parse(str);
        boolean z = (i3 & 1) != 0;
        boolean z2 = (i3 & 4) != 0;
        boolean z3 = (i3 & 2) != 0;
        if (!z2 && uri != null) {
            String path = uri.getPath();
            String strJ = AbstractC0934Gb1.j(path);
            if (!"mp3".equals(strJ) && !"wav".equals(strJ) && !"ogg".equals(strJ) && (bitmapA = embedded(str)) != null) {
                return bitmapA;
            }
        }
        if (str2 == null || str2.length() <= 0) {
            return null;
        }
        float[] fArr = new float[3];
        AbstractC6338ln.g(i4, fArr);
        if (fArr[2] > 0.99f) {
            fArr[1] = 1.0f;
        }
        int iAlpha = Color.alpha(i4);
        float fE = (XS0.e(str2.charAt(0)) * 360.0f) + (z ? 15.0f : 0.0f);
        float f = fArr[2];
        return XS0.c(i, i2, str2, AbstractC6338ln.o(AbstractC6338ln.a(new float[]{0.0f + fE, 0.2f, 1.0f}), z3 ? 0 : 255), AbstractC6338ln.o(AbstractC6338ln.a(new float[]{fE, 0.9f, 0.6f * f}), iAlpha), AbstractC6338ln.o(AbstractC6338ln.a(new float[]{(((int) fE) + 30) % 360, 0.9f, f * 0.4f}), iAlpha), null);
    }
}
