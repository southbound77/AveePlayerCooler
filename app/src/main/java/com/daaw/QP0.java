package com.daaw;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class QP0 {

    public static final class a implements KP0 {
        public final /* synthetic */ KFunction2 a;

        public a(KFunction2 kFunction2) {
            this.a = kFunction2;
        }

        @Override // com.daaw.KP0
        public Iterator iterator() {
            return QP0.a(this.a);
        }
    }

    public static final Iterator a(KFunction2 kFunction2) {
        KotlinIntrinsics.g(kFunction2, "block");
        MP0 mp0 = new MP0();
        mp0.h(H10.a(kFunction2, mp0, mp0));
        return mp0;
    }

    public static KP0 b(KFunction2 kFunction2) {
        KotlinIntrinsics.g(kFunction2, "block");
        return new a(kFunction2);
    }
}
