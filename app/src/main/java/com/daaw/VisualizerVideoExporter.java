package com.daaw;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Fragment;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.widget.TextView;
import com.daaw.AbstractC1401Ko0;
import com.daaw.EventAction2;
import com.daaw.EventAction3;
import com.daaw.EventAction4;
import com.daaw.EventAction5;
import com.daaw.EventFunc0;
import com.daaw.EventFunc1;
import com.daaw.EventFunc2;
import com.daaw.EventAction1;
import com.daaw.TrackCollection;
import com.daaw.EventAction0;
import com.daaw.VisExportDialog;
import com.daaw.HG;
import com.daaw.avee.MainActivity;
import com.daaw.avee.comp.Visualizer.VisualizerViewCore;
import com.daaw.avee.comp.playback.MediaPlaybackService;
import com.daaw.avee.comp.playback.AudioSampleBuffer;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Sf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class VisualizerVideoExporter {
    public static EventFunc1 P = new EventFunc1();
    public static EventAction3 Q = new EventAction3();
    public static SingleEventFunc2 R = new SingleEventFunc2();
    public static final EventAction1 S = new EventAction1();
    public static volatile boolean T = false;
    public static long U = 0;
    public static long V = 0;
    public static long W = 0;
    public volatile VideoRecorder H;
    public VisExportDialog.f M;
    public final NowPlayingState b;
    public C4620fg0 c;
    public TrackCollection.TrackInfo f;
    public TrackCollection g;
    public com.daaw.avee.comp.playback.AudioSampleBuffer i;
    public com.daaw.avee.comp.playback.AudioSampleBuffer j;
    public volatile C7349pQ u;
    public volatile File w;
    public volatile OutputStream x;
    public List a = new LinkedList();
    public VisExportDialog.e[] d = null;
    public WeakReference e = new WeakReference(null);
    public long h = 0;
    public volatile boolean k = true;
    public volatile int l = 30;
    public volatile long m = 33333;
    public volatile float n = 8.0f;
    public volatile boolean o = true;
    public volatile float p = 320.0f;
    public volatile int q = 2;
    public volatile String r = "";
    public volatile String s = "";
    public volatile int t = 0;
    public volatile a.g v = new a.g();
    public volatile int y = 0;
    public volatile int z = 0;
    public volatile int A = 0;
    public volatile boolean B = false;
    public v C = new v();
    public VisExportDialog.d D = null;
    public long E = 0;
    public long F = 0;
    public long G = 0;
    public Handler I = new Handler();
    public volatile int J = 0;
    public int K = 0;
    public int L = 0;
    public boolean N = false;
    public C7378pX0 O = new C7378pX0();

    /* JADX INFO: renamed from: com.daaw.Sf1$a */
    public class a implements EventAction2.Listener {
        public final /* synthetic */ NowPlayingState a;

        public a(NowPlayingState nowPlayingState) {
            this.a = nowPlayingState;
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, Activity activity) {
            if (num.intValue() == 2) {
                this.a.m0(num, activity, VisualizerVideoExporter.T);
            } else {
                this.a.m0(num, activity, false);
                VisualizerVideoExporter.this.j0(false, new C7378pX0(), false);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$b */
    public class b implements EventAction5.Listener {
        public final /* synthetic */ NowPlayingState a;

        public b(NowPlayingState nowPlayingState) {
            this.a = nowPlayingState;
        }

        @Override // com.daaw.C0642Dg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void e(Boolean bool, Boolean bool2, Integer num, String str, TrackCollection trackCollection) {
            this.a.j0(bool, bool2, num, str, trackCollection, VisualizerVideoExporter.T);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$c */
    public class c implements EventFunc0.Listener {
        public final /* synthetic */ VisualizerController a;

        public c(VisualizerController visualizerController) {
            this.a = visualizerController;
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke() {
            return Boolean.valueOf(this.a.T());
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$d */
    public class d implements EventFunc0.Listener {
        public d() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke() {
            if (VisualizerVideoExporter.T) {
                return Integer.valueOf(VisualizerVideoExporter.this.A);
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$e */
    public class e implements EventFunc2.Listener {
        public e() {
        }

        @Override // com.daaw.C0954Gg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.daaw.avee.comp.playback.AudioSampleBuffer invoke(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, Integer num) {
            if (VisualizerVideoExporter.this.j == null) {
                VisualizerVideoExporter.this.j = new com.daaw.avee.comp.playback.AudioSampleBuffer();
            }
            if (!VisualizerVideoExporter.T) {
                VisualizerVideoExporter.this.B = true;
                return null;
            }
            int i = VisualizerVideoExporter.this.J - VisualizerVideoExporter.this.y;
            int i2 = VisualizerVideoExporter.this.l;
            if (i < 0 || VisualizerVideoExporter.this.J > VisualizerVideoExporter.this.z) {
                return null;
            }
            int i3 = 0;
            boolean z = i >= VisualizerVideoExporter.this.z - 1;
            VisualizerVideoExporter.this.v.g = VisualizerVideoExporter.U;
            VisualizerVideoExporter.this.v.c = (long) Math.ceil(1000000.0d / ((double) i2));
            VisualizerVideoExporter.this.v.d = num.intValue();
            com.daaw.avee.comp.playback.AudioSampleBuffer aVar2 = (com.daaw.avee.comp.playback.AudioSampleBuffer) VisualizerVideoExporter.R.invoke(VisualizerVideoExporter.this.j, VisualizerVideoExporter.this.v, null);
            if (VisualizerVideoExporter.this.J % 15 == 0) {
                VisualizerVideoExporter visualizerVideoExporter = VisualizerVideoExporter.this;
                visualizerVideoExporter.T(visualizerVideoExporter.v.g);
            }
            if ((aVar2 == null || !aVar2.k) && !z) {
                if (aVar2 != null) {
                    AbstractC0441Bk1.a("not capturedDataFully posMs: " + (VisualizerVideoExporter.this.v.g / 1000) + ", readjust and wait " + aVar2.l + " / " + aVar2.b());
                } else {
                    AbstractC0441Bk1.a("not capturedDataFully posMs: " + (VisualizerVideoExporter.this.v.g / 1000) + ", readjust and wait, outData is null");
                }
                VisualizerVideoExporter.this.d0();
                while (i3 < 10) {
                    if (aVar2 != null) {
                        VisualizerVideoExporter.this.j = aVar2;
                    }
                    aVar2 = (com.daaw.avee.comp.playback.AudioSampleBuffer) VisualizerVideoExporter.R.invoke(VisualizerVideoExporter.this.j, VisualizerVideoExporter.this.v, null);
                    if (aVar2 != null && aVar2.k) {
                        break;
                    }
                    try {
                        Thread.sleep(500L);
                    } catch (Exception unused) {
                    }
                    i3++;
                }
                if (i3 > 0) {
                    AbstractC0441Bk1.a("didn't got with first");
                }
                if (i3 >= 10) {
                    AbstractC0441Bk1.a("failed to get capturedDataFully, gave up");
                    VisualizerVideoExporter.this.O.d("warning: failed to get audio data for frame");
                }
            }
            if (aVar2 != null) {
                VisualizerVideoExporter.this.j = aVar2;
            }
            VisualizerVideoExporter.this.i = aVar2;
            return aVar2;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$f */
    public class f implements EventAction4.Listener {
        public f() {
        }

        @Override // com.daaw.C0529Cg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(TrackCollection trackCollection, InterfaceC6540mX interfaceC6540mX, TrackCollection.TrackInfo bVar, PlaybackPosition playbackPosition) {
            NowPlayingState.f = trackCollection;
            NowPlayingState.g = bVar;
            NowPlayingState.h = playbackPosition;
            if (VisualizerVideoExporter.T) {
                return;
            }
            VisualizerVideoExporter.this.f = NowPlayingState.g;
            VisualizerVideoExporter.this.g = NowPlayingState.f;
            VisualizerVideoExporter.this.h = NowPlayingState.h.positionMs;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$g */
    public class g implements EventFunc0.Listener {
        public g() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C7349pQ invoke() {
            if (VisualizerVideoExporter.T) {
                return VisualizerVideoExporter.this.u;
            }
            VisualizerVideoExporter.this.B = true;
            VisualizerVideoExporter.this.X(null);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$h */
    public class h implements EventAction3.Listener {

        /* JADX INFO: renamed from: com.daaw.Sf1$h$a */
        public class a implements Runnable {
            public final /* synthetic */ String B;

            public a(String str) {
                this.B = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (VisualizerVideoExporter.this.M == null) {
                    VisualizerVideoExporter.this.M = new VisExportDialog.f();
                }
                VisualizerVideoExporter.this.M.a = true;
                VisualizerVideoExporter.this.M.b = true;
                VisualizerVideoExporter.this.M.d = 1;
                VisualizerVideoExporter.this.M.c = 0;
                VisualizerVideoExporter.this.M.e = this.B;
                VisExportDialog.K(VisualizerVideoExporter.this.M);
            }
        }

        /* JADX INFO: renamed from: com.daaw.Sf1$h$b */
        public class b implements Runnable {
            public final /* synthetic */ C7378pX0 B;

            public b(C7378pX0 c7378pX0) {
                this.B = c7378pX0;
            }

            @Override // java.lang.Runnable
            public void run() {
                VisualizerVideoExporter.this.j0(true, this.B, true);
            }
        }

        /* JADX INFO: renamed from: com.daaw.Sf1$h$c */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (VisualizerVideoExporter.this.M == null) {
                    VisualizerVideoExporter.this.M = new VisExportDialog.f();
                }
                VisualizerVideoExporter.this.M.a = VisualizerVideoExporter.T;
                VisualizerVideoExporter.this.M.b = false;
                VisualizerVideoExporter.this.M.d = Math.max(VisualizerVideoExporter.this.z - VisualizerVideoExporter.this.y, 1);
                VisualizerVideoExporter.this.M.c = Math.max(Math.min(VisualizerVideoExporter.this.J - VisualizerVideoExporter.this.y, VisualizerVideoExporter.this.M.d), 0);
                VisExportDialog.K(VisualizerVideoExporter.this.M);
            }
        }

        public h() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(GlTexture glTexture, Boolean bool, String str) throws IOException {
            if (!VisualizerVideoExporter.T) {
                VisualizerVideoExporter.this.B = true;
                return;
            }
            if (bool.booleanValue() && VisualizerVideoExporter.this.L < 600) {
                VisualizerVideoExporter.this.L++;
                if (VisualizerVideoExporter.this.L % 30 == 0) {
                    VisualizerVideoExporter.this.I.post(new a(str));
                    return;
                }
                return;
            }
            if (VisualizerVideoExporter.this.L >= 600) {
                VisualizerVideoExporter.this.O.d("loading resources timeout");
            }
            if (VisualizerVideoExporter.this.u.d) {
                return;
            }
            if (VisualizerVideoExporter.this.J == VisualizerVideoExporter.this.y) {
                VisualizerVideoExporter.this.O.g();
                System.gc();
                if (VisualizerVideoExporter.this.H == null) {
                    int i = VisualizerVideoExporter.this.i != null ? VisualizerVideoExporter.this.i.f : 44100;
                    if (VisualizerVideoExporter.this.i == null) {
                        VisualizerVideoExporter.this.O.c("failed to get audio sampleRate");
                    }
                    String strU = VisualizerVideoExporter.this.U(glTexture.getWidth(), glTexture.getHeight(), i, VisualizerVideoExporter.this.w, VisualizerVideoExporter.this.x);
                    if (strU != null) {
                        VisualizerVideoExporter.this.O.a(strU);
                    }
                }
            }
            if (VisualizerVideoExporter.this.J >= VisualizerVideoExporter.this.y && VisualizerVideoExporter.this.J <= VisualizerVideoExporter.this.z && VisualizerVideoExporter.this.H != null && !VisualizerVideoExporter.this.O.f()) {
                VisualizerVideoExporter.this.H.f();
                if (!VisualizerVideoExporter.this.H.a(glTexture, VisualizerVideoExporter.V, VisualizerVideoExporter.this.K)) {
                    AbstractC0441Bk1.c("failed to add video frame");
                    VisualizerVideoExporter.this.O.d("failed to add video frame");
                }
                if (VisualizerVideoExporter.this.i != null && VisualizerVideoExporter.this.H != null) {
                    VisualizerVideoExporter.this.i.n = VisualizerVideoExporter.V;
                    VisualizerVideoExporter.this.H.b(VisualizerVideoExporter.this.i.g(VisualizerVideoExporter.this.H.g(), VisualizerVideoExporter.this.i.c()), VisualizerVideoExporter.this.i.n);
                }
            }
            if ((VisualizerVideoExporter.this.J == VisualizerVideoExporter.this.z || VisualizerVideoExporter.this.O.f()) && VisualizerVideoExporter.this.H != null) {
                VisualizerVideoExporter.this.H.p(VisualizerVideoExporter.this.O);
            }
            if (VisualizerVideoExporter.this.J == VisualizerVideoExporter.this.z + 30 || VisualizerVideoExporter.this.O.f()) {
                VisualizerVideoExporter visualizerVideoExporter = VisualizerVideoExporter.this;
                visualizerVideoExporter.X(visualizerVideoExporter.O);
                VisualizerVideoExporter.T = false;
                VisualizerVideoExporter.this.I.post(new b(new C7378pX0(VisualizerVideoExporter.this.O)));
            } else if ((VisualizerVideoExporter.this.J + 10) % 20 == 0) {
                VisualizerVideoExporter.this.I.post(new c());
            }
            VisualizerVideoExporter visualizerVideoExporter2 = VisualizerVideoExporter.this;
            visualizerVideoExporter2.f0(visualizerVideoExporter2.J + 1);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$i */
    public class i implements EventAction5.Listener {
        public final /* synthetic */ NowPlayingState a;

        public i(NowPlayingState nowPlayingState) {
            this.a = nowPlayingState;
        }

        @Override // com.daaw.C0642Dg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void e(Integer num, Boolean bool, Long l, Boolean bool2, TrackCollection trackCollection) {
            if (VisualizerVideoExporter.T) {
                return;
            }
            this.a.k0(num, bool, l, bool2.booleanValue(), trackCollection);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$j */
    public class j implements EventFunc1.Listener {
        public j() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke(Context context) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$k */
    public class k implements EventAction1.Listener {
        public k() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(VisualizerViewCore visualizerViewCore) {
            VisualizerVideoExporter.this.e = new WeakReference(visualizerViewCore);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$l */
    public class l implements EventFunc1.Listener {
        public l() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke(Context context) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$n */
    public class n implements EventFunc0.Listener {
        public n() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$o */
    public class o implements EventAction0.Listener {
        public o() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            MainActivity mainActivityE1 = MainActivity.e1();
            if (mainActivityE1 == null || mainActivityE1.getFragmentManager() == null) {
                return;
            }
            VisExportDialog.p();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$p */
    public class p implements EventAction3.Listener {
        public p() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Fragment fragment, VisExportDialog.d dVar, Boolean bool) {
            long j = VisualizerVideoExporter.this.h;
            AppSettings.e().g0(AppSettings.w0, dVar.g());
            AppSettings.e().g0(AppSettings.x0, dVar.c.f());
            VisualizerVideoExporter.this.N = bool.booleanValue();
            if (!bool.booleanValue()) {
                VisualizerVideoExporter.this.i0(fragment, dVar, dVar.i, dVar.j, j);
            } else if (j < 30000) {
                VisualizerVideoExporter.this.i0(fragment, dVar, 0L, 15000L, j);
            } else {
                long j2 = j / 5;
                VisualizerVideoExporter.this.i0(fragment, dVar, j2, j2 + 15000, j);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$q */
    public class q implements EventAction0.Listener {
        public q() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            VisualizerVideoExporter.this.j0(false, new C7378pX0(), false);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$r */
    public class r implements EventAction2.Listener {
        public r() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Fragment fragment, String str) {
            DirectoryPickerDialog.g("visExportDestDir", RString2.vis_choose_export_dir_title, str);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$s */
    public class s implements EventAction3.Listener {
        public s() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(VisExportDialog visExportDialog, Integer num, Intent intent) {
            if (num.intValue() != 53 && num.intValue() == 54) {
                if (intent == null) {
                    AbstractC0441Bk1.c("PICK_IMAGE_PROPERTY_REQUEST_CODE_KITKAT invalid data");
                    return;
                }
                Uri data = intent.getData();
                if (data != null) {
                    if ((intent.getFlags() & 64) != 0) {
                        AbstractC0441Bk1.c("offered FLAG_GRANT_PERSISTABLE_URI_PERMISSION");
                        try {
                            visExportDialog.getActivity().getContentResolver().takePersistableUriPermission(data, 1);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    if (VisualizerVideoExporter.this.D != null) {
                        String strB = UK.b(visExportDialog.getActivity(), data);
                        OutputStream outputStreamOpenOutputStream = null;
                        File file = strB != null ? new File(strB) : null;
                        if (file != null && file.canWrite()) {
                            VisualizerVideoExporter visualizerVideoExporter = VisualizerVideoExporter.this;
                            visualizerVideoExporter.h0(visualizerVideoExporter.D, file, null, VisualizerVideoExporter.this.E, VisualizerVideoExporter.this.F, VisualizerVideoExporter.this.G);
                            return;
                        }
                        try {
                            outputStreamOpenOutputStream = visExportDialog.getActivity().getContentResolver().openOutputStream(data);
                        } catch (FileNotFoundException e2) {
                            e2.printStackTrace();
                        }
                        OutputStream outputStream = outputStreamOpenOutputStream;
                        VisualizerVideoExporter visualizerVideoExporter2 = VisualizerVideoExporter.this;
                        visualizerVideoExporter2.h0(visualizerVideoExporter2.D, null, outputStream, VisualizerVideoExporter.this.E, VisualizerVideoExporter.this.F, VisualizerVideoExporter.this.G);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$t */
    public class t implements EventAction2.Listener {
        public t() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(String str, String str2) {
            if (str2.equals("visExportDestDir")) {
                VisExportDialog.I(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$u */
    public class u implements EventFunc0.Listener {
        public u() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VisExportDialog.d invoke() {
            boolean z;
            VisExportDialog.d dVar = new VisExportDialog.d();
            Object[] objArr = {Integer.valueOf(VisualizerVideoExporter.this.q), Integer.valueOf(VisualizerVideoExporter.this.l), Integer.valueOf(Build.VERSION.SDK_INT), 0};
            if (((Boolean) VisualizerVideoExporter.P.invoke(objArr, Boolean.FALSE)).booleanValue() && objArr[2].equals(objArr[3])) {
                VisualizerVideoExporter.this.d = new VisExportDialog.e[]{new VisExportDialog.e(0, 2160, 1080, 60, 21.0f, true, 1), new VisExportDialog.e(0, 1920, 1080, 60, 18.0f, true, 1), new VisExportDialog.e(1, 1920, 1080, 60, 18.0f, true, 0), new VisExportDialog.e(1, 1920, 1080, 30, 12.0f, true, 1), new VisExportDialog.e(1, 1920, 1080, 30, 12.0f, true, 0), new VisExportDialog.e(0, 1280, 720, 60, 12.0f, true, 0), new VisExportDialog.e(1, 1280, 720, 30, 7.5f, true, 0)};
                dVar.b = 2;
                z = true;
            } else {
                VisualizerVideoExporter.this.d = new VisExportDialog.e[]{new VisExportDialog.e(0, 1280, 720, 30, 7.5f, 2, 128.0f, 0), new VisExportDialog.e(0, 1280, 720, 25, 6.0f, 2, 128.0f, 0)};
                dVar.b = 0;
                z = false;
            }
            dVar.a = VisualizerVideoExporter.this.d;
            VisExportDialog.e eVarD = dVar.d(dVar.b);
            dVar.c = eVarD;
            if (eVarD == null) {
                dVar.c = new VisExportDialog.e(0, 1920, 1080, 30, 8.0f, 1, 128.0f, 0);
            }
            int[] iArr = {0};
            dVar.d = HG.a(iArr);
            dVar.e = iArr[0];
            dVar.f = VisualizerVideoExporter.this.Y("/");
            dVar.g = "";
            if (VisualizerVideoExporter.this.f != null) {
                dVar.g = AbstractC0934Gb1.n(VisualizerVideoExporter.this.f.e + " exported");
            }
            if (dVar.g.length() < 1) {
                dVar.g = AbstractC0934Gb1.n("exported");
            }
            dVar.l = true;
            dVar.m = false;
            dVar.k = false;
            dVar.h = true;
            dVar.i = 0;
            if (VisualizerVideoExporter.this.f == null) {
                dVar.j = 0;
            } else if (z) {
                dVar.j = VisualizerVideoExporter.this.f.j;
            } else {
                dVar.j = Math.min(600000, VisualizerVideoExporter.this.f.j);
            }
            dVar.b(AppSettings.e().t(AppSettings.w0));
            dVar.c.b(AppSettings.e().t(AppSettings.x0));
            dVar.b = -1;
            return dVar;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$v */
    public class v {
        public boolean a;

        public void a() {
            this.a = false;
        }

        public v() {
            this.a = false;
        }
    }

    public VisualizerVideoExporter(VisualizerController visualizerController, NowPlayingState nowPlayingState, C4620fg0 c4620fg0) {
        this.b = nowPlayingState;
        this.c = c4620fg0;
        PlayerFragment.I.subscribe(new k(), this.a);
        PlayerFragment.M.subscribe(new n(), this.a);
        PlayerFragment.N.subscribe(new o(), this.a);
        VisExportDialog.Y.subscribe(new p(), this.a);
        VisExportDialog.Z.subscribe(new q(), this.a);
        VisExportDialog.a0.subscribe(new r(), this.a);
        VisExportDialog.b0.subscribe(new s(), this.a);
        DirectoryPickerDialog.F.subscribe(new t(), this.a);
        VisExportDialog.d0.subscribe(new u(), this.a);
        MainActivity.R0.subscribe(new a(nowPlayingState), this.a);
        MediaPlaybackService.s0.subscribe(new b(nowPlayingState), this.a);
        VisualizerViewCore.P.subscribe(new c(visualizerController), this.a);
        VisualizerViewCore.Q.subscribe(new d(), this.a);
        V9.c.b(new e(), this.a);
        MediaPlaybackService.t0.subscribe(new f(), this.a);
        VisualizerViewCore.N.subscribe(new g(), this.a);
        VisualizerViewCore.R.subscribe(new h(), this.a);
        MediaPlaybackService.B0.subscribe(new i(nowPlayingState), this.a);
        V9.e.subscribe(new j(), this.a);
        V9.g.subscribe(new l(), this.a);
    }

    public static long Z() {
        return W;
    }

    public static long a0() {
        return V;
    }

    public static boolean b0() {
        return T;
    }

    public static void g0(int i2, Context context, String str, Uri uri, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 24) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uri, str3);
            PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 67108864);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            AbstractC1401Ko0.d dVar = new AbstractC1401Ko0.d(context);
            dVar.i(str2).h(str).n(RDrawable.ic_save5).g(activity).l(true).e(true);
            notificationManager.notify(i2, dVar.b());
        } catch (Exception unused) {
        }
    }

    public final String U(int i2, int i3, int i4, File file, OutputStream outputStream) throws IOException {
        File fileCreateTempFile;
        this.C.a();
        String str = null;
        X(null);
        AbstractC0441Bk1.c("initialize VideoSequenceEncoder");
        this.H = new VideoRecorder();
        if (file != null || outputStream == null) {
            fileCreateTempFile = file;
        } else {
            try {
                fileCreateTempFile = File.createTempFile("aveeexport", null);
            } catch (IOException unused) {
                fileCreateTempFile = file;
            }
        }
        if (fileCreateTempFile != null) {
            String strL = this.H.l(fileCreateTempFile, outputStream, this.l, i2, i3, this.n, this.o, this.p, this.q, i4, this.r, this.s, this.t);
            if (strL != null) {
                this.C.a = true;
                if (this.l > 40) {
                    str = "Failed to initialize encoder: " + strL + " Try lower value for Fps?";
                } else {
                    str = "Failed to initialize encoder: " + strL;
                }
            }
        } else {
            this.C.a = true;
            str = "Failed to create file";
        }
        if (str != null) {
            AbstractC0441Bk1.c(str);
        }
        return str;
    }

    public File V(String str, String str2, String str3) {
        return W(str, str2, str3, 0);
    }

    public File W(String str, String str2, String str3, int i2) {
        File file = new File(str, AbstractC0934Gb1.n(str2 + " " + i2 + str3));
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.isDirectory()) {
            parentFile.mkdirs();
        }
        return (!file.exists() || i2 >= 1000) ? file : W(str, str2, str3, i2 + 1);
    }

    public void X(C7378pX0 c7378pX0) {
        if (this.H != null) {
            this.H.e(c7378pX0);
            this.H.m();
            this.H = null;
        }
    }

    public final String Y(String str) {
        File filesDir;
        try {
            filesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        } catch (Exception unused) {
            filesDir = null;
        }
        if (filesDir == null) {
            try {
                filesDir = com.daaw.avee.a.i().getFilesDir();
            } catch (Exception unused2) {
            }
        }
        if (filesDir == null) {
            return str;
        }
        try {
            return filesDir.getCanonicalPath();
        } catch (Exception unused3) {
            return str;
        }
    }

    public final long c0(long j2, boolean z) {
        com.daaw.avee.comp.playback.PlaybackCommands.i.a(Long.valueOf(Math.max(0L, j2 - 300000) / 1000));
        com.daaw.avee.comp.playback.PlaybackCommands.f.a(1);
        return 300L;
    }

    public void e0() {
        VisualizerViewCore visualizerViewCore = (VisualizerViewCore) this.e.get();
        if (visualizerViewCore != null) {
            visualizerViewCore.m();
        }
    }

    public final void f0(int i2) {
        this.J = i2;
        this.K = this.J - this.y;
        int i3 = this.l;
        V = VideoRecorder.c(this.K, i3);
        U = Math.max(0L, VideoRecorder.c(this.J, i3));
    }

    public void h0(VisExportDialog.d dVar, File file, OutputStream outputStream, long j2, long j3, long j4) {
        Context contextI;
        if (T) {
            return;
        }
        this.O.g();
        this.c.g(true);
        System.gc();
        k0(dVar.c, this.d);
        long jMax = Math.max(Math.min(j2, j3), 0L);
        long jMin = Math.min(Math.max(jMax, j3), j4 - 50);
        this.l = Math.max(dVar.c.e, 1);
        this.m = 1000000 / ((long) this.l);
        this.n = dVar.c.f;
        this.k = dVar.l;
        this.o = dVar.h;
        this.p = dVar.c.h;
        this.q = dVar.c.g;
        HG.a aVarF = dVar.f(dVar.e);
        this.r = aVarF.b();
        this.s = aVarF.a();
        this.t = dVar.c.i;
        boolean z = dVar.m;
        int iMin = Math.min(8192, Math.max(16, dVar.c.c));
        int iMin2 = Math.min(8192, Math.max(16, dVar.c.d));
        if (this.k) {
            iMin = VideoRecorder.i(iMin);
            iMin2 = VideoRecorder.h(iMin2);
        }
        this.u = new C7349pQ();
        this.u.d = false;
        this.u.c = (int) (this.m / 1000);
        this.u.a = iMin;
        this.u.b = iMin2;
        AppSettings appSettingsE = AppSettings.e();
        this.v.a = this.q;
        this.v.e = appSettingsE.h(AppSettings.A);
        this.v.g = -1L;
        this.v.b = appSettingsE.k(AppSettings.W);
        long j5 = jMax * 1000;
        this.y = (int) (j5 / this.m);
        this.z = (int) ((jMin * 1000) / this.m);
        this.z = Math.max(this.y + 1, this.z);
        W = ((long) (this.z - this.y)) * this.m;
        f0(this.y - 60);
        this.L = 0;
        this.A = 0;
        this.w = file;
        this.x = outputStream;
        if (this.w == null && this.x == null && (contextI = com.daaw.avee.a.i()) != null) {
            AbstractC5075hI.a.invoke(contextI.getResources().getString(RString2.vis_export_failed_create_file));
        }
        if (this.w == null && this.x == null) {
            VisExportDialog.f fVar = new VisExportDialog.f();
            fVar.a = false;
            VisExportDialog.K(fVar);
            return;
        }
        VisExportDialog.f fVar2 = new VisExportDialog.f();
        fVar2.a = true;
        fVar2.c = 0;
        fVar2.d = 100;
        VisExportDialog.K(fVar2);
        com.daaw.avee.comp.playback.PlaybackCommands.f.a(1);
        com.daaw.avee.comp.playback.PlaybackCommands.i.a(0L);
        c0(j5, true);
        AppSettings.e().c0(AppSettings.K, 1);
        T = true;
        Q.invoke(Boolean.valueOf(T), Long.valueOf(j4), Boolean.valueOf(z));
        e0();
    }

    public void i0(Fragment fragment, VisExportDialog.d dVar, long j2, long j3, long j4) {
        String str = dVar.f;
        if (str == null || str.length() < 1) {
            dVar.f = "/";
        }
        String str2 = dVar.g;
        if (str2 == null || str2.length() < 1) {
            dVar.g = "exported";
        }
        String strL = AbstractC0934Gb1.l(dVar.g);
        this.D = dVar;
        this.E = j2;
        this.F = j3;
        this.G = j4;
        File fileV = V(dVar.f, strL, VideoRecorder.j());
        try {
            fileV.createNewFile();
        } catch (IOException unused) {
        }
        if (fileV.canWrite()) {
            h0(dVar, fileV, null, j2, j3, j4);
            return;
        }
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(VideoRecorder.k());
        intent.putExtra("android.intent.extra.TITLE", strL);
        fragment.startActivityForResult(intent, 54);
    }

    public final void j0(boolean z, C7378pX0 c7378pX0, boolean z2) {
        if (z2 || T) {
            this.c.g(false);
            this.B = false;
            T = false;
            Q.invoke(Boolean.valueOf(T), 0L, Boolean.FALSE);
            int i2 = 0;
            while (!this.B && i2 < 50) {
                i2++;
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
            if (!this.B) {
                AbstractC0441Bk1.c("glThreadSignalDoneExporting timed out");
            }
            this.M = null;
            this.b.p0(false);
            com.daaw.avee.comp.playback.PlaybackCommands.f.a(2);
            VisExportDialog.f fVar = new VisExportDialog.f();
            fVar.a = false;
            VisExportDialog.K(fVar);
            Context contextH = com.daaw.avee.a.h();
            if (contextH != null) {
                if (this.w != null) {
                    AbstractC0441Bk1.a("notify file: " + Uri.fromFile(this.w));
                    AbstractC0934Gb1.r(contextH, this.w.getAbsolutePath());
                }
                if (z) {
                    if (this.w != null) {
                        Uri uriFromFile = Uri.fromFile(this.w);
                        g0(3, contextH, "Exported visualizer", uriFromFile, AbstractC0934Gb1.g(uriFromFile.getPath()), "video/mp4");
                    }
                    String strE = c7378pX0 != null ? c7378pX0.e() : "";
                    if (strE == null || strE.length() <= 0) {
                        AbstractC5075hI.a.invoke(contextH.getResources().getString(RString2.vis_export_finished));
                    } else {
                        Activity activityJ = com.daaw.avee.a.j();
                        if (activityJ != null && !activityJ.isFinishing()) {
                            AlertDialog.Builder builder = new AlertDialog.Builder(activityJ);
                            builder.setMessage(strE);
                            builder.setTitle(RString2.vis_export_errors_title);
                            builder.setPositiveButton(RString2.dialog_ok, new m());
                            AlertDialog alertDialogCreate = builder.create();
                            alertDialogCreate.show();
                            TextView textView = (TextView) alertDialogCreate.findViewById(R.id.message);
                            if (textView != null) {
                                textView.setTextSize(2, 14.0f);
                            }
                        }
                    }
                } else {
                    AbstractC5075hI.a.invoke(contextH.getResources().getString(RString2.vis_export_canceled));
                }
            }
            this.u = null;
            this.w = null;
            e0();
            if (z) {
                if (c7378pX0 == null || !c7378pX0.f()) {
                    S.invoke(Boolean.valueOf(this.N));
                }
            }
        }
    }

    public final void k0(VisExportDialog.e eVar, VisExportDialog.e[] eVarArr) {
        Object[] objArr = {Integer.valueOf(this.q), Integer.valueOf(this.t), Integer.valueOf(Build.VERSION.SDK_INT), 124};
        if (((Boolean) P.invoke(objArr, Boolean.FALSE)).booleanValue() && objArr[2].equals(objArr[3])) {
            return;
        }
        eVar.c(VisExportDialog.e.d(eVarArr));
    }

    public void d0() {
    }

    public final void T(long j2) {
    }

    /* JADX INFO: renamed from: com.daaw.Sf1$m */
    public class m implements DialogInterface.OnClickListener {
        public m() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }
}
