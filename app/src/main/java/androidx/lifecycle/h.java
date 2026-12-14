package androidx.lifecycle;

import androidx.lifecycle.g;
import com.daaw.AbstractC1349Kb0;
import com.daaw.AbstractC3332b40;
import com.daaw.AbstractC4801gJ0;
import com.daaw.AbstractC9104vh;
import com.daaw.C7850rC;
import com.daaw.KotlinIntrinsics;
import com.daaw.Unit;
import com.daaw.I10;
import com.daaw.KContinuation;
import com.daaw.InterfaceC1764Ob0;
import com.daaw.KFunction2;
import com.daaw.InterfaceC4684ft;
import com.daaw.InterfaceC7484pt;
import com.daaw.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC1349Kb0 implements j {
    public final g B;
    public final InterfaceC4684ft C;

    public static final class a extends SuspendLambda implements KFunction2 {
        public int F;
        public /* synthetic */ Object G;

        public a(KContinuation kContinuation) {
            super(2, kContinuation);
        }

        @Override // com.daaw.BaseContinuationImpl
        public final KContinuation a(Object obj, KContinuation kContinuation) {
            a aVar = h.this.new a(kContinuation);
            aVar.G = obj;
            return aVar;
        }

        @Override // com.daaw.BaseContinuationImpl
        public final Object q(Object obj) throws Throwable {
            I10.c();
            if (this.F != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4801gJ0.b(obj);
            InterfaceC7484pt interfaceC7484pt = (InterfaceC7484pt) this.G;
            if (h.this.a().b().compareTo(g.b.INITIALIZED) >= 0) {
                h.this.a().a(h.this);
            } else {
                AbstractC3332b40.e(interfaceC7484pt.i(), null, 1, null);
            }
            return Unit.a;
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
            return ((a) a(interfaceC7484pt, kContinuation)).q(Unit.a);
        }
    }

    public h(g gVar, InterfaceC4684ft interfaceC4684ft) {
        KotlinIntrinsics.g(gVar, "lifecycle");
        KotlinIntrinsics.g(interfaceC4684ft, "coroutineContext");
        this.B = gVar;
        this.C = interfaceC4684ft;
        if (a().b() == g.b.DESTROYED) {
            AbstractC3332b40.e(i(), null, 1, null);
        }
    }

    public g a() {
        return this.B;
    }

    public final void b() {
        AbstractC9104vh.d(this, C7850rC.c().m1(), null, new a(null), 2, null);
    }

    @Override // androidx.lifecycle.j
    public void c(InterfaceC1764Ob0 interfaceC1764Ob0, g.a aVar) {
        KotlinIntrinsics.g(interfaceC1764Ob0, "source");
        KotlinIntrinsics.g(aVar, "event");
        if (a().b().compareTo(g.b.DESTROYED) <= 0) {
            a().d(this);
            AbstractC3332b40.e(i(), null, 1, null);
        }
    }

    @Override // com.daaw.InterfaceC7484pt
    public InterfaceC4684ft i() {
        return this.C;
    }
}
