package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public class M40 implements KFunction1 {
    public final T40 B;

    public M40(T40 t40) {
        this.B = t40;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return T40.s(this.B, (C0576Cs0) obj);
    }
}
