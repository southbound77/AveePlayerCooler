package com.daaw;

import com.daaw.QA;

/* JADX INFO: loaded from: classes4.dex */
public class PA implements KFunction0 {
    public final QA.a B;

    public PA(QA.a aVar) {
        this.B = aVar;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return QA.a.J(this.B);
    }
}
