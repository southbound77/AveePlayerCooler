package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public final class InvokeOnCancel extends AbstractC2751Xi {
    public final KFunction1 B;

    public InvokeOnCancel(KFunction1 nq) {
        this.B = nq;
    }

    @Override // com.daaw.AbstractC2855Yi
    public void a(Throwable th) {
        this.B.invoke(th);
    }

    @Override // com.daaw.KFunction1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return Unit.a;
    }

    public String toString() {
        return "InvokeOnCancel[" + AbstractC8054rw.a(this.B) + '@' + AbstractC8054rw.b(this) + ']';
    }
}
