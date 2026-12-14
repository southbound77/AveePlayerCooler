package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class KA implements KFunction0 {
    public final QA B;

    public KA(QA qa) {
        this.B = qa;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return QA.m1(this.B);
    }
}
