package com.daaw;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.util.TypedValue;
import android.view.SurfaceHolder;
import android.widget.TextView;
import com.daaw.AsyncTaskC2517Vb1;
import com.daaw.EventAction2;
import com.daaw.EventAction3;
import com.daaw.EventAction4;
import com.daaw.EventAction5;
import com.daaw.EventFunc0;
import com.daaw.EventFunc1;
import com.daaw.EventFunc2;
import com.daaw.EventAction1;
import com.daaw.EventFunc5;
import com.daaw.TrackCollection;
import com.daaw.EventAction0;
import com.daaw.avee.MainActivity;
import com.daaw.avee.SettingsActivity;
import com.daaw.avee.comp.Visualizer.VisualizerViewCore;
import com.daaw.avee.comp.playback.MediaPlaybackService;
import com.daaw.avee.comp.playback.AudioSampleBuffer;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: com.daaw.Qf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class VisualizerController {
    public static SingleEventFunc2 w = new SingleEventFunc2();
    public boolean l;
    public final KLazy a = C7555q80.d(AppPreferences.class);
    public final KLazy b = C7555q80.d(RemoteConfigManager.class);
    public volatile WeakReference c = new WeakReference(null);
    public WeakReference d = new WeakReference(null);
    public volatile float e = 1.0f;
    public boolean f = true;
    public List g = new LinkedList();
    public Handler h = new Handler();
    public WeakReference i = new WeakReference(null);
    public List j = null;
    public String k = null;
    public final Random m = new Random();
    public Handler n = new Handler();
    public Vec2 o = new Vec2(0.0f, 0.0f);
    public Vec2 p = new Vec2(0.0f, 0.0f);
    public float q = 0.0f;
    public int r = -1;
    public final EasingCurves s = new EasingCurves(EasingCurves.f);
    public final EasingCurves t = new EasingCurves(EasingCurves.g);
    public HashMap u = new HashMap();
    public SoftwareRenderTarget v = new SoftwareRenderTarget();

    /* JADX INFO: renamed from: com.daaw.Qf1$A */
    public class A implements EventAction2.Listener {
        public A() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, Activity activity) {
            if (num.intValue() == 2) {
                VisualizerController.this.f = true;
                boolean zH = AppSettings.e().h(AppSettings.o);
                PlayerFragment hpD1 = MainActivity.d1();
                if (hpD1 != null) {
                    hpD1.m(true, zH);
                    return;
                }
                return;
            }
            VisualizerController.this.f = false;
            boolean zH2 = AppSettings.e().h(AppSettings.o);
            PlayerFragment hpD12 = MainActivity.d1();
            if (hpD12 != null) {
                hpD12.m(false, zH2);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$B */
    public class B implements EventAction1.Listener {
        public B() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Boolean bool) {
            VisualizerController.this.f = bool.booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$C */
    public class C implements EventFunc0.Listener {
        public C() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke() {
            return Boolean.valueOf(VisualizerController.this.f);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$D */
    public class D implements EventAction0.Listener {
        public D() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            int i;
            MainActivity mainActivityE1 = MainActivity.e1();
            if (mainActivityE1 == null || (i = mainActivityE1.currentFragmentPage) != 2) {
                return;
            }
            mainActivityE1.G1(i);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$E */
    public class E implements EventAction0.Listener {

        /* JADX INFO: renamed from: com.daaw.Qf1$E$a */
        public class a implements Runnable {
            public final /* synthetic */ VisualizerViewCore B;
            public final /* synthetic */ ListErrorReporter C;

            /* JADX INFO: renamed from: com.daaw.Qf1$E$a$a, reason: collision with other inner class name */
            public class RunnableC0113a implements Runnable {
                public final /* synthetic */ int B;
                public final /* synthetic */ ThemeData C;

                public RunnableC0113a(int i, ThemeData themeData) {
                    this.B = i;
                    this.C = themeData;
                }

                @Override // java.lang.Runnable
                public void run() {
                    FragmentManager fragmentManager;
                    a aVar = a.this;
                    VisualizerController.this.I(this.B, aVar.C.b());
                    MainActivity mainActivityE1 = MainActivity.e1();
                    if (mainActivityE1 == null || mainActivityE1.isFinishing() || (fragmentManager = mainActivityE1.getFragmentManager()) == null || CustomizeVisDialog.o(fragmentManager)) {
                        return;
                    }
                    CustomizeVisDialog.j(Integer.valueOf(this.B), this.C, ElementFactory.getTypeNames());
                }
            }

            public a(VisualizerViewCore visualizerViewCore, ListErrorReporter listErrorReporter) {
                this.B = visualizerViewCore;
                this.C = listErrorReporter;
            }

            @Override // java.lang.Runnable
            public void run() {
                int iK = AppSettings.e().k(AppSettings.I);
                ThemeData themeDataD = ThemeData.createDefault();
                this.B.h(themeDataD, this.C);
                this.B.post(new RunnableC0113a(iK, themeDataD));
            }
        }

        public E() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            ListErrorReporter listErrorReporter = new ListErrorReporter();
            VisualizerViewCore visualizerViewCore = (VisualizerViewCore) VisualizerController.this.d.get();
            if (visualizerViewCore != null) {
                visualizerViewCore.queueEvent(new a(visualizerViewCore, listErrorReporter));
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$F */
    public class F implements EventAction0.Listener {
        public F() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            int i;
            MainActivity mainActivityE1 = MainActivity.e1();
            if (mainActivityE1 == null || (i = mainActivityE1.currentFragmentPage) != 2) {
                return;
            }
            mainActivityE1.C1(false, i);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$G */
    public class G implements EventFunc0.Listener {
        public G() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke() {
            return Integer.valueOf(VisualizerController.this.P());
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$H */
    public class H implements EventAction0.Listener {
        public H() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            int i;
            MainActivity mainActivityE1 = MainActivity.e1();
            if (mainActivityE1 != null && (i = mainActivityE1.currentFragmentPage) == 2) {
                mainActivityE1.C1(true, i);
            }
            VisualizerController.this.Z(-1, false);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$I */
    public class I implements EventAction3.Listener {
        public I() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, Integer num2, Boolean bool) {
            VisualizerController.this.Z(num2, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$J */
    public class J implements EventAction2.Listener {
        public J() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, ThemeData themeData) {
            ThemeData themeDataB = BuiltinThemes.getInstance().g(num.intValue()) ? BuiltinThemes.getInstance().b(num.intValue()) : BuiltinThemes.getInstance().b(themeData.h());
            if (themeDataB == null) {
                AbstractC0441Bk1.c("Can't reset visualizer basedOnTemplate not valid");
            } else {
                AppSettings.e().W(num.intValue(), themeDataB, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$K */
    public class K implements EventAction4.Listener {

        /* JADX INFO: renamed from: com.daaw.Qf1$K$a */
        public class a implements Action1 {
            public final /* synthetic */ EventAction2 a;

            public a(EventAction2 eventAction2) {
                this.a = eventAction2;
            }

            @Override // com.daaw.Action1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void invoke(VisualizerViewCore visualizerViewCore) {
                if (this.a != null) {
                    VisualizerController.a0(visualizerViewCore, false, -1);
                }
            }
        }

        public K() {
        }

        @Override // com.daaw.C0529Cg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Integer num, ThemeData themeData, Integer num2, EventAction2 eventAction2) {
            VisualizerViewCore visualizerViewCore = (VisualizerViewCore) VisualizerController.this.d.get();
            if (visualizerViewCore != null) {
                visualizerViewCore.n(themeData, new a(eventAction2));
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$L */
    public class L implements EventAction3.Listener {
        public L() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, ThemeData themeData, Integer num2) {
            AppSettings.e().W(num.intValue(), themeData, false);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$M */
    public class M implements EventAction5.Listener {
        public M() {
        }

        @Override // com.daaw.C0642Dg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void e(Fragment fragment, TextView textView, List list, String str, String str2) {
            if (fragment.getActivity() == null || fragment.getActivity().isFinishing()) {
                return;
            }
            VisualizerController.this.i = new WeakReference(textView);
            VisualizerController.this.j = list;
            VisualizerController.this.k = str;
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("image/*");
            intent.setFlags(1);
            fragment.startActivityForResult(intent, 44);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$N */
    public class N implements EventAction3.Listener {
        public N() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(CustomizeVisDialog customizeVisDialog, Integer num, Intent intent) {
            InputStream inputStreamOpenInputStream;
            if (customizeVisDialog == null) {
                return;
            }
            if (num.intValue() == 43 || num.intValue() == 44) {
                int i = customizeVisDialog.arg1;
                if (intent == null) {
                    AbstractC0441Bk1.c("Data is null");
                    return;
                }
                Uri data = intent.getData();
                if (data == null) {
                    AbstractC0441Bk1.c("originalUri is null");
                    return;
                }
                File fileA = AppSettings.a(i);
                try {
                    inputStreamOpenInputStream = customizeVisDialog.getActivity().getContentResolver().openInputStream(data);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                    inputStreamOpenInputStream = null;
                }
                File fileB = AppSettings.b(fileA, inputStreamOpenInputStream, AbstractC0934Gb1.h(data.getPath(), ':'));
                if (fileB == null) {
                    AbstractC0441Bk1.c("Copy to local folder failed");
                    return;
                }
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                VisualizerController.this.K(customizeVisDialog, i, num.intValue(), null, "local:" + fileB.getName(), 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$O */
    public class O implements EventAction3.Listener {
        public O() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, Integer num2, Boolean bool) {
            if (num.intValue() == AppSettings.I && bool.booleanValue()) {
                int iIntValue = num2.intValue();
                VisualizerController visualizerController = VisualizerController.this;
                visualizerController.W((VisualizerViewCore) visualizerController.d.get(), iIntValue, false, null);
            } else if (num.intValue() == AppSettings.L) {
                com.daaw.avee.comp.playback.PlaybackCommands.k.a(Integer.valueOf(VisualizerController.this.P()));
                PlayerFragment hpD1 = MainActivity.d1();
                if (hpD1 != null) {
                    VisualizerController visualizerController2 = VisualizerController.this;
                    hpD1.k(visualizerController2.S(visualizerController2.e));
                    hpD1.n(num2.intValue());
                }
                PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
                if (playbackUiControllerQ != null) {
                    playbackUiControllerQ.H(num2.intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$P */
    public class P implements EventAction2.Listener {
        public P() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, Boolean bool) {
            PlayerFragment hpD1;
            if (num.intValue() != AppSettings.o || (hpD1 = MainActivity.d1()) == null) {
                return;
            }
            hpD1.j(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$Q */
    public class Q implements EventFunc0.Listener {
        public Q() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SurfaceHolder invoke() {
            return (SurfaceHolder) VisualizerController.this.c.get();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$R */
    public class R implements EventAction3.Listener {

        /* JADX INFO: renamed from: com.daaw.Qf1$R$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PlayerFragment hpD1 = MainActivity.d1();
                if (hpD1 != null) {
                    VisualizerController visualizerController = VisualizerController.this;
                    hpD1.l(visualizerController.S(visualizerController.e));
                }
            }
        }

        public R() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, Integer num2, Float f) {
            VisualizerController.this.e = f.floatValue();
            VisualizerController.this.h.post(new a());
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$S */
    public class S implements EventAction1.Listener {
        public S() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(VisualizerViewCore visualizerViewCore) {
            VisualizerController.this.d = new WeakReference(visualizerViewCore);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$T */
    public class T implements EventFunc2.Listener {
        public T() {
        }

        @Override // com.daaw.C0954Gg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.daaw.avee.comp.playback.AudioSampleBuffer invoke(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, Integer num) {
            return VisualizerController.this.R(num.intValue(), aVar);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$U */
    public class U implements EventAction2.Listener {
        public U() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Float f, Float f2) {
            if (VisualizerController.this.U()) {
                VisualizerController.this.q += f.floatValue();
            }
            if (VisualizerController.this.p.f(VisualizerController.this.o) < 0.1f) {
                VisualizerController.this.o.a = (VisualizerController.this.m.nextFloat() * 2.0f) - 1.0f;
                VisualizerController.this.o.b = (VisualizerController.this.m.nextFloat() * 2.0f) - 1.0f;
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
        public String invoke(String str, VisualizerViewCore visualizerViewCore) {
            return str == null ? "" : VisualizerController.this.N(str, visualizerViewCore);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$a, reason: case insensitive filesystem */
    public class C1990a implements EventFunc5.Listener {
        public C1990a() {
        }

        @Override // com.daaw.C1162Ig1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Vec2 e(String str, Vec2 vec2, Vec2 vec22, ViewportSize viewportSize, RenderTarget renderTarget) {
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
                return new Vec2(VisualizerController.this.p.a * f6 * vec2.x * 0.025f, VisualizerController.this.p.b * f6 * vec2.x * 0.025f);
            }
            if (str.equals("TrackPosition")) {
                float fMax4 = Math.max(Math.min(V9.d() / V9.c(), 1.0f), 0.0f);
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
            TrackCollection.TrackInfo bVar = C9732xv0.d;
            if (bVar == TrackCollection.h) {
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
        public void invoke(InterfaceC7381pY interfaceC7381pY, F3 f3) {
            a aVar = new a(interfaceC7381pY);
            interfaceC7381pY.a(aVar);
            new E3().q(false, f3.a, f3.b, f3.c, aVar, f3.d, f3.e, f3.h, f3.i, false, f3.k, Integer.valueOf(AppSettings.e().k(AppSettings.I)));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$d, reason: case insensitive filesystem */
    public class C1993d implements EventFunc1.Listener {
        public C1993d() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke(Integer num) {
            int iIntValue = num.intValue() / 2;
            Context contextI = com.daaw.avee.a.i();
            if (contextI == null) {
                return 0;
            }
            return Integer.valueOf((int) TypedValue.applyDimension(1, iIntValue, contextI.getResources().getDisplayMetrics()));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$e, reason: case insensitive filesystem */
    public class C1994e implements EventFunc1.Listener {
        public C1994e() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObjectPair invoke(List list) {
            List listF = BuiltinThemes.getInstance().f();
            ArrayList arrayList = new ArrayList(listF.size());
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((ThemeSearchFilter) ((ObjectPair) it.next()).first).a));
            }
            List<Integer> listO = AppSettings.e().o();
            ArrayList<Integer> arrayList2 = new ArrayList(listF.size() + listO.size());
            Iterator it2 = listF.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(((ThemeSearchFilter) ((ObjectPair) it2.next()).first).a));
            }
            for (Integer num : listO) {
                if (!arrayList.contains(num)) {
                    arrayList2.add(num);
                }
            }
            for (Integer num2 : arrayList2) {
                list.add(new ThemeSearchFilter(num2.intValue(), BuiltinThemes.getInstance().g(num2.intValue())));
            }
            return new ObjectPair(Integer.valueOf(AppSettings.e().k(AppSettings.I)), arrayList2);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$f, reason: case insensitive filesystem */
    public class C1995f implements EventFunc1.Listener {

        /* JADX INFO: renamed from: com.daaw.Qf1$f$a */
        public class a implements AsyncTaskC2517Vb1.c {
            public final /* synthetic */ List a;

            public a(List list) {
                this.a = list;
            }

            @Override // com.daaw.AsyncTaskC2517Vb1.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public List a(AsyncTaskC2517Vb1 asyncTaskC2517Vb1) {
                ArrayList arrayList = new ArrayList(this.a.size());
                int[] iArr = new int[1];
                HashMap map = new HashMap(this.a.size());
                RootElement rootElementE = BuiltinThemes.getInstance().e(0, false, "");
                for (int i = 0; i < this.a.size(); i++) {
                    int i2 = ((ThemeSearchFilter) this.a.get(i)).a;
                    ThemeData themeDataQ = VisualizerController.Q(i2, iArr);
                    Bitmap bitmapCreateBitmap = (Bitmap) VisualizerController.this.u.get(Integer.valueOf(iArr[0]));
                    if (bitmapCreateBitmap == null || iArr[0] == 0) {
                        bitmapCreateBitmap = Bitmap.createBitmap(192, 192, Bitmap.Config.ARGB_8888);
                        VisualizerController.this.X(null, rootElementE, i2, true, themeDataQ);
                        if (rootElementE != null) {
                            VisualizerController.this.v.m();
                            VisualizerController.this.v.n(bitmapCreateBitmap);
                            rootElementE.y(VisualizerController.this.v, null, null);
                            rootElementE.bindRenderTarget(VisualizerController.this.v, null);
                        }
                    }
                    map.put(Integer.valueOf(iArr[0]), bitmapCreateBitmap);
                    arrayList.add(bitmapCreateBitmap);
                }
                VisualizerController.this.u = map;
                return arrayList;
            }
        }

        public C1995f() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AsyncTaskC2517Vb1 invoke(List list) {
            return new AsyncTaskC2517Vb1(new a(list));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$g, reason: case insensitive filesystem */
    public class C1996g implements EventAction1.Listener {
        public C1996g() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(ThemeSearchFilter themeSearchFilter) {
            VisualizerController.Y(themeSearchFilter.a);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$h, reason: case insensitive filesystem */
    public class C1997h implements EventAction1.Listener {
        public C1997h() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(ThemeSearchFilter themeSearchFilter) {
            if (themeSearchFilter == null) {
                return;
            }
            AbstractC5075hI.a.invoke(com.daaw.avee.a.h().getResources().getString(RString2.hold_to_remove_vis));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$i, reason: case insensitive filesystem */
    public class C1998i implements EventAction1.Listener {
        public C1998i() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(ThemeSearchFilter themeSearchFilter) {
            if (themeSearchFilter == null) {
                return;
            }
            AppSettings appSettingsE = AppSettings.e();
            List listO = appSettingsE.o();
            listO.remove(Integer.valueOf(themeSearchFilter.a));
            appSettingsE.k(AppSettings.I);
            appSettingsE.f0(listO);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$j, reason: case insensitive filesystem */
    public class C1999j implements EventAction2.Listener {
        public C1999j() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(ThemeSearchFilter themeSearchFilter, List list) {
            if (themeSearchFilter == null) {
                return;
            }
            VisualizerController.L(VisualizerController.Q(themeSearchFilter.a, null), list, themeSearchFilter.a);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$k, reason: case insensitive filesystem */
    public class C2000k implements EventAction1.Listener {
        public C2000k() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Boolean bool) {
            VisualizerController.this.l = bool.booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$l, reason: case insensitive filesystem */
    public class C2001l implements EventAction3.Listener {
        public C2001l() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, String str, Boolean bool) {
            VisualizerViewCore visualizerViewCore;
            if (num.equals(Integer.valueOf(AppSettings.u0))) {
                VisualizerChooseDialog visualizerChooseDialogE = VisualizerChooseDialog.e();
                if (visualizerChooseDialogE != null) {
                    visualizerChooseDialogE.g();
                    return;
                }
                return;
            }
            if (num.intValue() < AppSettings.s0 || num.intValue() > AppSettings.t0 || AppSettings.j0(AppSettings.e().k(AppSettings.I)) != num.intValue() || (visualizerViewCore = (VisualizerViewCore) VisualizerController.this.d.get()) == null) {
                return;
            }
            visualizerViewCore.k();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$m, reason: case insensitive filesystem */
    public class C2002m implements EventFunc0.Listener {
        public C2002m() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ThemeData invoke() {
            return VisualizerController.Q(AppSettings.e().k(AppSettings.I), null);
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
        public Vec3 invoke(Context context) {
            Vec3 vec3 = new Vec3();
            vec3.x = V9.d();
            float fC = V9.c();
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
        public Integer invoke(Context context) {
            return Integer.valueOf(AppSettings.e().K(context, "pref_alwaysQualityEdges", false) ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$q, reason: case insensitive filesystem */
    public class C2006q implements EventFunc1.Listener {
        public C2006q() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke(Context context) {
            return Integer.valueOf(AppSettings.e().K(context, "pref_enableNewestFeatures", true) ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$r, reason: case insensitive filesystem */
    public class C2007r implements EventFunc0.Listener {
        public C2007r() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke() {
            return Boolean.valueOf(AppSettings.e().h(AppSettings.o));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$s, reason: case insensitive filesystem */
    public class C2008s implements EventAction0.Listener {
        public C2008s() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            int iK = AppSettings.e().k(AppSettings.L);
            int i = iK == 1 ? 2 : iK == 2 ? 3 : 1;
            AppSettings.e().c0(AppSettings.L, i);
            Context contextH = com.daaw.avee.a.h();
            if (contextH != null) {
                AbstractC5075hI.a.invoke(i == 1 ? contextH.getResources().getString(RString2.video_scaling_fit) : i == 2 ? contextH.getResources().getString(RString2.video_scaling_crop) : contextH.getResources().getString(RString2.video_scaling_stretch));
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$t, reason: case insensitive filesystem */
    public class C2009t implements EventFunc0.Listener {
        public C2009t() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke() {
            return Integer.valueOf(AppSettings.e().k(AppSettings.L));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$u, reason: case insensitive filesystem */
    public class C2010u implements EventFunc0.Listener {
        public C2010u() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke() {
            return Integer.valueOf(AppSettings.e().k(AppSettings.L));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$w */
    public class w implements EventFunc0.Listener {
        public w() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float invoke() {
            VisualizerController visualizerController = VisualizerController.this;
            return Float.valueOf(visualizerController.S(visualizerController.e));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$x */
    public class x implements EventAction0.Listener {
        public x() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            AppSettings.e().d0(AppSettings.I, AppSettings.e().k(AppSettings.I), true);
            AppSettings.e().k0(AppSettings.o);
            Context contextH = com.daaw.avee.a.h();
            if (contextH != null) {
                if (AppSettings.e().h(AppSettings.o)) {
                    AbstractC5075hI.a.invoke(contextH.getResources().getString(RString2.switched_to_video));
                } else {
                    AbstractC5075hI.a.invoke(contextH.getResources().getString(RString2.switched_to_visualizer));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$y */
    public class y implements EventAction1.Listener {
        public y() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(SurfaceHolder surfaceHolder) {
            VisualizerController.this.c = new WeakReference(surfaceHolder);
            com.daaw.avee.comp.playback.PlaybackCommands.l.a(surfaceHolder);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$z */
    public class z implements EventAction0.Listener {
        public z() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            VisualizerController.this.c = new WeakReference(null);
        }
    }

    public VisualizerController() {
        this.l = false;
        Context contextI = com.daaw.avee.a.i();
        this.l = contextI != null && AppSettings.e().K(contextI, "pref_highQualityBlur", false);
        SettingsActivity.D.subscribe(new C2000k(), this.g);
        MediaPlaybackService.t0.subscribe(new C2011v(), this.g);
        MediaPlaybackService.H0.subscribe(new G(), this.g);
        MediaPlaybackService.G0.subscribe(new Q(), this.g);
        MediaPlaybackService.F0.subscribe(new R(), this.g);
        PlayerFragment.I.subscribe(new S(), this.g);
        V9.d.subscribe(new T(), this.g);
        VisualizerViewCore.M.subscribe(new U(), this.g);
        VisualizerViewCore.G.subscribe(new V(), this.g);
        VisualizerViewCore.H.subscribe(new C1990a(), this.g);
        VisualizerViewCore.I.subscribe(new C1991b(), this.g);
        VisualizerViewCore.J.subscribe(new C1992c(), this.g);
        VisualizerViewCore.S.subscribe(new C1993d(), this.g);
        VisualizerChooseDialog.K.subscribe(new C1994e(), this.g);
        VisualizerChooseDialog.R.subscribe(new C1995f(), this.g);
        VisualizerChooseDialog.L.subscribe(new C1996g(), this.g);
        VisualizerChooseDialog.M.subscribe(new C1997h(), this.g);
        VisualizerChooseDialog.N.subscribe(new C1998i(), this.g);
        VisualizerChooseDialog.O.subscribe(new C1999j(), this.g);
        AppSettings.i.subscribe(new C2001l(), this.g);
        VisualizerViewCore.K.subscribe(new C2002m(), this.g);
        VisualizerViewCore.L.subscribe(new C2003n(), this.g);
        VisualizerViewCore.V.subscribe(new C2004o(), this.g);
        V9.f.subscribe(new C2005p(), this.g);
        V9.h.subscribe(new C2006q(), this.g);
        PlayerFragment.J.subscribe(new C2007r(), this.g);
        PlaybackUiController.j0.subscribe(new C2008s(), this.g);
        PlayerFragment.K.subscribe(new C2009t(), this.g);
        PlaybackUiController.i0.subscribe(new C2010u(), this.g);
        PlayerFragment.L.subscribe(new w(), this.g);
        PlaybackUiController.k0.subscribe(new x(), this.g);
        PlayerFragment.O.subscribe(new y(), this.g);
        PlayerFragment.P.subscribe(new z(), this.g);
        MainActivity.R0.subscribe(new A(), this.g);
        PlayerFragment.S.subscribe(new B(), this.g);
        PlayerFragment.Q.subscribe(new C(), this.g);
        PlayerFragment.R.subscribe(new D(), this.g);
        PlayerFragment.T.subscribe(new E(), this.g);
        CustomizeVisDialog.X.subscribe(new F(), this.g);
        CustomizeVisDialog.Y.subscribe(new H(), this.g);
        CustomizeVisDialog.U.subscribe(new I(), this.g);
        CustomizeVisDialog.Q.subscribe(new J(), this.g);
        CustomizeVisDialog.S.subscribe(new K(), this.g);
        CustomizeVisDialog.T.subscribe(new L(), this.g);
        CustomizeVisDialog.V.subscribe(new M(), this.g);
        CustomizeVisDialog.W.subscribe(new N(), this.g);
        AppSettings.g.subscribe(new O(), this.g);
        AppSettings.h.subscribe(new P(), this.g);
        MainActivity.n1.subscribe(new EventFunc1.Listener() { // from class: com.daaw.Kf1
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return this.a.V((Integer) obj);
            }
        }, this.g);
    }

    public static int L(ThemeData themeData, List list, int i) {
        AppSettings appSettingsE = AppSettings.e();
        if (themeData == null) {
            return -1;
        }
        int i2 = 0;
        while (true) {
            if (!BuiltinThemes.getInstance().g(i2) && !list.contains(Integer.valueOf(i2))) {
                break;
            }
            i2++;
        }
        if (AppSettings.j0(i2) < 0) {
            Context contextI = com.daaw.avee.a.i();
            if (contextI != null) {
                AbstractC5075hI.a.invoke(contextI.getResources().getString(RString2.vis_error_duplicating));
            }
            return -1;
        }
        list.add(Integer.valueOf(i2));
        if (themeData.h() < 0 && i > 0) {
            themeData.q(i);
        }
        appSettingsE.W(i2, themeData, false);
        appSettingsE.f0(list);
        return i2;
    }

    public static void M(VisualizerViewCore visualizerViewCore, RootElement rootElement, int i, String str, ThemeData themeData, boolean z2) {
        if (themeData == null) {
            if (visualizerViewCore != null) {
                visualizerViewCore.setThemeElementsUiTh((ThemeData) null);
                return;
            }
            return;
        }
        if (str.equals(themeData.l())) {
            if (visualizerViewCore != null) {
                visualizerViewCore.setThemeElementsUiTh(themeData);
            }
            if (rootElement != null) {
                rootElement.t0(themeData);
                return;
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
                return;
            }
            return;
        }
        themeData.t(str);
        AppSettings.e().W(i, themeData, false);
        Context contextI = com.daaw.avee.a.i();
        if (contextI != null) {
            new AlertDialog.Builder(contextI).setMessage(RString2.vis_customization_dialog_ver_mismatch).show();
        }
        if (visualizerViewCore != null) {
            visualizerViewCore.setThemeElementsUiTh(themeData);
        }
        if (rootElement != null) {
            rootElement.t0(themeData);
        }
    }

    public static ThemeData Q(int i, int[] iArr) {
        ThemeData themeDataN = AppSettings.e().n(i, iArr);
        if (themeDataN != null) {
            return themeDataN;
        }
        ThemeData themeDataB = BuiltinThemes.getInstance().b(i);
        if (themeDataB == null) {
            return null;
        }
        if (iArr != null) {
            iArr[0] = AppSettings.g(themeDataB.o());
        }
        return themeDataB;
    }

    public static void Y(int i) {
        AppSettings.e().d0(AppSettings.I, i, true);
        AppSettings.e().a0(AppSettings.o, false);
    }

    public static void a0(final VisualizerViewCore visualizerViewCore, final boolean z2, final int i) {
        visualizerViewCore.post(new Runnable() { // from class: com.daaw.Lf1
            @Override // java.lang.Runnable
            public final void run() {
                VisualizerController.d(visualizerViewCore, z2, i);
            }
        });
    }

    public static /* synthetic */ void d(final VisualizerViewCore visualizerViewCore, final boolean z2, final int i) {
        final CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK != null) {
            final ThemeData themeDataD = ThemeData.createDefault();
            visualizerViewCore.i(themeDataD, new NoopErrorReporter(), new Action1() { // from class: com.daaw.Of1
                @Override // com.daaw.Action1
                public final void invoke(Object obj) {
                    visualizerViewCore.post(new Runnable() { // from class: com.daaw.Pf1
                        @Override // java.lang.Runnable
                        public final void run() {
                            customizeVisDialog.x(themeData, z, i);
                        }
                    });
                }
            });
        }
    }

    public final void I(int i, List list) {
        File[] fileArrListFiles = AppSettings.a(i).listFiles();
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < fileArrListFiles.length; i4++) {
            File file = fileArrListFiles[i4];
            if (".json".equals(AbstractC0934Gb1.k(file.getName()))) {
                i3 = i4;
            }
            if ("scene.json".equals(file.getName())) {
                i2 = i4;
            }
        }
        if (i2 == -1) {
            i2 = i3;
        }
        if (i2 >= 0) {
            fileArrListFiles[i2] = null;
        }
        for (int i5 = 0; i5 < fileArrListFiles.length; i5++) {
            File file2 = fileArrListFiles[i5];
            if (file2 != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (J(file2.getName(), (String) it.next())) {
                        fileArrListFiles[i5] = null;
                    }
                }
            }
        }
        for (File file3 : fileArrListFiles) {
            if (file3 != null) {
                file3.delete();
            }
        }
    }

    public boolean J(String str, String str2) {
        if (str2 == null) {
            return false;
        }
        return str.equals(AbstractC0934Gb1.h(str2, ':'));
    }

    public final void K(CustomizeVisDialog customizeVisDialog, int i, int i2, Uri uri, String str, int i3) {
        if (i2 == 43) {
            if (this.j == null || this.k == null) {
                AbstractC0441Bk1.c("PICK_IMAGE_PROPERTY_REQUEST_CODE invalid data");
                return;
            } else {
                customizeVisDialog.t((TextView) this.i.get(), this.j, this.k, str);
                return;
            }
        }
        if (i2 == 44) {
            if (this.j == null || this.k == null) {
                AbstractC0441Bk1.c("PICK_IMAGE_PROPERTY_REQUEST_CODE_KITKAT invalid data");
                return;
            }
            if ((i3 & 64) != 0 && uri != null) {
                AbstractC0441Bk1.c("offered FLAG_GRANT_PERSISTABLE_URI_PERMISSION");
                try {
                    customizeVisDialog.getActivity().getContentResolver().takePersistableUriPermission(uri, 1);
                } catch (Exception e) {
                    AbstractC5075hI.a.invoke("Error TakePersistableUriPermission " + e.getMessage());
                }
            }
            try {
                customizeVisDialog.t((TextView) this.i.get(), this.j, this.k, str);
            } catch (Exception e2) {
                AbstractC5075hI.a.invoke("Error OnImagePropertyValuePicked " + e2.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String N(java.lang.String r8, com.daaw.avee.comp.Visualizer.VisualizerViewCore r9) {
        /*
            r7 = this;
            int r0 = r8.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 32
            r1.<init>(r2)
            r2 = 0
            r3 = 0
            r4 = r2
        Le:
            if (r3 >= r0) goto L49
            char r5 = r8.charAt(r3)
            r6 = 123(0x7b, float:1.72E-43)
            if (r5 != r6) goto L27
            if (r4 == 0) goto L1c
            r4 = r2
            goto L3d
        L1c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r6 = 16
            r4.<init>(r6)
            r4.append(r5)
            goto L46
        L27:
            r6 = 125(0x7d, float:1.75E-43)
            if (r5 != r6) goto L3d
            if (r4 == 0) goto L3d
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r7.O(r4, r9)
            r1.append(r4)
            r4 = r2
            goto L46
        L3d:
            if (r4 == 0) goto L43
            r4.append(r5)
            goto L46
        L43:
            r1.append(r5)
        L46:
            int r3 = r3 + 1
            goto Le
        L49:
            java.lang.String r8 = r1.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daaw.C1989Qf1.N(java.lang.String, com.daaw.avee.comp.Visualizer.VisualizerViewCore):java.lang.String");
    }

    public final String O(String str, VisualizerViewCore visualizerViewCore) {
        if ("{TimeCurrent}".equals(str)) {
            return AbstractC0405Bb1.o((int) (V9.d() / 1000));
        }
        if ("{TimeRemaining}".equals(str)) {
            return AbstractC0405Bb1.o((int) (Math.max(0L, V9.c() - V9.d()) / 1000));
        }
        if ("{TimeLength}".equals(str)) {
            return AbstractC0405Bb1.o((int) (V9.c() / 1000));
        }
        if ("{Artist}".equals(str)) {
            TrackCollection.TrackInfo bVar = C9732xv0.d;
            return bVar.h() ? bVar.h : "";
        }
        if ("{ArtistOrTitle}".equals(str)) {
            TrackCollection.TrackInfo bVar2 = C9732xv0.d;
            return bVar2.h() ? bVar2.h : C9732xv0.d.e;
        }
        if ("{ArtistAndTitle}".equals(str)) {
            TrackCollection.TrackInfo bVar3 = C9732xv0.d;
            if (!bVar3.h()) {
                return "\n" + bVar3.e;
            }
            return bVar3.h + "\n" + bVar3.e;
        }
        if ("{MarkedArtistAndTitle}".equals(str)) {
            TrackCollection.TrackInfo bVar4 = C9732xv0.d;
            if (!bVar4.h()) {
                return "Avee Player\n" + bVar4.e;
            }
            return "Avee Player\n" + bVar4.h + " - " + bVar4.e;
        }
        if ("{Title}".equals(str)) {
            return C9732xv0.d.e;
        }
        if ("{Album}".equals(str)) {
            return C9732xv0.d.f;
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

    public final int P() {
        int iK = AppSettings.e().k(AppSettings.L);
        return (iK != 1 && iK == 2) ? 2 : 1;
    }

    public final com.daaw.avee.comp.playback.AudioSampleBuffer R(int i, com.daaw.avee.comp.playback.AudioSampleBuffer aVar) {
        AppSettings appSettingsE = AppSettings.e();
        AudioSampleBuffer.g gVar = new AudioSampleBuffer.g();
        gVar.e = appSettingsE.h(AppSettings.A);
        gVar.g = -1L;
        gVar.a = 1;
        gVar.b = appSettingsE.k(AppSettings.W);
        gVar.c = 0L;
        gVar.d = i;
        return (com.daaw.avee.comp.playback.AudioSampleBuffer) w.invoke(aVar, gVar, null);
    }

    public final float S(float f) {
        int iK = AppSettings.e().k(AppSettings.L);
        if (iK != 1 && (iK == 2 || iK == 3)) {
            return 0.0f;
        }
        return f;
    }

    public boolean T() {
        return this.l;
    }

    public boolean U() {
        return VisualizerVideoExporter.b0() || NowPlayingState.d;
    }

    public final /* synthetic */ Boolean V(Integer num) {
        Integer num2 = (Integer) ((AppPreferences) this.a.getValue()).a().get();
        int iIntValue = num2.intValue();
        int iIntValue2 = iIntValue - ((Integer) ((AppPreferences) this.a.getValue()).c().get()).intValue();
        int iIntValue3 = iIntValue - ((Integer) ((AppPreferences) this.a.getValue()).b().get()).intValue();
        int iIntValue4 = ((Integer) ((RemoteConfigManager) this.b.getValue()).i().c().b()).intValue();
        int iIntValue5 = ((Integer) ((RemoteConfigManager) this.b.getValue()).i().b().b()).intValue();
        int iIntValue6 = num.intValue();
        if (iIntValue6 == 1) {
            if (iIntValue2 >= iIntValue4) {
                ((AppPreferences) this.a.getValue()).c().set(num2);
                new Handler().postDelayed(new Runnable() { // from class: com.daaw.Mf1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MainActivity.e1().B1(true);
                    }
                }, 1000L);
            }
            VisualizerChooseDialog.d();
            return Boolean.TRUE;
        }
        if (iIntValue6 != 2) {
            if (iIntValue6 != 3) {
                return Boolean.TRUE;
            }
            PlayerFragment.N.invoke();
            return Boolean.TRUE;
        }
        if (iIntValue5 > 0 && iIntValue3 >= iIntValue5) {
            ((AppPreferences) this.a.getValue()).b().set(num2);
            new Handler().postDelayed(new Runnable() { // from class: com.daaw.Nf1
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.e1().A1(true);
                }
            }, 1000L);
        }
        PlayerFragment.T.invoke();
        return Boolean.TRUE;
    }

    public final void W(VisualizerViewCore visualizerViewCore, int i, boolean z2, int[] iArr) {
        X(visualizerViewCore, null, i, z2, Q(i, iArr));
    }

    public final void X(VisualizerViewCore visualizerViewCore, RootElement rootElement, int i, boolean z2, ThemeData themeData) {
        M(visualizerViewCore, rootElement, i, BuiltinThemes.c, themeData, z2);
    }

    public final void Z(Integer num, boolean z2) {
        if (z2 || this.r != num.intValue()) {
            this.r = num.intValue();
            VisualizerViewCore visualizerViewCore = (VisualizerViewCore) this.d.get();
            if (visualizerViewCore != null) {
                visualizerViewCore.p(3, num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Qf1$v, reason: case insensitive filesystem */
    public class C2011v implements EventAction4.Listener {
        public C2011v() {
        }

        @Override // com.daaw.C0529Cg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(TrackCollection trackCollection, InterfaceC6540mX interfaceC6540mX, TrackCollection.TrackInfo bVar, PlaybackPosition playbackPosition) {
        }
    }
}
