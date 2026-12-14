package com.daaw;

import com.daaw.AbstractC0584Cu0;

/* JADX INFO: renamed from: com.daaw.Zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class BlockGraphicsLayerModifier extends AbstractC6399m00 implements C90 {
    public final KFunction1 C;

    /* JADX INFO: renamed from: com.daaw.Zf$a */
    public static final class a extends Lambda implements KFunction1 {
        public final /* synthetic */ AbstractC0584Cu0 B;
        public final /* synthetic */ BlockGraphicsLayerModifier C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC0584Cu0 abstractC0584Cu0, BlockGraphicsLayerModifier blockGraphicsLayerModifier) {
            super(1);
            this.B = abstractC0584Cu0;
            this.C = blockGraphicsLayerModifier;
        }

        public final void a(AbstractC0584Cu0.a aVar) {
            KotlinIntrinsics.g(aVar, "$this$layout");
            AbstractC0584Cu0.a.r(aVar, this.B, 0, 0, 0.0f, this.C.C, 4, null);
        }

        @Override // com.daaw.KFunction1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AbstractC0584Cu0.a) obj);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockGraphicsLayerModifier(KFunction1 nq, KFunction1 nq2) {
        super(nq2);
        KotlinIntrinsics.g(nq, "layerBlock");
        KotlinIntrinsics.g(nq2, "inspectorInfo");
        this.C = nq;
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ boolean I(KFunction1 nq) {
        return AbstractC1177Ik0.a(this, nq);
    }

    @Override // com.daaw.C90
    public InterfaceC1061Hh0 b(InterfaceC1269Jh0 interfaceC1269Jh0, InterfaceC0645Dh0 interfaceC0645Dh0, long j) {
        KotlinIntrinsics.g(interfaceC1269Jh0, "$this$measure");
        KotlinIntrinsics.g(interfaceC0645Dh0, "measurable");
        AbstractC0584Cu0 abstractC0584Cu0G = interfaceC0645Dh0.G(j);
        return AbstractC1165Ih0.b(interfaceC1269Jh0, abstractC0584Cu0G.q0(), abstractC0584Cu0G.l0(), null, new a(abstractC0584Cu0G, this), 4, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof BlockGraphicsLayerModifier) {
            return KotlinIntrinsics.c(this.C, ((BlockGraphicsLayerModifier) obj).C);
        }
        return false;
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ Object f(Object obj, KFunction2 kFunction2) {
        return AbstractC1177Ik0.c(this, obj, kFunction2);
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ InterfaceC1073Hk0 g(InterfaceC1073Hk0 interfaceC1073Hk0) {
        return AbstractC0969Gk0.a(this, interfaceC1073Hk0);
    }

    public int hashCode() {
        return this.C.hashCode();
    }

    public String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.C + ')';
    }

    @Override // com.daaw.InterfaceC1073Hk0
    public /* synthetic */ Object x(Object obj, KFunction2 kFunction2) {
        return AbstractC1177Ik0.b(this, obj, kFunction2);
    }
}
