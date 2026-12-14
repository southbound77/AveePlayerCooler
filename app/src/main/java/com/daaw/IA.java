package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class IA implements KFunction0 {
    public final QA B;

    public IA(QA qa) {
        this.B = qa;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return QA.c1(this.B);
    }
}
