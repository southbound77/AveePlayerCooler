package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public final class BC extends AbstractC3610c40 {
    public final InterfaceC9531xC F;

    public BC(InterfaceC9531xC interfaceC9531xC) {
        this.F = interfaceC9531xC;
    }

    @Override // com.daaw.KFunction1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        w((Throwable) obj);
        return Unit.a;
    }

    @Override // com.daaw.AbstractC2251Sn
    public void w(Throwable th) {
        this.F.a();
    }
}
