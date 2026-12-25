package com.daaw;

import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import com.daaw.avee.comp.Visualizer.VisualizerViewCore;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/**
 * The part of 1.2.252's VisualizerController (com.daaw.Qf1) that drives the visualizer engine, plus V9 (the engine's
 * audio hooks). Listener classes, N(), O(), R() and U() are 1.2.252's code; only their data sources are wired to this
 * app (see {@link Host}). Player UI, chooser, video export, Pro and settings-screen listeners are left out.
 */
public class VisualizerController {
    /** What the app supplies in place of 1.2's AppSettings / NowPlayingState / MediaPlaybackService. */
    public interface Host {
        /** AppSettings.I: id of the visualizer in use */
        int currentVisId();

        /** VisualizerController.Q(currentVisId): the theme to show (built-in or saved) */
        ThemeData currentTheme();

        boolean prefBool(String key, boolean def);

        /** AppSettings.W (pref_audioVisOffset), ms */
        int audioVisOffsetMs();

        /** AppSettings.A (pref_visualizerGlobalSession) */
        boolean globalSession();

        /** NowPlayingState.d */
        boolean isPlaying();

        /** V9.c: track length */
        long durationMs();

        /** NowPlayingState.i (V9.d) */
        long positionMs();

        /** AppSettings.a(visId): the visualizer's own folder, where "local:" images live */
        java.io.File workspaceDir(int visId);

        /** AppSettings.m(visId): the saved customization of a visualizer, or null */
        String savedThemeJson(int visId);

        /** AppSettings.W(visId, theme): save a customization */
        void saveTheme(int visId, ThemeData themeData);
    }

    /** The fields of 1.2's TrackCollection.TrackInfo that the engine reads, with its own b() / c() / d() / h(). */
    public static class TrackInfo {
        public final Uri a;
        public final long d;
        public final String e;
        public final String f;
        public final String h;
        public final int i;
        public final String q;

        public TrackInfo(Uri uri, long mediaId, String title, String album, String artist, String customArt) {
            this.a = uri;
            this.d = mediaId;
            this.e = title == null ? "" : title;
            this.f = album == null ? "" : album;
            this.h = artist == null ? "" : artist;
            this.i = (artist == null || artist.isEmpty()) ? 0 : 1;
            this.q = customArt;
        }

        public String b() {
            if (h() && this.h.length() > 1) {
                return this.h;
            }
            int iIndexOf = this.e.indexOf(45);
            if (iIndexOf < 3) {
                iIndexOf = this.e.indexOf("_-_");
            }
            if (iIndexOf < 3) {
                iIndexOf = this.e.indexOf(32) >= 0 ? this.e.indexOf(95) : this.e.indexOf("__");
            }
            if (iIndexOf < 3) {
                return this.e;
            }
            if (this.e.charAt(iIndexOf - 1) == ' ') {
                iIndexOf--;
            }
            return this.e.substring(0, iIndexOf);
        }

        public String c() {
            if (this.d <= 0) {
                return null;
            }
            return "content://media/external/audio/media/" + this.d + "/albumart";
        }

        public String d() {
            String strE = this.q;
            return (strE == null || strE.length() <= 0) ? c() : strE;
        }

        public boolean h() {
            return this.i > 0;
        }
    }

    public static Host host;
    public static volatile TrackInfo track = null;
    private static VisualizerController instance;

    public WeakReference d = new WeakReference(null);
    /** thumbnails by theme hash (VisualizerController.u) and the software target they are drawn with (v) */
    public java.util.HashMap u = new java.util.HashMap();
    public SoftwareRenderTarget v = new SoftwareRenderTarget();
    public List g = new LinkedList();
    public final Random m = new Random();
    public Vec2 o = new Vec2(0.0f, 0.0f);
    public Vec2 p = new Vec2(0.0f, 0.0f);
    public float q = 0.0f;
    public final EasingCurves s = new EasingCurves(EasingCurves.f);
    public final EasingCurves t = new EasingCurves(EasingCurves.g);
    /** V9.b */
    public com.daaw.avee.comp.playback.AudioSampleBuffer v9b = new com.daaw.avee.comp.playback.AudioSampleBuffer();

