package com.revenuecat.purchases;

import com.daaw.Lambda;
import com.daaw.AbstractC4512fJ0;
import com.daaw.KotlinIntrinsics;
import com.daaw.Unit;
import com.daaw.KContinuation;
import com.daaw.KFunction1;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/revenuecat/purchases/CustomerInfo;", "it", "Lcom/daaw/G91;", "invoke", "(Lcom/revenuecat/purchases/CustomerInfo;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CoroutinesExtensionsCommonKt$awaitRestore$2$2 extends Lambda implements KFunction1 {
    final /* synthetic */ KContinuation $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesExtensionsCommonKt$awaitRestore$2$2(KContinuation kContinuation) {
        super(1);
        this.$continuation = kContinuation;
    }

    @Override // com.daaw.KFunction1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((CustomerInfo) obj);
        return Unit.a;
    }

    public final void invoke(CustomerInfo customerInfo) {
        KotlinIntrinsics.g(customerInfo, "it");
        this.$continuation.x(AbstractC4512fJ0.a(customerInfo));
    }
}
