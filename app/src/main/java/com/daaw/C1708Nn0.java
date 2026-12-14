package com.daaw;

/* JADX INFO: renamed from: com.daaw.Nn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C1708Nn0 implements KFunction0 {
    public final CapturedType B;

    public C1708Nn0(CapturedType capturedType) {
        this.B = capturedType;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return CapturedType.g(this.B);
    }
}
