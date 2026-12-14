package com.daaw.avee.comp.playback;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.SurfaceHolder;
import com.daaw.SingleEventAction0;
import com.daaw.SingleEventAction1;
import com.daaw.SingleEventAction4;
import com.daaw.SingleEventFunc0;
import com.daaw.SingleEventFunc2;
import com.daaw.avee.comp.playback.AudioSampleBuffer;
import com.daaw.avee.comp.playback.AudioEffectsController;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class PlaybackCommands {
    public static List a = new LinkedList();
    public static SingleEventAction0 b = new SingleEventAction0().subscribe(new k(), a);
    public static SingleEventAction0 c = new SingleEventAction0().subscribe(new q(), a);
    public static SingleEventFunc2 d = new SingleEventFunc2().subscribe(new r(), a);
    public static SingleEventAction4 e = new SingleEventAction4().subscribe(new s(), a);
    public static SingleEventAction1 f = new SingleEventAction1().subscribe(new t(), a);
    public static SingleEventAction0 g = new SingleEventAction0().subscribe(new u(), a);
    public static SingleEventAction1 h = new SingleEventAction1().subscribe(new v(), a);
    public static SingleEventAction1 i = new SingleEventAction1().subscribe(new w(), a);
    public static SingleEventAction1 j = new SingleEventAction1().subscribe(new x(), a);
    public static SingleEventAction1 k = new SingleEventAction1().subscribe(new a(), a);
    public static SingleEventAction1 l = new SingleEventAction1().subscribe(new b(), a);
    public static SingleEventAction1 m = new SingleEventAction1().subscribe(new C0154c(), a);
    public static SingleEventAction1 n = new SingleEventAction1().subscribe(new d(), a);
    public static SingleEventFunc0 o = new SingleEventFunc0().subscribe(new e(), a);
    public static SingleEventFunc0 p = new SingleEventFunc0().subscribe(new f(), a);
    public static SingleEventAction1 q = new SingleEventAction1().subscribe(new g(), a);
    public static SingleEventAction0 r = new SingleEventAction0().subscribe(new h(), a);
    public static SingleEventAction1 s = new SingleEventAction1().subscribe(new i(), a);
    public static SingleEventAction1 t = new SingleEventAction1().subscribe(new j(), a);
    public static SingleEventAction0 u = new SingleEventAction0().subscribe(new l(), a);
    public static SingleEventAction1 v = new SingleEventAction1().subscribe(new m(), a);
    public static SingleEventAction0 w = new SingleEventAction0().subscribe(new n(), a);
    public static SingleEventFunc0 x = new SingleEventFunc0().subscribe(new o(), a);
    public static SingleEventAction1 y = new SingleEventAction1().subscribe(new p(), a);

    public class a implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num) {
            c.d("VIDEO_SCALING_MODE_ACTION", num.intValue());
        }
    }

    public class b implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(SurfaceHolder surfaceHolder) {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            if (mediaPlaybackServiceD != null) {
                mediaPlaybackServiceD.H0(surfaceHolder);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.avee.comp.playback.c$c, reason: collision with other inner class name */
    public class C0154c implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Float f) {
            c.c("VOLUME_PERCENTAGE_ACTION", f.floatValue());
        }
    }

    public class d implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num) {
            c.d("VOLUME_ACTION", num.intValue());
        }
    }

    public class e implements SingleEventFunc0.Listener {
        @Override // com.daaw.C9101vg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float invoke() {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            return mediaPlaybackServiceD != null ? Float.valueOf(mediaPlaybackServiceD.L()) : Float.valueOf(0.0f);
        }
    }

    public class f implements SingleEventFunc0.Listener {
        @Override // com.daaw.C9101vg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke() {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            if (mediaPlaybackServiceD != null) {
                return Integer.valueOf(mediaPlaybackServiceD.J());
            }
            return 0;
        }
    }

    public class g implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Boolean bool) {
            c.f("SET_MUTE_ACTION", bool.booleanValue());
        }
    }

    public class h implements SingleEventAction0.Listener {
        @Override // com.daaw.C7978rg1.a
        public void invoke() {
            c.b("TOGGLE_MUTE_ACTION");
        }
    }

    public class i implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Float f) {
            c.c("VOLUME_STEREO_BALANCE_ACTION", f.floatValue());
        }
    }

    public class j implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Float f) {
            c.c("CROSS_FADE_VALUE_ACTION", f.floatValue());
        }
    }

    public class k implements SingleEventAction0.Listener {
        @Override // com.daaw.C7978rg1.a
        public void invoke() {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            if (mediaPlaybackServiceD != null) {
                mediaPlaybackServiceD.s0();
            }
        }
    }

    public class l implements SingleEventAction0.Listener {
        @Override // com.daaw.C7978rg1.a
        public void invoke() {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            if (mediaPlaybackServiceD != null) {
                mediaPlaybackServiceD.q0();
            }
        }
    }

    public class m implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num) {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            if (mediaPlaybackServiceD != null) {
                mediaPlaybackServiceD.w0(num.intValue());
            }
        }
    }

    public class n implements SingleEventAction0.Listener {
        @Override // com.daaw.C7978rg1.a
        public void invoke() {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            if (mediaPlaybackServiceD != null) {
                mediaPlaybackServiceD.o0();
            }
        }
    }

    public class o implements SingleEventFunc0.Listener {
        @Override // com.daaw.C9101vg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b.C0153b invoke() {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            if (mediaPlaybackServiceD != null) {
                return mediaPlaybackServiceD.C();
            }
            return null;
        }
    }

    public class p implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(b.c cVar) {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            if (mediaPlaybackServiceD != null) {
                mediaPlaybackServiceD.z0(cVar);
            }
        }
    }

    public class q implements SingleEventAction0.Listener {
        @Override // com.daaw.C7978rg1.a
        public void invoke() {
            c.b("EXIT_ACTION");
        }
    }

    public class r implements SingleEventFunc2.Listener {
        @Override // com.daaw.C9659xg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.daaw.avee.comp.playback.AudioSampleBuffer invoke(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, a.g gVar) {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            if (mediaPlaybackServiceD != null) {
                return mediaPlaybackServiceD.I(aVar, gVar);
            }
            return null;
        }
    }

    public class s implements SingleEventAction4.Listener {
        @Override // com.daaw.C8815ug1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(String str, Boolean bool, Long l, Long l2) {
            Intent intent = new Intent("PLAY_DATA_SOURCE_ACTION");
            intent.putExtra("EXTRA_ARG_1", str);
            intent.putExtra("EXTRA_ARG_2", bool);
            intent.putExtra("EXTRA_ARG_3", l);
            intent.putExtra("EXTRA_ARG_4", l2 == null ? 0L : l2.longValue());
            c.a(intent);
        }
    }

    public class t implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                c.b("PLAY_ACTION");
                return;
            }
            if (iIntValue == 2) {
                c.b("PAUSE_ACTION");
            } else if (iIntValue == 3) {
                c.b("STOP_ACTION");
            } else {
                if (iIntValue != 4) {
                    return;
                }
                c.b("TOGGLE_PAUSE_ACTION");
            }
        }
    }

    public class u implements SingleEventAction0.Listener {
        @Override // com.daaw.C7978rg1.a
        public void invoke() {
        }
    }

    public class v implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Boolean bool) {
            MediaPlaybackService mediaPlaybackServiceD = MediaPlaybackService.D();
            if (!bool.booleanValue()) {
                c.b("TIMEOUT_DISABLE_ACTION");
            } else if (mediaPlaybackServiceD != null) {
                mediaPlaybackServiceD.E0(true);
            }
        }
    }

    public class w implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Long l) {
            c.e("SEEK_ACTION", l.longValue());
        }
    }

    public class x implements SingleEventAction1.Listener {
        @Override // com.daaw.C8257sg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num) {
            c.d("REPEAT_MODE_ACTION", num.intValue());
        }
    }

    public static void a(Intent intent) {
        Context contextK = com.daaw.avee.a.k();
        if (contextK == null) {
            return;
        }
        intent.setComponent(new ComponentName(contextK, (Class<?>) MediaPlaybackService.class));
        g(contextK, intent);
    }

    public static void b(String str) {
        Context contextK = com.daaw.avee.a.k();
        if (contextK == null) {
            return;
        }
        ComponentName componentName = new ComponentName(contextK, (Class<?>) MediaPlaybackService.class);
        Intent intent = new Intent(str);
        intent.setComponent(componentName);
        g(contextK, intent);
    }

    public static void c(String str, float f2) {
        Context contextK = com.daaw.avee.a.k();
        if (contextK == null) {
            return;
        }
        ComponentName componentName = new ComponentName(contextK, (Class<?>) MediaPlaybackService.class);
        Intent intent = new Intent(str);
        intent.putExtra("EXTRA_ARG_1", f2);
        intent.setComponent(componentName);
        g(contextK, intent);
    }

    public static void d(String str, int i2) {
        Context contextK = com.daaw.avee.a.k();
        if (contextK == null) {
            return;
        }
        ComponentName componentName = new ComponentName(contextK, (Class<?>) MediaPlaybackService.class);
        Intent intent = new Intent(str);
        intent.putExtra("EXTRA_ARG_1", i2);
        intent.setComponent(componentName);
        g(contextK, intent);
    }

    public static void e(String str, long j2) {
        Context contextK = com.daaw.avee.a.k();
        if (contextK == null) {
            return;
        }
        ComponentName componentName = new ComponentName(contextK, (Class<?>) MediaPlaybackService.class);
        Intent intent = new Intent(str);
        intent.putExtra("EXTRA_ARG_1", j2);
        intent.setComponent(componentName);
        g(contextK, intent);
    }

    public static void f(String str, boolean z) {
        Context contextK = com.daaw.avee.a.k();
        if (contextK == null) {
            return;
        }
        ComponentName componentName = new ComponentName(contextK, (Class<?>) MediaPlaybackService.class);
        Intent intent = new Intent(str);
        intent.putExtra("EXTRA_ARG_1", z);
        intent.setComponent(componentName);
        g(contextK, intent);
    }

    public static void g(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }
}
