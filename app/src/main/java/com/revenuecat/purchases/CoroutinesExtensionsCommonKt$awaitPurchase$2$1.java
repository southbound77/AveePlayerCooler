package com.revenuecat.purchases;

import com.daaw.Lambda;
import com.daaw.AbstractC4512fJ0;
import com.daaw.KotlinIntrinsics;
import com.daaw.Unit;
import com.daaw.KContinuation;
import com.daaw.KFunction2;
import com.revenuecat.purchases.models.StoreTransaction;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/revenuecat/purchases/models/StoreTransaction;", "storeTransaction", "Lcom/revenuecat/purchases/CustomerInfo;", "customerInfo", "Lcom/daaw/G91;", "invoke", "(Lcom/revenuecat/purchases/models/StoreTransaction;Lcom/revenuecat/purchases/CustomerInfo;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CoroutinesExtensionsCommonKt$awaitPurchase$2$1 extends Lambda implements KFunction2 {
    final /* synthetic */ KContinuation $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesExtensionsCommonKt$awaitPurchase$2$1(KContinuation kContinuation) {
        super(2);
        this.$continuation = kContinuation;
    }

    @Override // com.daaw.KFunction2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((StoreTransaction) obj, (CustomerInfo) obj2);
        return Unit.a;
    }

    public final void invoke(StoreTransaction storeTransaction, CustomerInfo customerInfo) {
        KotlinIntrinsics.g(storeTransaction, "storeTransaction");
        KotlinIntrinsics.g(customerInfo, "customerInfo");
        KContinuation kContinuation = this.$continuation;
        AbstractC4512fJ0.a aVar = AbstractC4512fJ0.B;
        kContinuation.x(AbstractC4512fJ0.a(new PurchaseResult(storeTransaction, customerInfo)));
    }
}
