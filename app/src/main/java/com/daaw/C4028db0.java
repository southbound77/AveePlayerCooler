package com.daaw;

/* JADX INFO: renamed from: com.daaw.db0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4028db0 implements KFunction0 {
    public final C4595fb0 B;

    public C4028db0(C4595fb0 c4595fb0) {
        this.B = c4595fb0;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return Boolean.valueOf(C4595fb0.L0(this.B));
    }
}
