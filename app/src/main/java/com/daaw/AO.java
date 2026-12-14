package com.daaw;

import com.daaw.InterfaceC4193e91;
import com.daaw.InterfaceC6089kt;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AO {
    public static final a c = new a(null);
    public static final DO d = new DO();
    public static final InterfaceC6089kt e = new c(InterfaceC6089kt.f);
    public final C0611Db a;
    public InterfaceC7484pt b;

    public static final class a {
        public /* synthetic */ a(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public a() {
        }
    }

    public static final class b extends SuspendLambda implements KFunction2 {
        public int F;
        public final /* synthetic */ C8788ub G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C8788ub c8788ub, KContinuation kContinuation) {
            super(2, kContinuation);
            this.G = c8788ub;
        }

        @Override // com.daaw.BaseContinuationImpl
        public final KContinuation a(Object obj, KContinuation kContinuation) {
            return new b(this.G, kContinuation);
        }

        @Override // com.daaw.BaseContinuationImpl
        public final Object q(Object obj) throws Throwable {
            Object objC = I10.c();
            int i = this.F;
            if (i == 0) {
                AbstractC4801gJ0.b(obj);
                C8788ub c8788ub = this.G;
                this.F = 1;
                if (c8788ub.o(this) == objC) {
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
            return ((b) a(interfaceC7484pt, kContinuation)).q(Unit.a);
        }
    }

    public AO(C0611Db c0611Db, InterfaceC4684ft interfaceC4684ft) {
        KotlinIntrinsics.g(c0611Db, "asyncTypefaceCache");
        KotlinIntrinsics.g(interfaceC4684ft, "injectedContext");
        this.a = c0611Db;
        this.b = AbstractC7763qt.a(e.U(interfaceC4684ft).U(AbstractC10182zZ0.a((U30) interfaceC4684ft.a(U30.k))));
    }

    public InterfaceC4193e91 a(C3636c91 c3636c91, InterfaceC2592Vu0 interfaceC2592Vu0, KFunction1 nq, KFunction1 nq2) {
        KotlinIntrinsics.g(c3636c91, "typefaceRequest");
        KotlinIntrinsics.g(interfaceC2592Vu0, "platformFontLoader");
        KotlinIntrinsics.g(nq, "onAsyncCompletion");
        KotlinIntrinsics.g(nq2, "createDefaultTypeface");
        if (!(c3636c91.c() instanceof FontListFontFamily)) {
            return null;
        }
        C0576Cs0 c0576Cs0B = BO.b(d.a(((FontListFontFamily) c3636c91.c()).s(), c3636c91.f(), c3636c91.d()), c3636c91, this.a, interfaceC2592Vu0, nq2);
        List list = (List) c0576Cs0B.a();
        Object objB = c0576Cs0B.b();
        if (list == null) {
            return new InterfaceC4193e91.b(objB, false, 2, null);
        }
        C8788ub c8788ub = new C8788ub(list, objB, c3636c91, this.a, nq, interfaceC2592Vu0);
        AbstractC9104vh.d(this.b, null, EnumC8599tt.UNDISPATCHED, new b(c8788ub, null), 1, null);
        return new InterfaceC4193e91.a(c8788ub);
    }

    public /* synthetic */ AO(C0611Db c0611Db, InterfaceC4684ft interfaceC4684ft, int i, AbstractC2911Yw abstractC2911Yw) {
        this((i & 1) != 0 ? new C0611Db() : c0611Db, (i & 2) != 0 ? EmptyCoroutineContext.B : interfaceC4684ft);
    }

    public static final class c extends AbstractC9751y implements InterfaceC6089kt {
        public c(InterfaceC6089kt.a aVar) {
            super(aVar);
        }

        @Override // com.daaw.InterfaceC6089kt
        public void f1(InterfaceC4684ft interfaceC4684ft, Throwable th) {
        }
    }
}
