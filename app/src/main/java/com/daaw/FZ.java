package com.daaw;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class FZ implements KLazy, Serializable {
    public final Object B;

    public FZ(Object obj) {
        this.B = obj;
    }

    @Override // com.daaw.KLazy
    public Object getValue() {
        return this.B;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
