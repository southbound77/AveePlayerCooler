package com.daaw;

/* JADX INFO: renamed from: com.daaw.oh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7146oh0 {

    /* JADX INFO: renamed from: com.daaw.oh0$a */
    public static final class a extends Lambda implements KFunction2 {
        public final /* synthetic */ KFunction2 B;
        public final /* synthetic */ int C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KFunction2 kFunction2, int i) {
            super(2);
            this.B = kFunction2;
            this.C = i;
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            AbstractC7146oh0.a(this.B, interfaceC5781jp, this.C | 1);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final void a(KFunction2 kFunction2, InterfaceC5781jp interfaceC5781jp, int i) {
        int i2;
        KotlinIntrinsics.g(kFunction2, "content");
        InterfaceC5781jp interfaceC5781jpQ = interfaceC5781jp.q(-1322912246);
        if ((i & 14) == 0) {
            i2 = (interfaceC5781jpQ.P(kFunction2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && interfaceC5781jpQ.t()) {
            interfaceC5781jpQ.B();
        } else {
            if (AbstractC6348lp.O()) {
                AbstractC6348lp.Z(-1322912246, i2, -1, "androidx.compose.material.PlatformMaterialTheme (MaterialTheme.android.kt:21)");
            }
            kFunction2.invoke(interfaceC5781jpQ, Integer.valueOf(i2 & 14));
            if (AbstractC6348lp.O()) {
                AbstractC6348lp.Y();
            }
        }
        QN0 qn0Z = interfaceC5781jpQ.z();
        if (qn0Z == null) {
            return;
        }
        qn0Z.a(new a(kFunction2, i));
    }
}
