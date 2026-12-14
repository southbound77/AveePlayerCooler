package com.daaw;

/* JADX INFO: renamed from: com.daaw.Xr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C2788Xr0 implements KFunction1 {
    public final AP B;

    public C2788Xr0(AP ap) {
        this.B = ap;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return Boolean.valueOf(C2892Yr0.g(this.B, (AP) obj));
    }
}
