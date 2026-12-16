package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public class LS0 implements SampleView {
    public short a;
    public int b;

    public LS0(short s, int i) {
        this.a = s;
        this.b = i;
    }

    @Override // com.daaw.SampleView
    public short get(int i) {
        return this.a;
    }

    @Override // com.daaw.SampleView
    public int size() {
        return this.b;
    }
}