    /* JADX INFO: renamed from: com.daaw.Qf1$T */
    public class T implements EventFunc2.Listener {
        public T() {
        }

        @Override // com.daaw.C0954Gg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.daaw.avee.comp.playback.AudioSampleBuffer invoke(Object _p0, Object _p1) {
        com.daaw.avee.comp.playback.AudioSampleBuffer aVar = (com.daaw.avee.comp.playback.AudioSampleBuffer) _p0;
        Integer num = (Integer) _p1;
            return VisualizerController.this.R(num.intValue(), aVar);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$U */
    public class U implements EventAction2.Listener {
        public U() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1) {
        Float f = (Float) _p0;
        Float f2 = (Float) _p1;
            if (VisualizerController.this.U()) {
                VisualizerController.this.q += f.floatValue();
            }
            if (VisualizerController.this.p.f(VisualizerController.this.o) < 0.1f) {
                VisualizerController.this.o.x = (VisualizerController.this.m.nextFloat() * 2.0f) - 1.0f;
                VisualizerController.this.o.y = (VisualizerController.this.m.nextFloat() * 2.0f) - 1.0f;
                VisualizerController.this.o.o();
            }
            InterpolationUtils.b(VisualizerController.this.p, VisualizerController.this.p, VisualizerController.this.o, 0.8999999761581421d);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$V */
    public class V implements EventFunc2.Listener {
        public V() {
        }

        @Override // com.daaw.C0954Gg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String invoke(Object _p0, Object _p1) {
        String str = (String) _p0;
        VisualizerViewCore visualizerViewCore = (VisualizerViewCore) _p1;
            return str == null ? "" : VisualizerController.this.N(str, visualizerViewCore);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$a, reason: case insensitive filesystem */
    public class C1990a implements EventFunc5.Listener {
        public C1990a() {
        }

        @Override // com.daaw.C1162Ig1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Vec2 e(Object _p0, Object _p1, Object _p2, Object _p3, Object _p4) {
        String str = (String) _p0;
        Vec2 vec2 = (Vec2) _p1;
        Vec2 vec22 = (Vec2) _p2;
        ViewportSize viewportSize = (ViewportSize) _p3;
        RenderTarget renderTarget = (RenderTarget) _p4;
            float fD = renderTarget.d();
            float fG = renderTarget.g();
            if (str == null) {
                return new Vec2(vec2.x, vec2.y);
            }
            if (str.length() < 1) {
                return new Vec2(vec2.x, vec2.y);
            }
            float f = 0.0f;
            Vec2 vec23 = vec22 == null ? new Vec2(0.0f, 0.0f) : vec22;
            if ("Nothing".equals(str)) {
                return new Vec2(0.0f, 0.0f);
            }
            if ("Constant".equals(str)) {
                return new Vec2(vec2.x, vec2.y);
            }
            if ("IsPlaying".equals(str)) {
                return VisualizerController.this.U() ? new Vec2(1.0f, 1.0f) : new Vec2(0.0f, 0.0f);
            }
            if (str.equals("Beat")) {
                float f2 = viewportSize.width;
                return new Vec2(vec2.x * f2, f2 * vec2.y);
            }
            float f3 = 0.5f;
            if (str.equals("BeatCamShakeMore")) {
                float fMax = Math.max(Math.min(VisualizerController.this.U() ? viewportSize.width * 2.5f : 0.0f, 1.0f), 0.0f);
                float f4 = fMax * fMax;
                Vec2 vec2A = VisualizerController.this.t.a((((fG * 0.5f) * fMax) * vec2.y) % 1.0f);
                vec2A.x = (vec2A.x - 0.5f) * vec2.x * f4 * 0.06f;
                vec2A.y = (vec2A.y - 0.5f) * vec2.x * f4 * 0.06f;
                InterpolationUtils.b(vec2A, vec23, vec2A, 0.800000011920929d);
                return vec2A;
            }
            if (str.equals("BeatCamShakeLess")) {
                float fMax2 = Math.max(Math.min(VisualizerController.this.U() ? viewportSize.width * 2.5f : 0.0f, 1.0f), 0.0f);
                float f5 = fMax2 * fMax2;
                Vec2 vec2A2 = VisualizerController.this.s.a((((fG * 0.5f) * fMax2) * vec2.y) % 1.0f);
                vec2A2.x = (vec2A2.x - 0.5f) * vec2.x * f5 * 0.06f;
                vec2A2.y = (vec2A2.y - 0.5f) * vec2.x * f5 * 0.06f;
                InterpolationUtils.b(vec2A2, vec23, vec2A2, 0.800000011920929d);
                return vec2A2;
            }
            if (str.equals("TotalTime")) {
                return new Vec2((vec2.x * fG) % 1.0f, (fG * vec2.y) % 1.0f);
            }
            if (str.equals("TotalTimeBackward")) {
                return new Vec2(1.0f - ((vec2.x * fG) % 1.0f), 1.0f - ((fG * vec2.y) % 1.0f));
            }
            if (str.equals("TotalTimeWhenPlaying")) {
                return new Vec2((VisualizerController.this.q * vec2.x) % 1.0f, (VisualizerController.this.q * vec2.y) % 1.0f);
            }
            if (str.equals("ConstantShakeMore")) {
                Vec2 vec2A3 = VisualizerController.this.t.a(((fG * 0.5f) * vec2.y) % 1.0f);
                vec2A3.x = (vec2A3.x - 0.5f) * vec2.x * 0.06f;
                vec2A3.y = (vec2A3.y - 0.5f) * vec2.x * 0.06f;
                InterpolationUtils.b(vec2A3, vec23, vec2A3, 0.10000000149011612d);
                return vec2A3;
            }
            if (str.equals("ConstantShake")) {
                Vec2 vec2A4 = VisualizerController.this.s.a(((fG * 0.5f) * vec2.y) % 1.0f);
                vec2A4.x = (vec2A4.x - 0.5f) * vec2.x * 0.06f;
                vec2A4.y = (vec2A4.y - 0.5f) * vec2.x * 0.06f;
                InterpolationUtils.b(vec2A4, vec23, vec2A4, 0.10000000149011612d);
                return vec2A4;
            }
            if (str.equals("BeatRandomShake")) {
                float fMax3 = Math.max(Math.min(VisualizerController.this.U() ? viewportSize.width * 2.5f : 0.0f, 1.0f), 0.0f);
                float f6 = fMax3 * fMax3 * fMax3;
                return new Vec2(VisualizerController.this.p.x * f6 * vec2.x * 0.025f, VisualizerController.this.p.y * f6 * vec2.x * 0.025f);
            }
            if (str.equals("TrackPosition")) {
                float fMax4 = Math.max(Math.min(((float) VisualizerController.positionMs()) / ((float) VisualizerController.durationMs()), 1.0f), 0.0f);
                return new Vec2(vec2.x * fMax4, fMax4 * vec2.y);
            }
            if (str.equals("TotalTimeAndBeat")) {
                float f7 = vec23.x;
                if (VisualizerController.this.U()) {
                    f7 = f7 + (fD * vec2.x * 1.0f) + (viewportSize.width * vec2.y * 0.1f);
                }
                return new Vec2(f7, f7);
            }
            if (str.equals("ConstantShakeRotMore")) {
                float fA = InterpolationUtils.a(vec23.x, ((float) (((double) VisualizerController.this.t.b(((fG * 0.5f) * vec2.y) % 1.0f)) / 6.283185307179586d)) * vec2.x * 0.5f, 0.10000000149011612d);
                return new Vec2(fA, fA);
            }
            if (str.equals("ConstantShakeRotLess")) {
                float fA2 = InterpolationUtils.a(vec23.x, ((float) (((double) VisualizerController.this.s.b(((fG * 0.5f) * vec2.y) % 1.0f)) / 6.283185307179586d)) * vec2.x * 0.5f, 0.10000000149011612d);
                return new Vec2(fA2, fA2);
            }
            if (str.equals("BeatCamShakeRotMore")) {
                float fMax5 = Math.max(Math.min(VisualizerController.this.U() ? viewportSize.width * 2.5f : 0.0f, 1.0f), 0.0f);
                float fA3 = InterpolationUtils.a(vec23.x, ((float) (((double) VisualizerController.this.t.b(((fG * 0.5f) * vec2.y) % 1.0f)) / 6.283185307179586d)) * vec2.x * 0.5f * fMax5 * fMax5, 0.800000011920929d);
                return new Vec2(fA3, fA3);
            }
            if (str.equals("BeatCamShakeRotLess")) {
                float fMax6 = Math.max(Math.min(VisualizerController.this.U() ? viewportSize.width * 2.5f : 0.0f, 1.0f), 0.0f);
                float fA4 = InterpolationUtils.a(vec23.x, ((float) (((double) VisualizerController.this.s.b(((fG * 0.5f) * vec2.y) % 1.0f)) / 6.283185307179586d)) * vec2.x * 0.5f * fMax6 * fMax6, 0.800000011920929d);
                return new Vec2(fA4, fA4);
            }
            if (str.equals("PeakBarIndex")) {
                float fA5 = InterpolationUtils.a(viewportSize.height, vec23.x, vec2.y);
                float f8 = vec2.x;
                return new Vec2(fA5 * f8, fA5 * f8);
            }
            if (!str.equals("BeatTriggerAnim")) {
                return vec23;
            }
            if (VisualizerController.this.U() && viewportSize.width > vec2.x && vec23.y >= 1.9999999f) {
                vec23.x = 0.0f;
                vec23.y = 0.0f;
            }
            float f9 = vec23.x;
            float f10 = vec2.y;
            float f11 = f9 + (fD * f10);
            if (f11 >= 0.4999999f) {
                f = vec23.y + (fD * f10);
            } else {
                f3 = f11;
            }
            return new Vec2(f3, f);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$b, reason: case insensitive filesystem */
    public class C1991b implements EventFunc0.Listener {
        public C1991b() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public G3 invoke() {
            TrackInfo bVar = VisualizerController.track;
            if (bVar == null) {
                return null;
            }
            return new G3(bVar.a, bVar.d(), bVar.b());
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$c, reason: case insensitive filesystem */
    public class C1992c implements EventAction2.Listener {

        /* JADX INFO: renamed from: com.daaw.Qf1$c$a */
        public class a implements InterfaceC7381pY {
            public Object a;
            public final /* synthetic */ InterfaceC7381pY b;

            public a(InterfaceC7381pY interfaceC7381pY) {
                this.b = interfaceC7381pY;
            }

            @Override // com.daaw.InterfaceC7381pY
            public void a(Object obj) {
                this.a = obj;
            }

            @Override // com.daaw.InterfaceC7381pY
            public void b(final BitmapRef bitmapRef, final String str, final String str2) {
                VisualizerViewCore visualizerViewCore = (VisualizerViewCore) VisualizerController.this.d.get();
                if (visualizerViewCore != null) {
                    final InterfaceC7381pY interfaceC7381pY = this.b;
                    visualizerViewCore.queueEvent(new Runnable() { // from class: com.daaw.Rf1
                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC7381pY.b(bitmapRef, str, str2);
                        }
                    });
                }
            }
        }

        public C1992c() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1) {
        InterfaceC7381pY interfaceC7381pY = (InterfaceC7381pY) _p0;
        F3 f3 = (F3) _p1;
            a aVar = new a(interfaceC7381pY);
            interfaceC7381pY.a(aVar);
            AlbumArtLoader.q(f3.a, f3.b, f3.c, aVar, f3.d, f3.e, f3.h, f3.i, f3.k);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$d, reason: case insensitive filesystem */
    public class C1993d implements EventFunc1.Listener {
        public C1993d() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke(Object _p0) {
        Integer num = (Integer) _p0;
            int iIntValue = num.intValue() / 2;
            Context contextI = com.daaw.avee.a.i();
            if (contextI == null) {
                return 0;
            }
            return Integer.valueOf((int) TypedValue.applyDimension(1, iIntValue, contextI.getResources().getDisplayMetrics()));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$m, reason: case insensitive filesystem */
    public class C2002m implements EventFunc0.Listener {
        public C2002m() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ThemeData invoke() {
            return host.currentTheme();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$n, reason: case insensitive filesystem */
    public class C2003n implements EventAction0.Listener {
        public C2003n() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            VisualizerViewCore visualizerViewCore = (VisualizerViewCore) VisualizerController.this.d.get();
            if (visualizerViewCore != null) {
                VisualizerController.a0(visualizerViewCore, false, -1);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$o, reason: case insensitive filesystem */
    public class C2004o implements EventFunc1.Listener {
        public C2004o() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Vec3 invoke(Object _p0) {
        Context context = (Context) _p0;
            Vec3 vec3 = new Vec3();
            vec3.x = VisualizerController.positionMs();
            float fC = VisualizerController.durationMs();
            vec3.y = fC;
            float fMin = Math.min(vec3.x / fC, 1.0f);
            vec3.z = fMin;
            vec3.z = Math.max(fMin, 0.0f);
            return vec3;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$p, reason: case insensitive filesystem */
    public class C2005p implements EventFunc1.Listener {
        public C2005p() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke(Object _p0) {
        Context context = (Context) _p0;
            return Integer.valueOf(host.prefBool("pref_alwaysQualityEdges", false) ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$q, reason: case insensitive filesystem */
    public class C2006q implements EventFunc1.Listener {
        public C2006q() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke(Object _p0) {
        Context context = (Context) _p0;
            return Integer.valueOf(host.prefBool("pref_enableNewestFeatures", true) ? 1 : 0);
        }
    }

    /* V9's listeners (export branch left out) */
    public class V9a implements EventFunc1.Listener {
        @Override
        public Object invoke(Object obj) {
            Integer num = (Integer) obj;
            if (VisualizerVideoExporter.b0()) {
                return VisualizerVideoExporter.get().samples(num.intValue());
            }
            com.daaw.avee.comp.playback.AudioSampleBuffer aVar = VisualizerController.this.R(num.intValue(), VisualizerController.this.v9b);
            if (aVar != null) {
                VisualizerController.this.v9b = aVar;
            }
            return aVar;
        }
    }

    public class V9b implements EventFunc1.Listener {
        @Override
        public Object invoke(Object obj) {
            return VisualizerVideoExporter.b0() || host.prefBool("pref_alwaysQualityEdges", false) ? 1 : 0;
        }
    }

    public class V9c implements EventFunc1.Listener {
        @Override
        public Object invoke(Object obj) {
            return Integer.valueOf((!VisualizerVideoExporter.b0() && host.prefBool("pref_enableNewestFeatures", true) ? 1 : 0) | 2);
        }
    }

    private VisualizerController() {
        // VisualizerController(): the engine subscriptions
        VisualizerViewCore.M.subscribe(new U(), this.g);
        VisualizerViewCore.G.subscribe(new V(), this.g);
        VisualizerViewCore.H.subscribe(new C1990a(), this.g);
        VisualizerViewCore.I.subscribe(new C1991b(), this.g);
        VisualizerViewCore.J.subscribe(new C1992c(), this.g);
        VisualizerViewCore.S.subscribe(new C1993d(), this.g);
        VisualizerViewCore.K.subscribe(new C2002m(), this.g);
        VisualizerViewCore.L.subscribe(new C2003n(), this.g);
        VisualizerViewCore.V.subscribe(new C2004o(), this.g);
        // V9()
        VisualizerViewCore.F.subscribe(new V9a(), this.g);
        VisualizerViewCore.T.subscribe(new V9b(), this.g);
        VisualizerViewCore.U.subscribe(new V9c(), this.g);
        // 1.2.252 asks PremiumManager at these three points (PremiumManager: AppLogoElement.Y, CompositionElement.U,
        // C3847cv.A). Vizee has no Pro tier, so everyone gets the unrestricted behaviour: no forced Avee logo, the
        // logo element movable like any other, and the full long-press menu in the editor (decided with the user).
        EventFunc1.Listener noProTier = new EventFunc1.Listener() {
            @Override
            public Object invoke(Object obj) {
                return Boolean.TRUE;
            }
        };
        AppLogoElement.Y.subscribe(noProTier, this.g);
        CompositionElement.U.subscribe(noProTier, this.g);
        C3847cv.A.subscribe(new EventFunc0.Listener() {
            @Override
            public Object invoke() {
                return Boolean.TRUE;
            }
        }, this.g);
    }

    public static VisualizerController install(Host h) {
        host = h;
        if (instance == null) {
            instance = new VisualizerController();
        }
        return instance;
    }

    public static VisualizerController get() {
        return instance;
    }

    public void attach(VisualizerViewCore view) {
        this.d = new WeakReference(view);
    }

    static long positionMs() {
        if (VisualizerVideoExporter.b0()) {
            return VisualizerVideoExporter.a0() / 1000; // V9.d
        }
        return host == null ? 0L : host.positionMs();
    }

    static long durationMs() {
        if (VisualizerVideoExporter.b0()) {
            return VisualizerVideoExporter.Z() / 1000; // V9.c
        }
        return host == null ? 0L : host.durationMs();
    }

    public static void a0(final VisualizerViewCore visualizerViewCore, final boolean z2, final int i) {
        visualizerViewCore.post(new Runnable() {
            @Override
            public final void run() {
                VisualizerController.d(visualizerViewCore, z2, i);
            }
        });
    }

    public static void d(final VisualizerViewCore visualizerViewCore, final boolean z2, final int i) {
        final CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK != null) {
            final ThemeData themeDataD = ThemeData.createDefault();
            visualizerViewCore.i(themeDataD, new NoopErrorReporter(), new Action1() {
                @Override
                public final void invoke(Object obj) {
                    visualizerViewCore.post(new Runnable() {
                        @Override
                        public final void run() {
                            customizeVisDialogK.x(themeDataD, z2, i);
                        }
                    });
                }
            });
        }
    }


    /** VisualizerController.Q: saved customization first (AppSettings.n), else the built-in (BuiltinThemes). */
    public static ThemeData Q(int i, int[] iArr) {
        String strM = host == null ? null : host.savedThemeJson(i);
        if (iArr != null) {
            iArr[0] = 0;
        }
        if (strM != null) {
            if (iArr != null) {
                iArr[0] = strM.hashCode();
            }
            return ThemeData.fromJson(strM);
        }
        ThemeData themeDataB = BuiltinThemes.getInstance().b(i);
        if (themeDataB == null) {
            return null;
        }
        if (iArr != null) {
            String o = themeDataB.o();
            iArr[0] = o == null ? 0 : o.hashCode();
        }
        return themeDataB;
    }

    /** VisualizerController.M */
    public static void M(VisualizerViewCore visualizerViewCore, RootElement rootElement, int i, String str, ThemeData themeData, boolean z2) {
        if (themeData == null) {
            if (visualizerViewCore != null) {
                visualizerViewCore.setThemeElementsUiTh((ThemeData) null);
            }
            return;
        }
        if (str.equals(themeData.l())) {
            if (visualizerViewCore != null) {
                visualizerViewCore.setThemeElementsUiTh(themeData);
            }
            if (rootElement != null) {
                rootElement.t0(themeData);
            }
            return;
        }
        AbstractC0441Bk1.c("visualizer customization, version mismatch");
        if (z2) {
            if (visualizerViewCore != null) {
                visualizerViewCore.setThemeElementsUiTh(themeData);
            }
            if (rootElement != null) {
                rootElement.t0(themeData);
            }
            return;
        }
        themeData.t(str);
        if (host != null) {
            host.saveTheme(i, themeData);
        }
        android.content.Context contextI = com.daaw.avee.a.i();
        if (contextI != null) {
            new android.app.AlertDialog.Builder(contextI).setMessage(RString2.vis_customization_dialog_ver_mismatch).show();
        }
        if (visualizerViewCore != null) {
            visualizerViewCore.setThemeElementsUiTh(themeData);
        }
        if (rootElement != null) {
            rootElement.t0(themeData);
        }
    }

    /** VisualizerController.X */
    public final void X(VisualizerViewCore visualizerViewCore, RootElement rootElement, int i, boolean z2, ThemeData themeData) {
        M(visualizerViewCore, rootElement, i, BuiltinThemes.c, themeData, z2);
    }

    /**
     * VisualizerChooseDialog's thumbnails, as 1.2.252 draws them (VisualizerController.C1995f.a): every visualizer is
     * drawn in software into a 192x192 bitmap, cached by the theme's hash. Run off the main thread.
     */
    public synchronized java.util.List renderThumbnails(java.util.List ids) {
        java.util.ArrayList arrayList = new java.util.ArrayList(ids.size());
        int[] iArr = new int[1];
        java.util.HashMap map = new java.util.HashMap(ids.size());
        RootElement rootElementE = BuiltinThemes.getInstance().e(0, false, "");
        for (int i = 0; i < ids.size(); i++) {
            int i2 = ((Integer) ids.get(i)).intValue();
            ThemeData themeDataQ = Q(i2, iArr);
            android.graphics.Bitmap bitmapCreateBitmap = (android.graphics.Bitmap) this.u.get(Integer.valueOf(iArr[0]));
            if (bitmapCreateBitmap == null || iArr[0] == 0) {
                bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(192, 192, android.graphics.Bitmap.Config.ARGB_8888);
                X(null, rootElementE, i2, true, themeDataQ);
                if (rootElementE != null) {
                    this.v.m();
                    this.v.n(bitmapCreateBitmap);
                    rootElementE.y(this.v, null, null);
                    rootElementE.bindRenderTarget(this.v, null);
                }
            }
            map.put(Integer.valueOf(iArr[0]), bitmapCreateBitmap);
            arrayList.add(bitmapCreateBitmap);
        }
        this.u = map;
        return arrayList;
    }

    /** 1.2.252 code: jadx could not decompile this; rebuilt by hand from the APK bytecode (com.daaw.Qf1.N). */
    public final String N(String str, VisualizerViewCore visualizerViewCore) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(32);
        StringBuilder tok = null;
        for (int i = 0; i < length; i++) {
            char c = str.charAt(i);
            if (c == '{') {
                if (tok != null) {
                    tok = null;
                    sb.append(c);
                } else {
                    tok = new StringBuilder(16);
                    tok.append(c);
                }
            } else if (c == '}' && tok != null) {
                tok.append(c);
                sb.append(O(tok.toString(), visualizerViewCore));
                tok = null;
            } else if (tok != null) {
                tok.append(c);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public final String O(String str, VisualizerViewCore visualizerViewCore) {
        if ("{TimeCurrent}".equals(str)) {
            return AbstractC0405Bb1.o((int) (positionMs() / 1000));
        }
        if ("{TimeRemaining}".equals(str)) {
            return AbstractC0405Bb1.o((int) (Math.max(0L, durationMs() - positionMs()) / 1000));
        }
        if ("{TimeLength}".equals(str)) {
            return AbstractC0405Bb1.o((int) (durationMs() / 1000));
        }
        if ("{Artist}".equals(str)) {
            TrackInfo bVar = currentTrack();
            return bVar.h() ? bVar.h : "";
        }
        if ("{ArtistOrTitle}".equals(str)) {
            TrackInfo bVar2 = currentTrack();
            return bVar2.h() ? bVar2.h : currentTrack().e;
        }
        if ("{ArtistAndTitle}".equals(str)) {
            TrackInfo bVar3 = currentTrack();
            if (!bVar3.h()) {
                return "\n" + bVar3.e;
            }
            return bVar3.h + "\n" + bVar3.e;
        }
        if ("{MarkedArtistAndTitle}".equals(str)) {
            TrackInfo bVar4 = currentTrack();
            if (!bVar4.h()) {
                return "Avee Player\n" + bVar4.e;
            }
            return "Avee Player\n" + bVar4.h + " - " + bVar4.e;
        }
        if ("{Title}".equals(str)) {
            return currentTrack().e;
        }
        if ("{Album}".equals(str)) {
            return currentTrack().f;
        }
        if ("{Fps}".equals(str)) {
            return "" + visualizerViewCore.getFrameStats().a();
        }
        if ("{FrameTime}".equals(str)) {
            return "" + visualizerViewCore.getFrameTimeMs();
        }
        if ("{StatFlush}".equals(str)) {
            return "" + visualizerViewCore.getFrameStats().c();
        }
        if ("{WaitResLoad}".equals(str)) {
            return "" + visualizerViewCore.getFrameStats().b();
        }
        if ("{ResLoad}".equals(str)) {
            return "" + visualizerViewCore.getFrameStats().f();
        }
        if ("{GradualResLoad}".equals(str)) {
            return "" + visualizerViewCore.getFrameStats().d();
        }
        if (!"{RTSwitch}".equals(str)) {
            return str;
        }
        return "" + visualizerViewCore.getFrameStats().e();
    }


    private static TrackInfo currentTrack() {
        TrackInfo t = track;
        return t != null ? t : new TrackInfo(null, -1, "", "", "", null);
    }

    /** VisualizerController.R: the engine's sample request, answered by 1.2's AudioFrameProvider path (AveeAudio). */
    public final com.daaw.avee.comp.playback.AudioSampleBuffer R(int i, com.daaw.avee.comp.playback.AudioSampleBuffer aVar) {
        com.daaw.avee.comp.playback.AudioSampleBuffer.g gVar = new com.daaw.avee.comp.playback.AudioSampleBuffer.g();
        gVar.e = host.globalSession();
        gVar.g = -1L;
        gVar.a = 1;
        gVar.b = host.audioVisOffsetMs();
        gVar.c = 0L;
        gVar.d = i;
        return AveeAudio.read(aVar, gVar);
    }

    /** Vizee extra (AveeCraft's audio parts): like R, with a choice of channels and an extra offset. */
    public com.daaw.avee.comp.playback.AudioSampleBuffer readSamples(int frames, int channels, int offsetMs, com.daaw.avee.comp.playback.AudioSampleBuffer buffer) {
        com.daaw.avee.comp.playback.AudioSampleBuffer.g request = new com.daaw.avee.comp.playback.AudioSampleBuffer.g();
        request.e = host.globalSession();
        request.g = -1L;
        request.a = channels;
        request.b = host.audioVisOffsetMs() + offsetMs;
        request.c = 0L;
        request.d = frames;
        if (VisualizerVideoExporter.b0()) {
            request.g = VisualizerVideoExporter.U;
            return AveeAudio.readExportAside(buffer, request);
        }
        return AveeAudio.read(buffer, request);
    }

    /** VisualizerController.U */
    public boolean U() {
        return VisualizerVideoExporter.b0() || (host != null && host.isPlaying());
    }
}
