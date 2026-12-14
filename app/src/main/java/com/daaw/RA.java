package com.daaw;

import com.daaw.QA;

/* JADX INFO: loaded from: classes4.dex */
public class RA implements KFunction0 {
    public final QA B;

    public RA(QA qa) {
        this.B = qa;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return QA.b.L(this.B);
    }
}
