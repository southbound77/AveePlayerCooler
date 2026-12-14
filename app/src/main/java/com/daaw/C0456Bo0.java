package com.daaw;

import com.daaw.C0560Co0;

/* JADX INFO: renamed from: com.daaw.Bo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C0456Bo0 implements KFunction1 {
    public final C0560Co0 B;

    public C0456Bo0(C0560Co0 c0560Co0) {
        this.B = c0560Co0;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return C0560Co0.c(this.B, (C0560Co0.a) obj);
    }
}
