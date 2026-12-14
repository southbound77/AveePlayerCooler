package com.daaw;

import com.daaw.QA;

/* JADX INFO: loaded from: classes4.dex */
public class UA implements KFunction0 {
    public final QA B;
    public final AA0 C;

    public UA(QA qa, AA0 aa0) {
        this.B = qa;
        this.C = aa0;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return QA.c.g(this.B, this.C);
    }
}
