package com.daaw;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import com.daaw.EventAction2;
import com.daaw.EventAction3;
import com.daaw.EventFunc0;
import com.daaw.EventFunc1;
import com.daaw.EventAction1;
import com.daaw.EventAction0;
import com.daaw.avee.MainActivity;
import com.daaw.avee.MediaControlsView;
import com.daaw.avee.SettingsActivity;
import com.daaw.avee.a;
import com.daaw.avee.comp.playback.MediaPlaybackService;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.eS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class LaunchIntentHandler {
    public static final a i = new a(null);
    public static final int j = 8;
    public static boolean k;
    public static boolean l;
    public static boolean m;
    public static int n;
    public static volatile boolean o;
    public final List a;
    public final Handler b;
    public boolean c;
    public final Date d;
    public final Date e;
    public final Date f;
    public final Date g;
    public final Date h;

    /* JADX INFO: renamed from: com.daaw.eS$a */
    public static final class a {
        public /* synthetic */ a(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public final boolean a() {
            return AppSettings.e().k(AppSettings.X) == 201709;
        }

        public final int b() {
            return LaunchIntentHandler.n;
        }

        public final void c(int i) {
            LaunchIntentHandler.n = i;
        }

        public a() {
        }
    }

    public LaunchIntentHandler() {
        LinkedList linkedList = new LinkedList();
        this.a = linkedList;
        this.b = new Handler();
        this.d = new Date(117, 11, 24);
        this.e = new Date(117, 11, 26);
        this.f = new Date(118, 0, 1);
        this.g = new Date(118, 0, 2);
        this.h = new Date(118, 0, 4);
        SettingsActivity.F.subscribe(new EventAction0.Listener() { // from class: com.daaw.NR
            @Override // com.daaw.C9938yg1.a
            public final void invoke() {
                LaunchIntentHandler.r();
            }
        }, linkedList);
        SettingsActivity.G.subscribe(new EventAction0.Listener() { // from class: com.daaw.bS
            @Override // com.daaw.C9938yg1.a
            public final void invoke() {
                LaunchIntentHandler.s(this.a);
            }
        }, linkedList);
        J();
        EH.H.subscribe(new EventAction1.Listener() { // from class: com.daaw.cS
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                LaunchIntentHandler.A((EH) obj);
            }
        }, linkedList);
        EH.I.subscribe(new EventAction1.Listener() { // from class: com.daaw.dS
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                LaunchIntentHandler.B((EH) obj);
            }
        }, linkedList);
        MainActivity.J0.subscribe(new EventAction1.Listener() { // from class: com.daaw.OR
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                LaunchIntentHandler.C((Activity) obj);
            }
        }, linkedList);
        MainActivity.K0.subscribe(new EventAction1.Listener() { // from class: com.daaw.PR
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                LaunchIntentHandler.D(this.a, (Activity) obj);
            }
        }, linkedList);
        MainActivity.N0.subscribe(new EventAction1.Listener() { // from class: com.daaw.QR
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                LaunchIntentHandler.E((Activity) obj);
            }
        }, linkedList);
        MainActivity.S0.subscribe(new EventAction1.Listener() { // from class: com.daaw.RR
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                LaunchIntentHandler.F(this.a, (Context) obj);
            }
        }, linkedList);
        MediaPlaybackService.n0.subscribe(new EventAction1.Listener() { // from class: com.daaw.SR
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                LaunchIntentHandler.G(this.a, (Context) obj);
            }
        }, linkedList);
        PlaybackQueueManager.F.subscribe(new EventFunc0.Listener() { // from class: com.daaw.TR
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return LaunchIntentHandler.t(this.a);
            }
        }, linkedList);
        PlaybackQueueManager.H.subscribe(new EventAction2.Listener() { // from class: com.daaw.VR
            @Override // com.daaw.C0321Ag1.a
            public final void invoke(Object obj, Object obj2) {
                LaunchIntentHandler.u((C2138Rl0) obj, (InterfaceC8771uX) obj2);
            }
        }, linkedList);
        MainActivity.f1.subscribe(new EventAction2.Listener() { // from class: com.daaw.WR
            @Override // com.daaw.C0321Ag1.a
            public final void invoke(Object obj, Object obj2) {
                LaunchIntentHandler.v((Activity) obj, ((Integer) obj2).intValue());
            }
        }, linkedList);
        MediaControlsView.INSTANCE.a().subscribe(new EventAction3.Listener() { // from class: com.daaw.XR
            @Override // com.daaw.C0425Bg1.a
            public final void invoke(Object obj, Object obj2, Object obj3) {
                LaunchIntentHandler.w(this.a, (View) obj, (View) obj2, (View) obj3);
            }
        }, linkedList);
        AppFragmentBase.F.subscribe(new EventAction2.Listener() { // from class: com.daaw.YR
            @Override // com.daaw.C0321Ag1.a
            public final void invoke(Object obj, Object obj2) {
                LaunchIntentHandler.x(this.a, (Integer) obj, (View) obj2);
            }
        }, linkedList);
        E3.b.b(new EventFunc1.Listener() { // from class: com.daaw.ZR
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return LaunchIntentHandler.y(obj);
            }
        }, linkedList);
        MainActivity.m1.subscribe(new EventFunc1.Listener() { // from class: com.daaw.aS
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return LaunchIntentHandler.z((Intent) obj);
            }
        }, linkedList);
    }

    public static final void A(EH eh) {
        KotlinIntrinsics.g(eh, "sender");
        AppSettings appSettingsE = AppSettings.e();
        appSettingsE.c0(AppSettings.X, 201709);
        a.C0151a c0151a = com.daaw.avee.a.d;
        appSettingsE.T(c0151a.b());
        Context contextB = c0151a.b();
        KotlinIntrinsics.d(contextB);
        PermissionHelper.a(contextB, eh.getActivity());
    }

    public static final void B(EH eh) {
        KotlinIntrinsics.g(eh, "sender");
        AppSettings.e().c0(AppSettings.X, 0);
        MainActivity mainActivityE = MainActivity.INSTANCE.e();
        if (mainActivityE != null) {
            mainActivityE.Y0();
        }
        Activity activity = eh.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void D(LaunchIntentHandler launchIntentHandler, Activity activity) {
        KotlinIntrinsics.g(launchIntentHandler, "this$0");
        launchIntentHandler.L();
    }

    public static final void E(Activity activity) {
        AppSettings.e().T(activity);
    }

    public static final void F(LaunchIntentHandler launchIntentHandler, Context context) {
        KotlinIntrinsics.g(launchIntentHandler, "this$0");
        launchIntentHandler.K(context);
    }

    public static final void G(final LaunchIntentHandler launchIntentHandler, final Context context) {
        KotlinIntrinsics.g(launchIntentHandler, "this$0");
        launchIntentHandler.b.post(new Runnable() { // from class: com.daaw.UR
            @Override // java.lang.Runnable
            public final void run() {
                LaunchIntentHandler.j(this.B, context);
            }
        });
    }

    public static void j(LaunchIntentHandler launchIntentHandler, Context context) {
        KotlinIntrinsics.g(launchIntentHandler, "this$0");
        launchIntentHandler.K(context);
    }

    public static final void r() {
        Context contextB = com.daaw.avee.a.d.b();
        if (contextB != null) {
            String string = contextB.getResources().getString(RString2.clearing_cache);
            KotlinIntrinsics.f(string, "getString(...)");
            AbstractC5075hI.a.invoke(string);
            AbstractC0934Gb1.e(contextB);
        }
    }

    public static final void s(LaunchIntentHandler launchIntentHandler) {
        KotlinIntrinsics.g(launchIntentHandler, "this$0");
        AppSettings.e().c0(AppSettings.X, 0);
        launchIntentHandler.L();
    }

    public static final Boolean t(LaunchIntentHandler launchIntentHandler) {
        KotlinIntrinsics.g(launchIntentHandler, "this$0");
        if (!launchIntentHandler.c) {
            launchIntentHandler.K(com.daaw.avee.a.d.d());
        }
        boolean z = l;
        l = false;
        return Boolean.valueOf(z);
    }

    public static final void u(C2138Rl0 c2138Rl0, InterfaceC8771uX interfaceC8771uX) {
        Object obj;
        KotlinIntrinsics.g(c2138Rl0, "list");
        if (m) {
            ObjectPair objectPair = c2138Rl0.size() > 0 ? c2138Rl0.get(0) : null;
            if (objectPair != null && (obj = objectPair.first) != null) {
                com.daaw.avee.comp.playback.PlaybackCommands.e.a(((TrackCollection) obj).g(), Boolean.FALSE, 0L, null);
            }
            m = false;
        }
    }

    public static final void v(Activity activity, int i2) {
        KotlinIntrinsics.g(activity, "activity");
        com.daaw.avee.comp.playback.PlaybackCommands.u.a();
        boolean z = k;
        l = z;
        m = z;
        if ((i2 == PermissionHelper.b || i2 == PermissionHelper.e) && Build.VERSION.SDK_INT >= 23) {
            activity.recreate();
        }
    }

    public static final void w(LaunchIntentHandler launchIntentHandler, View view, View view2, View view3) {
        KotlinIntrinsics.g(launchIntentHandler, "this$0");
        Date date = new Date();
        if (date.after(launchIntentHandler.d) && date.before(launchIntentHandler.e)) {
            if (view != null) {
                view.setBackgroundResource(RDrawable.snowflakes_pattern);
            }
            if (view2 != null) {
                view2.setBackgroundResource(RDrawable.snowflakes_pattern);
            }
        } else if (date.after(launchIntentHandler.f) && date.before(launchIntentHandler.g)) {
            if (view != null) {
                view.setBackgroundResource(RDrawable.newyear201x_pattern);
            }
            if (view2 != null) {
                view2.setBackgroundResource(RDrawable.newyear201x_pattern);
            }
        }
        launchIntentHandler.J();
    }

    public static final void x(LaunchIntentHandler launchIntentHandler, Integer num, View view) {
        KotlinIntrinsics.g(launchIntentHandler, "this$0");
        Date date = new Date();
        if (date.after(launchIntentHandler.d) && date.before(launchIntentHandler.e)) {
            if (view != null) {
                view.setBackgroundResource(RDrawable.snowflakes_pattern);
            }
        } else if (date.after(launchIntentHandler.f) && date.before(launchIntentHandler.g) && view != null) {
            view.setBackgroundResource(RDrawable.newyear201x_pattern);
        }
    }

    public static final File y(Object obj) {
        KotlinIntrinsics.g(obj, "localFolderId");
        return AppSettings.a(((Integer) obj).intValue());
    }

    public static final Boolean z(Intent intent) {
        TrackCollection trackCollection;
        String action;
        Uri data;
        String str;
        if (intent != null) {
            String action2 = intent.getAction();
            if (action2 != null) {
                str = ";" + intent.getData();
            } else {
                str = ";null";
            }
            AbstractC0441Bk1.c("LaunchIntent: action: " + action2 + str);
        }
        if (intent == null || (action = intent.getAction()) == null || !KotlinIntrinsics.c(action, "android.intent.action.VIEW") || (data = intent.getData()) == null) {
            trackCollection = null;
        } else {
            Context contextA = com.daaw.avee.a.d.a();
            if (contextA == null) {
                return Boolean.FALSE;
            }
            if (ThemePackageIO.d(contextA.getContentResolver(), data)) {
                int iC = ThemePackageIO.c(contextA, data);
                if (iC > 0) {
                    VisualizerController.Y(iC);
                }
                trackCollection = null;
            } else {
                trackCollection = new TrackCollection(-1L, data);
            }
        }
        if (trackCollection == null) {
            return Boolean.FALSE;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(trackCollection);
        MainActivity.b1.invoke(arrayList, 0);
        KotlinIntrinsics.d(intent);
        intent.setAction(null);
        return Boolean.TRUE;
    }

    public final void J() {
        Date date = new Date();
        if (date.after(this.d) && date.before(this.h)) {
            o = true;
        } else {
            o = false;
        }
    }

    public final void K(Context context) {
        this.c = true;
        if (context != null) {
            AppSettings appSettingsE = AppSettings.e();
            appSettingsE.w(context);
            if (k) {
                return;
            }
            boolean zH = appSettingsE.h(AppSettings.u);
            k = zH;
            AbstractC0441Bk1.a("isFirstLaunch: " + zH);
            appSettingsE.a0(AppSettings.u, false);
            boolean z = k;
            l = z;
            m = z;
        }
    }

    public final void L() {
        if (i.a()) {
            return;
        }
        EH.i(true);
    }

    public static final void C(Activity activity) {
    }
}
