package com.daaw;

import com.daaw.AbstractC3246am;
import com.daaw.C1971Qb;
import j$.util.DesugarCollections;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.daaw.Ac0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0304Ac0 {
    public static final C1971Qb.c b = C1971Qb.c.a("internal:health-checking-config");
    public int a;

    /* JADX INFO: renamed from: com.daaw.Ac0$b */
    public static final class b {
        public final List addrs;
        public final C1971Qb attrs;
        public final Object[][] c;

        /* JADX INFO: renamed from: com.daaw.Ac0$b$a */
        public static final class a {
            public List a;
            public C1971Qb b = C1971Qb.c;
            public Object[][] c = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);

            public b b() {
                return new b(this.a, this.b, this.c);
            }

            public final a c(Object[][] objArr) {
                Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length, 2);
                this.c = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
                return this;
            }

            public a d(C5350iH c5350iH) {
                this.a = Collections.singletonList(c5350iH);
                return this;
            }

            public a e(List list) {
                AbstractC7785qy0.e(!list.isEmpty(), "addrs is empty");
                this.a = DesugarCollections.unmodifiableList(new ArrayList(list));
                return this;
            }

            public a f(C1971Qb c1971Qb) {
                this.b = (C1971Qb) AbstractC7785qy0.o(c1971Qb, "attrs");
                return this;
            }
        }

        public static a c() {
            return new a();
        }

        public List a() {
            return this.addrs;
        }

        public C1971Qb b() {
            return this.attrs;
        }

        public a d() {
            return c().e(this.addrs).f(this.attrs).c(this.c);
        }

        public String toString() {
            return AbstractC6329ll0.b(this).d("addrs", this.addrs).d("attrs", this.attrs).d("customOptions", Arrays.deepToString(this.c)).toString();
        }

        public b(List list, C1971Qb c1971Qb, Object[][] objArr) {
            this.addrs = (List) AbstractC7785qy0.o(list, "addresses are not set");
            this.attrs = (C1971Qb) AbstractC7785qy0.o(c1971Qb, "attrs");
            this.c = (Object[][]) AbstractC7785qy0.o(objArr, "customOptions");
        }
    }

    /* JADX INFO: renamed from: com.daaw.Ac0$c */
    public static abstract class c {
        public abstract AbstractC0304Ac0 a(d dVar);
    }

    /* JADX INFO: renamed from: com.daaw.Ac0$d */
    public static abstract class d {
        public abstract h a(b bVar);

        public abstract AbstractC6323lk b();

        public abstract ScheduledExecutorService c();

        public abstract ExecutorC3034a01 d();

        public abstract void e();

        public abstract void f(EnumC1304Jq enumC1304Jq, i iVar);
    }

    /* JADX INFO: renamed from: com.daaw.Ac0$e */
    public static final class e {
        public static final e e = new e(null, null, C6262lX0.f, false);
        public final h subchannel;
        public final AbstractC3246am.a streamTracerFactory;
        public final C6262lX0 status;
        public final boolean drop;

        public e(h hVar, AbstractC3246am.a aVar, C6262lX0 c6262lX0, boolean z) {
            this.subchannel = hVar;
            this.streamTracerFactory = aVar;
            this.status = (C6262lX0) AbstractC7785qy0.o(c6262lX0, "status");
            this.drop = z;
        }

        public static e e(C6262lX0 c6262lX0) {
            AbstractC7785qy0.e(!c6262lX0.o(), "drop status shouldn't be OK");
            return new e(null, null, c6262lX0, true);
        }

        public static e f(C6262lX0 c6262lX0) {
            AbstractC7785qy0.e(!c6262lX0.o(), "error status shouldn't be OK");
            return new e(null, null, c6262lX0, false);
        }

        public static e g() {
            return e;
        }

        public static e h(h hVar) {
            return i(hVar, null);
        }

        public static e i(h hVar, AbstractC3246am.a aVar) {
            return new e((h) AbstractC7785qy0.o(hVar, "subchannel"), aVar, C6262lX0.f, false);
        }

        public C6262lX0 a() {
            return this.status;
        }

        public AbstractC3246am.a b() {
            return this.streamTracerFactory;
        }

        public h c() {
            return this.subchannel;
        }

        public boolean d() {
            return this.drop;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return AbstractC8301sp0.a(this.subchannel, eVar.subchannel) && AbstractC8301sp0.a(this.status, eVar.status) && AbstractC8301sp0.a(this.streamTracerFactory, eVar.streamTracerFactory) && this.drop == eVar.drop;
        }

        public int hashCode() {
            return AbstractC8301sp0.b(this.subchannel, this.status, this.streamTracerFactory, Boolean.valueOf(this.drop));
        }

        public String toString() {
            return AbstractC6329ll0.b(this).d("subchannel", this.subchannel).d("streamTracerFactory", this.streamTracerFactory).d("status", this.status).e("drop", this.drop).toString();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Ac0$f */
    public static abstract class f {
        public abstract C1168Ii a();

        public abstract C2756Xj0 b();

        public abstract C6882nk0 c();
    }

    /* JADX INFO: renamed from: com.daaw.Ac0$g */
    public static final class g {
        public final List addresses;
        public final C1971Qb attributes;
        public final Object loadBalancingPolicyConfig;

        /* JADX INFO: renamed from: com.daaw.Ac0$g$a */
        public static final class a {
            public List a;
            public C1971Qb b = C1971Qb.c;
            public Object c;

            public g a() {
                return new g(this.a, this.b, this.c);
            }

            public a b(List list) {
                this.a = list;
                return this;
            }

            public a c(C1971Qb c1971Qb) {
                this.b = c1971Qb;
                return this;
            }

            public a d(Object obj) {
                this.c = obj;
                return this;
            }
        }

        public static a d() {
            return new a();
        }

        public List a() {
            return this.addresses;
        }

        public C1971Qb b() {
            return this.attributes;
        }

        public Object c() {
            return this.loadBalancingPolicyConfig;
        }

        public a e() {
            return d().b(this.addresses).c(this.attributes).d(this.loadBalancingPolicyConfig);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return AbstractC8301sp0.a(this.addresses, gVar.addresses) && AbstractC8301sp0.a(this.attributes, gVar.attributes) && AbstractC8301sp0.a(this.loadBalancingPolicyConfig, gVar.loadBalancingPolicyConfig);
        }

        public int hashCode() {
            return AbstractC8301sp0.b(this.addresses, this.attributes, this.loadBalancingPolicyConfig);
        }

        public String toString() {
            return AbstractC6329ll0.b(this).d("addresses", this.addresses).d("attributes", this.attributes).d("loadBalancingPolicyConfig", this.loadBalancingPolicyConfig).toString();
        }

        public g(List list, C1971Qb c1971Qb, Object obj) {
            this.addresses = DesugarCollections.unmodifiableList(new ArrayList((Collection) AbstractC7785qy0.o(list, "addresses")));
            this.attributes = (C1971Qb) AbstractC7785qy0.o(c1971Qb, "attributes");
            this.loadBalancingPolicyConfig = obj;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Ac0$h */
    public static abstract class h {
        public final C5350iH a() {
            List listB = b();
            AbstractC7785qy0.w(listB.size() == 1, "%s does not have exactly one group", listB);
            return (C5350iH) listB.get(0);
        }

        public abstract List b();

        public abstract C1971Qb c();

        public abstract Object d();

        public abstract void e();

        public abstract void f();

        public abstract void g(j jVar);

        public abstract void h(List list);
    }

    /* JADX INFO: renamed from: com.daaw.Ac0$j */
    public interface j {
        void a(C1408Kq c1408Kq);
    }

    public boolean a(g gVar) {
        if (!gVar.a().isEmpty() || b()) {
            int i2 = this.a;
            this.a = i2 + 1;
            if (i2 == 0) {
                d(gVar);
            }
            this.a = 0;
            return true;
        }
        c(C6262lX0.u.q("NameResolver returned no usable address. addrs=" + gVar.a() + ", attrs=" + gVar.b()));
        return false;
    }

    public boolean b() {
        return false;
    }

    public abstract void c(C6262lX0 c6262lX0);

    public void d(g gVar) {
        int i2 = this.a;
        this.a = i2 + 1;
        if (i2 == 0) {
            a(gVar);
        }
        this.a = 0;
    }

    public abstract void f();

    /* JADX INFO: renamed from: com.daaw.Ac0$i */
    public static abstract class i {
        public abstract e a(f fVar);

        public void b() {
        }
    }

    public void e() {
    }
}
