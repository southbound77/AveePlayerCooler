package com.daaw;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class O81 extends C4027db {
    public final I80 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O81(List list, I80 i80) {
        super(list, new N81(i80));
        KotlinIntrinsics.g(list, "value");
        KotlinIntrinsics.g(i80, "type");
        this.c = i80;
    }

    public static final I80 c(I80 i80, InterfaceC2968Zk0 interfaceC2968Zk0) {
        KotlinIntrinsics.g(i80, "$type");
        KotlinIntrinsics.g(interfaceC2968Zk0, "it");
        return i80;
    }

    public final I80 e() {
        return this.c;
    }
}
