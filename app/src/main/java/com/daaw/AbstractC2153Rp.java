package com.daaw;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Arrays;

/* JADX INFO: renamed from: com.daaw.Rp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2153Rp {

    /* JADX INFO: renamed from: com.daaw.Rp$a */
    public static final class a extends Lambda implements KFunction2 {
        public final /* synthetic */ C7011oB0[] B;
        public final /* synthetic */ KFunction2 C;
        public final /* synthetic */ int D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7011oB0[] c7011oB0Arr, KFunction2 kFunction2, int i) {
            super(2);
            this.B = c7011oB0Arr;
            this.C = kFunction2;
            this.D = i;
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            C7011oB0[] c7011oB0Arr = this.B;
            AbstractC2153Rp.a((C7011oB0[]) Arrays.copyOf(c7011oB0Arr, c7011oB0Arr.length), this.C, interfaceC5781jp, this.D | 1);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final void a(C7011oB0[] c7011oB0Arr, KFunction2 kFunction2, InterfaceC5781jp interfaceC5781jp, int i) {
        KotlinIntrinsics.g(c7011oB0Arr, DiagnosticsEntry.Histogram.VALUES_KEY);
        KotlinIntrinsics.g(kFunction2, "content");
        InterfaceC5781jp interfaceC5781jpQ = interfaceC5781jp.q(-1390796515);
        interfaceC5781jpQ.x(c7011oB0Arr);
        kFunction2.invoke(interfaceC5781jpQ, Integer.valueOf((i >> 3) & 14));
        interfaceC5781jpQ.D();
        QN0 qn0Z = interfaceC5781jpQ.z();
        if (qn0Z == null) {
            return;
        }
        qn0Z.a(new a(c7011oB0Arr, kFunction2, i));
    }

    public static final AbstractC6453mB0 b(InterfaceC7645qU0 interfaceC7645qU0, KFunction0 lq) {
        KotlinIntrinsics.g(interfaceC7645qU0, "policy");
        KotlinIntrinsics.g(lq, "defaultFactory");
        return new VE(interfaceC7645qU0, lq);
    }

    public static /* synthetic */ AbstractC6453mB0 c(InterfaceC7645qU0 interfaceC7645qU0, KFunction0 lq, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC7645qU0 = AbstractC7923rU0.k();
        }
        return b(interfaceC7645qU0, lq);
    }

    public static final AbstractC6453mB0 d(KFunction0 lq) {
        KotlinIntrinsics.g(lq, "defaultFactory");
        return new XW0(lq);
    }
}
