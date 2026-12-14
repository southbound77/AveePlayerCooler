package com.daaw;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;

/* JADX INFO: loaded from: classes.dex */
public class FN implements InterfaceC1385Kk0, InterfaceC1696Nk0 {
    public final KFunction1 B;
    public final KFunction1 C;
    public final C6732nB0 D;
    public FN E;

    public FN(KFunction1 nq, KFunction1 nq2, C6732nB0 c6732nB0) {
        KotlinIntrinsics.g(c6732nB0, SubscriberAttributeKt.JSON_NAME_KEY);
        this.B = nq;
        this.C = nq2;
        this.D = c6732nB0;
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ boolean I(KFunction1 nq) {
        return AbstractC1177Ik0.a(this, nq);
    }

    public final boolean c(EN en) {
        KFunction1 nq = this.B;
        if (nq != null && ((Boolean) nq.invoke(en)).booleanValue()) {
            return true;
        }
        FN fn = this.E;
        if (fn != null) {
            return fn.c(en);
        }
        return false;
    }

    public final boolean d(EN en) {
        KotlinIntrinsics.g(en, "event");
        return h(en) || c(en);
    }

    @Override // com.daaw.InterfaceC1385Kk0
    public void e(InterfaceC1904Pk0 interfaceC1904Pk0) {
        KotlinIntrinsics.g(interfaceC1904Pk0, "scope");
        this.E = (FN) interfaceC1904Pk0.a(getKey());
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ Object f(Object obj, KFunction2 kFunction2) {
        return AbstractC1177Ik0.c(this, obj, kFunction2);
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ InterfaceC1073Hk0 g(InterfaceC1073Hk0 interfaceC1073Hk0) {
        return AbstractC0969Gk0.a(this, interfaceC1073Hk0);
    }

    @Override // com.daaw.InterfaceC1696Nk0
    public C6732nB0 getKey() {
        return this.D;
    }

    public final boolean h(EN en) {
        FN fn = this.E;
        if (fn != null && fn.h(en)) {
            return true;
        }
        KFunction1 nq = this.C;
        if (nq != null) {
            return ((Boolean) nq.invoke(en)).booleanValue();
        }
        return false;
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ Object x(Object obj, KFunction2 kFunction2) {
        return AbstractC1177Ik0.b(this, obj, kFunction2);
    }

    @Override // com.daaw.InterfaceC1696Nk0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FN getValue() {
        return this;
    }
}
