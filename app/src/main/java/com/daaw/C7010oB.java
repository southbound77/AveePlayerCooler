package com.daaw;

import com.daaw.AbstractC3922dB;

/* JADX INFO: renamed from: com.daaw.oB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C7010oB implements KFunction1 {
    public final AbstractC3922dB.c B;

    public C7010oB(AbstractC3922dB.c cVar) {
        this.B = cVar;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return AbstractC3922dB.c.q(this.B, (C2352Tm0) obj);
    }
}
