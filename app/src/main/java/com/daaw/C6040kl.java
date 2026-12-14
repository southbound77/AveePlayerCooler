package com.daaw;

import com.daaw.C6328ll;

/* JADX INFO: renamed from: com.daaw.kl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C6040kl implements KFunction1 {
    public final C6328ll B;

    public C6040kl(C6328ll c6328ll) {
        this.B = c6328ll;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return C6328ll.c(this.B, (C6328ll.a) obj);
    }
}
