package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class HA implements KFunction0 {
    public final QA B;

    public HA(QA qa) {
        this.B = qa;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return QA.l1(this.B);
    }
}
