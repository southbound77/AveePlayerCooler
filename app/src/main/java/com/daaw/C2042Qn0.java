package com.daaw;

/* JADX INFO: renamed from: com.daaw.Qn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C2042Qn0 implements KFunction0 {
    public final CapturedType B;
    public final Q80 C;

    public C2042Qn0(CapturedType capturedType, Q80 q80) {
        this.B = capturedType;
        this.C = q80;
    }

    @Override // com.daaw.KFunction0
    public Object invoke() {
        return CapturedType.r(this.B, this.C);
    }
}
