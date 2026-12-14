package com.daaw;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;

/* JADX INFO: renamed from: com.daaw.Oq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class OpaqueKey {
    public final String a;

    public OpaqueKey(String str) {
        KotlinIntrinsics.g(str, SubscriberAttributeKt.JSON_NAME_KEY);
        this.a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OpaqueKey) && KotlinIntrinsics.c(this.a, ((OpaqueKey) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "OpaqueKey(key=" + this.a + ')';
    }
}
