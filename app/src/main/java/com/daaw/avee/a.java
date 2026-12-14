package com.daaw.avee;

import android.app.Activity;
import android.content.Context;
import com.daaw.ComponentActivity;
import com.daaw.AbstractC0441Bk1;
import com.daaw.AbstractC1349Kb0;
import com.daaw.ContinuationImpl;
import com.daaw.StatusBarUtils;
import com.daaw.AbstractC1868Pb0;
import com.daaw.AbstractC2911Yw;
import com.daaw.AbstractC4801gJ0;
import com.daaw.AbstractC5624jG0;
import com.daaw.AbstractC6170lA0;
import com.daaw.AbstractC9104vh;
import com.daaw.C0612Db0;
import com.daaw.C0676Dp;
import com.daaw.EventFunc0;
import com.daaw.AudioFrameProvider;
import com.daaw.C10015yw0;
import com.daaw.ItemActionRegistry;
import com.daaw.C1158If1;
import com.daaw.C1312Js;
import com.daaw.VisualizerController;
import com.daaw.VisualizerVideoExporter;
import com.daaw.ThemePackageIO;
import com.daaw.EqualizerPresets;
import com.daaw.C2537Vg1;
import com.daaw.C2600Vw0;
import com.daaw.InterstitialAdLoader;
import com.daaw.C3207ae0;
import com.daaw.LaunchIntentHandler;
import com.daaw.C4620fg0;
import com.daaw.C5415iX0;
import com.daaw.AdManager;
import com.daaw.C6803nT;
import com.daaw.AppThemeManager;
import com.daaw.PlaybackUiController;
import com.daaw.LicenseKeyAssembler;
import com.daaw.C7833r80;
import com.daaw.SignatureVerifier;
import com.daaw.NowPlayingState;
import com.daaw.PlaybackQueueManager;
import com.daaw.C9732xv0;
import com.daaw.C9839yJ0;
import com.daaw.EV;
import com.daaw.KotlinIntrinsics;
import com.daaw.Unit;
import com.daaw.SleepTimer;
import com.daaw.I10;
import com.daaw.KContinuation;
import com.daaw.KFunction2;
import com.daaw.InterfaceC7484pt;
import com.daaw.KT0;
import com.daaw.NU0;
import com.daaw.SuspendLambda;
import com.daaw.V9;
import com.daaw.PremiumManager;
import com.daaw.X60;
import com.daaw.NavigationDrawerController;
import com.daaw.avee.comp.playback.MediaPlaybackService;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final C0151a d = new C0151a(null);
    public static final int e = 8;
    public static final Object f = new Object();
    public static volatile a g;
    public boolean a;
    public final List b;
    public List c;

    /* JADX INFO: renamed from: com.daaw.avee.a$a, reason: collision with other inner class name */
    public static final class C0151a {
        public /* synthetic */ C0151a(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public final Context a() {
            return b();
        }

        public final Context b() {
            return MainActivity.INSTANCE.e();
        }

        public final Activity c() {
            return MainActivity.INSTANCE.e();
        }

        public final Context d() {
            Context applicationContext;
            MainActivity mainActivityE = MainActivity.INSTANCE.e();
            if (mainActivityE != null && (applicationContext = mainActivityE.getApplicationContext()) != null) {
                return applicationContext;
            }
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            Context applicationContext2 = mediaPlaybackServiceD != null ? mediaPlaybackServiceD.getApplicationContext() : null;
            if (applicationContext2 != null) {
                return applicationContext2;
            }
            AbstractC0441Bk1.c("app context is null");
            return null;
        }

        public final a e() {
            a aVar;
            AbstractC2911Yw abstractC2911Yw = null;
            if (a.g == null) {
                synchronized (a.f) {
                    try {
                        if (a.g == null) {
                            a aVar2 = new a(abstractC2911Yw);
                            aVar2.l();
                            a.g = aVar2;
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                a aVar3 = a.g;
                KotlinIntrinsics.d(aVar3);
                if (!aVar3.a && (aVar = a.g) != null) {
                    aVar.m((PremiumManager) C7833r80.a.a().e().b().c(AbstractC5624jG0.b(PremiumManager.class), null, null));
                }
            }
            return a.g;
        }

        public C0151a() {
        }
    }

    public static final class b extends SuspendLambda implements KFunction2 {
        public int F;
        public final /* synthetic */ Activity H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity activity, KContinuation kContinuation) {
            super(2, kContinuation);
            this.H = activity;
        }

        @Override // com.daaw.BaseContinuationImpl
        public final KContinuation a(Object obj, KContinuation kContinuation) {
            return a.this.new b(this.H, kContinuation);
        }

        @Override // com.daaw.BaseContinuationImpl
        public final Object q(Object obj) throws Throwable {
            Object objC = I10.c();
            int i = this.F;
            if (i == 0) {
                AbstractC4801gJ0.b(obj);
                a aVar = a.this;
                Activity activity = this.H;
                this.F = 1;
                if (aVar.o(activity, this) == objC) {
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

    public static final class d extends ContinuationImpl {
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public Object I;
        public Object J;
        public Object K;
        public Object L;
        public int M;
        public int N;
        public /* synthetic */ Object O;
        public int Q;

        public d(KContinuation kContinuation) {
            super(kContinuation);
        }

        @Override // com.daaw.BaseContinuationImpl
        public final Object q(Object obj) {
            this.O = obj;
            this.Q |= Integer.MIN_VALUE;
            return a.this.o(null, this);
        }
    }

    public /* synthetic */ a(AbstractC2911Yw abstractC2911Yw) {
        this();
    }

    public static final Context h() {
        return d.a();
    }

    public static final Context i() {
        return d.b();
    }

    public static final Activity j() {
        return d.c();
    }

    public static final Context k() {
        return d.d();
    }

    public static final Boolean n(X60 x60) {
        KotlinIntrinsics.g(x60, "$tmp0");
        return (Boolean) x60.invoke();
    }

    public static final a p() {
        return d.e();
    }

    public final void l() {
        StatusBarUtils.c();
        this.b.clear();
        List list = this.b;
        list.add(new LaunchIntentHandler());
        list.add(new V9());
        list.add(new LicenseKeyAssembler());
        list.add(new SignatureVerifier());
        list.add(new KT0());
        list.add(new C0612Db0());
        VisualizerController visualizerController = new VisualizerController();
        list.add(visualizerController);
        list.add(new C9732xv0());
        C5415iX0 c5415iX0 = new C5415iX0();
        NowPlayingState nowPlayingState = new NowPlayingState(c5415iX0);
        list.add(nowPlayingState);
        C4620fg0 c4620fg0 = new C4620fg0();
        list.add(c4620fg0);
        list.add(new C0676Dp());
        list.add(new NU0());
        list.add(new C2600Vw0());
        list.add(new C10015yw0());
        list.add(new C1312Js());
        list.add(new EqualizerPresets());
        list.add(new AppThemeManager());
        C2537Vg1 c2537Vg1A = C2537Vg1.a();
        KotlinIntrinsics.f(c2537Vg1A, "createInstance(...)");
        list.add(c2537Vg1A);
        list.add(new VisualizerVideoExporter(visualizerController, nowPlayingState, c4620fg0));
        list.add(new C9839yJ0());
        list.add(new EV());
        list.add(c5415iX0);
        list.add(new AudioFrameProvider());
        list.add(new C3207ae0());
        list.add(new ThemePackageIO());
        list.add(new C1158If1());
        list.add(new NavigationDrawerController());
        PlaybackQueueManager.getInstance();
        ItemActionRegistry.j();
        SleepTimer.getInstance();
        C6803nT.a();
        PlaybackUiController.getInstance();
    }

    public final void m(PremiumManager premiumManager) {
        AbstractC1349Kb0 abstractC1349Kb0A;
        EventFunc0 eventFunc0 = new EventFunc0();
        final AbstractC6170lA0 abstractC6170lA0 = new AbstractC6170lA0(premiumManager) { // from class: com.daaw.avee.a.c
            @Override // com.daaw.X60
            public Object get() {
                return Boolean.valueOf(((PremiumManager) this.receiver).m0());
            }
        };
        eventFunc0.subscribe(new EventFunc0.Listener() { // from class: com.daaw.zw0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return com.daaw.avee.a.n(abstractC6170lA0);
            }
        }, this.c);
        List list = this.b;
        list.add(new AdManager());
        list.add(new InterstitialAdLoader(eventFunc0));
        this.a = true;
        C0151a c0151a = d;
        Activity activityC = c0151a.c();
        if (activityC != null) {
            Activity activityC2 = c0151a.c();
            ComponentActivity componentActivity = activityC2 instanceof ComponentActivity ? (ComponentActivity) activityC2 : null;
            if (componentActivity == null || (abstractC1349Kb0A = AbstractC1868Pb0.a(componentActivity)) == null) {
                return;
            }
            AbstractC9104vh.d(abstractC1349Kb0A, null, null, new b(activityC, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(android.app.Activity r12, com.daaw.KContinuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daaw.avee.a.o(android.app.Activity, com.daaw.Ks):java.lang.Object");
    }

    public a() {
        this.b = new ArrayList(30);
        this.c = new LinkedList();
    }
}
