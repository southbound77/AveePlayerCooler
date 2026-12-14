package com.daaw;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.daaw.EventAction2;
import com.daaw.EventAction3;
import com.daaw.EventAction4;
import com.daaw.EventAction5;
import com.daaw.EventFunc0;
import com.daaw.EventAction1;
import com.daaw.TrackCollection;
import com.daaw.EventAction0;
import com.daaw.ExoPlayerBackend;
import com.daaw.avee.MainActivity;
import com.daaw.avee.comp.playback.MediaPlaybackService;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.uw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class NowPlayingState {
    public static volatile boolean d;
    public static volatile boolean e;
    public static volatile TrackCollection f = TrackCollection.k;
    public static volatile TrackCollection.TrackInfo g = TrackCollection.h;
    public static volatile PlaybackPosition h = PlaybackPosition.c;
    public static volatile long i = 0;
    public static volatile int j = 0;
    public static volatile int k = 10;
    public static volatile boolean l = false;
    public static volatile boolean m = true;
    public C5415iX0 a;
    public final List b;
    public final Handler c;

    /* JADX INFO: renamed from: com.daaw.uw0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
            if (playbackUiControllerQ != null) {
                playbackUiControllerQ.F(false, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uw0$b */
    public class b implements Runnable {
        public final /* synthetic */ boolean B;
        public final /* synthetic */ TrackCollection C;
        public final /* synthetic */ Long D;
        public final /* synthetic */ Integer E;

        public b(boolean z, TrackCollection trackCollection, Long l, Integer num) {
            this.B = z;
            this.C = trackCollection;
            this.D = l;
            this.E = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.B && NowPlayingState.this.a.a(this.C)) {
                PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
                if (playbackQueueManagerC != null) {
                    playbackQueueManagerC.F(this.D);
                    return;
                }
                return;
            }
            if (this.E.intValue() == 1) {
                PlaybackQueueManager playbackQueueManagerC2 = PlaybackQueueManager.getInstance();
                if (playbackQueueManagerC2 != null) {
                    playbackQueueManagerC2.F(this.D);
                    return;
                }
                return;
            }
            if (this.E.intValue() != 2) {
                PlaybackQueueManager playbackQueueManagerC3 = PlaybackQueueManager.getInstance();
                if (playbackQueueManagerC3 != null) {
                    playbackQueueManagerC3.s(this.D);
                    return;
                }
                return;
            }
            PlaybackQueueManager playbackQueueManagerC4 = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC4 != null) {
                if (playbackQueueManagerC4.q()) {
                    playbackQueueManagerC4.G(this.D);
                } else {
                    playbackQueueManagerC4.s(this.D);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uw0$c */
    public class c implements Runnable {
        public final /* synthetic */ String B;
        public final /* synthetic */ Boolean C;
        public final /* synthetic */ Boolean D;
        public final /* synthetic */ boolean E;

        public c(String str, Boolean bool, Boolean bool2, boolean z) {
            this.B = str;
            this.C = bool;
            this.D = bool2;
            this.E = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.B;
            if (str != null && str.length() > 0) {
                AbstractC5075hI.a.invoke(this.B);
            }
            PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
            if (playbackUiControllerQ != null) {
                playbackUiControllerQ.F(this.C.booleanValue(), this.D.booleanValue());
            }
            MainActivity mainActivityE1 = MainActivity.e1();
            if (mainActivityE1 != null) {
                mainActivityE1.w1(this.E || (mainActivityE1.currentFragmentPage == 2 && this.C.booleanValue()), this.E);
            }
        }
    }

    public NowPlayingState(C5415iX0 c5415iX0) {
        LinkedList linkedList = new LinkedList();
        this.b = linkedList;
        this.c = new Handler();
        this.a = c5415iX0;
        MainActivity.N0.subscribe(new EventAction1.Listener() { // from class: com.daaw.yv0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                NowPlayingState.U((Activity) obj);
            }
        }, linkedList);
        MediaPlaybackService.o0.subscribe(new EventAction1.Listener() { // from class: com.daaw.Av0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                NowPlayingState.y((Context) obj);
            }
        }, linkedList);
        MediaPlaybackService.r0.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Mv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return Boolean.valueOf(NowPlayingState.m);
            }
        }, linkedList);
        MediaPlaybackService.q0.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Yv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return this.a.d0();
            }
        }, linkedList);
        MediaPlaybackService.t0.subscribe(new EventAction4.Listener() { // from class: com.daaw.aw0
            @Override // com.daaw.C0529Cg1.a
            public final void b(Object obj, Object obj2, Object obj3, Object obj4) {
                this.a.g0((TrackCollection) obj, (InterfaceC6540mX) obj2, (TrackCollection.TrackInfo) obj3, (PlaybackPosition) obj4);
            }
        }, linkedList);
        MediaPlaybackService.E0.subscribe(new EventAction1.Listener() { // from class: com.daaw.bw0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                NowPlayingState.i = ((Long) obj).longValue();
            }
        }, linkedList);
        MediaPlaybackService.u0.subscribe(new EventAction1.Listener() { // from class: com.daaw.cw0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                this.a.h0((Integer) obj);
            }
        }, linkedList);
        MediaPlaybackService.p0.subscribe(new EventAction1.Listener() { // from class: com.daaw.dw0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                this.a.i0((Context) obj);
            }
        }, linkedList);
        MediaPlaybackService.v0.subscribe(new EventAction1.Listener() { // from class: com.daaw.ew0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                NowPlayingState.k = ((Integer) obj).intValue();
            }
        }, linkedList);
        MediaPlaybackService.w0.subscribe(new EventAction1.Listener() { // from class: com.daaw.gw0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                NowPlayingState.l = ((Boolean) obj).booleanValue();
            }
        }, linkedList);
        MediaPlaybackService.x0.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Jv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return Boolean.valueOf(AppSettings.e().h(AppSettings.r));
            }
        }, linkedList);
        MediaPlaybackService.y0.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Uv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return Float.valueOf(AppSettings.e().k(AppSettings.O) * 0.01f);
            }
        }, linkedList);
        MediaPlaybackService.z0.subscribe(new EventFunc0.Listener() { // from class: com.daaw.fw0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return this.a.X();
            }
        }, linkedList);
        MediaPlaybackService.A0.subscribe(new EventAction0.Listener() { // from class: com.daaw.ow0
            @Override // com.daaw.C9938yg1.a
            public final void invoke() {
                this.a.Y();
            }
        }, linkedList);
        MediaPlaybackService.D0.subscribe(new EventAction0.Listener() { // from class: com.daaw.pw0
            @Override // com.daaw.C9938yg1.a
            public final void invoke() {
                this.a.Z();
            }
        }, linkedList);
        MediaPlaybackService.C0.subscribe(new EventAction0.Listener() { // from class: com.daaw.qw0
            @Override // com.daaw.C9938yg1.a
            public final void invoke() {
                this.a.a0();
            }
        }, linkedList);
        MediaPlaybackService.L0.subscribe(new EventAction5.Listener() { // from class: com.daaw.rw0
            @Override // com.daaw.C0642Dg1.a
            public final void e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                this.a.b0((Context) obj, (G3) obj2, (InterfaceC7381pY) obj3, (Integer) obj4, (Integer) obj5);
            }
        }, linkedList);
        PlaybackUiController.g0.subscribe(new EventAction1.Listener() { // from class: com.daaw.sw0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                NowPlayingState.d((Integer) obj);
            }
        }, linkedList);
        PlaybackUiController.h0.subscribe(new EventAction0.Listener() { // from class: com.daaw.tw0
            @Override // com.daaw.C9938yg1.a
            public final void invoke() {
                ExoPlayerBackend.e.b.invoke("Select track");
            }
        }, linkedList);
        PlaybackUiController.Y.subscribe(new EventAction0.Listener() { // from class: com.daaw.zv0
            @Override // com.daaw.C9938yg1.a
            public final void invoke() {
                AppSettings.e().k0(AppSettings.r);
            }
        }, linkedList);
        PlaybackUiController.f0.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Bv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return Integer.valueOf(this.a.l0());
            }
        }, linkedList);
        PlaybackUiController.F.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Cv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return Boolean.valueOf(AppSettings.e().h(AppSettings.r));
            }
        }, linkedList);
        PlaybackUiController.G.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Dv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return this.a.c0();
            }
        }, linkedList);
        PlaybackUiController.P.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Ev0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return NowPlayingState.F();
            }
        }, linkedList);
        PlaybackUiController.Q.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Fv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return NowPlayingState.v();
            }
        }, linkedList);
        PlaybackUiController.R.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Gv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return NowPlayingState.L();
            }
        }, linkedList);
        PlaybackUiController.S.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Hv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return this.a.e0();
            }
        }, linkedList);
        PlaybackUiController.T.subscribe(new EventAction2.Listener() { // from class: com.daaw.Iv0
            @Override // com.daaw.C0321Ag1.a
            public final void invoke(Object obj, Object obj2) {
                com.daaw.avee.comp.playback.PlaybackCommands.n.a((Integer) obj);
            }
        }, linkedList);
        PlaybackUiController.U.subscribe(new EventAction2.Listener() { // from class: com.daaw.Kv0
            @Override // com.daaw.C0321Ag1.a
            public final void invoke(Object obj, Object obj2) {
                Integer num = (Integer) obj;
                AppSettings.e().c0(AppSettings.O, (num.intValue() - 5) * 20);
            }
        }, linkedList);
        PlaybackUiController.V.subscribe(new EventAction2.Listener() { // from class: com.daaw.Lv0
            @Override // com.daaw.C0321Ag1.a
            public final void invoke(Object obj, Object obj2) {
                Integer num = (Integer) obj;
                AppSettings.e().c0(AppSettings.P, (num.intValue() - 1) * 1000);
            }
        }, linkedList);
        PlaybackUiController.W.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Nv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return Boolean.valueOf(AppSettings.e().h(AppSettings.z));
            }
        }, linkedList);
        PlaybackUiController.X.subscribe(new EventAction1.Listener() { // from class: com.daaw.Ov0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                AppSettings.e().a0(AppSettings.z, ((Boolean) obj).booleanValue());
            }
        }, linkedList);
        PlaybackUiController.d0.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Pv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return Integer.valueOf(NowPlayingState.j);
            }
        }, linkedList);
        PlaybackUiController.e0.subscribe(new EventAction1.Listener() { // from class: com.daaw.Qv0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                com.daaw.avee.comp.playback.PlaybackCommands.j.a((Integer) obj);
            }
        }, linkedList);
        PlaybackUiController.M.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Rv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return NowPlayingState.g();
            }
        }, linkedList);
        PlaybackUiController.N.subscribe(new EventFunc0.Listener() { // from class: com.daaw.Sv0
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return NowPlayingState.i();
            }
        }, linkedList);
        MainActivity.Q0.subscribe(new EventAction0.Listener() { // from class: com.daaw.Tv0
            @Override // com.daaw.C9938yg1.a
            public final void invoke() {
                com.daaw.avee.comp.playback.PlaybackCommands.c.invoke();
            }
        }, linkedList);
        MainActivity.K0.subscribe(new EventAction1.Listener() { // from class: com.daaw.Vv0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                NowPlayingState.q((Activity) obj);
            }
        }, linkedList);
        MainActivity.N0.subscribe(new EventAction1.Listener() { // from class: com.daaw.Wv0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                NowPlayingState.s((Activity) obj);
            }
        }, linkedList);
        AppSettings.g.subscribe(new EventAction3.Listener() { // from class: com.daaw.Xv0
            @Override // com.daaw.C0425Bg1.a
            public final void invoke(Object obj, Object obj2, Object obj3) {
                this.a.f0((Integer) obj, (Integer) obj2, (Boolean) obj3);
            }
        }, linkedList);
        AppSettings.h.subscribe(new EventAction2.Listener() { // from class: com.daaw.Zv0
            @Override // com.daaw.C0321Ag1.a
            public final void invoke(Object obj, Object obj2) {
                NowPlayingState.e((Integer) obj, (Boolean) obj2);
            }
        }, linkedList);
    }

    public static /* synthetic */ ObjectPair F() {
        Integer num = (Integer) com.daaw.avee.comp.playback.PlaybackCommands.p.a(0);
        num.intValue();
        return new ObjectPair(num, Integer.valueOf(k));
    }

    public static /* synthetic */ ObjectPair L() {
        return null;
    }

    public static /* synthetic */ void M(TrackCollection.TrackInfo bVar) {
        MainActivity mainActivityE1 = MainActivity.e1();
        if (mainActivityE1 != null) {
            mainActivityE1.H1(bVar);
        }
        PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
        if (playbackUiControllerQ != null) {
            playbackUiControllerQ.G(g, h);
        }
    }

    public static /* synthetic */ void U(Activity activity) {
        PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
        if (playbackQueueManagerC != null) {
            playbackQueueManagerC.x(activity);
        }
        com.daaw.avee.comp.playback.PlaybackCommands.b.a();
    }

    public static /* synthetic */ void d(Integer num) {
        if (num.intValue() == 0) {
            AppSettings.e().c0(AppSettings.K, 0);
        } else if (num.intValue() == 1) {
            AppSettings.e().c0(AppSettings.K, 1);
        }
    }

    public static /* synthetic */ void e(Integer num, Boolean bool) {
        if (num.intValue() == AppSettings.r) {
            PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
            if (playbackUiControllerQ != null) {
                playbackUiControllerQ.y(bool.booleanValue());
            }
            com.daaw.avee.comp.playback.PlaybackCommands.q.a(bool);
        }
    }

    public static /* synthetic */ ObjectPair g() {
        return new ObjectPair(g, h);
    }

    public static /* synthetic */ ObjectPair i() {
        return new ObjectPair(Boolean.valueOf(d), Boolean.valueOf(e));
    }

    public static /* synthetic */ void n() {
        PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
        if (playbackUiControllerQ != null) {
            playbackUiControllerQ.w(j);
        }
    }

    public static /* synthetic */ void q(Activity activity) {
        m = false;
        com.daaw.avee.comp.playback.PlaybackCommands.g.a();
        com.daaw.avee.comp.playback.PlaybackCommands.h.a(Boolean.FALSE);
    }

    public static /* synthetic */ void r(boolean z) {
        MainActivity mainActivityE1 = MainActivity.e1();
        if (mainActivityE1 != null) {
            mainActivityE1.w1(z || (mainActivityE1.currentFragmentPage == 2 && d), z);
        }
    }

    public static /* synthetic */ void s(Activity activity) {
        m = true;
        com.daaw.avee.comp.playback.PlaybackCommands.h.a(Boolean.TRUE);
    }

    public static /* synthetic */ void u() {
        PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
        if (playbackQueueManagerC != null) {
            if (playbackQueueManagerC.o() == 0) {
                playbackQueueManagerC.T(1, true);
            } else {
                playbackQueueManagerC.T(0, true);
            }
        }
    }

    public static /* synthetic */ ObjectPair v() {
        return new ObjectPair(Integer.valueOf((AppSettings.e().k(AppSettings.O) / 20) + 5), 10);
    }

    public static /* synthetic */ void y(Context context) {
        StatusBarUtils.c();
        PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
        if (playbackQueueManagerC != null) {
            playbackQueueManagerC.x(context);
        }
    }

    public final float W() {
        return 1.0f;
    }

    public final /* synthetic */ Float X() {
        return Float.valueOf(AppSettings.e().k(AppSettings.P) * 0.001f * W());
    }

    public final /* synthetic */ void Y() {
        this.c.post(new Runnable() { // from class: com.daaw.jw0
            @Override // java.lang.Runnable
            public final void run() {
                NowPlayingState.u();
            }
        });
    }

    public final /* synthetic */ void Z() {
        this.c.post(new Runnable() { // from class: com.daaw.iw0
            @Override // java.lang.Runnable
            public final void run() {
                PlaybackQueueManager.getInstance().H();
            }
        });
    }

    public final /* synthetic */ void a0() {
        this.c.post(new Runnable() { // from class: com.daaw.hw0
            @Override // java.lang.Runnable
            public final void run() {
                PlaybackQueueManager.getInstance().t();
            }
        });
    }

    public final /* synthetic */ void b0(Context context, final G3 g3, final InterfaceC7381pY interfaceC7381pY, final Integer num, final Integer num2) {
        this.c.post(new Runnable() { // from class: com.daaw.lw0
            @Override // java.lang.Runnable
            public final void run() {
                G3 g32 = g3;
                new E3().q(false, g32.a, g32.b, g32.c, interfaceC7381pY, num.intValue(), num2.intValue(), 0, -1, false, null, null);
            }
        });
    }

    public final /* synthetic */ Boolean c0() {
        return Boolean.valueOf(n0());
    }

    public final /* synthetic */ Integer d0() {
        return Integer.valueOf(l0());
    }

    public final /* synthetic */ C61 e0() {
        return new C61(Integer.valueOf((AppSettings.e().k(AppSettings.P) / 1000) + 1), 10, Float.valueOf(W()));
    }

    public final /* synthetic */ void f0(Integer num, Integer num2, Boolean bool) {
        if (num.intValue() == AppSettings.K) {
            o0(num2);
            return;
        }
        if (num.intValue() != AppSettings.O) {
            if (num.intValue() == AppSettings.P) {
                com.daaw.avee.comp.playback.PlaybackCommands.t.a(Float.valueOf(num2.intValue() * 0.001f * W()));
            }
        } else {
            PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
            if (playbackUiControllerQ != null) {
                playbackUiControllerQ.s(n0());
            }
            com.daaw.avee.comp.playback.PlaybackCommands.s.a(Float.valueOf(num2.intValue() * 0.01f));
        }
    }

    public final /* synthetic */ void g0(TrackCollection trackCollection, InterfaceC6540mX interfaceC6540mX, final TrackCollection.TrackInfo bVar, PlaybackPosition playbackPosition) {
        f = trackCollection;
        h = playbackPosition;
        g = bVar;
        this.c.post(new Runnable() { // from class: com.daaw.kw0
            @Override // java.lang.Runnable
            public final void run() {
                NowPlayingState.M(bVar);
            }
        });
    }

    public final /* synthetic */ void h0(Integer num) {
        j = num.intValue();
        this.c.post(new Runnable() { // from class: com.daaw.mw0
            @Override // java.lang.Runnable
            public final void run() {
                NowPlayingState.n();
            }
        });
    }

    public final /* synthetic */ void i0(Context context) {
        this.c.post(new a());
    }

    public void j0(Boolean bool, Boolean bool2, Integer num, String str, TrackCollection trackCollection, boolean z) {
        d = bool.booleanValue();
        e = bool2.booleanValue();
        this.c.post(new c(str, bool, bool2, z));
    }

    public void k0(Integer num, Boolean bool, Long l2, boolean z, TrackCollection trackCollection) {
        if (bool.booleanValue()) {
            this.c.post(new b(z, trackCollection, l2, num));
        }
    }

    public final int l0() {
        return AppSettings.e().k(AppSettings.K);
    }

    public void m0(Integer num, Activity activity, boolean z) {
        MainActivity mainActivityE1 = MainActivity.e1();
        if (mainActivityE1 != null) {
            mainActivityE1.w1(z || (num.intValue() == 2 && d), z);
        }
    }

    public final boolean n0() {
        return AppSettings.e().k(AppSettings.O) != 0;
    }

    public void o0(Integer num) {
        com.daaw.avee.comp.playback.PlaybackCommands.v.a(num);
        PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
        if (playbackUiControllerQ != null) {
            playbackUiControllerQ.v(num.intValue());
        }
    }

    public void p0(final boolean z) {
        this.c.post(new Runnable() { // from class: com.daaw.nw0
            @Override // java.lang.Runnable
            public final void run() {
                NowPlayingState.r(z);
            }
        });
    }
}
