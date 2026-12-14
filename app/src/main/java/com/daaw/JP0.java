package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public final class JP0 implements InterfaceC7337pN {
    public final HP0 B;

    public JP0(HP0 hp0) {
        this.B = hp0;
    }

    @Override // com.daaw.InterfaceC7337pN
    public Object c(Object obj, KContinuation kContinuation) {
        Object objE = this.B.e(obj, kContinuation);
        return objE == I10.c() ? objE : Unit.a;
    }
}
