package com.daaw;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class T71 implements KFunction0 {
    public final Set B;

    public T71(Set set) {
        this.B = set;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return U71.f(this.B);
    }
}
