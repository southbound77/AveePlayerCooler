package com.daaw;

import com.daaw.InterfaceC1073Hk0;

/* JADX INFO: renamed from: com.daaw.aK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3123aK0 {
    public static final C6732nB0 a = AbstractC1592Mk0.a(a.B);

    /* JADX INFO: renamed from: com.daaw.aK0$a */
    public static final class a extends Lambda implements KFunction0 {
        public static final a B = new a();

        public a() {
            super(0);
        }

        @Override // com.daaw.KFunction0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FN invoke() {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.daaw.aK0$b */
    public static final class b extends Lambda implements KFunction1 {
        public final /* synthetic */ KFunction1 B;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(KFunction1 nq) {
            super(1);
            this.B = nq;
        }

        @Override // com.daaw.KFunction1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(EN en) {
            KotlinIntrinsics.g(en, "e");
            if (en instanceof C3402bK0) {
                return (Boolean) this.B.invoke(en);
            }
            throw new IllegalStateException("FocusAwareEvent is dispatched to the wrong FocusAwareParent.");
        }
    }

    /* JADX INFO: renamed from: com.daaw.aK0$c */
    public static final class c extends Lambda implements KFunction1 {
        public final /* synthetic */ KFunction1 B;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(KFunction1 nq) {
            super(1);
            this.B = nq;
        }

        public final void a(AbstractC6120l00 abstractC6120l00) {
            KotlinIntrinsics.g(abstractC6120l00, "$this$null");
            throw null;
        }

        @Override // com.daaw.KFunction1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            AbstractC6314li0.a(obj);
            a(null);
            return Unit.a;
        }
    }

    public static final KFunction1 a(KFunction1 nq) {
        return new b(nq);
    }

    public static final C6732nB0 b() {
        return a;
    }

    public static final InterfaceC1073Hk0 c(InterfaceC1073Hk0 interfaceC1073Hk0, KFunction1 nq) {
        KotlinIntrinsics.g(interfaceC1073Hk0, "<this>");
        KotlinIntrinsics.g(nq, "onRotaryScrollEvent");
        KFunction1 cVar = AbstractC5550j00.c() ? new c(nq) : AbstractC5550j00.a();
        InterfaceC1073Hk0.a aVar = InterfaceC1073Hk0.m;
        return AbstractC5550j00.b(interfaceC1073Hk0, cVar, new FN(a(nq), null, a));
    }
}
