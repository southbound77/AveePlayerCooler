package com.daaw;

import android.app.Activity;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.g;
import com.daaw.EventFunc0;
import com.daaw.EventFunc1;
import com.daaw.EventAction1;
import com.daaw.BillingClientHelper;
import com.daaw.EventAction0;
import com.daaw.avee.MainActivity;
import com.daaw.avee.comp.Common.PrControls.PrButton;
import com.daaw.avee.comp.Common.PrControls.PrCheckBox;
import com.daaw.avee.comp.Common.PrControls.PrEditText;
import com.daaw.avee.comp.Common.PrControls.PrImageButton;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PremiumManager {
    public static boolean q;
    public BillingClientHelper e;
    public List f;
    public List h;
    public List i;
    public boolean j;
    public static final a k = new a(null);
    public static final int l = 8;
    public static EventFunc0 m = new EventFunc0();
    public static EventFunc0 n = new EventFunc0();
    public static EventFunc1 o = new EventFunc1();
    public static EventFunc2 p = new EventFunc2();
    public static final InterfaceC1396Kn r = AbstractC1603Mn.b(null, 1, null);
    public static EventFunc1 s = new EventFunc1();
    public static EventFunc1 t = new EventFunc1();
    public static EventFunc0 u = new EventFunc0();
    public static EventFunc1 v = new EventFunc1();
    public static EventFunc0 w = new EventFunc0();
    public final KLazy a = C7555q80.f(AppPreferences.class, null, null, 6, null);
    public final KLazy b = C7555q80.f(RemoteConfigManager.class, null, null, 6, null);
    public final List c = new ArrayList();
    public final b d = new b();
    public List g = AbstractC1599Mm.k();

    public static final class a {
        public /* synthetic */ a(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public final boolean a() {
            return PremiumManager.r.o();
        }

        public a() {
        }
    }

    public final class b implements BillingClientHelper.a {
        public b() {
        }

        @Override // com.daaw.C8808uf.a
        public void a() {
            PremiumManager.r.B0(Boolean.FALSE);
            PremiumManager.q = false;
        }

        @Override // com.daaw.C8808uf.a
        public void b() {
            if (PremiumManager.this.e != null) {
                PremiumManager.this.t0();
            } else {
                IL.a().c("no billing manager from its listener");
                a();
            }
        }

        @Override // com.daaw.C8808uf.a
        public void c(List list, boolean z) {
            KotlinIntrinsics.g(list, "purchases");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                List listC = ((Purchase) obj).c();
                KotlinIntrinsics.f(listC, "getProducts(...)");
                List list2 = listC;
                boolean z2 = false;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (KotlinIntrinsics.c((String) it.next(), "premium")) {
                                z2 = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                PremiumManager.q = z2;
                if (z2) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            C0576Cs0 c0576Cs0 = new C0576Cs0(arrayList, arrayList2);
            List list3 = (List) c0576Cs0.b();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                List listC2 = ((Purchase) it2.next()).c();
                KotlinIntrinsics.f(listC2, "getProducts(...)");
                AbstractC2141Rm.A(arrayList3, listC2);
            }
            C0576Cs0 c0576Cs0A = D61.a(list3, arrayList3);
            List list4 = (List) c0576Cs0A.a();
            List list5 = (List) c0576Cs0A.b();
            if (PremiumManager.this.h == null || z) {
                PremiumManager.this.f = list5;
                PremiumManager.this.h = list4;
            }
            EventFunc1 eventFunc1 = PremiumManager.s;
            Boolean bool = Boolean.TRUE;
            eventFunc1.invoke(bool, bool);
            PremiumManager.r.B0(bool);
            PremiumManager.this.r0();
        }

        @Override // com.daaw.C8808uf.a
        public void d(List list) {
            KotlinIntrinsics.g(list, "history");
            PremiumManager.this.g = list;
        }
    }

    public static final class c extends SuspendLambda implements KFunction2 {
        public boolean F;
        public int G;

        public c(KContinuation kContinuation) {
            super(2, kContinuation);
        }

        @Override // com.daaw.BaseContinuationImpl
        public final KContinuation a(Object obj, KContinuation kContinuation) {
            return WB0.this.new c(kContinuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00b1, code lost:
        
            if (com.daaw.AbstractC0391Ay.a(180000, r6) == r0) goto L30;
         */
        @Override // com.daaw.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object q(java.lang.Object r7) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 233
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.daaw.WB0.c.q(java.lang.Object):java.lang.Object");
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
            return ((c) a(interfaceC7484pt, kContinuation)).q(Unit.a);
        }
    }

    public static final class d extends SuspendLambda implements KFunction2 {
        public Object F;
        public int G;

        public d(KContinuation kContinuation) {
            super(2, kContinuation);
        }

        @Override // com.daaw.BaseContinuationImpl
        public final KContinuation a(Object obj, KContinuation kContinuation) {
            return WB0.this.new d(kContinuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
        
            if (com.daaw.AbstractC0391Ay.a(60000, r6) == r0) goto L25;
         */
        @Override // com.daaw.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object q(java.lang.Object r7) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 228
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.daaw.WB0.d.q(java.lang.Object):java.lang.Object");
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7484pt interfaceC7484pt, KContinuation kContinuation) {
            return ((d) a(interfaceC7484pt, kContinuation)).q(Unit.a);
        }
    }

    public static final class e extends Lambda implements KFunction1 {
        public static final e B = new e();

        public e() {
            super(1);
        }

        @Override // com.daaw.KFunction1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Integer[] numArr) {
            KotlinIntrinsics.g(numArr, "it");
            return Boolean.valueOf(numArr[2].intValue() == numArr[3].intValue());
        }
    }

    public static final class f extends Lambda implements KFunction1 {
        public static final f B = new f();

        public f() {
            super(1);
        }

        @Override // com.daaw.KFunction1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Integer[] numArr) {
            KotlinIntrinsics.g(numArr, "it");
            return Boolean.valueOf(numArr[2].intValue() == numArr[3].intValue());
        }
    }

    public static final class g extends Lambda implements KFunction1 {
        public g() {
            super(1);
        }

        @Override // com.daaw.KFunction1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(TextView textView) {
            if (PremiumManager.this.m0()) {
                return Boolean.FALSE;
            }
            PremiumManager.this.v0();
            return Boolean.TRUE;
        }
    }

    public static final class h implements EventFunc1.Listener {
        public final /* synthetic */ KFunction1 a;

        public h(KFunction1 nq) {
            KotlinIntrinsics.g(nq, "function");
            this.a = nq;
        }

        @Override // com.daaw.C0850Fg1.a
        public final /* synthetic */ Object invoke(Object obj) {
            return this.a.invoke(obj);
        }
    }

    public PremiumManager() {
        f0();
    }

    public static final ObjectPair R(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return new ObjectPair(Boolean.valueOf(premiumManager.m0()), Boolean.TRUE);
    }

    public static final Boolean S(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return Boolean.valueOf(premiumManager.m0());
    }

    public static final Boolean T(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return Boolean.valueOf(premiumManager.m0());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Boolean U(com.daaw.PremiumManager r1, java.lang.String r2) {
        /*
            java.lang.String r0 = "this$0"
            com.daaw.G10.g(r1, r0)
            if (r2 == 0) goto L13
            java.util.List r1 = r1.f
            if (r1 == 0) goto L13
            boolean r1 = r1.contains(r2)
            r2 = 1
            if (r1 != r2) goto L13
            goto L14
        L13:
            r2 = 0
        L14:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daaw.WB0.U(com.daaw.WB0, java.lang.String):java.lang.Boolean");
    }

    public static final List V(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return premiumManager.i;
    }

    public static final Boolean W(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        boolean z = false;
        if (premiumManager.h != null && (!r2.isEmpty())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static final Boolean X(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return Boolean.valueOf(premiumManager.m0());
    }

    public static final Boolean Y(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return Boolean.valueOf(premiumManager.n0(new Integer[]{1, 7, 5, 3}, e.B));
    }

    public static final Boolean Z(PremiumManager premiumManager, Integer[] numArr) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        KotlinIntrinsics.d(numArr);
        return Boolean.valueOf(o0(premiumManager, numArr, null, 2, null));
    }

    public static final Boolean a0(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return Boolean.valueOf(premiumManager.n0(new Integer[]{4, 4, 6, 4}, f.B));
    }

    public static final Boolean b0(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return Boolean.valueOf(premiumManager.m0());
    }

    public static final Boolean c0(PremiumManager premiumManager, Object obj) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return Boolean.valueOf(premiumManager.m0());
    }

    public static final Boolean d0(PremiumManager premiumManager, Object obj) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return Boolean.valueOf(premiumManager.m0());
    }

    public static final Boolean e0(PremiumManager premiumManager, Integer[] numArr) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        KotlinIntrinsics.d(numArr);
        return Boolean.valueOf(o0(premiumManager, numArr, null, 2, null));
    }

    public static final void h0(PremiumManager premiumManager, Activity activity) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        KotlinIntrinsics.g(activity, "activity");
        premiumManager.J(activity);
        premiumManager.w0(activity);
    }

    public static final void i0(PremiumManager premiumManager, int i) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        if (i == 4) {
            premiumManager.v0();
        }
    }

    public static final Boolean j0(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        premiumManager.v0();
        return Boolean.TRUE;
    }

    public static final Boolean k0(PremiumManager premiumManager) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        return Boolean.valueOf(premiumManager.m0());
    }

    public static final Boolean l0(PremiumManager premiumManager, PrImageButton prImageButton) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        if (premiumManager.m0()) {
            return Boolean.FALSE;
        }
        premiumManager.v0();
        return Boolean.TRUE;
    }

    public static /* synthetic */ boolean o0(PremiumManager premiumManager, Integer[] numArr, KFunction1 nq, int i, Object obj) {
        if ((i & 2) != 0) {
            nq = null;
        }
        return premiumManager.n0(numArr, nq);
    }

    public static final void u0(PremiumManager premiumManager, com.android.billingclient.api.d dVar, List list) {
        KotlinIntrinsics.g(premiumManager, "this$0");
        KotlinIntrinsics.g(dVar, "billingResult");
        KotlinIntrinsics.g(list, "list");
        if (dVar.b() == 0) {
            premiumManager.i = list;
            v.invoke(Boolean.TRUE, Boolean.FALSE);
        } else {
            EventFunc1 eventFunc1 = v;
            Boolean bool = Boolean.FALSE;
            eventFunc1.invoke(bool, bool);
        }
    }

    public final void J(Activity activity) {
        if (this.e == null) {
            this.e = new BillingClientHelper(activity, this.d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0093 A[Catch: Exception -> 0x0061, TryCatch #0 {Exception -> 0x0061, blocks: (B:25:0x003e, B:27:0x0042, B:28:0x0048, B:30:0x004f, B:36:0x0064, B:39:0x0069, B:41:0x006d, B:42:0x0073, B:44:0x0079, B:48:0x0088, B:55:0x009a, B:57:0x009e, B:52:0x008f, B:54:0x0093), top: B:66:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e A[Catch: Exception -> 0x0061, TRY_LEAVE, TryCatch #0 {Exception -> 0x0061, blocks: (B:25:0x003e, B:27:0x0042, B:28:0x0048, B:30:0x004f, B:36:0x0064, B:39:0x0069, B:41:0x006d, B:42:0x0073, B:44:0x0079, B:48:0x0088, B:55:0x009a, B:57:0x009e, B:52:0x008f, B:54:0x0093), top: B:66:0x003e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daaw.WB0.K(java.lang.String):void");
    }

    public final RemoteConfigManager L() {
        return (RemoteConfigManager) this.b.getValue();
    }

    public final List M() {
        List listN = AbstractC1599Mm.n("premium_1month", "premium_3month", "premium_12month", "premium_1month_trial", "premium_1month30discount", "premium_1month90discount");
        ArrayList arrayList = new ArrayList(AbstractC1703Nm.v(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(g.b.a().b((String) it.next()).c("subs").a());
        }
        return arrayList;
    }

    public final AppPreferences N() {
        return (AppPreferences) this.a.getValue();
    }

    public final com.android.billingclient.api.f O(String str) {
        KotlinIntrinsics.g(str, "skuId");
        List list = this.i;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (KotlinIntrinsics.c(((com.android.billingclient.api.f) next).c(), str)) {
                obj = next;
                break;
            }
        }
        return (com.android.billingclient.api.f) obj;
    }

    public final void P() {
        if (this.j) {
            return;
        }
        this.j = true;
        AbstractC9104vh.d(AbstractC7763qt.a(C7850rC.c()), null, null, new c(null), 3, null);
        AbstractC9104vh.d(AbstractC7763qt.a(C7850rC.c()), null, null, new d(null), 3, null);
    }

    public final void Q() {
        PrCheckBox.F.subscribe(new EventFunc0.Listener() { // from class: com.daaw.UB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.X(this.a);
            }
        }, this.c);
        PrEditText.K.subscribe(new EventFunc0.Listener() { // from class: com.daaw.DB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.Y(this.a);
            }
        }, this.c);
        PrButton.D.subscribe(new EventFunc1.Listener() { // from class: com.daaw.EB0
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return PremiumManager.Z(this.a, (Integer[]) obj);
            }
        }, this.c);
        PrImageButton.B.subscribe(new EventFunc0.Listener() { // from class: com.daaw.FB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.a0(this.a);
            }
        }, this.c);
        C3847cv.A.subscribe(new EventFunc0.Listener() { // from class: com.daaw.GB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.b0(this.a);
            }
        }, this.c);
        AppLogoElement.Y.subscribe(new EventFunc1.Listener() { // from class: com.daaw.HB0
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return PremiumManager.c0(this.a, obj);
            }
        }, this.c);
        CompositionElement.U.subscribe(new EventFunc1.Listener() { // from class: com.daaw.IB0
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return PremiumManager.d0(this.a, obj);
            }
        }, this.c);
        VisualizerVideoExporter.P.subscribe(new EventFunc1.Listener() { // from class: com.daaw.JB0
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return PremiumManager.e0(this.a, (Integer[]) obj);
            }
        }, this.c);
        MainActivity.j1.subscribe(new EventFunc0.Listener() { // from class: com.daaw.LB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.R(this.a);
            }
        }, this.c);
        IX0.L.c().subscribe(new EventFunc0.Listener() { // from class: com.daaw.MB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.S(this.a);
            }
        }, this.c);
        m.subscribe(new EventFunc0.Listener() { // from class: com.daaw.VB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.T(this.a);
            }
        }, this.c);
        t.subscribe(new EventFunc1.Listener() { // from class: com.daaw.AB0
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return PremiumManager.U(this.a, (String) obj);
            }
        }, this.c);
        w.subscribe(new EventFunc0.Listener() { // from class: com.daaw.BB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.V(this.a);
            }
        }, this.c);
        u.subscribe(new EventFunc0.Listener() { // from class: com.daaw.CB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.W(this.a);
            }
        }, this.c);
    }

    public final void f0() {
        Q();
        g0();
    }

    public final void g0() {
        MainActivity.J0.subscribe(new EventAction1.Listener() { // from class: com.daaw.zB0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                this.a.J((Activity) obj);
            }
        }, this.c);
        MainActivity.L0.subscribe(new EventAction1.Listener() { // from class: com.daaw.KB0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                PremiumManager.h0(this.a, (Activity) obj);
            }
        }, this.c);
        MainActivity.P0.subscribe(new EventAction0.Listener() { // from class: com.daaw.OB0
            @Override // com.daaw.C9938yg1.a
            public final void invoke() {
                this.a.p0();
            }
        }, this.c);
        IX0.L.b().subscribe(new EventAction1.Listener() { // from class: com.daaw.PB0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                this.a.K((String) obj);
            }
        }, this.c);
        MY0.a.a().subscribe(new EventAction1.Listener() { // from class: com.daaw.PB0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                this.a.K((String) obj);
            }
        }, this.c);
        MainActivity.T0.subscribe(new EventAction1.Listener() { // from class: com.daaw.QB0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                PremiumManager.i0(this.a, ((Integer) obj).intValue());
            }
        }, this.c);
        n.subscribe(new EventFunc0.Listener() { // from class: com.daaw.RB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.j0(this.a);
            }
        }, this.c);
        AbstractC2916Yx0.a.subscribe(new EventFunc0.Listener() { // from class: com.daaw.SB0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return PremiumManager.k0(this.a);
            }
        }, this.c);
        Iterator it = AbstractC1599Mm.n(PrCheckBox.G, PrEditText.L, PrButton.E).iterator();
        while (it.hasNext()) {
            ((EventFunc1) it.next()).subscribe(new h(new g()), this.c);
        }
        PrImageButton.C.subscribe(new EventFunc1.Listener() { // from class: com.daaw.TB0
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return PremiumManager.l0(this.a, (PrImageButton) obj);
            }
        }, this.c);
    }

    public final boolean m0() {
        List list;
        return q || ((list = this.f) != null && (list.isEmpty() ^ true));
    }

    public final boolean n0(Integer[] numArr, KFunction1 nq) {
        if (!m0()) {
            return false;
        }
        Object objA = p.invoke(this, numArr, Boolean.FALSE);
        KotlinIntrinsics.f(objA, "invoke(...)");
        if (((Boolean) objA).booleanValue()) {
            return nq != null ? ((Boolean) nq.invoke(numArr)).booleanValue() : true;
        }
        return false;
    }

    public final void p0() {
        AbstractC0441Bk1.a("killHelper");
        q0();
    }

    public final void q0() {
        AbstractC0441Bk1.a("Destroying helper.");
        BillingClientHelper billingClientHelper = this.e;
        if (billingClientHelper != null) {
            billingClientHelper.m();
        }
        this.e = null;
    }

    public final void r0() {
        MainActivity.Companion companion = MainActivity.INSTANCE;
        MainActivity mainActivityE = companion.e();
        if (mainActivityE != null) {
            mainActivityE.J1();
        }
        o.invoke(Boolean.valueOf(m0()), null);
        if (m0()) {
            AppSettings.e().Q(companion.e(), "pref_disableHeaderAds", true);
            AppSettings.e().Q(companion.e(), "pref_alwaysHideAppLogo", true);
        }
    }

    public final void s0() {
        BillingClientHelper billingClientHelper;
        BillingClientHelper billingClientHelper2 = this.e;
        if (billingClientHelper2 == null || billingClientHelper2.q() != 0 || (billingClientHelper = this.e) == null) {
            return;
        }
        billingClientHelper.u();
    }

    public final void t0() {
        BillingClientHelper billingClientHelper = this.e;
        if (billingClientHelper != null) {
            billingClientHelper.o(M(), new InterfaceC1548Lz0() { // from class: com.daaw.NB0
                @Override // com.daaw.InterfaceC1548Lz0
                public final void a(com.android.billingclient.api.d dVar, List list) {
                    PremiumManager.u0(this.a, dVar, list);
                }
            });
        }
    }

    public final void v0() {
        IX0.L.a();
    }

    public final boolean w0(Activity activity) {
        s0();
        return false;
    }
}
