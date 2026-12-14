package com.daaw;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class Z91 implements KLazy, Serializable {
    public KFunction0 B;
    public Object C;

    public Z91(KFunction0 lq) {
        KotlinIntrinsics.g(lq, "initializer");
        this.B = lq;
        this.C = C7282p91.a;
    }

    public boolean a() {
        return this.C != C7282p91.a;
    }

    @Override // com.daaw.KLazy
    public Object getValue() {
        if (this.C == C7282p91.a) {
            KFunction0 lq = this.B;
            KotlinIntrinsics.d(lq);
            this.C = lq.invoke();
            this.B = null;
        }
        return this.C;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
