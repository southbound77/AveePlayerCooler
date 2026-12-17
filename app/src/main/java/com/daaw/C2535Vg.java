package com.daaw;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public final class C2535Vg extends ConstraintLayout {
    public final int b0;
    public View c0;
    public ImageView d0;
    public TextView e0;
    public TextView f0;
    public ImageView g0;
    public ConstraintLayout h0;
    public RectF i0;
    public int j0;
    public ArrayList k0;
    public Paint l0;

    public static final class a {
        public WeakReference a;
        public RectF b;
        public Drawable c;
        public Boolean d;
        public String e;
        public String f;
        public Drawable g;
        public Integer h;
        public Integer i;
        public Integer j;
        public Integer k;
        public ArrayList l = new ArrayList();
        public InterfaceC4102dq0 m;

        public final a A(String str) {
            this.e = str;
            return this;
        }

        public final a B(Integer num) {
            this.j = num;
            return this;
        }

        public final a a(List list) {
            this.l.clear();
            this.l.addAll(list);
            return this;
        }

        public final a b(Integer num) {
            this.h = num;
            return this;
        }

        public final C2535Vg c() {
            Object obj = j().get();
            return new C2535Vg((Context) obj, this);
        }

        public final a d(Drawable drawable) {
            this.g = drawable;
            return this;
        }

        public final a e(boolean z) {
            this.d = Boolean.valueOf(z);
            return this;
        }

        public final a f(Context context) {
            v(new WeakReference(context));
            return this;
        }

        public final ArrayList g() {
            return this.l;
        }

        public final Integer h() {
            return this.h;
        }

        public final Drawable i() {
            return this.g;
        }

        public final WeakReference j() {
            WeakReference weakReference = this.a;
            if (weakReference != null) {
                return weakReference;
            }
            return null;
        }

        public final Boolean k() {
            return this.d;
        }

        public final Drawable l() {
            return this.c;
        }

        public final InterfaceC4102dq0 m() {
            return this.m;
        }

        public final String n() {
            return this.f;
        }

        public final Integer o() {
            return this.k;
        }

        public final RectF p() {
            return this.b;
        }

        public final Integer q() {
            return this.i;
        }

        public final String r() {
            return this.e;
        }

        public final Integer s() {
            return this.j;
        }

        public final a t(Drawable drawable) {
            this.c = drawable;
            return this;
        }

        public final a u(InterfaceC4102dq0 interfaceC4102dq0) {
            this.m = interfaceC4102dq0;
            return this;
        }

        public final void v(WeakReference weakReference) {
            this.a = weakReference;
        }

        public final a w(String str) {
            this.f = str;
            return this;
        }

        public final a x(Integer num) {
            this.k = num;
            return this;
        }

        public final a y(RectF rectF) {
            this.b = rectF;
            return this;
        }

        public final a z(Integer num) {
            this.i = num;
            return this;
        }
    }

    public C2535Vg(Context context, a aVar) {
        super(context);
        this.b0 = 20;
        this.j0 = androidx.core.content.ContextCompat.getColor(getContext(), com.southbound.aveecooler.R.color.blue_default);
        this.k0 = new ArrayList();
        C();
        setAttributes(aVar);
        setBubbleListener(aVar);
    }

    public static final void I(a aVar, View view) {
        InterfaceC4102dq0 interfaceC4102dq0M = aVar.m();
        if (interfaceC4102dq0M != null) {
            interfaceC4102dq0M.a();
        }
    }

    public static final void J(a aVar, View view) {
        InterfaceC4102dq0 interfaceC4102dq0M = aVar.m();
        if (interfaceC4102dq0M != null) {
            interfaceC4102dq0M.b();
        }
    }

    private final int getMargin() {
        return VN0.a.a(20);
    }

    private final int getSecurityArrowMargin() {
        return getMargin() + VN0.a.a((this.b0 * 2) / 3);
    }

    private final int getViewWidth() {
        return getWidth();
    }

    private final void setAttributes(a aVar) {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        if (aVar.l() != null) {
            ImageView imageView2 = this.d0;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = this.d0;
            if (imageView3 != null) {
                Drawable drawableL = aVar.l();
                imageView3.setImageDrawable(drawableL);
            }
        }
        if (aVar.i() != null) {
            ImageView imageView4 = this.g0;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
            ImageView imageView5 = this.g0;
            if (imageView5 != null) {
                Drawable drawableI = aVar.i();
                imageView5.setImageDrawable(drawableI);
            }
        }
        if (aVar.k() != null) {
            Boolean boolK = aVar.k();
            if (boolK.booleanValue() && (imageView = this.g0) != null) {
                imageView.setVisibility(4);
            }
        }
        if (aVar.r() != null) {
            TextView textView3 = this.e0;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.e0;
            if (textView4 != null) {
                textView4.setText(aVar.r());
            }
        }
        if (aVar.n() != null) {
            TextView textView5 = this.f0;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            TextView textView6 = this.f0;
            if (textView6 != null) {
                textView6.setText(aVar.n());
            }
        }
        if (aVar.q() != null) {
            TextView textView7 = this.e0;
            if (textView7 != null) {
                Integer numQ = aVar.q();
                textView7.setTextColor(numQ.intValue());
            }
            TextView textView8 = this.f0;
            if (textView8 != null) {
                Integer numQ2 = aVar.q();
                textView8.setTextColor(numQ2.intValue());
            }
        }
        if (aVar.s() != null && (textView2 = this.e0) != null) {
            textView2.setTextSize(2, aVar.s().intValue());
        }
        if (aVar.o() != null && (textView = this.f0) != null) {
            textView.setTextSize(2, aVar.o().intValue());
        }
        if (aVar.h() != null) {
            Integer numH = aVar.h();
            this.j0 = numH.intValue();
        }
        this.k0 = aVar.g();
        this.i0 = aVar.p();
    }

    private final void setBubbleListener(final a aVar) {
        ImageView imageView = this.g0;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    C2535Vg.I(aVar, view);
                }
            });
        }
        View view = this.c0;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    C2535Vg.J(aVar, view2);
                }
            });
        }
    }

    public final int A(RectF rectF) {
        if (D(rectF)) {
            return getHeight() - getSecurityArrowMargin();
        }
        if (G(rectF)) {
            return getSecurityArrowMargin();
        }
        float fCenterY = rectF.centerY();
        VN0 vn0 = VN0.a;
        return Math.round((fCenterY + vn0.f(getContext())) - vn0.c(this));
    }

    public final void B() {
        this.c0 = View.inflate(getContext(), com.southbound.aveecooler.R.layout.view_bubble_message, this);
    }

    public final void C() {
        setWillNotDraw(false);
        B();
        v();
    }

    public final boolean D(RectF rectF) {
        float fCenterY = rectF.centerY();
        VN0 vn0 = VN0.a;
        int iC = (vn0.c(this) + getHeight()) - getSecurityArrowMargin();
        Context context = getContext();
        return fCenterY > ((float) (iC - vn0.f(context)));
    }

    public final boolean E(RectF rectF) {
        return rectF.centerX() < ((float) (VN0.a.b(this) + getSecurityArrowMargin()));
    }

    public final boolean F(RectF rectF) {
        return rectF.centerX() > ((float) ((VN0.a.b(this) + getWidth()) - getSecurityArrowMargin()));
    }

    public final boolean G(RectF rectF) {
        float fCenterY = rectF.centerY();
        VN0 vn0 = VN0.a;
        int iC = vn0.c(this) + getSecurityArrowMargin();
        Context context = getContext();
        return fCenterY < ((float) (iC - vn0.f(context)));
    }

    public final void H() {
        Paint paint = new Paint(1);
        this.l0 = paint;
        paint.setColor(this.j0);
        Paint paint2 = this.l0;
        paint2.setStyle(Paint.Style.FILL);
        Paint paint3 = this.l0;
        paint3.setStrokeWidth(4.0f);
    }

    @Override
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        H();
        x(canvas);
        for (Object each : this.k0) {
            C2951Zg.Arrow aVar = (C2951Zg.Arrow) each;
            w(canvas, aVar, this.i0);
        }
    }

    public final void v() {
        this.d0 = (ImageView) findViewById(com.southbound.aveecooler.R.id.imageViewShowCase);
        this.g0 = (ImageView) findViewById(com.southbound.aveecooler.R.id.imageViewShowCaseClose);
        this.e0 = (TextView) findViewById(com.southbound.aveecooler.R.id.textViewShowCaseTitle);
        this.f0 = (TextView) findViewById(com.southbound.aveecooler.R.id.textViewShowCaseText);
        this.h0 = (ConstraintLayout) findViewById(com.southbound.aveecooler.R.id.showCaseMessageViewLayout);
    }

    public final void w(Canvas canvas, C2951Zg.Arrow aVar, RectF rectF) {
        int margin;
        int iA;
        int i = aVar == C2951Zg.Arrow.D ? 1 : aVar == C2951Zg.Arrow.E ? 2 : aVar == C2951Zg.Arrow.B ? 3 : 4;
        if (i == 1) {
            margin = getMargin();
            iA = rectF != null ? A(rectF) : getHeight() / 2;
        } else if (i == 2) {
            margin = getViewWidth() - getMargin();
            iA = rectF != null ? A(rectF) : getHeight() / 2;
        } else if (i == 3) {
            margin = rectF != null ? z(rectF) : getWidth() / 2;
            iA = getMargin();
        } else {
            if (i != 4) {
                throw new IllegalStateException();
            }
            margin = rectF != null ? z(rectF) : getWidth() / 2;
            iA = getHeight() - getMargin();
        }
        y(canvas, this.l0, margin, iA, VN0.a.a(this.b0));
    }

    public final void x(Canvas canvas) {
        RectF rectF = new RectF(getMargin(), getMargin(), getViewWidth() - getMargin(), getHeight() - getMargin());
        Paint paint = this.l0;
        canvas.drawRoundRect(rectF, 10.0f, 10.0f, paint);
    }

    public final void y(Canvas canvas, Paint paint, int i, int i2, int i3) {
        Path path = new Path();
        int half = i3 / 2;
        float f = i;
        float f2 = i2 + half;
        path.moveTo(f, f2);
        float f3 = i2;
        path.lineTo(i - half, f3);
        path.lineTo(f, i2 - half);
        path.lineTo(i + half, f3);
        path.lineTo(f, f2);
        path.close();
        canvas.drawPath(path, paint);
    }

    public final int z(RectF rectF) {
        if (F(rectF)) {
            return getWidth() - getSecurityArrowMargin();
        }
        if (E(rectF)) {
            return getSecurityArrowMargin();
        }
        return Math.round(rectF.centerX() - VN0.a.b(this));
    }
}
