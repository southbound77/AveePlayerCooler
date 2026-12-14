package com.daaw;

import com.daaw.R60;

/* JADX INFO: loaded from: classes4.dex */
public class M60 implements KFunction0 {
    public final R60 B;

    public M60(R60 r60) {
        this.B = r60;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return R60.a.m(this.B);
    }
}
