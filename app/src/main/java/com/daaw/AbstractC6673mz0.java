package com.daaw;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.mz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6673mz0 {

    /* JADX INFO: renamed from: com.daaw.mz0$a */
    public static final class a extends SuspendLambda implements KFunction2 {
        public int F;
        public final /* synthetic */ Z00 G;
        public final /* synthetic */ InterfaceC8007rm0 H;

        /* JADX INFO: renamed from: com.daaw.mz0$a$a, reason: collision with other inner class name */
        public static final class C0217a implements InterfaceC7337pN {
            public final /* synthetic */ List B;
            public final /* synthetic */ InterfaceC8007rm0 C;

            public C0217a(List list, InterfaceC8007rm0 interfaceC8007rm0) {
                this.B = list;
                this.C = interfaceC8007rm0;
            }

            @Override // com.daaw.InterfaceC7337pN
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object c(Y00 y00, KContinuation kContinuation) {
                if (y00 instanceof C6115kz0) {
                    this.B.add(y00);
                } else if (y00 instanceof C6394lz0) {
                    this.B.remove(((C6394lz0) y00).a());
                } else if (y00 instanceof C5827jz0) {
                    this.B.remove(((C5827jz0) y00).a());
                }
                this.C.setValue(AbstractC0527Cg.a(!this.B.isEmpty()));
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Z00 z00, InterfaceC8007rm0 interfaceC8007rm0, KContinuation kContinuation) {
            super(2, kContinuation);
            this.G = z00;
            this.H = interfaceC8007rm0;
        }

        @Override // com.daaw.BaseContinuationImpl
        public final KContinuation a(Object obj, KContinuation kContinuation) {
            return new a(this.G, this.H, kContinuation);
        }

        @Override // com.daaw.BaseContinuationImpl
        public final Object q(Object obj) throws Throwable {
            Object objC = I10.c();
            int i = this.F;
            if (i == 0) {
                AbstractC4801gJ0.b(obj);
                ArrayList arrayList = new ArrayList();
                InterfaceC7058oN interfaceC7058oNB = this.G.b();
                C0217a c0217a = new C0217a(arrayList, this.H);
                this.F = 1;
                if (interfaceC7058oNB.a(c0217a, this) == objC) {
                    return objC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4801gJ0.b(obj);
            }
            return Unit.a;
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
            return ((a) a(interfaceC7484pt, kContinuation)).q(Unit.a);
        }
    }

    public static final InterfaceC6258lW0 a(Z00 z00, InterfaceC5781jp interfaceC5781jp, int i) {
        KotlinIntrinsics.g(z00, "<this>");
        interfaceC5781jp.e(-1692965168);
        interfaceC5781jp.e(-492369756);
        Object objF = interfaceC5781jp.f();
        if (objF == InterfaceC5781jp.a.a()) {
            objF = AbstractC9046vU0.d(Boolean.FALSE, null, 2, null);
            interfaceC5781jp.H(objF);
        }
        interfaceC5781jp.L();
        InterfaceC8007rm0 interfaceC8007rm0 = (InterfaceC8007rm0) objF;
        AbstractC8420tF.c(z00, new a(z00, interfaceC8007rm0, null), interfaceC5781jp, i & 14);
        interfaceC5781jp.L();
        return interfaceC8007rm0;
    }
}
