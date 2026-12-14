package com.daaw;

import com.daaw.AbstractC8071s0;

/* JADX INFO: renamed from: com.daaw.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C7792r0 implements KFunction1 {
    public final AbstractC8071s0 B;
    public final InterfaceC9515x81 C;

    public C7792r0(AbstractC8071s0 abstractC8071s0, InterfaceC9515x81 interfaceC9515x81) {
        this.B = abstractC8071s0;
        this.C = interfaceC9515x81;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return AbstractC8071s0.I(this.B, this.C, (AbstractC8071s0.a) obj);
    }
}
