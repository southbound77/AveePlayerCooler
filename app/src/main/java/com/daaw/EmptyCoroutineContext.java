package com.daaw;

import com.daaw.InterfaceC4684ft;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.io.Serializable;

/* JADX INFO: renamed from: com.daaw.kG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class EmptyCoroutineContext implements InterfaceC4684ft, Serializable {
    public static final EmptyCoroutineContext B = new EmptyCoroutineContext();

    @Override // com.daaw.InterfaceC4684ft
    public InterfaceC4684ft Q0(InterfaceC4684ft.c cVar) {
        KotlinIntrinsics.g(cVar, SubscriberAttributeKt.JSON_NAME_KEY);
        return this;
    }

    @Override // com.daaw.InterfaceC4684ft
    public InterfaceC4684ft U(InterfaceC4684ft interfaceC4684ft) {
        KotlinIntrinsics.g(interfaceC4684ft, "context");
        return interfaceC4684ft;
    }

    @Override // com.daaw.InterfaceC4684ft
    public InterfaceC4684ft.b a(InterfaceC4684ft.c cVar) {
        KotlinIntrinsics.g(cVar, SubscriberAttributeKt.JSON_NAME_KEY);
        return null;
    }

    @Override // com.daaw.InterfaceC4684ft
    public Object c1(Object obj, KFunction2 kFunction2) {
        KotlinIntrinsics.g(kFunction2, "operation");
        return obj;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
