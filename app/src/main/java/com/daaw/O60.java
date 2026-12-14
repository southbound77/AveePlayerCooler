package com.daaw;

import com.daaw.R60;

/* JADX INFO: loaded from: classes4.dex */
public class O60 implements KFunction0 {
    public final R60.a B;
    public final R60 C;

    public O60(R60.a aVar, R60 r60) {
        this.B = aVar;
        this.C = r60;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return R60.a.p(this.B, this.C);
    }
}
