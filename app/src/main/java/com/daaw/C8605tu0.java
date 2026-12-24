package com.daaw;

/* JADX INFO: renamed from: com.daaw.tu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C8605tu0 {
    public int a;
    public a[] b = new a[0];
    public int c;

    /* JADX INFO: renamed from: com.daaw.tu0$a */
    // Vizee: same numbers as 1.2.252, less work. 1.2 builds every band's wave here, in each of its (cores - 3) copies of this
    // class and before the song's sample rate is known; each copy then only uses its own share of them. That stopped the
    // picture for up to 1.8 s on a phone. Here a band is built when it is first used, by the thread that uses it.
    private float[] hz = new float[0];
    private int round;

    public static class a {
        public final int c;
        public final double[] k;
        public final double[] l;

        public a(double d, int i) {
            this.c = (int) Math.round(d * ((double) i));
            this.k = new double[this.c];
            this.l = new double[this.c];
            double e = i;
            for (int i2 = 0; i2 < this.c; i2++) {
                double d2 = (((double) i2) / (((double) this.c) / e)) * 6.283185307179586d;
                double dCos = Math.cos(d2);
                double dSin = Math.sin(d2);
                double dSqrt = Math.sqrt((dCos * dCos) + (dSin * dSin));
                this.k[i2] = dCos / dSqrt;
                this.l[i2] = dSin / dSqrt;
            }
        }
    }

    public void a(float[] fArr, int i) {
        this.hz = fArr.clone();
        this.b = new a[fArr.length];
        this.c = this.b.length;
        this.round = Math.round(this.a / 400.0f);
        this.a = i;
    }

    private a band(int i) {
        a aVar = this.b[i];
        if (aVar == null) {
            double d = this.hz[i] < 1.0f ? 0.0d : (double) (((float) this.a) / this.hz[i]);
            aVar = new a(d, Math.max((int) Math.round(((double) this.round) / d), 1));
            this.b[i] = aVar;
        }
        return aVar;
    }

    public void b(double[] dArr, int i, int i2, double[] dArr2, double d, double d2) {
        int length = dArr.length;
        for (; i < i2; i++) {
            a aVar = band(i);
            double f = 0.0d;
            double g = 0.0d;
            int n = 1;
            if (aVar.c > 0) {
                n = length;
                double[] k = aVar.k;
                double[] l = aVar.l;
                int at = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    double v = dArr[i3];
                    f += k[at] * v;
                    g += l[at] * v;
                    if (++at == k.length) {
                        at = 0;
                    }
                }
            }
            f /= n;
            g /= n;
            dArr2[i] = Math.sqrt((f * f) + (g * g)) * 800.0d;
        }
    }
}
