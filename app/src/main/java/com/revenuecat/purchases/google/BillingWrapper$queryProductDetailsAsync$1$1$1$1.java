package com.revenuecat.purchases.google;

import com.daaw.Lambda;
import com.daaw.KotlinIntrinsics;
import com.daaw.KFunction1;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/android/billingclient/api/f;", "kotlin.jvm.PlatformType", "it", "", "invoke", "(Lcom/android/billingclient/api/f;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class BillingWrapper$queryProductDetailsAsync$1$1$1$1 extends Lambda implements KFunction1 {
    public static final BillingWrapper$queryProductDetailsAsync$1$1$1$1 INSTANCE = new BillingWrapper$queryProductDetailsAsync$1$1$1$1();

    public BillingWrapper$queryProductDetailsAsync$1$1$1$1() {
        super(1);
    }

    @Override // com.daaw.KFunction1
    public final CharSequence invoke(com.android.billingclient.api.f fVar) {
        String string = fVar.toString();
        KotlinIntrinsics.f(string, "it.toString()");
        return string;
    }
}
