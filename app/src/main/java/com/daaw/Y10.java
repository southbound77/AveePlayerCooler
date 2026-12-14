package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public final class Y10 extends AbstractC3610c40 {
    public final KFunction1 F;

    public Y10(KFunction1 nq) {
        this.F = nq;
    }

    @Override // com.daaw.KFunction1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        w((Throwable) obj);
        return Unit.a;
    }

    @Override // com.daaw.AbstractC2251Sn
    public void w(Throwable th) {
        this.F.invoke(th);
    }
}
