package com.daaw;

import android.R;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.daaw.TrackCollection;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.daaw.oi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class PlaybackUiController {
    public static EventFunc0 F = new EventFunc0();
    public static EventFunc0 G = new EventFunc0();
    public static EventFunc0 H = new EventFunc0();
    public static EventAction0 I = new EventAction0();
    public static EventAction0 J = new EventAction0();
    public static EventAction0 K = new EventAction0();
    public static EventFunc0 L = new EventFunc0();
    public static EventFunc0 M = new EventFunc0();
    public static EventFunc0 N = new EventFunc0();
    public static EventAction1 O = new EventAction1();
    public static EventFunc0 P = new EventFunc0();
    public static EventFunc0 Q = new EventFunc0();
    public static EventFunc0 R = new EventFunc0();
    public static EventFunc0 S = new EventFunc0();
    public static EventAction2 T = new EventAction2();
    public static EventAction2 U = new EventAction2();
    public static EventAction2 V = new EventAction2();
    public static EventFunc0 W = new EventFunc0();
    public static EventAction1 X = new EventAction1();
    public static EventAction0 Y = new EventAction0();
    public static EventAction0 Z = new EventAction0();
    public static EventFunc0 a0 = new EventFunc0();
    public static EventFunc0 b0 = new EventFunc0();
    public static EventAction1 c0 = new EventAction1();
    public static EventFunc0 d0 = new EventFunc0();
    public static EventAction1 e0 = new EventAction1();
    public static EventFunc0 f0 = new EventFunc0();
    public static EventAction1 g0 = new EventAction1();
    public static EventAction0 h0 = new EventAction0();
    public static EventFunc0 i0 = new EventFunc0();
    public static EventAction0 j0 = new EventAction0();
    public static EventAction0 k0 = new EventAction0();
    public static final Object l0 = new Object();
    public static PlaybackUiController m0 = null;
    public RotateAnimation A;
    public RotateAnimation B;
    public final Handler a;
    public ImageButton d;
    public ImageButton e;
    public ImageButton f;
    public ImageView g;
    public TextView h;
    public TextView i;
    public SeekBar j;
    public TextView k;
    public TextView l;
    public TextView m;
    public ImageView n;
    public ImageButton o;
    public ImageButton p;
    public SeekBar q;
    public TextView r;
    public long u;
    public float w;
    public View x;
    public View y;
    public View z;
    public WeakReference b = new WeakReference(null);
    public WeakReference c = new WeakReference(null);
    public long s = 1000;
    public long t = -1;
    public int v = -1;
    public Runnable C = new a();
    public Runnable D = new b();
    public SeekBar.OnSeekBarChangeListener E = new c();

    /* JADX INFO: renamed from: com.daaw.oi0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PlaybackUiController.this.x.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: com.daaw.oi0$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PlaybackUiController.this.z != null) {
                PlaybackUiController.this.z.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.oi0$c */
    public class c implements SeekBar.OnSeekBarChangeListener {
        public c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                PlaybackUiController playbackUiController = PlaybackUiController.this;
                playbackUiController.t = (playbackUiController.s * ((long) i)) / 1000;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - PlaybackUiController.this.u > 250) {
                    PlaybackUiController.this.u = jElapsedRealtime;
                    PlaybackUiController.O.invoke(Long.valueOf(PlaybackUiController.this.t));
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            PlaybackUiController.this.u = 0L;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            PlaybackUiController.O.invoke(Long.valueOf(PlaybackUiController.this.t));
            PlaybackUiController.this.t = -1L;
        }
    }

    /* JADX INFO: renamed from: com.daaw.oi0$d */
    public class d implements Handler.Callback {
        public d() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            PlaybackUiController.this.A(PlaybackUiController.this.B());
            return false;
        }
    }

    /* JADX INFO: renamed from: com.daaw.oi0$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
            StatusBarUtils.k((C2949Zf1) PlaybackUiController.this.b.get());
            PlaybackUiController.this.b = new WeakReference(new C2949Zf1(layoutInflaterFrom, view));
        }
    }

    /* JADX INFO: renamed from: com.daaw.oi0$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StatusBarUtils.k((C8088s31) PlaybackUiController.this.c.get());
            PlaybackUiController.this.c = new WeakReference(new C8088s31(view));
        }
    }

    /* JADX INFO: renamed from: com.daaw.oi0$g */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackUiController.K.invoke();
        }
    }

    /* JADX INFO: renamed from: com.daaw.oi0$h */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackUiController.K.invoke();
        }
    }

    public PlaybackUiController() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.A = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.A.setDuration(6000L);
        this.A.setRepeatCount(-1);
        RotateAnimation rotateAnimation2 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.B = rotateAnimation2;
        rotateAnimation2.setInterpolator(new LinearInterpolator());
        this.B.setDuration(6000L);
        this.B.setRepeatCount(-1);
        this.a = new Handler(new d());
    }

    public static PlaybackUiController getInstance() {
        PlaybackUiController playbackUiController;
        PlaybackUiController playbackUiController2 = m0;
        if (playbackUiController2 != null) {
            return playbackUiController2;
        }
        synchronized (l0) {
            try {
                if (m0 == null) {
                    m0 = new PlaybackUiController();
                }
                playbackUiController = m0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return playbackUiController;
    }

    public final void A(long j) {
        Message messageObtainMessage = this.a.obtainMessage(1);
        this.a.removeMessages(1);
        this.a.sendMessageDelayed(messageObtainMessage, j);
    }

    public final long B() {
        long jLongValue = ((Long) L.invoke(-1L)).longValue();
        EventFunc0 eventFunc0 = N;
        Boolean bool = Boolean.FALSE;
        ObjectPair objectPair = (ObjectPair) eventFunc0.invoke(new ObjectPair(bool, bool));
        if (jLongValue < 0) {
            return 500L;
        }
        try {
            long j = this.t;
            if (j >= 0) {
                jLongValue = j;
            }
            if (jLongValue < 0 || this.s < 0) {
                this.h.setText("--:--");
                this.j.setProgress(1000);
                SeekBar seekBar = this.q;
                if (seekBar != null) {
                    seekBar.setProgress(1000);
                }
            } else {
                this.h.setText(AbstractC0405Bb1.o((int) (jLongValue / 1000)));
                int i = (int) ((jLongValue * 1000) / this.s);
                this.j.setProgress(i);
                SeekBar seekBar2 = this.q;
                if (seekBar2 != null) {
                    seekBar2.setProgress(i);
                }
                int i2 = 0;
                if (!((Boolean) objectPair.first).booleanValue()) {
                    int visibility = this.h.getVisibility();
                    TextView textView = this.h;
                    if (visibility != 4) {
                        i2 = 4;
                    }
                    textView.setVisibility(i2);
                    return 500L;
                }
                this.h.setVisibility(0);
            }
            long j2 = 1000 - (jLongValue % 1000);
            int width = this.j.getWidth();
            if (width == 0) {
                width = 320;
            }
            long j3 = this.s / ((long) width);
            if (j3 > j2) {
                return j2;
            }
            if (j3 < 20) {
                return 20L;
            }
            return j3;
        } catch (Exception unused) {
            return 500L;
        }
    }

    public final void C(boolean z, boolean z2) {
        int iN = StatusBarUtils.n(this.e, RAttr2.mediaControlsFG);
        if (z) {
            int iN2 = StatusBarUtils.n(this.e, RAttr2.mediaControlsHighLight);
            this.e.setImageResource(RDrawable.ic_mute_s);
            this.e.setColorFilter(iN2);
            ImageButton imageButton = this.p;
            if (imageButton != null) {
                imageButton.setImageResource(RDrawable.ic_mute_s);
                this.p.setColorFilter(iN2);
                return;
            }
            return;
        }
        if (z2) {
            this.e.setImageResource(RDrawable.ic_speaker_asterisk_s);
            this.e.setColorFilter(iN);
            ImageButton imageButton2 = this.p;
            if (imageButton2 != null) {
                imageButton2.setImageResource(RDrawable.ic_speaker_asterisk_s);
                this.p.setColorFilter(iN);
                return;
            }
            return;
        }
        this.e.setImageResource(RDrawable.ic_speaker_s);
        this.e.setColorFilter(iN);
        ImageButton imageButton3 = this.p;
        if (imageButton3 != null) {
            imageButton3.setImageResource(RDrawable.ic_speaker_s);
            this.p.setColorFilter(iN);
        }
    }

    public final void D(boolean z, boolean z2) {
        if (!z2) {
            ImageView imageView = this.g;
            if (imageView != null && this.d != null) {
                imageView.clearAnimation();
                this.g.setVisibility(4);
                this.d.setImageResource(RDrawable.ic_ctrl_play_s);
            }
            ImageView imageView2 = this.n;
            if (imageView2 == null || this.o == null) {
                return;
            }
            imageView2.clearAnimation();
            this.n.setVisibility(4);
            this.o.setImageResource(RDrawable.ic_ctrl_play_s);
            return;
        }
        ImageView imageView3 = this.g;
        if (imageView3 != null && this.d != null) {
            if (!z) {
                imageView3.clearAnimation();
            } else if (imageView3.getAnimation() == null || !this.g.getAnimation().hasStarted()) {
                this.g.startAnimation(this.A);
            }
            this.g.setVisibility(0);
            this.d.setImageResource(RDrawable.ic_ctrl_pause_s);
        }
        ImageView imageView4 = this.n;
        if (imageView4 == null || this.o == null) {
            return;
        }
        if (!z) {
            imageView4.clearAnimation();
        } else if (imageView4.getAnimation() == null || !this.n.getAnimation().hasStarted()) {
            this.n.startAnimation(this.B);
        }
        this.n.setVisibility(0);
        this.o.setImageResource(RDrawable.ic_ctrl_pause_vs);
    }

    public final void E() {
        ImageView imageView = this.g;
        if (imageView != null && imageView.getAnimation() != null && this.g.getAnimation().hasStarted()) {
            this.g.clearAnimation();
            this.g.startAnimation(this.A);
        }
        ImageView imageView2 = this.n;
        if (imageView2 == null || imageView2.getAnimation() == null || !this.n.getAnimation().hasStarted()) {
            return;
        }
        this.n.clearAnimation();
        this.n.startAnimation(this.B);
    }

    public void F(boolean z, boolean z2) {
        if (r()) {
            D(z, z2);
        }
    }

    public void G(TrackCollection.TrackInfo bVar, PlaybackPosition playbackPosition) {
        if (r()) {
            long j = playbackPosition.positionMs;
            this.s = j;
            this.i.setText(AbstractC0405Bb1.o((int) (j / 1000)));
            this.k.setText(bVar.e);
            this.k.setSelected(true);
            this.k.setEllipsize(TextUtils.TruncateAt.END);
            this.k.setClickable(false);
            this.k.setLongClickable(false);
            TextView textView = this.r;
            if (textView != null) {
                textView.setText(bVar.e);
                this.r.setSelected(true);
                this.r.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                this.r.setMovementMethod(new C1600Mm0());
                this.r.setClickable(false);
                this.r.setLongClickable(false);
            }
            TextView textView2 = this.l;
            if (textView2 != null) {
                textView2.setText("");
            }
            TextView textView3 = this.m;
            if (textView3 != null) {
                textView3.setText(bVar.i() ? bVar.h : "");
            }
            A(100L);
            E();
        }
    }

    public void H(int i) {
        C8088s31 c8088s31 = (C8088s31) this.c.get();
        if (c8088s31 == null || !c8088s31.isShowing()) {
            return;
        }
        c8088s31.d(i);
    }

    public void p(int i) {
        if (r()) {
            if (i == 1 && this.z == null) {
                i = 2;
            }
            if (this.v != i) {
                C2949Zf1 c2949Zf1 = (C2949Zf1) this.b.get();
                if (c2949Zf1 != null) {
                    StatusBarUtils.k(c2949Zf1);
                    this.b.clear();
                }
                C8088s31 c8088s31 = (C8088s31) this.c.get();
                if (c8088s31 != null) {
                    StatusBarUtils.k(c8088s31);
                    this.c.clear();
                }
            }
            this.v = i;
            View view = this.x;
            int integer = view.getResources().getInteger(R.integer.config_shortAnimTime);
            float dimension = this.y.getResources().getDimension(RDimen3.player_controls_height);
            if (i == 0) {
                this.y.animate().cancel();
                long j = integer;
                this.y.animate().translationY(dimension).alpha(0.0f).setDuration(j);
                view.animate().cancel();
                view.animate().withEndAction(this.C).translationY(dimension).alpha(0.0f).setDuration(j);
                View view2 = this.z;
                if (view2 != null) {
                    view2.animate().cancel();
                    this.z.animate().withEndAction(this.D).translationY(this.w).alpha(0.0f).setDuration(j);
                    return;
                }
                return;
            }
            if (i == 1) {
                long j2 = integer;
                this.y.animate().translationY(dimension - this.w).alpha(1.0f).setDuration(j2);
                view.animate().cancel();
                view.animate().withEndAction(this.C);
                view.animate().translationY(dimension).alpha(0.0f).setDuration(j2);
                View view3 = this.z;
                if (view3 != null) {
                    view3.animate().cancel();
                    this.z.animate().withEndAction(null);
                    this.z.setVisibility(0);
                    this.z.animate().translationY(0.0f).alpha(1.0f).setDuration(j2);
                    return;
                }
                return;
            }
            if (i == 2) {
                long j3 = integer;
                this.y.animate().translationY(0.0f).alpha(1.0f).setDuration(j3);
                view.animate().cancel();
                view.setVisibility(0);
                view.animate().withEndAction(null);
                view.animate().translationY(0.0f).alpha(1.0f).setDuration(j3);
                View view4 = this.z;
                if (view4 != null) {
                    view4.animate().cancel();
                    this.z.animate().withEndAction(this.D);
                    this.z.animate().translationY(-this.w).alpha(0.0f).setDuration(j3);
                }
            }
        }
    }

    public final boolean r() {
        return this.y != null;
    }

    public void s(boolean z) {
        if (r()) {
            z(((Boolean) F.invoke(Boolean.FALSE)).booleanValue(), z);
        }
    }

    public void t(View view, View view2, View view3) {
        e eVar = new e();
        f fVar = new f();
        this.w = view.getResources().getDimension(RDimen3.design_height_0);
        this.x = view;
        this.y = view3;
        if (view.getResources().getConfiguration().orientation == 2) {
            this.z = null;
            view2.setVisibility(8);
        } else {
            this.z = view2;
        }
        View view4 = this.x;
        StatusBarUtils.i(view4, view4.getParent());
        this.h = (TextView) view.findViewById(RId2.txtSongCurrentTime);
        this.i = (TextView) view.findViewById(RId2.txtSongDuration);
        this.j = (SeekBar) view.findViewById(RId2.seekBarSongProgress);
        this.k = (TextView) view.findViewById(RId2.txtSongTitle);
        this.j.setOnSeekBarChangeListener(this.E);
        view.findViewById(RId2.btnPrev).setOnClickListener(new View.OnClickListener() { // from class: com.daaw.mi0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                PlaybackUiController.I.invoke();
            }
        });
        view.findViewById(RId2.btnNext).setOnClickListener(new View.OnClickListener() { // from class: com.daaw.ni0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                PlaybackUiController.J.invoke();
            }
        });
        ImageButton imageButton = (ImageButton) view.findViewById(RId2.btnPause);
        this.d = imageButton;
        if (imageButton != null) {
            imageButton.setOnClickListener(new g());
        }
        this.g = (ImageView) view.findViewById(RId2.viewOverlayPause);
        ImageButton imageButton2 = (ImageButton) view.findViewById(RId2.btnVolume);
        this.e = imageButton2;
        imageButton2.setOnClickListener(eVar);
        ImageButton imageButton3 = (ImageButton) view.findViewById(RId2.btnMediaControlsOverflow);
        this.f = imageButton3;
        imageButton3.setOnClickListener(fVar);
        this.l = (TextView) view.findViewById(RId2.txtSongDetailInfo);
        this.m = (TextView) view.findViewById(RId2.txtSongDetailInfo0);
        View view5 = this.z;
        if (view5 != null) {
            this.q = (SeekBar) view5.findViewById(RId2.seekBarSongProgress);
            this.r = (TextView) this.z.findViewById(RId2.txtSongTitle);
            this.q.setOnSeekBarChangeListener(this.E);
            ImageButton imageButton4 = (ImageButton) this.z.findViewById(RId2.btnVolume);
            this.p = imageButton4;
            imageButton4.setOnClickListener(eVar);
            ((ImageButton) this.z.findViewById(RId2.btnMediaControlsOverflow)).setOnClickListener(fVar);
        }
        View view6 = this.z;
        if (view6 == null) {
            view6 = this.x;
        }
        ImageButton imageButton5 = (ImageButton) view6.findViewById(RId2.btnPauseS);
        this.o = imageButton5;
        if (imageButton5 != null) {
            imageButton5.setOnClickListener(new h());
        }
        this.n = (ImageView) view6.findViewById(RId2.viewOverlayPauseS);
        int iIntValue = ((Integer) H.invoke(2)).intValue();
        this.v = -1;
        p(iIntValue);
        EventFunc0 eventFunc0 = N;
        Boolean bool = Boolean.FALSE;
        ObjectPair objectPair = (ObjectPair) eventFunc0.invoke(new ObjectPair(bool, bool));
        F(((Boolean) objectPair.first).booleanValue(), ((Boolean) objectPair.second).booleanValue());
        ObjectPair objectPair2 = (ObjectPair) M.invoke(new ObjectPair(TrackCollection.h, PlaybackPosition.c));
        G((TrackCollection.TrackInfo) objectPair2.first, (PlaybackPosition) objectPair2.second);
        z(((Boolean) F.invoke(bool)).booleanValue(), ((Boolean) G.invoke(bool)).booleanValue());
        A(100L);
    }

    public void u(boolean z) {
        C2949Zf1 c2949Zf1 = (C2949Zf1) this.b.get();
        if (c2949Zf1 == null || !c2949Zf1.isShowing()) {
            return;
        }
        c2949Zf1.j(z);
    }

    public void v(int i) {
        C8088s31 c8088s31 = (C8088s31) this.c.get();
        if (c8088s31 == null || !c8088s31.isShowing()) {
            return;
        }
        c8088s31.a(i);
    }

    public void w(int i) {
        C8088s31 c8088s31 = (C8088s31) this.c.get();
        if (c8088s31 == null || !c8088s31.isShowing()) {
            return;
        }
        c8088s31.b(i);
    }

    public void x(int i) {
        C8088s31 c8088s31 = (C8088s31) this.c.get();
        if (c8088s31 == null || !c8088s31.isShowing()) {
            return;
        }
        c8088s31.c(i);
    }

    public void y(boolean z) {
        if (r()) {
            z(z, ((Boolean) G.invoke(Boolean.FALSE)).booleanValue());
        }
    }

    public final void z(boolean z, boolean z2) {
        C2949Zf1 c2949Zf1 = (C2949Zf1) this.b.get();
        if (c2949Zf1 != null && c2949Zf1.isShowing()) {
            c2949Zf1.k(z, z2);
        }
        C(z, z2);
    }
}
