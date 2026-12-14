package com.daaw.avee.comp.playback;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.RemoteControlClient;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import com.daaw.AC0;
import com.daaw.AbstractC0441Bk1;
import com.daaw.PlaybackNotificationHelper;
import com.daaw.StatusBarUtils;
import com.daaw.MediaStoreQueries;
import com.daaw.AbstractC4796gI;
import com.daaw.AbstractC5075hI;
import com.daaw.RInteger;
import com.daaw.BaseIntentService;
import com.daaw.ObjectPair;
import com.daaw.EventAction3;
import com.daaw.EventAction4;
import com.daaw.EventAction5;
import com.daaw.PlaybackPosition;
import com.daaw.EventFunc0;
import com.daaw.EventFunc1;
import com.daaw.EventAction1;
import com.daaw.TrackCollection;
import com.daaw.BitmapRef;
import com.daaw.HeadsetPlugReceiver;
import com.daaw.PlaybackQueueManager;
import com.daaw.EventAction0;
import com.daaw.G3;
import com.daaw.MediaServiceConstants;
import com.daaw.InterfaceC6540mX;
import com.daaw.InterfaceC7381pY;
import com.daaw.RString2;
import com.daaw.Func0;
import com.daaw.AppSettings;
import com.daaw.NativeMediaPlayerBackend;
import com.daaw.ExoPlayerBackend;
import com.daaw.AudioBufferChunk;
import com.daaw.avee.comp.playback.AudioSampleBuffer;
import com.daaw.avee.comp.playback.AudioEffectsController;
import com.daaw.avee.comp.playback.MediaPlayerBackend;
import com.daaw.avee.comp.playback.view.MediaAppWidgetProvider;

/* JADX INFO: loaded from: classes.dex */
public class MediaPlaybackService extends BaseIntentService implements MediaServiceConstants, AudioManager.OnAudioFocusChangeListener {
    public final boolean[] F;
    public final boolean[] G;
    public boolean H;
    public int I;
    public HeadsetPlugReceiver J;
    public ComponentName K;
    public RemoteControlClient L;
    public InterfaceC7381pY M;
    public boolean N;
    public ObjectPair O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public k V;
    public int W;
    public boolean X;
    public boolean Y;
    public com.daaw.avee.comp.playback.PlayerController Z;
    public int repeatmode;
    public int cardid;
    public AudioManager audio;
    public b.C0153b d0;
    public com.daaw.avee.a e0;
    public Object f0;
    public String g0;
    public Runnable h0;
    public Runnable i0;
    public e.b j0;
    public final Runnable k0;
    public final Runnable l0;
    public TrackCollection m0;
    public static EventAction1 n0 = new EventAction1();
    public static EventAction1 o0 = new EventAction1();
    public static EventAction1 p0 = new EventAction1();
    public static EventFunc0 q0 = new EventFunc0();
    public static EventFunc0 r0 = new EventFunc0();
    public static EventAction5 s0 = new EventAction5();
    public static EventAction4 t0 = new EventAction4();
    public static EventAction1 u0 = new EventAction1();
    public static EventAction1 v0 = new EventAction1();
    public static EventAction1 w0 = new EventAction1();
    public static EventFunc0 x0 = new EventFunc0();
    public static EventFunc0 y0 = new EventFunc0();
    public static EventFunc0 z0 = new EventFunc0();
    public static EventAction0 A0 = new EventAction0();
    public static EventAction5 B0 = new EventAction5();
    public static EventAction0 C0 = new EventAction0();
    public static EventAction0 D0 = new EventAction0();
    public static EventAction1 E0 = new EventAction1();
    public static EventAction3 F0 = new EventAction3();
    public static EventFunc0 G0 = new EventFunc0();
    public static EventFunc0 H0 = new EventFunc0();
    public static EventFunc1 I0 = new EventFunc1();
    public static EventFunc1 J0 = new EventFunc1();
    public static EventAction1 K0 = new EventAction1();
    public static EventAction5 L0 = new EventAction5();
    public static EventAction0 M0 = new EventAction0();
    public static EventAction1 N0 = new EventAction1();
    public static MediaPlaybackService O0 = null;

    public class a implements Runnable {
        public final /* synthetic */ b.c B;

        public a(b.c cVar) {
            this.B = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaPlaybackService.this.y0(this.B);
        }
    }

