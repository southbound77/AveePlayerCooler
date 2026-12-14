package com.daaw;

import com.daaw.R60;

/* JADX INFO: loaded from: classes4.dex */
public class Q60 implements KFunction0 {
    public final R60 B;
    public final R60.a C;

    public Q60(R60 r60, R60.a aVar) {
        this.B = r60;
        this.C = aVar;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return R60.a.n(this.B, this.C);
    }
}
