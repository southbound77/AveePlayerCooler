package com.daaw;

import com.daaw.QA;

/* JADX INFO: loaded from: classes4.dex */
public class TA implements KFunction0 {
    public final QA.c B;

    public TA(QA.c cVar) {
        this.B = cVar;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return QA.c.h(this.B);
    }
}
