package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class TN0 implements KFunction0 {
    public final UN0 B;
    public final Q80 C;

    public TN0(UN0 un0, Q80 q80) {
        this.B = un0;
        this.C = q80;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return UN0.d(this.B, this.C);
    }
}
