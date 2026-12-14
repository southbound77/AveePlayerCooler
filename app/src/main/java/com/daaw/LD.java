package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public abstract class LD {

    public static final class a extends Lambda implements KFunction1 {
        public final /* synthetic */ KFunction1 B;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KFunction1 nq) {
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

    public static final class b extends Lambda implements KFunction1 {
        public final /* synthetic */ KFunction1 B;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(KFunction1 nq) {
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

    public static final class c extends Lambda implements InterfaceC3986dR {
        public final /* synthetic */ KFunction1 B;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(KFunction1 nq) {
            super(3);
            this.B = nq;
        }

        public final InterfaceC1073Hk0 a(InterfaceC1073Hk0 interfaceC1073Hk0, InterfaceC5781jp interfaceC5781jp, int i) {
            KotlinIntrinsics.g(interfaceC1073Hk0, "$this$composed");
            interfaceC5781jp.e(-1689569019);
            interfaceC5781jp.e(-492369756);
            Object objF = interfaceC5781jp.f();
            if (objF == InterfaceC5781jp.a.a()) {
                objF = new C7708qi();
                interfaceC5781jp.H(objF);
            }
            interfaceC5781jp.L();
            InterfaceC1073Hk0 interfaceC1073Hk0G = interfaceC1073Hk0.g(new HD((C7708qi) objF, this.B));
            interfaceC5781jp.L();
            return interfaceC1073Hk0G;
        }

        @Override // com.daaw.InterfaceC3986dR
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((InterfaceC1073Hk0) obj, (InterfaceC5781jp) obj2, ((Number) obj3).intValue());
        }
    }

    public static final InterfaceC1073Hk0 a(InterfaceC1073Hk0 interfaceC1073Hk0, KFunction1 nq) {
        KotlinIntrinsics.g(interfaceC1073Hk0, "<this>");
        KotlinIntrinsics.g(nq, "onDraw");
        return interfaceC1073Hk0.g(new DD(nq, AbstractC5550j00.c() ? new a(nq) : AbstractC5550j00.a()));
    }

    public static final InterfaceC1073Hk0 b(InterfaceC1073Hk0 interfaceC1073Hk0, KFunction1 nq) {
        KotlinIntrinsics.g(interfaceC1073Hk0, "<this>");
        KotlinIntrinsics.g(nq, "onBuildDrawCache");
        return AbstractC5500ip.a(interfaceC1073Hk0, AbstractC5550j00.c() ? new b(nq) : AbstractC5550j00.a(), new c(nq));
    }
}
