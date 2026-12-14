package com.daaw;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class J7 implements KFunction0 {
    public final Map B;

    public J7(Map map) {
        this.B = map;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return Integer.valueOf(N7.j(this.B));
    }
}
