package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class US implements KFunction0 {
    public final VS B;

    public US(VS vs) {
        this.B = vs;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return VS.i(this.B);
    }
}
