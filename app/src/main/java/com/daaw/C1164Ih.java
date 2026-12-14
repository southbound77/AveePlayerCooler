package com.daaw;

/* JADX INFO: renamed from: com.daaw.Ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C1164Ih implements KFunction1 {
    public final IS0 B;

    public C1164Ih(IS0 is0) {
        this.B = is0;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return Boolean.valueOf(C1268Jh.l(this.B, (InterfaceC1583Mi) obj));
    }
}
