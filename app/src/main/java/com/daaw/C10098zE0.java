package com.daaw;

/* JADX INFO: renamed from: com.daaw.zE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C10098zE0 implements KFunction1 {
    public final InterfaceC4923gl B;
    public final AE0 C;
    public final YS0 D;
    public final B30 E;

    public C10098zE0(InterfaceC4923gl interfaceC4923gl, AE0 ae0, YS0 ys0, B30 b30) {
        this.B = interfaceC4923gl;
        this.C = ae0;
        this.D = ys0;
        this.E = b30;
    }

    @Override // com.daaw.KFunction1
    public Object invoke(Object obj) {
        return AE0.k(this.B, this.C, this.D, this.E, (Q80) obj);
    }
}
