package com.daaw;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;

/* JADX INFO: renamed from: com.daaw.oP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7067oP0 {

    /* JADX INFO: renamed from: com.daaw.oP0$a */
    public static final class a extends Lambda implements KFunction0 {
        public static final a B = new a();

        public a() {
            super(0);
        }

        @Override // com.daaw.KFunction0
        public final Object invoke() {
            return null;
        }
    }

    public static final Object a(C6788nP0 c6788nP0, SemanticsPropertyKey semanticsPropertyKey) {
        KotlinIntrinsics.g(c6788nP0, "<this>");
        KotlinIntrinsics.g(semanticsPropertyKey, SubscriberAttributeKt.JSON_NAME_KEY);
        return c6788nP0.y(semanticsPropertyKey, a.B);
    }
}
