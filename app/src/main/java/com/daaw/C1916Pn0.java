package com.daaw;

import java.util.List;

/* JADX INFO: renamed from: com.daaw.Pn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C1916Pn0 implements KFunction0 {
    public final List B;

    public C1916Pn0(List list) {
        this.B = list;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return CapturedType.o(this.B);
    }
}
