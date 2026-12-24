package com.daaw;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/** TEST BRANCH ONLY: draws the visualizer frame by frame (1/60 s of the song each) and saves the pictures. */
public final class P2Step {
    static final int FPS = 60;
    static File dir;
    static short[] pcm;      // stereo, 44100
    static int frame = -1, skip = 0, total = 0;
    static String done = "";

    static float[] beats;
    static float beat(float own) {
        if (frame < 0) return own;
        if (beats == null) {
            beats = new float[0];
            try (java.util.Scanner in = new java.util.Scanner(new File(dir, "p2beat.txt"))) {
                java.util.ArrayList<Float> l = new java.util.ArrayList<>();
                while (in.hasNext()) l.add(Float.parseFloat(in.next()));
                float[] a = new float[l.size()];
                for (int i = 0; i < a.length; i++) a[i] = l.get(i);
                beats = a;
            } catch (Exception e) { android.util.Log.e("P2BEAT", "beats", e); }
        }
        return frame < beats.length ? beats[frame] : own;
    }

    static boolean active() {
        try {
            if (dir == null) {
                if (com.daaw.avee.a.k() == null) return false;
                dir = com.daaw.avee.a.k().getExternalFilesDir(null);
            }
            if (frame < 0) {
                File go = new File(dir, "p2go.txt");
                if (!go.exists()) return false;
                byte[] b = new byte[(int) go.length()];
                try (RandomAccessFile f = new RandomAccessFile(go, "r")) { f.readFully(b); }
                String s = new String(b).trim();
                if (s.equals(done)) return false;
                String[] p = s.split(" ");
                skip = Integer.parseInt(p[1]); total = Integer.parseInt(p[2]);
                if (pcm == null) {
                    File raw = new File(dir, "p2.raw");
                    byte[] a = new byte[(int) raw.length()];
                    try (RandomAccessFile f = new RandomAccessFile(raw, "r")) { f.readFully(a); }
                    pcm = new short[a.length / 2];
                    ByteBuffer.wrap(a).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(pcm);
                }
                done = s; frame = 0;
                android.util.Log.i("P2BEAT", "start " + s + " samples " + pcm.length);
            }
            return true;
        } catch (Exception e) {
            android.util.Log.e("P2BEAT", "cannot start", e);
            return false;
        }
    }

    /** what the queue would give: n frames starting at the playing position */
    static com.daaw.avee.comp.playback.AudioSampleBuffer read(int n, com.daaw.avee.comp.playback.AudioSampleBuffer b) {
        if (b == null) b = new com.daaw.avee.comp.playback.AudioSampleBuffer();
        b.d(44100, 1, n, n);
        int st = (int) ((long) frame * 44100 / FPS);
        short mn = 0, mx = 0; double sq = 0;
        for (int i = 0; i < n; i++) {
            int k = (st + i) * 2;
            short v = k + 1 < pcm.length ? (short) ((pcm[k] + pcm[k + 1]) / 2) : 0;
            b.c[i] = v;
            if (v < mn) mn = v; if (v > mx) mx = v; sq += v * v;
        }
        b.d = mn; b.e = mx; b.g = (float) Math.sqrt(sq / n); b.k = true; b.l = n; b.a = true;
        return b;
    }

    static void drawn() {
        if (frame >= skip && (frame & 1) == 0) {
            int[] v = new int[4];
            GLES20.glGetIntegerv(GLES20.GL_VIEWPORT, v, 0);
            ByteBuffer px = ByteBuffer.allocateDirect(v[2] * v[3] * 4).order(ByteOrder.nativeOrder());
            GLES20.glReadPixels(v[0], v[1], v[2], v[3], GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, px);
            Bitmap b = Bitmap.createBitmap(v[2], v[3], Bitmap.Config.ARGB_8888);
            b.copyPixelsFromBuffer(px);
            android.graphics.Matrix m = new android.graphics.Matrix();
            m.setScale(960f / v[2], -960f / v[2]);
            Bitmap s = Bitmap.createBitmap(b, 0, 0, v[2], v[3], m, true);
            Bitmap o = Bitmap.createBitmap(s.getWidth(), s.getHeight(), Bitmap.Config.ARGB_8888);
            new android.graphics.Canvas(o).drawColor(0xff000000);
            new android.graphics.Canvas(o).drawBitmap(s, 0, 0, null);
            File d = new File(dir, "p2out"); d.mkdirs();
            try (FileOutputStream f = new FileOutputStream(new File(d, String.format(java.util.Locale.US, "f%05d.jpg", frame)))) {
                o.compress(Bitmap.CompressFormat.JPEG, 92, f);
            } catch (Exception e) { android.util.Log.e("P2BEAT", "save", e); }
            b.recycle(); s.recycle(); o.recycle();
        }
        if (++frame >= total) { android.util.Log.i("P2BEAT", "finished"); frame = -1; }
    }
}
