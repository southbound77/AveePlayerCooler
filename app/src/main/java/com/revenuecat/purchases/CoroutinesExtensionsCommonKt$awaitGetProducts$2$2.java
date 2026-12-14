package com.revenuecat.purchases;

import com.daaw.Lambda;
import com.daaw.AbstractC4512fJ0;
import com.daaw.AbstractC4801gJ0;
import com.daaw.KotlinIntrinsics;
import com.daaw.Unit;
import com.daaw.KContinuation;
import com.daaw.KFunction1;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/revenuecat/purchases/PurchasesError;", "it", "Lcom/daaw/G91;", "invoke", "(Lcom/revenuecat/purchases/PurchasesError;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CoroutinesExtensionsCommonKt$awaitGetProducts$2$2 extends Lambda implements KFunction1 {
    final /* synthetic */ KContinuation $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesExtensionsCommonKt$awaitGetProducts$2$2(KContinuation kContinuation) {
        super(1);
        this.$continuation = kContinuation;
    }

    @Override // com.daaw.KFunction1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((PurchasesError) obj);
        return Unit.a;
    }

    public final void invoke(PurchasesError purchasesError) {
        KotlinIntrinsics.g(purchasesError, "it");
        KContinuation kContinuation = this.$continuation;
        AbstractC4512fJ0.a aVar = AbstractC4512fJ0.B;
        kContinuation.x(AbstractC4512fJ0.a(AbstractC4801gJ0.a(new PurchasesException(purchasesError))));
    }
}
