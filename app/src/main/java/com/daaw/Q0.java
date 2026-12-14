package com.daaw;

import com.daaw.W0;

/* JADX INFO: loaded from: classes4.dex */
public class Q0 implements KFunction1 {
    public final W0 B;

    public Q0(W0 w0) {
        this.B = w0;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return W0.C(this.B, (W0.b) obj);
    }
}
