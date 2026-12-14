package com.daaw;

import android.graphics.Point;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;

/* JADX INFO: renamed from: com.daaw.s31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C8088s31 extends PopupWindow {
    public Handler a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public ImageView e;
    public ImageView f;
    public ImageView g;
    public TextView[] h;
    public ImageView[] i;
    public int j;

    /* JADX INFO: renamed from: com.daaw.s31$a */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            StatusBarUtils.k(C8088s31.this);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.daaw.s31$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackUiController.g0.invoke(0);
        }
    }

    /* JADX INFO: renamed from: com.daaw.s31$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackUiController.g0.invoke(1);
        }
    }

    /* JADX INFO: renamed from: com.daaw.s31$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackUiController.j0.invoke();
        }
    }

    /* JADX INFO: renamed from: com.daaw.s31$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackUiController.k0.invoke();
        }
    }

    /* JADX INFO: renamed from: com.daaw.s31$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackUiController.e0.invoke(Integer.valueOf(((Integer) PlaybackUiController.d0.invoke(0)).intValue() != 1 ? 1 : 0));
        }
    }

    /* JADX INFO: renamed from: com.daaw.s31$g */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackUiController.e0.invoke(Integer.valueOf(((Integer) PlaybackUiController.d0.invoke(0)).intValue() != 2 ? 2 : 0));
        }
    }

    public C8088s31(View view) {
        super(view.getContext(), (AttributeSet) null, 0, RStyle.MyListPopupWindowDarkStyle);
        this.h = new TextView[7];
        this.i = new ImageView[7];
        this.a = new Handler(new a());
        this.j = StatusBarUtils.n(view, RAttr2.mediaControlsFG);
        View viewInflate = View.inflate(view.getContext(), RLayout.popup_media_controls_overflow, null);
        View[] viewArr = new View[7];
        viewArr[0] = viewInflate.findViewById(RId2.groupPlaybackEngine0);
        viewArr[1] = viewInflate.findViewById(RId2.groupPlaybackEngine1);
        viewArr[2] = viewInflate.findViewById(RId2.groupVideoFit);
        viewArr[3] = viewInflate.findViewById(RId2.groupSwitchScreen);
        viewArr[4] = viewInflate.findViewById(RId2.groupRepeatOnce);
        viewArr[5] = viewInflate.findViewById(RId2.groupRepeatAll);
        this.d = (ImageView) viewInflate.findViewById(RId2.btnPlaybackEngine0);
        viewArr[0].setOnClickListener(new b());
        this.e = (ImageView) viewInflate.findViewById(RId2.btnPlaybackEngine1);
        viewArr[1].setOnClickListener(new c());
        this.f = (ImageView) viewInflate.findViewById(RId2.btnVideoFit);
        viewArr[2].setOnClickListener(new d());
        this.g = (ImageView) viewInflate.findViewById(RId2.btnSwitchScreen);
        viewArr[3].setOnClickListener(new e());
        this.b = (ImageView) viewInflate.findViewById(RId2.btnRepeatOnce);
        viewArr[4].setOnClickListener(new f());
        this.c = (ImageView) viewInflate.findViewById(RId2.btnRepeatAll);
        viewArr[5].setOnClickListener(new g());
        setContentView(viewInflate);
        setHeight(-2);
        setWidth(-2);
        setOutsideTouchable(true);
        setFocusable(true);
        this.g.setColorFilter(this.j);
        d(((Integer) PlaybackUiController.i0.invoke(0)).intValue());
        a(((Integer) PlaybackUiController.f0.invoke(-1)).intValue());
        b(((Integer) PlaybackUiController.d0.invoke(0)).intValue());
        c(((Integer) PlaybackUiController.b0.invoke(0)).intValue());
        Point point = new Point();
        int[] iArr = {0, i};
        view.getLocationInWindow(iArr);
        view.getDisplay().getRealSize(point);
        int i = point.y - iArr[1];
        showAtLocation(view, 8388691, iArr[0], i);
    }

    public void a(int i) {
        if (i == 0) {
            ImageView imageView = this.d;
            imageView.setColorFilter(StatusBarUtils.n(imageView, RAttr2.mediaControlsHighLight));
            ImageView imageView2 = this.e;
            imageView2.setColorFilter(StatusBarUtils.n(imageView2, RAttr2.mediaControlsFG));
            return;
        }
        ImageView imageView3 = this.d;
        imageView3.setColorFilter(StatusBarUtils.n(imageView3, RAttr2.mediaControlsFG));
        ImageView imageView4 = this.e;
        imageView4.setColorFilter(StatusBarUtils.n(imageView4, RAttr2.mediaControlsHighLight));
    }

    public void b(int i) {
        if (i == 1) {
            ImageView imageView = this.b;
            imageView.setColorFilter(StatusBarUtils.n(imageView, RAttr2.mediaControlsHighLight));
            this.c.setColorFilter(this.j);
        } else if (i != 2) {
            this.b.setColorFilter(this.j);
            this.c.setColorFilter(this.j);
        } else {
            this.b.setColorFilter(this.j);
            ImageView imageView2 = this.c;
            imageView2.setColorFilter(StatusBarUtils.n(imageView2, RAttr2.mediaControlsHighLight));
        }
    }

    public void d(int i) {
        if (i == 1) {
            this.f.setImageResource(RDrawable.ic_vis_fit3);
        } else if (i == 2) {
            this.f.setImageResource(RDrawable.ic_vis_fit_crop3);
        } else if (i == 3) {
            this.f.setImageResource(RDrawable.ic_vis_stretch3);
        }
        this.f.setColorFilter(this.j);
    }

    public void c(int i) {
    }
}
