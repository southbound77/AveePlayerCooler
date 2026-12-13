package com.daaw.avee.comp.AlbumArt;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.daaw.avee.Common.Func.Func;
import com.daaw.avee.Common.tlog;
import com.daaw.avee.PlayerCore;
import com.daaw.avee.comp.AppPreferences.AppPreferences;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.NodeList;

public class AlbumArtCore implements IAlbumArtCore {
    private static volatile AlbumArtCore instance;

    public static IAlbumArtCore createInstance(Context context) {
        if (instance == null) {
            instance = new AlbumArtCore();
        }
        return instance;
    }

    public static IAlbumArtCore getInstance() {
        return createInstance(PlayerCore.s().getAppContext());
    }

    @Override
    public void cancelRequest(android.widget.ImageView imageView) {
    }

    @Override
    public void loadAlbumArt(Uri uri, String path0, String path1, String genHint,
                             android.widget.ImageView imageView, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public void loadAlbumArtLarge(boolean fast, Uri uri, String path0, String path1, String genHint,
                                  boolean preferVideo, ImageLoadedListener listener,
                                  int targetW, int targetH, int maxW, int maxH,
                                  int hintType, int bgColor, boolean generateAlbumArtIfNone,
                                  ImageColorKeyParams colorKeyParams, Object tag) {
        loadInternal(uri, path0, path1, genHint, listener, targetW, targetH, hintType, bgColor, generateAlbumArtIfNone, colorKeyParams);
    }

    private void loadInternal(Uri uri, String path0, String path1, String genHint,
                              ImageLoadedListener listener,
                              int targetW, int targetH, int hintType, int bgColor,
                              boolean generateAlbumArtIfNone, ImageColorKeyParams colorKeyParams) {
        if (listener == null) return;
        String urlStr = (uri != null && uri != Uri.EMPTY) ? uri.toString() : "";
        boolean forceGen = (hintType & 4) != 0;
        String chosen = forceGen ? "" : firstNonEmpty(path0, path1, urlStr);
        if (chosen != null && !chosen.isEmpty()) {
            // 1. Check internalres:<name>
            int resId = InternalBitmapLoader.getResIdFromPath(chosen);
            if (resId > 0) {
                {
                    ImageResult gifRes = tryLoadGifRawResource(resId);
                    if (gifRes != null) {
                        listener.onBitmapLoaded(gifRes, urlStr, path0, path1);
                        return;
                    }
                }
                Bitmap bmp = BitmapFactory.decodeResource(PlayerCore.s().getAppContext().getResources(), resId);
                if (bmp != null && colorKeyParams != null) {
                    bmp = ColorKey.processBitmapColorKey(bmp, colorKeyParams, new com.daaw.avee.Common.Ref<>(null), new com.daaw.avee.Common.Ref<>(null));
                }
                if (bmp != null) {
                    listener.onBitmapLoaded(new ImageResult(bmp), urlStr, path0, path1);
                    return;
                }
            }

            // 2. Check local:<name> inside active .viz workspace folder
            File file = resolveLocalOrFile(chosen);
            if (file != null && file.exists() && file.isFile()) {
                if (file.getName().toLowerCase().endsWith(".gif") || hasGifHeader(file)) {
                    ImageResult gifRes = tryLoadGifFile(file);
                    if (gifRes != null) {
                        listener.onBitmapLoaded(gifRes, urlStr, path0, path1);
                        return;
                    }
                }
                Bitmap bmp = BitmapFactory.decodeFile(file.getAbsolutePath());
                if (bmp != null && colorKeyParams != null) {
                    bmp = ColorKey.processBitmapColorKey(bmp, colorKeyParams, new com.daaw.avee.Common.Ref<>(null), new com.daaw.avee.Common.Ref<>(null));
                }
                if (bmp != null) {
                    listener.onBitmapLoaded(new ImageResult(bmp), urlStr, path0, path1);
                    return;
                }
            }
            tlog.w("AlbumArtCore could not resolve image: " + chosen);
        }

        // 3. Generate gradient/text album art matching Android AlbumArtCore.loadVideoThumbOrGenerate
        if ((generateAlbumArtIfNone || forceGen) && genHint != null && !genHint.trim().isEmpty()) {
            try {
                int w = Math.max(256, Math.min(1024, targetW > 0 ? targetW : 512));
                int h = Math.max(256, Math.min(1024, targetH > 0 ? targetH : 512));
                boolean shiftHue = (hintType & 1) != 0;
                boolean noText = (hintType & 2) != 0;
                float[] hsl = new float[3];
                androidx.core.graphics.ColorUtils.colorToHSL(bgColor, hsl);
                if (hsl[2] > 0.99f) {
                    hsl[1] = 1.0f;
                }
                int alpha = android.graphics.Color.alpha(bgColor);
                float hue = (SimpleTextAlbumArtCreator.valueInAlphabet(genHint.trim().charAt(0)) * 360.0f) + (shiftHue ? 15.0f : 0.0f);
                int txtColor = androidx.core.graphics.ColorUtils.setAlphaComponent(
                        androidx.core.graphics.ColorUtils.HSLToColor(new float[]{hue, 0.2f, 1.0f}),
                        noText ? 0 : 255);
                int c0 = androidx.core.graphics.ColorUtils.setAlphaComponent(
                        androidx.core.graphics.ColorUtils.HSLToColor(new float[]{hue, 0.9f, hsl[2] * 0.6f}),
                        alpha);
                int c1 = androidx.core.graphics.ColorUtils.setAlphaComponent(
                        androidx.core.graphics.ColorUtils.HSLToColor(new float[]{(((int) hue) + 30) % 360, 0.9f, hsl[2] * 0.4f}),
                        alpha);
                Bitmap genBmp = SimpleTextAlbumArtCreator.textAsBitmap(w, h, genHint.trim(), txtColor, c0, c1, (android.graphics.drawable.Drawable) null);
                if (genBmp != null && colorKeyParams != null) {
                    genBmp = ColorKey.processBitmapColorKey(genBmp, colorKeyParams, new com.daaw.avee.Common.Ref<>(null), new com.daaw.avee.Common.Ref<>(null));
                }
                listener.onBitmapLoaded(genBmp != null ? new ImageResult(genBmp) : null, urlStr, path0, path1);
                return;
            } catch (Throwable t) {
                tlog.w("AlbumArtCore generate text art failed: " + t.getMessage());
            }
        }

        listener.onBitmapLoaded(null, urlStr, path0, path1);
    }

    public static File resolveLocalOrFile(String path) {
        if (path == null || path.trim().isEmpty()) return null;
        String t = path.trim();
        if (t.startsWith("local:")) {
            String name = t.substring("local:".length());
            File ws = AppPreferences.getActiveWorkspaceFolder();
            return new File(ws, name);
        }
        if (t.startsWith("file://")) {
            return new File(Uri.parse(t).getPath());
        }
        File direct = new File(t);
        if (direct.exists()) return direct;
        File wsFile = new File(AppPreferences.getActiveWorkspaceFolder(), t);
        if (wsFile.exists()) return wsFile;
        return direct;
    }

    private static ImageResult tryLoadGifRawResource(int resId) {
        try (InputStream is = PlayerCore.s().getAppContext().getResources().openRawResource(resId)) {
            byte[] data = readAllBytes(is);
            if (data.length < 4 || data[0] != 'G' || data[1] != 'I' || data[2] != 'F' || data[3] != '8') return null;
            return decodeGif(data);
        } catch (Exception e) {
            return null;
        }
    }

    private static ImageResult tryLoadGifResource(String resourcePath) {
        try (InputStream is = AlbumArtCore.class.getResourceAsStream(resourcePath)) {
            if (is == null) return null;
            return decodeGif(readAllBytes(is));
        } catch (Exception e) {
            return null;
        }
    }

    private static ImageResult tryLoadGifFile(File f) {
        try (FileInputStream is = new FileInputStream(f)) {
            return decodeGif(readAllBytes(is));
        } catch (Exception e) {
            return null;
        }
    }

    private static byte[] readAllBytes(InputStream is) throws java.io.IOException {
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        byte[] buf = new byte[16384];
        int n;
        while ((n = is.read(buf)) > 0) out.write(buf, 0, n);
        return out.toByteArray();
    }

    private static boolean hasGifHeader(File f) {
        try (FileInputStream fis = new FileInputStream(f)) {
            byte[] h = new byte[4];
            return fis.read(h) >= 4 && h[0] == 'G' && h[1] == 'I' && h[2] == 'F' && h[3] == '8';
        } catch (Exception e) {
            return false;
        }
    }

    /** Android port: decode (animated) GIFs with android.graphics.Movie instead of javax.imageio. */
    @SuppressWarnings("deprecation")
    private static ImageResult decodeGif(byte[] data) {
        if (data == null || data.length == 0) return null;
        try {
            android.graphics.Movie movie = android.graphics.Movie.decodeByteArray(data, 0, data.length);
            int dur = movie != null ? movie.duration() : 0;
            if (movie == null || movie.width() <= 0 || movie.height() <= 0 || dur <= 0) {
                Bitmap single = android.graphics.BitmapFactory.decodeByteArray(data, 0, data.length);
                return single != null ? new ImageResult(single) : null;
            }
            int w = movie.width(), h = movie.height();
            int count = Math.max(1, Math.min(240, dur / 66)); // ~15 fps
            long maxBytes = 160L * 1024 * 1024;               // keep memory bounded
            while (count > 1 && (long) w * h * 4 * count > maxBytes) count /= 2;
            final List<Bitmap> frames = new ArrayList<>(count);
            for (int i = 0; i < count; i++) {
                movie.setTime((int) ((long) i * dur / count));
                Bitmap bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
                movie.draw(new android.graphics.Canvas(bmp), 0, 0);
                frames.add(bmp);
            }
            if (frames.size() == 1) return new ImageResult(frames.get(0));
            final int[] idx = new int[]{0};
            return new ImageSequenceResult(
                    frames.get(0),
                    new Func<Integer>() { @Override public Integer onInvoke() { return frames.size(); } },
                    () -> idx[0] = 0,
                    () -> idx[0] = (idx[0] + 1) % frames.size(),
                    new Func<Bitmap>() { @Override public Bitmap onInvoke() { return frames.get(idx[0]); } },
                    null
            );
        } catch (Throwable e) {
            return null;
        }
    }

    private static String firstNonEmpty(String... vals) {
        for (String v : vals) {
            if (v != null && !v.trim().isEmpty()) return v.trim();
        }
        return null;
    }
}
