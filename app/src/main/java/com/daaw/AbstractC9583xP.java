package com.daaw;

import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.daaw.xP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9583xP implements IE0, AutoCloseable {
    public final IE0 delegate;

    public AbstractC9583xP(IE0 ie0) {
        this.delegate = (IE0) AbstractC7785qy0.o(ie0, "buf");
    }

    @Override // com.daaw.IE0
    public IE0 E(int i) {
        return this.delegate.E(i);
    }

    @Override // com.daaw.IE0
    public int G() {
        return this.delegate.G();
    }

    @Override // com.daaw.IE0
    public void L0(OutputStream outputStream, int i) {
        this.delegate.L0(outputStream, i);
    }

    @Override // com.daaw.IE0
    public void a1(ByteBuffer byteBuffer) {
        this.delegate.a1(byteBuffer);
    }

    @Override // com.daaw.IE0
    public int b() {
        return this.delegate.b();
    }

    @Override // com.daaw.IE0
    public void i0(byte[] bArr, int i, int i2) {
        this.delegate.i0(bArr, i, i2);
    }

    @Override // com.daaw.IE0
    public boolean markSupported() {
        return this.delegate.markSupported();
    }

    @Override // com.daaw.IE0
    public void p(int i) {
        this.delegate.p(i);
    }

    @Override // com.daaw.IE0
    public void r0() {
        this.delegate.r0();
    }

    @Override // com.daaw.IE0
    public void reset() {
        this.delegate.reset();
    }

    public String toString() {
        return AbstractC6329ll0.b(this).d("delegate", this.delegate).toString();
    }
}
