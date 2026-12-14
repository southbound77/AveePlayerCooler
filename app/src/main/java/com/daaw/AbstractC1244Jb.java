package com.daaw;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1244Jb {
    public final int a;
    public static final int b = ExoUtil.v("ftyp");
    public static final int c = ExoUtil.v("avc1");
    public static final int d = ExoUtil.v("avc3");
    public static final int e = ExoUtil.v("hvc1");
    public static final int f = ExoUtil.v("hev1");
    public static final int g = ExoUtil.v("s263");
    public static final int h = ExoUtil.v("d263");
    public static final int i = ExoUtil.v("mdat");
    public static final int j = ExoUtil.v("mp4a");
    public static final int k = ExoUtil.v(".mp3");
    public static final int l = ExoUtil.v("wave");
    public static final int m = ExoUtil.v("lpcm");
    public static final int n = ExoUtil.v("sowt");
    public static final int o = ExoUtil.v("ac-3");
    public static final int p = ExoUtil.v("dac3");
    public static final int q = ExoUtil.v("ec-3");
    public static final int r = ExoUtil.v("dec3");
    public static final int s = ExoUtil.v("dtsc");
    public static final int t = ExoUtil.v("dtsh");
    public static final int u = ExoUtil.v("dtsl");
    public static final int v = ExoUtil.v("dtse");
    public static final int w = ExoUtil.v("ddts");
    public static final int x = ExoUtil.v("tfdt");
    public static final int y = ExoUtil.v("tfhd");
    public static final int z = ExoUtil.v("trex");
    public static final int A = ExoUtil.v("trun");
    public static final int B = ExoUtil.v("sidx");
    public static final int C = ExoUtil.v("moov");
    public static final int D = ExoUtil.v("mvhd");
    public static final int E = ExoUtil.v("trak");
    public static final int F = ExoUtil.v("mdia");
    public static final int G = ExoUtil.v("minf");
    public static final int H = ExoUtil.v("stbl");
    public static final int I = ExoUtil.v("avcC");
    public static final int J = ExoUtil.v("hvcC");
    public static final int K = ExoUtil.v("esds");
    public static final int L = ExoUtil.v("moof");
    public static final int M = ExoUtil.v("traf");
    public static final int N = ExoUtil.v("mvex");
    public static final int O = ExoUtil.v("mehd");
    public static final int P = ExoUtil.v("tkhd");
    public static final int Q = ExoUtil.v("edts");
    public static final int R = ExoUtil.v("elst");
    public static final int S = ExoUtil.v("mdhd");
    public static final int T = ExoUtil.v("hdlr");
    public static final int U = ExoUtil.v("stsd");
    public static final int V = ExoUtil.v("pssh");
    public static final int W = ExoUtil.v("sinf");
    public static final int X = ExoUtil.v("schm");
    public static final int Y = ExoUtil.v("schi");
    public static final int Z = ExoUtil.v("tenc");
    public static final int a0 = ExoUtil.v("encv");
    public static final int b0 = ExoUtil.v("enca");
    public static final int c0 = ExoUtil.v("frma");
    public static final int d0 = ExoUtil.v("saiz");
    public static final int e0 = ExoUtil.v("saio");
    public static final int f0 = ExoUtil.v("sbgp");
    public static final int g0 = ExoUtil.v("sgpd");
    public static final int h0 = ExoUtil.v("uuid");
    public static final int i0 = ExoUtil.v("senc");
    public static final int j0 = ExoUtil.v("pasp");
    public static final int k0 = ExoUtil.v("TTML");
    public static final int l0 = ExoUtil.v("vmhd");
    public static final int m0 = ExoUtil.v("mp4v");
    public static final int n0 = ExoUtil.v("stts");
    public static final int o0 = ExoUtil.v("stss");
    public static final int p0 = ExoUtil.v("ctts");
    public static final int q0 = ExoUtil.v("stsc");
    public static final int r0 = ExoUtil.v("stsz");
    public static final int s0 = ExoUtil.v("stz2");
    public static final int t0 = ExoUtil.v("stco");
    public static final int u0 = ExoUtil.v("co64");
    public static final int v0 = ExoUtil.v("tx3g");
    public static final int w0 = ExoUtil.v("wvtt");
    public static final int x0 = ExoUtil.v("stpp");
    public static final int y0 = ExoUtil.v("c608");
    public static final int z0 = ExoUtil.v("samr");
    public static final int A0 = ExoUtil.v("sawb");
    public static final int B0 = ExoUtil.v("udta");
    public static final int C0 = ExoUtil.v("meta");
    public static final int D0 = ExoUtil.v("ilst");
    public static final int E0 = ExoUtil.v("mean");
    public static final int F0 = ExoUtil.v("name");
    public static final int G0 = ExoUtil.v("data");
    public static final int H0 = ExoUtil.v("emsg");
    public static final int I0 = ExoUtil.v("st3d");
    public static final int J0 = ExoUtil.v("sv3d");
    public static final int K0 = ExoUtil.v("proj");
    public static final int L0 = ExoUtil.v("vp08");
    public static final int M0 = ExoUtil.v("vp09");
    public static final int N0 = ExoUtil.v("vpcC");
    public static final int O0 = ExoUtil.v("camm");
    public static final int P0 = ExoUtil.v("alac");

    /* JADX INFO: renamed from: com.daaw.Jb$a */
    public static final class a extends AbstractC1244Jb {
        public final long Q0;
        public final List R0;
        public final List S0;

        public a(int i, long j) {
            super(i);
            this.Q0 = j;
            this.R0 = new ArrayList();
            this.S0 = new ArrayList();
        }

        public void d(a aVar) {
            this.S0.add(aVar);
        }

        public void e(b bVar) {
            this.R0.add(bVar);
        }

        public a f(int i) {
            int size = this.S0.size();
            for (int i2 = 0; i2 < size; i2++) {
                a aVar = (a) this.S0.get(i2);
                if (aVar.a == i) {
                    return aVar;
                }
            }
            return null;
        }

        public b g(int i) {
            int size = this.R0.size();
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = (b) this.R0.get(i2);
                if (bVar.a == i) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // com.daaw.AbstractC1244Jb
        public String toString() {
            return AbstractC1244Jb.a(this.a) + " leaves: " + Arrays.toString(this.R0.toArray()) + " containers: " + Arrays.toString(this.S0.toArray());
        }
    }

    /* JADX INFO: renamed from: com.daaw.Jb$b */
    public static final class b extends AbstractC1244Jb {
        public final C2584Vs0 Q0;

        public b(int i, C2584Vs0 c2584Vs0) {
            super(i);
            this.Q0 = c2584Vs0;
        }
    }

    public AbstractC1244Jb(int i2) {
        this.a = i2;
    }

    public static String a(int i2) {
        return "" + ((char) ((i2 >> 24) & 255)) + ((char) ((i2 >> 16) & 255)) + ((char) ((i2 >> 8) & 255)) + ((char) (i2 & 255));
    }

    public static int b(int i2) {
        return i2 & 16777215;
    }

    public static int c(int i2) {
        return (i2 >> 24) & 255;
    }

    public String toString() {
        return a(this.a);
    }
}
