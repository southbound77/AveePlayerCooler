package com.daaw;

/* JADX INFO: renamed from: com.daaw.sN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC8173sN {

    /* JADX INFO: renamed from: com.daaw.sN$a */
    public static final class a implements InterfaceC7058oN {
        public final /* synthetic */ Object B;

        public a(Object obj) {
            this.B = obj;
        }

        @Override // com.daaw.InterfaceC7058oN
        public Object a(InterfaceC7337pN interfaceC7337pN, KContinuation kContinuation) {
            Object objC = interfaceC7337pN.c(this.B, kContinuation);
            return objC == I10.c() ? objC : Unit.a;
        }
    }

    public static final InterfaceC7058oN a(KFunction2 kFunction2) {
        return new EM0(kFunction2);
    }

    public static final InterfaceC7058oN b(Object obj) {
        return new a(obj);
    }
}
