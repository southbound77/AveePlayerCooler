package com.daaw;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.daaw.Dt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0693Dt0 {
    public static int p = 5236;
    public String h;
    public long i;
    public ByteBuffer a = ByteBuffer.allocate(20000);
    public final Object b = new Object();
    public int c = -1;
    public long d = -1;
    public int l = 0;
    public C4624fh n = new C4624fh();
    public byte[][] o = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 1, 0);
    public int j = 44100;
    public int k = 2;
    public int e = 0;
    public C6744nE0 f = null;
    public int g = 0;
    public long m = 0;

    public C0693Dt0(String str, long j) {
        this.h = str;
        this.i = j;
    }

    public final void a(int i, int i2, int i3) {
        this.j = i;
        this.k = i2;
        this.e = AbstractC1869Pb1.b(this.i, i2, i3, i);
        int i4 = 0;
        this.g = 0;
        C6744nE0 c6744nE0 = this.f;
        if (c6744nE0 != null) {
            c6744nE0.a();
        }
        do {
            C6744nE0 c6744nE0B = C6744nE0.b(this.h + i4, this.e + 5120);
            this.f = c6744nE0B;
            i4++;
            if (c6744nE0B != null) {
                break;
            }
        } while (i4 < 3);
        this.m = 0L;
    }

    public void b() {
        C6744nE0 c6744nE0 = this.f;
        if (c6744nE0 != null) {
            c6744nE0.a();
        }
        this.f = null;
    }

    /** 1.2.252 code: jadx could not decompile this; rebuilt by hand from the APK bytecode (com.daaw.Dt0.c). */
    public com.daaw.avee.comp.playback.AudioSampleBuffer c(long positionUs, com.daaw.avee.comp.playback.AudioSampleBuffer.h request, com.daaw.avee.comp.playback.AudioSampleBuffer out, int bits) {
        out.k = false;
        out.m = positionUs;
        out.o = 0L;
        out.p = Long.MAX_VALUE;
        out.q = Long.MIN_VALUE;
        if (this.f == null) {
            return out;
        }
        out.d(this.j, request.a, request.d, AbstractC1869Pb1.c(request.c, this.j));
        long fromUs = request.b * 1000 + positionUs;
        int start = AbstractC1869Pb1.b(fromUs, this.k, bits, this.j);
        int size = AbstractC1869Pb1.d(out.b(), this.k, bits);
        int step = AbstractC1869Pb1.d(out.c(), this.k, bits);
        long delta = start - this.l;
        if (Math.abs(delta) < bits) {
            start = this.l;
        } else if (delta != 0) {
            AbstractC0441Bk1.c("! readPosDelta: " + delta);
        }
        this.l = step + start;
        int end = start + size;
        int tillEnd = this.e - end;
        int past = Math.max(0, end - this.e);
        size = Math.max(0, size - past);
        boolean silence = false;
        if (start + size > this.g - 10) {
            silence = tillEnd <= p;
            if (!silence) {
                return out;
            }
        }
        synchronized (this.b) {
            if (this.f == null) {
                return out;
            }
            ByteBuffer buf;
            if (silence) {
                this.a.position(0);
                buf = this.a;
            } else {
                buf = this.f.c(start);
            }
            if (size > buf.remaining()) {
                AbstractC0441Bk1.c("readSizeInBytes [" + size + "] > buf.remainingInBytes [" + buf.remaining() + "]");
                size = buf.remaining();
            }
            this.n.b(buf, 0L, this.j, this.k, size, bits, this.o);
        }
        short[] minMax = new short[2];
        float[] sumSq = new float[1];
        int got = this.n.d(out.c, out.b, 0, 0, minMax, sumSq, new long[1]);
        out.k = past + got >= out.b();
        out.l = got;
        out.n = AbstractC1869Pb1.e(got, out.f) + fromUs;
        out.d = minMax[0];
        out.e = minMax[1];
        out.g = (float) Math.sqrt((1.0f / out.b()) * sumSq[0]);
        out.a = true;
        return out;
    }

    public void d() {
        synchronized (this.b) {
            this.g = 0;
            this.m = 0L;
        }
    }

    public void e(ByteBuffer byteBuffer, long j, int i, int i2, int i3, int i4) {
        int i5;
        long jMax = Math.max(0L, j);
        if (this.c == i && this.d == jMax) {
            return;
        }
        this.d = jMax;
        this.c = i;
        if (this.f != null && this.j == i2 && this.k == i3) {
            i5 = i4;
        } else {
            AbstractC0441Bk1.c("createRaf");
            synchronized (this.b) {
                i5 = i4;
                a(i2, i3, i5);
            }
        }
        if (this.f == null) {
            return;
        }
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        int iB = AbstractC1869Pb1.b(jMax, this.k, i5, this.j) - iLimit;
        if (iB < 0) {
            AbstractC0441Bk1.c("startByte: " + iB + "; TimeUs: " + jMax);
        }
        if (iB < 0) {
            iB = 0;
        }
        int iPosition = byteBuffer.position();
        int iLimit2 = byteBuffer.limit();
        int iB2 = AbstractC1869Pb1.b(500000L, this.k, i4, this.j);
        synchronized (this.b) {
            try {
                if (this.f != null) {
                    long j2 = iB - this.g;
                    if (Math.abs(j2) < iB2) {
                        iB = this.g;
                    } else if (j2 != 0) {
                        AbstractC0441Bk1.c("newDataFillDelta: " + j2);
                    }
                    // Vizee: a song that is longer than its file says; 1.2 would run past the end of its store here
                    if (iB + iLimit > this.e + 5120) {
                        return;
                    }
                    this.g = iLimit + iB;
                    this.f.d(iB, byteBuffer);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        byteBuffer.limit(iLimit2);
        byteBuffer.position(iPosition);
    }
}