    public class b implements e.b {
        public b() {
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public void a(boolean z, String str) {
            MediaPlaybackService.this.c0(z, str);
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public void b() {
            MediaPlaybackService.M0.invoke();
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public void c(b.C0153b c0153b) {
            MediaPlaybackService.this.d0 = c0153b;
            MediaPlaybackService.K0.invoke(c0153b);
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public b.c d(String str) {
            return (b.c) MediaPlaybackService.I0.invoke(str, null);
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public boolean e(String str) {
            return ((Boolean) MediaPlaybackService.J0.invoke(str, Boolean.FALSE)).booleanValue();
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public void f(boolean z) {
            MediaPlaybackService.w0.invoke(Boolean.valueOf(z));
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public void g(boolean z) {
            MediaPlaybackService.this.Y(z);
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public boolean h() {
            return MediaPlaybackService.this.l0();
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public void i(int i, int i2, float f) {
            MediaPlaybackService.F0.invoke(Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f));
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public void j(boolean z, int i) {
            MediaPlaybackService.this.a0(z, i);
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public void k(AudioBufferChunk ui) {
            MediaPlaybackService.N0.invoke(ui);
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public int l() {
            return ((Integer) MediaPlaybackService.H0.invoke(0)).intValue();
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public void m(long j) {
            MediaPlaybackService.this.X(j);
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public SurfaceHolder n() {
            return (SurfaceHolder) MediaPlaybackService.G0.invoke(null);
        }

        @Override // com.daaw.avee.comp.playback.e.b
        public void o() {
            MediaPlaybackService.this.Z();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                MediaPlaybackService.this.O();
                notifyAll();
                MediaPlaybackService.this.F[0] = true;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                MediaPlaybackService.this.y();
                notifyAll();
                MediaPlaybackService.this.G[0] = true;
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaPlaybackService.this.p0();
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ int B;

        public f(int i) {
            this.B = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaPlaybackService.this.u0(this.B);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaPlaybackService.this.r0();
        }
    }

    public class h implements InterfaceC7381pY {
        public Object a;

        public h() {
        }

        @Override // com.daaw.InterfaceC7381pY
        public void a(Object obj) {
            this.a = obj;
        }

        @Override // com.daaw.InterfaceC7381pY
        public void b(BitmapRef bitmapRef, String str, String str2) {
            MediaPlaybackService.this.B0(StatusBarUtils.h(BitmapRef.g(bitmapRef)));
            BitmapRef.c(bitmapRef);
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ Bitmap B;

        public i(Bitmap bitmap) {
            this.B = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaPlaybackService.this.A0(this.B);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.daaw.avee.comp.playback.MediaPlayerBackend eVarG = MediaPlaybackService.this.G();
            if (eVarG != null) {
                eVarG.getEqualizerState();
            }
        }
    }

    public class k implements Runnable {
        public final long B;
        public final boolean C;
        public TrackCollection D;

        public k(long j, boolean z, TrackCollection trackCollection) {
            this.B = j;
            this.C = z;
            this.D = trackCollection;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MediaPlaybackService.this.H) {
                MediaPlaybackService.B0.invoke(Integer.valueOf(MediaPlaybackService.this.a0), Boolean.valueOf(MediaPlaybackService.this.U), Long.valueOf(this.B), Boolean.valueOf(this.C), this.D);
            }
        }
    }

    public MediaPlaybackService() {
        super("MediaPlaybackService");
        this.F = new boolean[1];
        this.G = new boolean[1];
        this.H = false;
        this.I = -1;
        this.N = false;
        this.O = null;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = -1;
        this.U = false;
        this.V = new k(0L, false, null);
        this.W = 4;
        this.X = false;
        this.Y = true;
        this.repeatmode = -1;
        this.cardid = 0;
        this.d0 = null;
        this.e0 = null;
        this.g0 = null;
        this.h0 = new Runnable() { // from class: com.daaw.Gi0
            @Override // java.lang.Runnable
            public final void run() {
                this.B.R();
            }
        };
        this.i0 = new Runnable() { // from class: com.daaw.Hi0
            @Override // java.lang.Runnable
            public final void run() {
                this.B.S();
            }
        };
        this.j0 = new b();
        this.k0 = new c();
        this.l0 = new d();
        this.m0 = null;
        b(false);
        this.Z = new com.daaw.avee.comp.playback.PlayerController(com.daaw.avee.comp.playback.MediaPlayerBackend.NULL, this.j0, 0L);
    }

    public static int A(Context context) {
        Cursor cursorE = MediaStoreQueries.e(context.getContentResolver(), Uri.parse("content://media/external/fs_id"), null, null, null, null);
        if (cursorE == null) {
            return -1;
        }
        cursorE.moveToFirst();
        int i2 = cursorE.getInt(0);
        cursorE.close();
        return i2;
    }

    public static MediaPlaybackService D() {
        return O0;
    }

    public final void A0(Bitmap bitmap) {
        RemoteControlClient.MetadataEditor metadataEditorEditMetadata = this.L.editMetadata(false);
        metadataEditorEditMetadata.putBitmap(100, bitmap);
        metadataEditorEditMetadata.apply();
    }

    public TrackCollection B() {
        ObjectPair objectPair = this.O;
        if (objectPair == null) {
            return null;
        }
        return (TrackCollection) objectPair.first;
    }

    public final void B0(Bitmap bitmap) {
        this.C.post(new i(bitmap));
    }

    public b.C0153b C() {
        this.C.post(new j());
        return this.d0;
    }

    public void C0(int i2, boolean z) {
        if (this.repeatmode == i2) {
            return;
        }
        this.repeatmode = i2;
        if (z) {
            if (i2 == 0) {
                b0(RString2.playback_repeat_off);
            } else if (i2 == 1) {
                b0(RString2.playback_repeat_current);
            } else if (i2 == 2) {
                b0(RString2.playback_repeat_all);
            }
        }
        u0.invoke(Integer.valueOf(this.repeatmode));
    }

    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public final void V(boolean z) {
        this.Y = z;
        R0();
    }

    public TrackCollection E() {
        ObjectPair objectPairF = F();
        return objectPairF != null ? (TrackCollection) objectPairF.first : TrackCollection.k;
    }

    public void E0(final boolean z) {
        this.C.post(new Runnable() { // from class: com.daaw.Ki0
            @Override // java.lang.Runnable
            public final void run() {
                this.B.V(z);
            }
        });
    }

    public ObjectPair F() {
        ObjectPair objectPair = this.O;
        if (objectPair != null) {
            return objectPair;
        }
        return null;
    }

    public void F0(int i2) {
        this.Z.s().u(i2);
        if (H() == 1) {
            p0();
        }
    }

    public final com.daaw.avee.comp.playback.MediaPlayerBackend G() {
        return this.Z.s();
    }

    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public final void W(SurfaceHolder surfaceHolder) {
        this.Z.s().m(surfaceHolder);
    }

    public int H() {
        com.daaw.avee.comp.playback.MediaPlayerBackend eVarS = this.Z.s();
        if (eVarS instanceof NativeMediaPlayerBackend) {
            return 0;
        }
        return eVarS instanceof ExoPlayerBackend ? 1 : -1;
    }

    public void H0(final SurfaceHolder surfaceHolder) {
        this.C.post(new Runnable() { // from class: com.daaw.Li0
            @Override // java.lang.Runnable
            public final void run() {
                this.B.W(surfaceHolder);
            }
        });
    }

    public com.daaw.avee.comp.playback.AudioSampleBuffer I(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, a.g gVar) {
        com.daaw.avee.comp.playback.MediaPlayerBackend eVarG = G();
        if (eVarG != null) {
            return eVarG.readAudioFrame(aVar, gVar);
        }
        return null;
    }

    public void I0(int i2) {
        this.audio.setStreamVolume(3, i2, 0);
    }

    public int J() {
        return this.audio.getStreamVolume(3);
    }

    public void J0(boolean z) {
        if (G() != null) {
            G().e(z);
        }
    }

    public int K() {
        return this.audio.getStreamMaxVolume(3);
    }

    public void K0(float f2) {
        this.audio.setStreamVolume(3, (int) (this.audio.getStreamMaxVolume(3) * f2), 0);
    }

    public float L() {
        return this.audio.getStreamVolume(3) / this.audio.getStreamMaxVolume(3);
    }

    public void L0(float f2) {
        if (G() != null) {
            G().x(f2);
        }
    }

    public boolean M() {
        if (this.X) {
            return false;
        }
        AbstractC0441Bk1.a("active state");
        this.C.removeCallbacks(this.h0);
        TrackCollection.TrackInfo bVarJ = E().j(getApplicationContext());
        if (this.g0 == null) {
            this.g0 = PlaybackNotificationHelper.d(this);
        }
        startForeground(1, PlaybackNotificationHelper.f(this, 1, this.g0, bVarJ, P(), T0(), MediaPlaybackService.class, 0, new Func0() { // from class: com.daaw.Ji0
            @Override // com.daaw.Func0
            public final Object invoke() {
                return this.a.Q();
            }
        }));
        this.X = true;
        return true;
    }

    public final void M0(boolean z) {
        this.U = z;
        s0.invoke(Boolean.valueOf(P()), Boolean.valueOf(T0()), Integer.valueOf(this.T), null, null);
    }

    public void N(boolean z) {
        if (z) {
            AbstractC0441Bk1.a("idle state");
            this.X = false;
            this.C.removeCallbacks(this.h0);
            this.C.postDelayed(this.h0, getResources().getInteger(RInteger.service_idle_timeout));
            stopForeground(z);
            if (z) {
                PlaybackNotificationHelper.c(this, 1);
            }
        }
    }

    public void N0() {
        M0(false);
        this.Q = false;
        this.R = false;
        if (AppSettings.e().K(getApplicationContext(), "pref_fadePlayPause", true)) {
            this.Z.H();
        } else {
            this.Z.F();
        }
    }

    public void O() {
        this.X = false;
        n0.invoke(this);
        u0(((Integer) q0.invoke(-1)).intValue());
        this.audio = (AudioManager) getSystemService("audio");
        this.J = new HeadsetPlugReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        registerReceiver(this.J, intentFilter);
        ComponentName componentName = new ComponentName(this, (Class<?>) MediaButtonEventReceiver.class);
        this.K = componentName;
        try {
            this.audio.registerMediaButtonEventReceiver(componentName);
        } catch (Exception e2) {
            AbstractC0441Bk1.c("registerMediaButtonEventReceiver failed: " + e2.getMessage());
        }
        try {
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(this.K);
            RemoteControlClient remoteControlClient = new RemoteControlClient(PendingIntent.getBroadcast(getApplicationContext(), 0, intent, 67108864));
            this.L = remoteControlClient;
            this.audio.registerRemoteControlClient(remoteControlClient);
            this.L.setTransportControlFlags(189);
        } catch (Exception e3) {
            AbstractC0441Bk1.c("remoteControlClient failed: " + e3.getMessage());
        }
        v0.invoke(Integer.valueOf(K()));
        this.cardid = A(this);
        C0(0, false);
        this.H = true;
        k0();
        R0();
        c0(true, null);
        w0.invoke(Boolean.valueOf(G().f()));
        V(((Boolean) r0.invoke(Boolean.TRUE)).booleanValue());
        this.f0 = PlaybackQueueManager.getInstance();
    }

    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public final void R() {
        if (G() != null) {
            G().stop();
        }
        stopSelf(this.I);
        this.X = false;
    }

    public boolean P() {
        return G().isPlaying();
    }

    public void P0() {
        if (T0()) {
            g0(false);
        } else {
            h0();
        }
    }

    public final /* synthetic */ Handler Q() {
        if (this.H) {
            return this.C;
        }
        return null;
    }

    public void Q0() {
        if (G() != null) {
            G().e(!G().f());
        }
    }

    public final boolean R0() {
        return S0(false);
    }

    public final /* synthetic */ void S() {
        E0.invoke(Long.valueOf(i0()));
        j0(100L);
    }

    public final boolean S0(boolean z) {
        boolean z2 = this.Q && AppSettings.e().K(getApplicationContext(), "pref_resumePlayingAfterAudioFocusGained", true);
        if ((!this.Y || ((G() != null && G().isPlaying()) || z2)) && !z) {
            if (G() == null || !G().isPlaying()) {
                m0();
            }
            return M();
        }
        if (!z) {
            m0();
        }
        N(z);
        return false;
    }

    public final /* synthetic */ Handler T() {
        if (this.H) {
            return this.C;
        }
        return null;
    }

    public boolean T0() {
        return this.U;
    }

    public void X(long j2) {
        this.C.removeCallbacksAndMessages(Integer.valueOf(this.W));
        this.C.postAtTime(new k(j2, false, null), Integer.valueOf(this.W), 0L);
    }

    public void Y(boolean z) {
        this.C.removeCallbacksAndMessages(Integer.valueOf(this.W));
        this.C.postAtTime(new k(0L, z, B()), Integer.valueOf(this.W), SystemClock.uptimeMillis() + 1000);
    }

    public void Z() {
        this.C.removeCallbacksAndMessages(Integer.valueOf(this.W));
        this.C.postAtTime(this.V, Integer.valueOf(this.W), 0L);
    }

    @Override // com.daaw.BaseIntentService
    public void a(Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action) {
                case "REPEAT_MODE_ACTION":
                    C0(intent.getIntExtra("EXTRA_ARG_1", 0), true);
                    break;
                case "EXIT_ACTION":
                    R();
                    break;
                case "SEEK_ACTION":
                    t0(intent.getLongExtra("EXTRA_ARG_1", 0L));
                    break;
                case "TOGGLE_PAUSE_ACTION":
                    P0();
                    break;
                case "TOGGLE_MUTE_ACTION":
                    Q0();
                    break;
                case "STOP_ACTION":
                    N0();
                    break;
                case "VIDEO_SCALING_MODE_ACTION":
                    F0(intent.getIntExtra("EXTRA_ARG_1", 0));
                    break;
                case "SET_MUTE_ACTION":
                    J0(intent.getBooleanExtra("EXTRA_ARG_1", false));
                    break;
                case "PLAY_DATA_SOURCE_ACTION":
                    String stringExtra = intent.getStringExtra("EXTRA_ARG_1");
                    TrackCollection trackCollection = stringExtra != null ? new TrackCollection(stringExtra) : null;
                    boolean booleanExtra = intent.getBooleanExtra("EXTRA_ARG_2", false);
                    long longExtra = intent.getLongExtra("EXTRA_ARG_3", 0L);
                    long longExtra2 = intent.getLongExtra("EXTRA_ARG_4", 0L);
                    ObjectPair objectPair = trackCollection != null ? new ObjectPair(trackCollection, null) : null;
                    M0(booleanExtra);
                    f0(objectPair, longExtra, longExtra2);
                    break;
                case "HEADSET_ASSIST_ACTION":
                    A0.invoke();
                    break;
                case "PLAY_ACTION":
                    h0();
                    break;
                case "CROSS_FADE_VALUE_ACTION":
                    x0(intent.getFloatExtra("EXTRA_ARG_1", -1.0f));
                    break;
                case "TIMEOUT_DISABLE_ACTION":
                    V(false);
                    break;
                case "VOLUME_STEREO_BALANCE_ACTION":
                    L0(intent.getFloatExtra("EXTRA_ARG_1", 0.0f));
                    break;
                case "PREVIOUS_ACTION":
                    D0.invoke();
                    break;
                case "ACTIVITY_AND_SERVICE_EXIT_ACTION":
                    AbstractC4796gI.a.invoke();
                    R();
                    break;
                case "VOLUME_PERCENTAGE_ACTION":
                    K0(intent.getFloatExtra("EXTRA_ARG_1", 20.0f));
                    break;
                case "NEXT_ACTION":
                    C0.invoke();
                    break;
                case "AUDIO_BECOMING_NOISY_ACTION":
                    g0(true);
                    break;
                case "PAUSE_ACTION":
                    g0(false);
                    break;
                case "ACTION_HEADSET_PLUGGED_IN":
                    boolean zK = AppSettings.e().K(getApplicationContext(), "pref_resumeWhenHeadsetPluggedIn", true);
                    if (this.R && zK) {
                        h0();
                        break;
                    }
                    break;
                case "VOLUME_ACTION":
                    I0(intent.getIntExtra("EXTRA_ARG_1", 0));
                    break;
            }
        }
    }

    public final void a0(boolean z, int i2) {
        this.S = z;
        this.T = i2;
        if (!z) {
            this.T = 101;
        }
        s0.invoke(Boolean.valueOf(P()), Boolean.valueOf(T0()), Integer.valueOf(this.T), null, null);
    }

    public final void b0(int i2) {
        Context contextH = com.daaw.avee.a.h();
        AbstractC5075hI.a.invoke(contextH == null ? getString(i2) : contextH.getString(i2));
    }

    public final void c0(boolean z, String str) {
        TrackCollection.TrackInfo bVarJ;
        boolean zR0 = R0();
        TrackCollection trackCollection = TrackCollection.k;
        ObjectPair objectPairF = F();
        if (objectPairF != null) {
            trackCollection = (TrackCollection) objectPairF.first;
        }
        TrackCollection trackCollection2 = trackCollection;
        TrackCollection trackCollection3 = this.m0;
        boolean z2 = trackCollection3 == null || !trackCollection3.equals(trackCollection2);
        if (z) {
            this.m0 = trackCollection2;
        }
        if (zR0) {
            bVarJ = null;
        } else {
            bVarJ = trackCollection2.j(getApplicationContext());
            PlaybackNotificationHelper.h(this, 1, this.g0, bVarJ, P(), T0(), MediaPlaybackService.class, 0, new Func0() { // from class: com.daaw.Ii0
                @Override // com.daaw.Func0
                public final Object invoke() {
                    return this.a.T();
                }
            });
        }
        if (bVarJ == null) {
            bVarJ = trackCollection2.j(getApplicationContext());
        }
        TrackCollection.TrackInfo bVarJ2 = bVarJ;
        MediaAppWidgetProvider.c().e(this, bVarJ2, P(), T0(), MediaPlaybackService.class);
        if (bVarJ2 == null) {
            bVarJ2 = trackCollection2.j(getApplicationContext());
        }
        if (bVarJ2 != TrackCollection.h) {
            Intent intent = new Intent("com.android.music.metachanged");
            intent.putExtra("playing", P());
            intent.putExtra("track", bVarJ2.e);
            intent.putExtra("album", bVarJ2.f);
            intent.putExtra("artist", bVarJ2.h);
            intent.putExtra("songid", bVarJ2.d);
            intent.putExtra("albumid", bVarJ2.g);
            intent.putExtra("id", bVarJ2.g);
            sendBroadcast(intent);
        }
        RemoteControlClient remoteControlClient = this.L;
        if (remoteControlClient != null) {
            remoteControlClient.setPlaybackState(P() ? 3 : 2);
            if (z && z2) {
                if (bVarJ2 == null) {
                    bVarJ2 = trackCollection2.j(getApplicationContext());
                }
                TrackCollection.TrackInfo bVar = bVarJ2;
                RemoteControlClient.MetadataEditor metadataEditorEditMetadata = this.L.editMetadata(false);
                metadataEditorEditMetadata.putString(7, bVar.e);
                metadataEditorEditMetadata.putString(1, bVar.f);
                metadataEditorEditMetadata.putString(2, bVar.h);
                metadataEditorEditMetadata.putLong(9, z());
                metadataEditorEditMetadata.apply();
                this.M = new h();
                L0.invoke(this, new G3(bVar.a, bVar.d(), bVar.b()), this.M, 700, 700);
                bVarJ2 = bVar;
            }
        }
        if (z) {
            if (bVarJ2 == null) {
                bVarJ2 = trackCollection2.j(getApplicationContext());
            }
            InterfaceC6540mX interfaceC6540mX = objectPairF != null ? (InterfaceC6540mX) objectPairF.second : null;
            PlaybackPosition playbackPositionH = G().getPlaybackPosition();
            if (playbackPositionH == null) {
                playbackPositionH = PlaybackPosition.c;
            }
            t0.invoke(trackCollection2, interfaceC6540mX, bVarJ2, playbackPositionH);
        }
        s0.invoke(Boolean.valueOf(P()), Boolean.valueOf(T0()), Integer.valueOf(this.T), str, trackCollection2);
    }

    public void d0(ObjectPair objectPair) {
        f0(objectPair, 0L, 0L);
    }

    public void e0(ObjectPair objectPair, long j2) {
        f0(objectPair, j2, 0L);
    }

    public void f0(ObjectPair objectPair, long j2, long j3) {
        j0(100L);
        this.Q = false;
        this.R = false;
        this.C.removeCallbacksAndMessages(Integer.valueOf(this.W));
        this.N = false;
        this.O = objectPair;
        TrackCollection trackCollectionB = B();
        if (trackCollectionB == null) {
            this.Z.F();
            return;
        }
        if (j3 <= 0) {
            this.Z.x(trackCollectionB.n(), this.U, j2);
        } else {
            this.Z.y(trackCollectionB.n(), this.U, j2, j3);
        }
        c0(true, null);
    }

    public void g0(boolean z) {
        this.R = z && T0();
        M0(false);
        j0(100L);
        this.Q = false;
        if (AppSettings.e().K(getApplicationContext(), "pref_fadePlayPause", true)) {
            this.Z.w();
        } else {
            G().b();
        }
    }

    public void h0() {
        M0(true);
        j0(100L);
        this.Q = false;
        this.R = false;
        if (!G().isPrepared()) {
            d0(this.O);
        }
        if (AppSettings.e().K(getApplicationContext(), "pref_fadePlayPause", true)) {
            this.Z.D();
        } else {
            G().start();
        }
    }

    public long i0() {
        if (G() == null) {
            return 0L;
        }
        return G().getDuration();
    }

    public final void j0(long j2) {
        this.C.removeCallbacks(this.i0);
        if (this.H) {
            this.C.postDelayed(this.i0, j2);
        }
    }

    public final void k0() {
        SharedPreferences sharedPreferencesP = AppSettings.e().p(getApplicationContext());
        int iM = AppSettings.M(sharedPreferencesP, "repeatmode", 0);
        if (iM != 2 && iM != 1) {
            iM = 0;
        }
        C0(iM, false);
        long jN = AppSettings.N(sharedPreferencesP, "seekpos", 0L);
        ObjectPair objectPair = new ObjectPair(new TrackCollection(AppSettings.P(sharedPreferencesP, "openedPath", "")), new AC0());
        if (this.N) {
            return;
        }
        M0(false);
        e0(objectPair, jN);
    }

    public boolean l0() {
        if (this.audio.requestAudioFocus(this, 3, 1) == 1) {
            this.P = true;
            return true;
        }
        AbstractC0441Bk1.c("requestAudioFocus failed");
        this.P = false;
        return false;
    }

    public void m0() {
        if (!this.P || this.Q) {
            return;
        }
        AbstractC0441Bk1.a("requestAudioLowerFocus, haveAudioFocus: " + this.P + "; lostAudioFocusWhilePlaying: " + this.Q);
        if (this.audio.requestAudioFocus(this, 3, 3) == 1) {
            return;
        }
        AbstractC0441Bk1.c("requestAudioLowerFocus failed");
    }

    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public final void U() {
        com.daaw.avee.comp.playback.MediaPlayerBackend eVarG = G();
        if (eVarG != null) {
            eVarG.o();
        }
    }

    public void o0() {
        this.C.post(new Runnable() { // from class: com.daaw.Mi0
            @Override // java.lang.Runnable
            public final void run() {
                this.B.U();
            }
        });
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i2) {
        if (i2 == -2 || i2 == -1) {
            if (G() != null) {
                boolean zK = AppSettings.e().K(getApplicationContext(), "pref_fadePlayPause", true);
                this.Q = G().isPlaying();
                if (zK) {
                    this.Z.w();
                } else {
                    G().b();
                }
            } else {
                this.Q = false;
            }
            R0();
            return;
        }
        if (i2 != 1) {
            return;
        }
        boolean zK2 = AppSettings.e().K(getApplicationContext(), "pref_resumePlayingAfterAudioFocusGained", true);
        if (this.Q && zK2) {
            if (G() != null) {
                if (AppSettings.e().K(getApplicationContext(), "pref_fadePlayPause", true)) {
                    this.Z.D();
                } else {
                    G().start();
                }
            }
            this.Q = false;
        }
    }

    @Override // com.daaw.BaseIntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        O0 = this;
        this.e0 = com.daaw.avee.a.p();
        this.X = false;
        M();
        this.F[0] = false;
        this.C.post(this.k0);
        synchronized (this.k0) {
            if (!this.F[0]) {
                try {
                    this.k0.wait();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    @Override // com.daaw.BaseIntentService, android.app.Service
    public void onDestroy() {
        this.H = false;
        o0.invoke(this);
        this.G[0] = false;
        this.C.post(this.l0);
        synchronized (this.l0) {
            if (!this.G[0]) {
                try {
                    this.l0.wait();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        }
        super.onDestroy();
        this.e0 = null;
    }

    @Override // com.daaw.BaseIntentService, android.app.Service
    public void onStart(Intent intent, int i2) {
        this.I = i2;
        super.onStart(intent, i2);
    }

    @Override // com.daaw.BaseIntentService, android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        M();
        return super.onStartCommand(intent, i2, i3);
    }

    public void p0() {
        v0(H(), true);
    }

    public void q0() {
        this.C.post(new e());
    }

    public final void r0() {
        Object obj;
        SharedPreferences.Editor editorEdit = AppSettings.e().p(getApplicationContext()).edit();
        editorEdit.putInt("cardid", this.cardid);
        editorEdit.putLong("seekpos", G().getDuration());
        editorEdit.putInt("repeatmode", this.repeatmode);
        ObjectPair objectPair = this.O;
        editorEdit.putString("openedPath", (objectPair == null || (obj = objectPair.first) == null) ? "" : ((TrackCollection) obj).g());
        editorEdit.apply();
    }

    public void s0() {
        this.C.post(new g());
    }

    public void t0(long j2) {
        this.Q = false;
        this.R = false;
        if (G() == null) {
            return;
        }
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 > G().getCurrentPosition()) {
            j2 = G().getCurrentPosition();
        }
        G().seekTo(j2);
    }

    public final void u0(int i2) {
        v0(i2, false);
    }

    public final void v0(int i2, boolean z) {
        int iH;
        if (z || (iH = H()) < 0 || iH != i2) {
            boolean zBooleanValue = ((Boolean) x0.invoke(Boolean.FALSE)).booleanValue();
            float fFloatValue = ((Float) y0.invoke(Float.valueOf(0.0f))).floatValue();
            float fFloatValue2 = ((Float) z0.invoke(Float.valueOf(-1.0f))).floatValue();
            long jK = this.Z.s().getDuration();
            this.Z.z();
            if (i2 == 1) {
                this.Z = new com.daaw.avee.comp.playback.PlayerController(new ExoPlayerBackend(this, getResources().getString(RString2.musicSys_exo), this.j0), this.j0, (long) (fFloatValue2 * 1000.0f));
            } else {
                this.Z = new com.daaw.avee.comp.playback.PlayerController(new NativeMediaPlayerBackend(this, getResources().getString(RString2.musicSys_native), this.j0), this.j0, (long) (fFloatValue2 * 1000.0f));
            }
            this.Z.s().e(zBooleanValue);
            this.Z.s().x(fFloatValue);
            e0(this.O, jK);
        }
    }

    public void w0(int i2) {
        this.C.post(new f(i2));
    }

    public void x(boolean z) {
        RemoteControlClient remoteControlClient;
        AbstractC0441Bk1.a("abandonAudioFocus");
        if (!z && (remoteControlClient = this.L) != null) {
            remoteControlClient.setPlaybackState(2);
        }
        this.P = false;
        this.audio.abandonAudioFocus(this);
    }

    public void x0(float f2) {
        this.Z.A((long) (f2 * 1000.0f));
    }

    public void y() {
        S0(true);
        this.H = false;
        O0 = null;
        r0();
        p0.invoke(this);
        x(true);
        RemoteControlClient remoteControlClient = this.L;
        if (remoteControlClient != null) {
            try {
                this.audio.unregisterRemoteControlClient(remoteControlClient);
            } catch (Exception e2) {
                AbstractC0441Bk1.c("unregisterRemoteControlClient failed: " + e2.getMessage());
                e2.printStackTrace();
            }
            try {
                this.audio.unregisterMediaButtonEventReceiver(this.K);
            } catch (IllegalArgumentException e3) {
                AbstractC0441Bk1.c("unregisterMediaButtonEventReceiver failed: " + e3.getMessage());
            }
        }
        try {
            unregisterReceiver(this.J);
        } catch (IllegalArgumentException unused) {
        }
        this.Z.z();
        this.Z = new com.daaw.avee.comp.playback.PlayerController(com.daaw.avee.comp.playback.MediaPlayerBackend.NULL, this.j0, 0L);
        MediaAppWidgetProvider.c().e(this, E().h(), false, false, MediaPlaybackService.class);
    }

    public final void y0(b.c cVar) {
        com.daaw.avee.comp.playback.MediaPlayerBackend eVarG = G();
        if (eVarG != null) {
            eVarG.applyEqualizerSettings(cVar);
        }
    }

    public long z() {
        com.daaw.avee.comp.playback.MediaPlayerBackend eVarG = G();
        if (eVarG == null) {
            return 0L;
        }
        return eVarG.getCurrentPosition();
    }

    public void z0(b.c cVar) {
        this.C.post(new a(cVar));
    }
}
