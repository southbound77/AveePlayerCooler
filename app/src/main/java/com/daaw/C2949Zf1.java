package com.daaw;

import android.graphics.Point;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageButton;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;

/* JADX INFO: renamed from: com.daaw.Zf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2949Zf1 extends PopupWindow {
    public Handler a;
    public ImageButton b;
    public ImageButton c;
    public View d;
    public SeekBar e;
    public TextView f;
    public SeekBar g;
    public TextView h;
    public float i;
    public float j;
    public SeekBar k;
    public TextView l;
    public ImageButton m;

    /* JADX INFO: renamed from: com.daaw.Zf1$a */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Zf1$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackUiController.Y.invoke();
            C2949Zf1.this.a.sendEmptyMessageDelayed(0, 900L);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Zf1$c */
    public class c implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ ObjectPair a;

        public c(ObjectPair objectPair) {
            this.a = objectPair;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            C2949Zf1.this.h(i, ((Integer) this.a.second).intValue(), true);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            C2949Zf1.this.a.removeMessages(0);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            C2949Zf1.this.a.sendEmptyMessageDelayed(0, 900L);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Zf1$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C2949Zf1.this.d.getVisibility() == 0) {
                C2949Zf1.this.l(false, false);
                PlaybackUiController.X.invoke(Boolean.FALSE);
            } else {
                C2949Zf1.this.l(true, false);
                PlaybackUiController.X.invoke(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Zf1$g */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C2949Zf1.this.a.sendEmptyMessageDelayed(0, 900L);
            PlaybackUiController.Z.invoke();
        }
    }

    public C2949Zf1(LayoutInflater layoutInflater, View view) {
        super(view.getContext(), (AttributeSet) null, 0, RStyle.MyListPopupWindowDarkStyle);
        this.a = new Handler(new a());
        View viewInflate = View.inflate(view.getContext(), RLayout.popup_media_controls_volume, null);
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(RId2.btnVolumeMute);
        this.b = imageButton;
        imageButton.setOnClickListener(new b());
        this.k = (SeekBar) viewInflate.findViewById(RId2.seekBarVolume);
        this.l = (TextView) viewInflate.findViewById(RId2.txtVolume);
        ObjectPair objectPair = (ObjectPair) PlaybackUiController.P.invoke(new ObjectPair(0, 0));
        h(((Integer) objectPair.first).intValue(), ((Integer) objectPair.second).intValue(), false);
        this.k.setOnSeekBarChangeListener(new c(objectPair));
        EventFunc0 eventFunc0 = PlaybackUiController.W;
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) eventFunc0.invoke(bool)).booleanValue();
        this.d = viewInflate.findViewById(RId2.layoutExpandable);
        this.c = (ImageButton) viewInflate.findViewById(RId2.btnExpand);
        l(zBooleanValue, true);
        this.c.setOnClickListener(new d());
        this.e = (SeekBar) viewInflate.findViewById(RId2.seekBarVolumeBalance);
        this.f = (TextView) viewInflate.findViewById(RId2.txtVolumeBalanceStatus);
        ObjectPair objectPair2 = (ObjectPair) PlaybackUiController.Q.invoke(new ObjectPair(0, 0));
        g(((Integer) objectPair2.first).intValue(), ((Integer) objectPair2.second).intValue(), false);
        this.e.setOnSeekBarChangeListener(new e(objectPair2));
        this.g = (SeekBar) viewInflate.findViewById(RId2.seekBarCrossfade);
        this.h = (TextView) viewInflate.findViewById(RId2.txtCrossfadeStatus);
        this.i = layoutInflater.getContext().getResources().getDimensionPixelSize(RDimen3.textSizeM3);
        this.j = this.h.getTextSize();
        C61 c61 = (C61) PlaybackUiController.S.invoke(new C61(0, 0, Float.valueOf(1.0f)));
        i(((Integer) c61.a).intValue(), ((Integer) c61.b).intValue(), ((Float) c61.c).floatValue(), false);
        this.g.setOnSeekBarChangeListener(new f(c61));
        ImageButton imageButton2 = (ImageButton) viewInflate.findViewById(RId2.btnEq);
        this.m = imageButton2;
        imageButton2.setOnClickListener(new g());
        setContentView(viewInflate);
        setHeight(-2);
        setWidth(-2);
        setOutsideTouchable(true);
        setFocusable(true);
        k(((Boolean) PlaybackUiController.F.invoke(bool)).booleanValue(), ((Boolean) PlaybackUiController.G.invoke(bool)).booleanValue());
        j(((Boolean) PlaybackUiController.a0.invoke(bool)).booleanValue());
        Point point = new Point();
        int[] iArr = {0, i};
        view.getLocationInWindow(iArr);
        view.getDisplay().getRealSize(point);
        int i = point.y - iArr[1];
        showAtLocation(view, 8388691, iArr[0], i);
    }

    public final void g(int i, int i2, boolean z) {
        int iRound = Math.round(((i - r0) / (i2 / 2)) * 100.0f);
        TextView textView = this.f;
        textView.setText(textView.getResources().getQuantityString(RPlurals.audio_stereo_balance_x, iRound, Integer.valueOf(iRound)));
        if (z) {
            PlaybackUiController.U.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            this.e.setMax(i2);
            this.e.setProgress(i);
        }
    }

    public final void h(int i, int i2, boolean z) {
        int iRound = Math.round((i / i2) * 100.0f);
        TextView textView = this.l;
        textView.setText(textView.getResources().getQuantityString(RPlurals.audio_volume_x, iRound, Integer.valueOf(iRound)));
        if (z) {
            PlaybackUiController.T.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            this.k.setMax(i2);
            this.k.setProgress(i);
        }
    }

    public final void i(int i, int i2, float f2, boolean z) {
        if (i == 0) {
            this.h.setText(RString2.playback_crossfade_off);
        } else if (i == 1) {
            this.h.setText(RString2.playback_gapless);
        } else {
            float f3 = (i - 1) * f2;
            TextView textView = this.h;
            textView.setText(textView.getResources().getQuantityString(RPlurals.playback_crossFade_x_sec, (int) f3, Float.valueOf(f3)));
        }
        if (z) {
            PlaybackUiController.V.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            this.g.setMax(i2);
            this.g.setProgress(i);
        }
    }

    public void j(boolean z) {
        if (z) {
            this.m.setColorFilter(StatusBarUtils.n(this.b, RAttr2.mediaControlsHighLight));
        } else {
            this.m.setColorFilter(StatusBarUtils.n(this.b, RAttr2.mediaControlsFG));
        }
    }

    public void k(boolean z, boolean z2) {
        if (z) {
            ImageButton imageButton = this.b;
            imageButton.setColorFilter(StatusBarUtils.n(imageButton, RAttr2.mediaControlsHighLight));
        } else {
            ImageButton imageButton2 = this.b;
            imageButton2.setColorFilter(StatusBarUtils.n(imageButton2, RAttr2.mediaControlsFG));
        }
    }

    public final void l(boolean z, boolean z2) {
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorRotation = this.c.animate().rotation(90.0f);
            if (z2) {
                viewPropertyAnimatorRotation.setDuration(0L);
            }
            this.d.setVisibility(0);
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorRotation2 = this.c.animate().rotation(0.0f);
        if (z2) {
            viewPropertyAnimatorRotation2.setDuration(0L);
        }
        this.d.setVisibility(8);
    }

    /* JADX INFO: renamed from: com.daaw.Zf1$e */
    public class e implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ ObjectPair a;

        public e(ObjectPair objectPair) {
            this.a = objectPair;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            C2949Zf1.this.g(i, ((Integer) this.a.second).intValue(), true);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Zf1$f */
    public class f implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ C61 a;

        public f(C61 c61) {
            this.a = c61;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            C2949Zf1.this.i(i, ((Integer) this.a.b).intValue(), ((Float) this.a.c).floatValue(), true);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
