package com.daaw;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.g;
import androidx.lifecycle.y;
import com.daaw.ComponentActivity;
import com.daaw.AbstractC5247hu;
import com.daaw.B2;
import com.daaw.YM0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.daaw.jo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class ComponentActivity extends CoreComponentActivity implements InterfaceC1764Ob0, InterfaceC0417Be1, androidx.lifecycle.e, InterfaceC3135aN0, InterfaceC3824cq0, I2, InterfaceC5506iq0, InterfaceC0681Dq0, InterfaceC8864uq0, InterfaceC9150vq0, InterfaceC9952yj0, EQ {
    public static final c W = new c(null);
    public final C8873us D = new C8873us();
    public final C10231zj0 E = new C10231zj0(new Runnable() { // from class: com.daaw.co
        @Override // java.lang.Runnable
        public final void run() {
            ComponentActivity.W(this.B);
        }
    });
    public final ZM0 F;
    public C0313Ae1 G;
    public final e H;
    public final KLazy I;
    public int J;
    public final AtomicInteger K;
    public final H2 L;
    public final CopyOnWriteArrayList M;
    public final CopyOnWriteArrayList N;
    public final CopyOnWriteArrayList O;
    public final CopyOnWriteArrayList P;
    public final CopyOnWriteArrayList Q;
    public final CopyOnWriteArrayList R;
    public boolean S;
    public boolean T;
    public final KLazy U;
    public final KLazy V;

    /* JADX INFO: renamed from: com.daaw.jo$a */
    public static final class a implements androidx.lifecycle.j {
        public a() {
        }

        @Override // androidx.lifecycle.j
        public void c(InterfaceC1764Ob0 interfaceC1764Ob0, g.a aVar) {
            KotlinIntrinsics.g(interfaceC1764Ob0, "source");
            KotlinIntrinsics.g(aVar, "event");
            ComponentActivity.this.S();
            ComponentActivity.this.w().d(this);
        }
    }

    /* JADX INFO: renamed from: com.daaw.jo$b */
    public static final class b {
        public static final b a = new b();

        public final OnBackInvokedDispatcher a(Activity activity) {
            KotlinIntrinsics.g(activity, "activity");
            OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            KotlinIntrinsics.f(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
            return onBackInvokedDispatcher;
        }
    }

    /* JADX INFO: renamed from: com.daaw.jo$c */
    public static final class c {
        public /* synthetic */ c(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.jo$d */
    public static final class d {
        public Object a;
        public C0313Ae1 b;

        public final C0313Ae1 a() {
            return this.b;
        }

        public final void b(Object obj) {
            this.a = obj;
        }

        public final void c(C0313Ae1 c0313Ae1) {
            this.b = c0313Ae1;
        }
    }

    /* JADX INFO: renamed from: com.daaw.jo$e */
    public interface e extends Executor {
        void l();

        void y0(View view);
    }

    /* JADX INFO: renamed from: com.daaw.jo$f */
    public final class f implements e, ViewTreeObserver.OnDrawListener, Runnable {
        public final long B = SystemClock.uptimeMillis() + ((long) 10000);
        public Runnable C;
        public boolean D;

        public f() {
        }

        public static final void b(f fVar) {
            KotlinIntrinsics.g(fVar, "this$0");
            Runnable runnable = fVar.C;
            if (runnable != null) {
                KotlinIntrinsics.d(runnable);
                runnable.run();
                fVar.C = null;
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            KotlinIntrinsics.g(runnable, "runnable");
            this.C = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            KotlinIntrinsics.f(decorView, "window.decorView");
            if (!this.D) {
                decorView.postOnAnimation(new Runnable() { // from class: com.daaw.ko
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.f.b(this.B);
                    }
                });
            } else if (KotlinIntrinsics.c(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // com.daaw.AbstractActivityC5776jo.e
        public void l() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.C;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.B) {
                    this.D = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.C = null;
            if (ComponentActivity.this.T().c()) {
                this.D = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // com.daaw.AbstractActivityC5776jo.e
        public void y0(View view) {
            KotlinIntrinsics.g(view, "view");
            if (this.D) {
                return;
            }
            this.D = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    /* JADX INFO: renamed from: com.daaw.jo$g */
    public static final class g extends H2 {
        public g() {
        }

        public static final void s(g gVar, int i, B2.a aVar) {
            KotlinIntrinsics.g(gVar, "this$0");
            gVar.f(i, aVar.a());
        }

        public static final void t(g gVar, int i, IntentSender.SendIntentException sendIntentException) {
            KotlinIntrinsics.g(gVar, "this$0");
            KotlinIntrinsics.g(sendIntentException, "$e");
            gVar.e(i, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
        }

        @Override // com.daaw.H2
        public void i(final int i, B2 b2, Object obj, AbstractC9762y2 abstractC9762y2) {
            Bundle bundleExtra;
            final int i2;
            KotlinIntrinsics.g(b2, "contract");
            ComponentActivity componentActivity = ComponentActivity.this;
            final B2.a aVarB = b2.b(componentActivity, obj);
            if (aVarB != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.daaw.lo
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.g.s(this.B, i, aVarB);
                    }
                });
                return;
            }
            Intent intentA = b2.a(componentActivity, obj);
            if (intentA.getExtras() != null) {
                Bundle extras = intentA.getExtras();
                KotlinIntrinsics.d(extras);
                if (extras.getClassLoader() == null) {
                    intentA.setExtrasClassLoader(componentActivity.getClassLoader());
                }
            }
            if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleExtra = null;
            }
            Bundle bundle = bundleExtra;
            if (KotlinIntrinsics.c("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intentA.getAction())) {
                String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                ActivityCompat.o(componentActivity, stringArrayExtra, i);
                return;
            }
            if (!KotlinIntrinsics.c("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intentA.getAction())) {
                ActivityCompat.p(componentActivity, intentA, i, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                KotlinIntrinsics.d(intentSenderRequest);
                i2 = i;
            } catch (IntentSender.SendIntentException e) {
                e = e;
                i2 = i;
            }
            try {
                ActivityCompat.q(componentActivity, intentSenderRequest.getIntentSender(), i2, intentSenderRequest.getFillInIntent(), intentSenderRequest.getFlagsMask(), intentSenderRequest.getFlagsValues(), 0, bundle);
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                final IntentSender.SendIntentException sendIntentException = e;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.daaw.mo
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.g.t(this.B, i2, sendIntentException);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.jo$h */
    public static final class h extends Lambda implements KFunction0 {
        public h() {
            super(0);
        }

        @Override // com.daaw.KFunction0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.v invoke() {
            Application application = ComponentActivity.this.getApplication();
            ComponentActivity componentActivity = ComponentActivity.this;
            return new androidx.lifecycle.v(application, componentActivity, componentActivity.getIntent() != null ? ComponentActivity.this.getIntent().getExtras() : null);
        }
    }

    /* JADX INFO: renamed from: com.daaw.jo$i */
    public static final class i extends Lambda implements KFunction0 {

        /* JADX INFO: renamed from: com.daaw.jo$i$a */
        public static final class a extends Lambda implements KFunction0 {
            public final /* synthetic */ ComponentActivity B;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ComponentActivity componentActivity) {
                super(0);
                this.B = componentActivity;
            }

            @Override // com.daaw.KFunction0
            public /* bridge */ /* synthetic */ Object invoke() {
                m53invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m53invoke() {
                this.B.reportFullyDrawn();
            }
        }

        public i() {
            super(0);
        }

        @Override // com.daaw.KFunction0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DQ invoke() {
            return new DQ(ComponentActivity.this.H, new a(ComponentActivity.this));
        }
    }

    /* JADX INFO: renamed from: com.daaw.jo$j */
    public static final class j extends Lambda implements KFunction0 {
        public j() {
            super(0);
        }

        public static final void h(ComponentActivity componentActivity) {
            KotlinIntrinsics.g(componentActivity, "this$0");
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e) {
                if (!KotlinIntrinsics.c(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e;
                }
            } catch (NullPointerException e2) {
                if (!KotlinIntrinsics.c(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e2;
                }
            }
        }

        public static final void i(ComponentActivity componentActivity, C3267aq0 c3267aq0) {
            KotlinIntrinsics.g(componentActivity, "this$0");
            KotlinIntrinsics.g(c3267aq0, "$dispatcher");
            componentActivity.N(c3267aq0);
        }

        @Override // com.daaw.KFunction0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final C3267aq0 invoke() {
            final ComponentActivity componentActivity = ComponentActivity.this;
            final C3267aq0 c3267aq0 = new C3267aq0(new Runnable() { // from class: com.daaw.no
                @Override // java.lang.Runnable
                public final void run() {
                    ComponentActivity.j.h(componentActivity);
                }
            });
            final ComponentActivity componentActivity2 = ComponentActivity.this;
            if (Build.VERSION.SDK_INT >= 33) {
                if (!KotlinIntrinsics.c(Looper.myLooper(), Looper.getMainLooper())) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.daaw.oo
                        @Override // java.lang.Runnable
                        public final void run() {
                            ComponentActivity.j.i(componentActivity2, c3267aq0);
                        }
                    });
                    return c3267aq0;
                }
                componentActivity2.N(c3267aq0);
            }
            return c3267aq0;
        }
    }

    public ComponentActivity() {
        ZM0 zm0A = ZM0.d.a(this);
        this.F = zm0A;
        this.H = R();
        this.I = LazyKt.lazy(new i());
        this.K = new AtomicInteger();
        this.L = new g();
        this.M = new CopyOnWriteArrayList();
        this.N = new CopyOnWriteArrayList();
        this.O = new CopyOnWriteArrayList();
        this.P = new CopyOnWriteArrayList();
        this.Q = new CopyOnWriteArrayList();
        this.R = new CopyOnWriteArrayList();
        if (w() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        w().a(new androidx.lifecycle.j() { // from class: com.daaw.eo
            @Override // androidx.lifecycle.j
            public final void c(InterfaceC1764Ob0 interfaceC1764Ob0, g.a aVar) {
                ComponentActivity.F(this.B, interfaceC1764Ob0, aVar);
            }
        });
        w().a(new androidx.lifecycle.j() { // from class: com.daaw.fo
            @Override // androidx.lifecycle.j
            public final void c(InterfaceC1764Ob0 interfaceC1764Ob0, g.a aVar) {
                ComponentActivity.G(this.B, interfaceC1764Ob0, aVar);
            }
        });
        w().a(new a());
        zm0A.c();
        androidx.lifecycle.u.c(this);
        if (Build.VERSION.SDK_INT <= 23) {
            w().a(new HY(this));
        }
        p().h("android:support:activity-result", new YM0.c() { // from class: com.daaw.go
            @Override // com.daaw.YM0.c
            public final Bundle a() {
                return ComponentActivity.H(this.a);
            }
        });
        P(new InterfaceC6075kq0() { // from class: com.daaw.ho
            @Override // com.daaw.InterfaceC6075kq0
            public final void a(Context context) {
                ComponentActivity.I(this.a, context);
            }
        });
        this.U = LazyKt.lazy(new h());
        this.V = LazyKt.lazy(new j());
    }

    public static final void F(ComponentActivity componentActivity, InterfaceC1764Ob0 interfaceC1764Ob0, g.a aVar) {
        Window window;
        View viewPeekDecorView;
        KotlinIntrinsics.g(componentActivity, "this$0");
        KotlinIntrinsics.g(interfaceC1764Ob0, "<anonymous parameter 0>");
        KotlinIntrinsics.g(aVar, "event");
        if (aVar != g.a.ON_STOP || (window = componentActivity.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
            return;
        }
        viewPeekDecorView.cancelPendingInputEvents();
    }

    public static final void G(ComponentActivity componentActivity, InterfaceC1764Ob0 interfaceC1764Ob0, g.a aVar) {
        KotlinIntrinsics.g(componentActivity, "this$0");
        KotlinIntrinsics.g(interfaceC1764Ob0, "<anonymous parameter 0>");
        KotlinIntrinsics.g(aVar, "event");
        if (aVar == g.a.ON_DESTROY) {
            componentActivity.D.b();
            if (!componentActivity.isChangingConfigurations()) {
                componentActivity.n().a();
            }
            componentActivity.H.l();
        }
    }

    public static final Bundle H(ComponentActivity componentActivity) {
        KotlinIntrinsics.g(componentActivity, "this$0");
        Bundle bundle = new Bundle();
        componentActivity.L.k(bundle);
        return bundle;
    }

    public static final void I(ComponentActivity componentActivity, Context context) {
        KotlinIntrinsics.g(componentActivity, "this$0");
        KotlinIntrinsics.g(context, "it");
        Bundle bundleB = componentActivity.p().b("android:support:activity-result");
        if (bundleB != null) {
            componentActivity.L.j(bundleB);
        }
    }

    public static final void O(C3267aq0 c3267aq0, ComponentActivity componentActivity, InterfaceC1764Ob0 interfaceC1764Ob0, g.a aVar) {
        KotlinIntrinsics.g(c3267aq0, "$dispatcher");
        KotlinIntrinsics.g(componentActivity, "this$0");
        KotlinIntrinsics.g(interfaceC1764Ob0, "<anonymous parameter 0>");
        KotlinIntrinsics.g(aVar, "event");
        if (aVar == g.a.ON_CREATE) {
            c3267aq0.n(b.a.a(componentActivity));
        }
    }

    public static final void W(ComponentActivity componentActivity) {
        KotlinIntrinsics.g(componentActivity, "this$0");
        componentActivity.V();
    }

    public final void N(final C3267aq0 c3267aq0) {
        w().a(new androidx.lifecycle.j() { // from class: com.daaw.io
            @Override // androidx.lifecycle.j
            public final void c(InterfaceC1764Ob0 interfaceC1764Ob0, g.a aVar) {
                ComponentActivity.O(c3267aq0, this, interfaceC1764Ob0, aVar);
            }
        });
    }

    public final void P(InterfaceC6075kq0 interfaceC6075kq0) {
        KotlinIntrinsics.g(interfaceC6075kq0, "listener");
        this.D.a(interfaceC6075kq0);
    }

    public final void Q(InterfaceC8589tr interfaceC8589tr) {
        KotlinIntrinsics.g(interfaceC8589tr, "listener");
        this.O.add(interfaceC8589tr);
    }

    public final e R() {
        return new f();
    }

    public final void S() {
        if (this.G == null) {
            d dVar = (d) getLastNonConfigurationInstance();
            if (dVar != null) {
                this.G = dVar.a();
            }
            if (this.G == null) {
                this.G = new C0313Ae1();
            }
        }
    }

    public DQ T() {
        return (DQ) this.I.getValue();
    }

    public void U() {
        View decorView = getWindow().getDecorView();
        KotlinIntrinsics.f(decorView, "window.decorView");
        AbstractC2217Se1.b(decorView, this);
        View decorView2 = getWindow().getDecorView();
        KotlinIntrinsics.f(decorView2, "window.decorView");
        AbstractC2529Ve1.b(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        KotlinIntrinsics.f(decorView3, "window.decorView");
        AbstractC2425Ue1.b(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        KotlinIntrinsics.f(decorView4, "window.decorView");
        AbstractC2321Te1.a(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        KotlinIntrinsics.f(decorView5, "window.decorView");
        AbstractC2111Re1.a(decorView5, this);
    }

    public void V() {
        invalidateOptionsMenu();
    }

    public Object X() {
        return null;
    }

    public final F2 Y(B2 b2, A2 a2) {
        KotlinIntrinsics.g(b2, "contract");
        KotlinIntrinsics.g(a2, "callback");
        return Z(b2, this.L, a2);
    }

    public final F2 Z(B2 b2, H2 h2, A2 a2) {
        KotlinIntrinsics.g(b2, "contract");
        KotlinIntrinsics.g(h2, "registry");
        KotlinIntrinsics.g(a2, "callback");
        return h2.m("activity_rq#" + this.K.getAndIncrement(), this, b2, a2);
    }

    @Override // com.daaw.InterfaceC0681Dq0
    public final void a(InterfaceC8589tr interfaceC8589tr) {
        KotlinIntrinsics.g(interfaceC8589tr, "listener");
        this.N.add(interfaceC8589tr);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        U();
        e eVar = this.H;
        View decorView = getWindow().getDecorView();
        KotlinIntrinsics.f(decorView, "window.decorView");
        eVar.y0(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // com.daaw.InterfaceC3824cq0
    public final C3267aq0 c() {
        return (C3267aq0) this.V.getValue();
    }

    @Override // com.daaw.InterfaceC9150vq0
    public final void d(InterfaceC8589tr interfaceC8589tr) {
        KotlinIntrinsics.g(interfaceC8589tr, "listener");
        this.Q.add(interfaceC8589tr);
    }

    @Override // com.daaw.InterfaceC9952yj0
    public void e(InterfaceC0861Fj0 interfaceC0861Fj0) {
        KotlinIntrinsics.g(interfaceC0861Fj0, "provider");
        this.E.f(interfaceC0861Fj0);
    }

    @Override // com.daaw.InterfaceC8864uq0
    public final void f(InterfaceC8589tr interfaceC8589tr) {
        KotlinIntrinsics.g(interfaceC8589tr, "listener");
        this.P.add(interfaceC8589tr);
    }

    @Override // com.daaw.InterfaceC8864uq0
    public final void g(InterfaceC8589tr interfaceC8589tr) {
        KotlinIntrinsics.g(interfaceC8589tr, "listener");
        this.P.remove(interfaceC8589tr);
    }

    @Override // com.daaw.InterfaceC5506iq0
    public final void h(InterfaceC8589tr interfaceC8589tr) {
        KotlinIntrinsics.g(interfaceC8589tr, "listener");
        this.M.remove(interfaceC8589tr);
    }

    @Override // com.daaw.InterfaceC5506iq0
    public final void i(InterfaceC8589tr interfaceC8589tr) {
        KotlinIntrinsics.g(interfaceC8589tr, "listener");
        this.M.add(interfaceC8589tr);
    }

    @Override // androidx.lifecycle.e
    public y.c j() {
        return (y.c) this.U.getValue();
    }

    @Override // androidx.lifecycle.e
    public AbstractC5247hu k() {
        C3804cm0 c3804cm0 = new C3804cm0(null, 1, null);
        if (getApplication() != null) {
            AbstractC5247hu.b bVar = y.a.g;
            Application application = getApplication();
            KotlinIntrinsics.f(application, "application");
            c3804cm0.c(bVar, application);
        }
        c3804cm0.c(androidx.lifecycle.u.a, this);
        c3804cm0.c(androidx.lifecycle.u.b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            c3804cm0.c(androidx.lifecycle.u.c, extras);
        }
        return c3804cm0;
    }

    @Override // com.daaw.I2
    public final H2 l() {
        return this.L;
    }

    @Override // com.daaw.InterfaceC0417Be1
    public C0313Ae1 n() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        S();
        C0313Ae1 c0313Ae1 = this.G;
        KotlinIntrinsics.d(c0313Ae1);
        return c0313Ae1;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        if (this.L.e(i2, i3, intent)) {
            return;
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        c().k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        KotlinIntrinsics.g(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.M.iterator();
        while (it.hasNext()) {
            ((InterfaceC8589tr) it.next()).accept(configuration);
        }
    }

    @Override // com.daaw.CoreComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.F.d(bundle);
        this.D.c(this);
        super.onCreate(bundle);
        androidx.lifecycle.q.INSTANCE.c(this);
        int i2 = this.J;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i2, Menu menu) {
        KotlinIntrinsics.g(menu, "menu");
        if (i2 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i2, menu);
        this.E.b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        KotlinIntrinsics.g(menuItem, "item");
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 0) {
            return this.E.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.S) {
            return;
        }
        Iterator it = this.P.iterator();
        while (it.hasNext()) {
            ((InterfaceC8589tr) it.next()).accept(new C2764Xl0(z));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        KotlinIntrinsics.g(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.O.iterator();
        while (it.hasNext()) {
            ((InterfaceC8589tr) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i2, Menu menu) {
        KotlinIntrinsics.g(menu, "menu");
        this.E.c(menu);
        super.onPanelClosed(i2, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.T) {
            return;
        }
        Iterator it = this.Q.iterator();
        while (it.hasNext()) {
            ((InterfaceC8589tr) it.next()).accept(new C10007yu0(z));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i2, View view, Menu menu) {
        KotlinIntrinsics.g(menu, "menu");
        if (i2 != 0) {
            return true;
        }
        super.onPreparePanel(i2, view, menu);
        this.E.e(menu);
        return true;
    }

    @Override // android.app.Activity, com.daaw.AbstractC9204w2.c
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        KotlinIntrinsics.g(strArr, "permissions");
        KotlinIntrinsics.g(iArr, "grantResults");
        if (this.L.e(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        d dVar;
        Object objX = X();
        C0313Ae1 c0313Ae1A = this.G;
        if (c0313Ae1A == null && (dVar = (d) getLastNonConfigurationInstance()) != null) {
            c0313Ae1A = dVar.a();
        }
        if (c0313Ae1A == null && objX == null) {
            return null;
        }
        d dVar2 = new d();
        dVar2.b(objX);
        dVar2.c(c0313Ae1A);
        return dVar2;
    }

    @Override // com.daaw.CoreComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        KotlinIntrinsics.g(bundle, "outState");
        if (w() instanceof androidx.lifecycle.l) {
            androidx.lifecycle.g gVarW = w();
            KotlinIntrinsics.e(gVarW, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((androidx.lifecycle.l) gVarW).n(g.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.F.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator it = this.N.iterator();
        while (it.hasNext()) {
            ((InterfaceC8589tr) it.next()).accept(Integer.valueOf(i2));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.R.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // com.daaw.InterfaceC3135aN0
    public final YM0 p() {
        return this.F.b();
    }

    @Override // com.daaw.InterfaceC0681Dq0
    public final void q(InterfaceC8589tr interfaceC8589tr) {
        KotlinIntrinsics.g(interfaceC8589tr, "listener");
        this.N.remove(interfaceC8589tr);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (P41.d()) {
                P41.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            T().b();
            P41.b();
        } catch (Throwable th) {
            P41.b();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i2) {
        U();
        e eVar = this.H;
        View decorView = getWindow().getDecorView();
        KotlinIntrinsics.f(decorView, "window.decorView");
        eVar.y0(decorView);
        super.setContentView(i2);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i2) {
        KotlinIntrinsics.g(intent, "intent");
        super.startActivityForResult(intent, i2);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) throws IntentSender.SendIntentException {
        KotlinIntrinsics.g(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    @Override // com.daaw.InterfaceC9952yj0
    public void u(InterfaceC0861Fj0 interfaceC0861Fj0) {
        KotlinIntrinsics.g(interfaceC0861Fj0, "provider");
        this.E.a(interfaceC0861Fj0);
    }

    @Override // com.daaw.InterfaceC9150vq0
    public final void v(InterfaceC8589tr interfaceC8589tr) {
        KotlinIntrinsics.g(interfaceC8589tr, "listener");
        this.Q.remove(interfaceC8589tr);
    }

    @Override // com.daaw.CoreComponentActivity, com.daaw.InterfaceC1764Ob0
    public androidx.lifecycle.g w() {
        return super.w();
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        KotlinIntrinsics.g(intent, "intent");
        super.startActivityForResult(intent, i2, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) throws IntentSender.SendIntentException {
        KotlinIntrinsics.g(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        KotlinIntrinsics.g(configuration, "newConfig");
        this.S = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.S = false;
            Iterator it = this.P.iterator();
            while (it.hasNext()) {
                ((InterfaceC8589tr) it.next()).accept(new C2764Xl0(z, configuration));
            }
        } catch (Throwable th) {
            this.S = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        KotlinIntrinsics.g(configuration, "newConfig");
        this.T = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.T = false;
            Iterator it = this.Q.iterator();
            while (it.hasNext()) {
                ((InterfaceC8589tr) it.next()).accept(new C10007yu0(z, configuration));
            }
        } catch (Throwable th) {
            this.T = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        U();
        e eVar = this.H;
        View decorView = getWindow().getDecorView();
        KotlinIntrinsics.f(decorView, "window.decorView");
        eVar.y0(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        U();
        e eVar = this.H;
        View decorView = getWindow().getDecorView();
        KotlinIntrinsics.f(decorView, "window.decorView");
        eVar.y0(decorView);
        super.setContentView(view, layoutParams);
    }
}
