package com.daaw;

/* JADX INFO: renamed from: com.daaw.el, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4355el implements KFunction1 {
    public final C4644fl B;

    public C4355el(C4644fl c4644fl) {
        this.B = c4644fl;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return Boolean.valueOf(C4644fl.h(this.B, (InterfaceC3605c30) obj));
    }
}
