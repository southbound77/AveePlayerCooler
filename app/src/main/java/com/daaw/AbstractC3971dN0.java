package com.daaw;

/* JADX INFO: renamed from: com.daaw.dN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3971dN0 {
    public static final InterfaceC3692cN0 a = a(a.B, b.B);

    /* JADX INFO: renamed from: com.daaw.dN0$a */
    public static final class a extends Lambda implements KFunction2 {
        public static final a B = new a();

        public a() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4249eN0 interfaceC4249eN0, Object obj) {
            KotlinIntrinsics.g(interfaceC4249eN0, "$this$Saver");
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.daaw.dN0$b */
    public static final class b extends Lambda implements KFunction1 {
        public static final b B = new b();

        public b() {
            super(1);
        }

        @Override // com.daaw.KFunction1
        public final Object invoke(Object obj) {
            KotlinIntrinsics.g(obj, "it");
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.daaw.dN0$c */
    public static final class c implements InterfaceC3692cN0 {
        public final /* synthetic */ KFunction2 a;
        public final /* synthetic */ KFunction1 b;

        public c(KFunction2 kFunction2, KFunction1 nq) {
            this.a = kFunction2;
            this.b = nq;
        }

        @Override // com.daaw.InterfaceC3692cN0
        public Object a(Object obj) {
            KotlinIntrinsics.g(obj, "value");
            return this.b.invoke(obj);
        }

        @Override // com.daaw.InterfaceC3692cN0
        public Object b(InterfaceC4249eN0 interfaceC4249eN0, Object obj) {
            KotlinIntrinsics.g(interfaceC4249eN0, "<this>");
            return this.a.invoke(interfaceC4249eN0, obj);
        }
    }

    public static final InterfaceC3692cN0 a(KFunction2 kFunction2, KFunction1 nq) {
        KotlinIntrinsics.g(kFunction2, "save");
        KotlinIntrinsics.g(nq, "restore");
        return new c(kFunction2, nq);
    }

    public static final InterfaceC3692cN0 b() {
        return a;
    }
}
