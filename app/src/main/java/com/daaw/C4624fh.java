package com.daaw;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.daaw.fh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4624fh {
    public long a;
    public int b;
    public int c;
    public long d;
    public int e;
    public short[] f = new short[0];

    public C4624fh() {
        f();
        a(0L);
    }

    public void a(long j) {
        this.d = this.a - AbstractC1869Pb1.e(j, this.b);
    }

    public void b(ByteBuffer byteBuffer, long j, int i, int i2, int i3, int i4, byte[][] bArr) {
        byte[] bArr2 = bArr[0];
        this.a = j;
        this.b = i;
        this.c = i2;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        long jA = AbstractC1869Pb1.a(i3, i2, i4);
        int i5 = ((int) jA) * i2;
        this.e = i5;
        short[] sArr = this.f;
        if (sArr.length < i5 || sArr.length > i5 * 2) {
            this.f = new short[i5];
        }
        if (bArr2.length < i3 || bArr2.length > i3 * 2) {
            bArr2 = new byte[i3];
        }
        byteBuffer.get(bArr2, 0, i3);
        if (i3 % i2 != 0) {
            AbstractC0441Bk1.c("tmpBuffDataLength mismatch");
        }
        int i6 = i4 / 8;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i3) {
            i7 += i6;
            try {
                this.f[i8] = (short) (((bArr2[i7 - 1] & 255) << 8) | (bArr2[i7 - 2] & 255));
                i8++;
            } catch (Exception e) {
                String.format("Oh, well: %d, %s", Integer.valueOf(i6), e.getLocalizedMessage());
            }
        }
        byteBuffer.limit(iLimit);
        byteBuffer.position(iPosition);
        a(jA);
        bArr[0] = bArr2;
    }

    public void c(ByteBuffer byteBuffer, long j, int i, int i2, int i3, byte[][] bArr) {
        b(byteBuffer, j, i, i2, byteBuffer.limit() - byteBuffer.position(), i3, bArr);
    }

    /**
     * 1.2.252 code: jadx could not decompile this; rebuilt by hand from the APK bytecode (com.daaw.fh.d).
     * Copies this chunk's samples (from frame {@code srcFrame}) into {@code out} as {@code outCh} channels starting at
     * frame {@code outPos}, tracking min/max in {@code minMax} and the sum of squares in {@code sumSq}.
     */
    public int d(short[] out, int outCh, int outPos, int srcFrame, short[] minMax, float[] sumSq, long[] tsOut) {
        int i = outPos;
        if (this.c == 1) {
            if (outCh == 1) {
                while (this.c * srcFrame < this.e) {
                    int o = i * outCh;
                    if (o >= out.length) {
                        break;
                    }
                    short s = this.f[srcFrame];
                    out[o] = s;
                    if (minMax[0] > s) {
                        minMax[0] = s;
                    }
                    if (minMax[1] < out[o]) {
                        minMax[1] = out[o];
                    }
                    sumSq[0] = sumSq[0] + (out[o] * out[o]);
                    srcFrame++;
                    i++;
                }
            } else if (outCh == 2) {
                while (this.c * srcFrame < this.e) {
                    int o = i * outCh;
                    if (o + 1 >= out.length) {
                        break;
                    }
                    short[] src = this.f;
                    out[o] = src[srcFrame];
                    out[o + 1] = src[srcFrame];
                    if (minMax[0] > out[o]) {
                        minMax[0] = out[o];
                    }
                    if (minMax[1] < out[o]) {
                        minMax[1] = out[o];
                    }
                    sumSq[0] = sumSq[0] + (out[o] * out[o]);
                    srcFrame++;
                    i++;
                }
            } else {
                i = outPos;
            }
        } else if (outCh == 1) {
            while (true) {
                int ch = this.c;
                if ((srcFrame * ch) + 1 >= this.e) {
                    break;
                }
                int o = i * outCh;
                if (o >= out.length) {
                    break;
                }
                short[] src = this.f;
                short s = (short) ((src[srcFrame * ch] + src[(ch * srcFrame) + 1]) / 2);
                out[o] = s;
                if (minMax[0] > s) {
                    minMax[0] = s;
                }
                if (minMax[1] < out[o]) {
                    minMax[1] = out[o];
                }
                sumSq[0] = sumSq[0] + (out[o] * out[o]);
                srcFrame++;
                i++;
            }
        } else if (outCh == 2) {
            while (true) {
                int ch = this.c;
                if ((srcFrame * ch) + 1 >= this.e) {
                    break;
                }
                int o = i * outCh;
                if (o + 1 >= out.length) {
                    break;
                }
                short[] src = this.f;
                out[o] = src[srcFrame * ch];
                out[o + 1] = src[(ch * srcFrame) + 1];
                if (minMax[0] > out[o]) {
                    minMax[0] = out[o];
                }
                if (minMax[1] < out[o]) {
                    minMax[1] = out[o];
                }
                sumSq[0] = sumSq[0] + (out[o] * out[o]);
                srcFrame++;
                i++;
            }
        } else {
            i = outPos;
        }
        tsOut[0] = srcFrame * this.c >= this.e - 1 ? this.a : -1L;
        return i - outPos;
    }

    public boolean e() {
        return this.e < 1;
    }

    public void f() {
        this.b = 1;
        this.c = 1;
        this.e = 0;
        this.a = Long.MIN_VALUE;
        this.d = Long.MIN_VALUE;
    }
}
