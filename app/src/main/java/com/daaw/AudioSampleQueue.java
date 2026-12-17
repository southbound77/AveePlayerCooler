package com.daaw;

import com.daaw.avee.comp.playback.AudioSampleBuffer;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.daaw.bJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class AudioSampleQueue {
    public boolean a;
    public long b = 0;
    public Lock c = new ReentrantLock();
    public LinkedList d = new LinkedList();
    public volatile int e = 0;
    public boolean f = true;
    public int g = -1;
    public long h = -1;
    public long i = 0;
    public byte[][] j = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 1, 0);

    public final C4624fh a(int i, long j, long[] jArr, C4624fh c4624fh) {
        long j2 = Long.MAX_VALUE;
        C4624fh c4624fh2 = null;
        for (C4624fh c4624fh3 : (Iterable<C4624fh>) (Iterable) this.d) {
            if (c4624fh != c4624fh3 && !c4624fh3.e()) {
                long j3 = j - c4624fh3.d;
                if (j3 >= -1 && j <= c4624fh3.a && j2 > j3) {
                    c4624fh2 = c4624fh3;
                    j2 = j3;
                }
            }
        }
        if (j2 < 0) {
            j2 = 0;
        }
        jArr[0] = j2;
        return c4624fh2;
    }

    /** 1.2.252 code: jadx output for this method was unusable; rebuilt by hand from the APK bytecode (com.daaw.bJ.b). */
    public com.daaw.avee.comp.playback.AudioSampleBuffer b(long j, AudioSampleBuffer.h hVar, com.daaw.avee.comp.playback.AudioSampleBuffer aVar, boolean z) {
        long j2 = j + ((long) (hVar.b * 1000));
        if (!this.a) {
            aVar.a = false;
            return aVar;
        }
        aVar.k = false;
        aVar.m = j2;
        aVar.o = this.b;
        aVar.p = Long.MAX_VALUE;
        aVar.q = Long.MIN_VALUE;
        long[] jArr = new long[1];
        long[] jArr2 = new long[1];
        short[] sArr = new short[2];
        float[] fArr = {0.0f};
        try {
            boolean zTryLock;
            try {
                zTryLock = this.c.tryLock(500L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                zTryLock = false;
            }
            if (zTryLock) {
                try {
                    if (z) {
                        f();
                    } else {
                        C4624fh c4624fhA = a(0, j2, jArr, null);
                        if (c4624fhA != null) {
                            int i = c4624fhA.b;
                            aVar.d(i, hVar.a, hVar.d, AbstractC1869Pb1.c(hVar.c, i));
                        }
                        sArr[0] = aVar.d;
                        sArr[1] = aVar.e;
                        int i2 = 0;
                        int iD = 0;
                        while (c4624fhA != null) {
                            int iC = AbstractC1869Pb1.c(jArr[0], c4624fhA.b);
                            if (i2 > 0 && iC != 0) {
                                AbstractC0441Bk1.c("t[" + i2 + "]; startFrameOffsetBuffer != 0; totalSamplesGot: " + iD + " startFrameOffsetBuffer: " + iC + " startOffsetTime: " + jArr[0]);
                            }
                            int iD2 = c4624fhA.d(aVar.c, aVar.b, iD, iC, sArr, fArr, jArr2);
                            iD += iD2;
                            if (iD >= aVar.b()) {
                                this.i = c4624fhA.d + AbstractC1869Pb1.e(iC + iD2, c4624fhA.b);
                                aVar.k = true;
                                break;
                            }
                            AbstractC6278lb.i(jArr2[0] != -1);
                            i2++;
                            if (i2 >= 9) {
                                break;
                            }
                            c4624fhA = a(i2, jArr2[0], jArr, c4624fhA);
                        }
                        if (iD >= aVar.b()) {
                            aVar.k = true;
                        } else if (aVar.b() > 2) {
                            AbstractC0441Bk1.c("totalSamplesGot: " + iD + " need: " + aVar.b());
                        }
                        aVar.l = iD;
                        aVar.n = j2 + AbstractC1869Pb1.e(iD, aVar.f);
                    }
                } finally {
                    this.c.unlock();
                }
            }
        } catch (Exception e) {
            AbstractC0441Bk1.c("Exception: " + e.getMessage());
        }
        aVar.d = sArr[0];
        aVar.e = sArr[1];
        aVar.g = (float) Math.sqrt((1.0f / aVar.b()) * fArr[0]);
        aVar.a = true;
        return aVar;
    }

    public void c() {
        this.e = 1;
    }

    public void d(ByteBuffer byteBuffer, long j, int i, int i2, int i3, int i4) {
        boolean zTryLock;
        long jMax = Math.max(0L, j);
        if (i > 0 && this.g == i && this.h == jMax) {
            return;
        }
        this.h = jMax;
        this.g = i;
        this.b = jMax;
        try {
            zTryLock = this.c.tryLock(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            zTryLock = false;
        }
        if (!zTryLock) {
            AbstractC0441Bk1.c("thread lock timeout 1");
            return;
        }
        try {
            if (this.e > 0) {
                f();
                this.e = 0;
            }
            C4624fh c4624fh = (this.d.size() <= 0 || this.d.size() < 300) ? null : (C4624fh) this.d.removeFirst();
            if (c4624fh == null) {
                c4624fh = new C4624fh();
            }
            c4624fh.c(byteBuffer, jMax, i2, i3, i4, this.j);
            this.d.addLast(c4624fh);
            this.a = true;
        } catch (Exception e) {
            AbstractC0441Bk1.c("Exception: " + e.getMessage());
            e.printStackTrace();
        } finally {
            this.c.unlock();
        }
    }

    public final void f() {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((C4624fh) it.next()).f();
        }
    }

    public void e() {
    }
}
