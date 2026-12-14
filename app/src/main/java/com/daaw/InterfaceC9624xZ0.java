package com.daaw;

import java.util.Collection;

/* JADX INFO: renamed from: com.daaw.xZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC9624xZ0 {

    /* JADX INFO: renamed from: com.daaw.xZ0$a */
    public static final class a implements InterfaceC9624xZ0 {
        public static final a a = new a();

        @Override // com.daaw.InterfaceC9624xZ0
        public Collection a(C71 c71, Collection collection, KFunction1 nq, KFunction1 nq2) {
            KotlinIntrinsics.g(c71, "currentTypeConstructor");
            KotlinIntrinsics.g(collection, "superTypes");
            KotlinIntrinsics.g(nq, "neighbors");
            KotlinIntrinsics.g(nq2, "reportLoop");
            return collection;
        }
    }

    Collection a(C71 c71, Collection collection, KFunction1 nq, KFunction1 nq2);
}
