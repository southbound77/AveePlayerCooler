package com.daaw;

import com.daaw.W0;

/* JADX INFO: loaded from: classes4.dex */
public class V0 implements KFunction0 {
    public final W0.a B;
    public final W0 C;

    public V0(W0.a aVar, W0 w0) {
        this.B = aVar;
        this.C = w0;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return W0.a.i(this.B, this.C);
    }
}
