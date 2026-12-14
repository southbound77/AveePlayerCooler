package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class H71 implements KFunction0 {
    public final K71 B;
    public final KA0 C;

    public H71(K71 k71, KA0 ka0) {
        this.B = k71;
        this.C = ka0;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return K71.r(this.B, this.C);
    }
}
