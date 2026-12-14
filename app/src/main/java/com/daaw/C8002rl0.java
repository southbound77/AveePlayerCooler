package com.daaw;

import com.daaw.InterfaceC4684ft;
import com.daaw.InterfaceC7724ql0;

/* JADX INFO: renamed from: com.daaw.rl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8002rl0 implements InterfaceC7724ql0 {
    public final InterfaceC8007rm0 B = AbstractC9046vU0.d(Float.valueOf(1.0f), null, 2, null);

    @Override // com.daaw.InterfaceC4684ft
    public InterfaceC4684ft Q0(InterfaceC4684ft.c cVar) {
        return InterfaceC7724ql0.a.c(this, cVar);
    }

    @Override // com.daaw.InterfaceC4684ft
    public InterfaceC4684ft U(InterfaceC4684ft interfaceC4684ft) {
        return InterfaceC7724ql0.a.d(this, interfaceC4684ft);
    }

    @Override // com.daaw.InterfaceC4684ft.b, com.daaw.InterfaceC4684ft
    public InterfaceC4684ft.b a(InterfaceC4684ft.c cVar) {
        return InterfaceC7724ql0.a.b(this, cVar);
    }

    public void b(float f) {
        this.B.setValue(Float.valueOf(f));
    }

    @Override // com.daaw.InterfaceC4684ft
    public Object c1(Object obj, KFunction2 kFunction2) {
        return InterfaceC7724ql0.a.a(this, obj, kFunction2);
    }

    @Override // com.daaw.InterfaceC4684ft.b
    public /* synthetic */ InterfaceC4684ft.c getKey() {
        return AbstractC7445pl0.a(this);
    }
}
