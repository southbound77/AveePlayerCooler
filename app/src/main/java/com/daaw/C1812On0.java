package com.daaw;

import java.util.List;

/* JADX INFO: renamed from: com.daaw.On0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C1812On0 implements KFunction0 {
    public final List B;

    public C1812On0(List list) {
        this.B = list;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return CapturedType.f(this.B);
    }
}
