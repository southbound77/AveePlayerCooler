package com.daaw;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import java.util.List;

/** 1.2's first-time tips (the BubbleShowCase library as 1.2.252 has it). */
public final class C2951Zg {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final WeakReference g;
    public final Drawable h;
    public final String i;
    public final String j;
    public final Drawable k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final String p;
    public final boolean q;
    public final boolean r;
    public final Shot s;
    public final List t;
    public final WeakReference u;
    public final InterfaceC3778ch v;
    public final boolean w;
    public final boolean x;
    public RelativeLayout y;
    /** Ours: the target was gone before the tip could show. */
    public Runnable lost;
    public C2535Vg.a z;

    /** Arrow: B top, C bottom, D left, E right. */
    public enum Arrow { B, C, D, E }

    /** Picture of the target from: B the whole screen, C the view itself. */
    public enum Shot { B, C }

    public final class d implements InterfaceC4102dq0 {
        public d() {
        }

        @Override
        public void a() {
            C2951Zg.this.j();
            InterfaceC3778ch interfaceC3778ch = C2951Zg.this.v;
            if (interfaceC3778ch != null) {
                interfaceC3778ch.c(C2951Zg.this);
            }
        }

        @Override
        public void b() {
            InterfaceC3778ch interfaceC3778ch = C2951Zg.this.v;
            if (interfaceC3778ch != null) {
                interfaceC3778ch.a(C2951Zg.this);
            }
        }
    }

    public C2951Zg(C3500bh c3500bh) {
        this.a = "BubbleShowCasePrefs";
        this.b = 731;
        this.c = 200;
        this.d = 700;
        this.e = 700;
        this.f = 420;
        WeakReference weakReferenceF = c3500bh.f();
        this.g = weakReferenceF;
        this.h = c3500bh.n();
        this.i = c3500bh.w();
        this.j = c3500bh.s();
        this.k = c3500bh.j();
        this.l = c3500bh.h();
        this.m = c3500bh.v();
        this.n = c3500bh.x();
        this.o = c3500bh.t();
        this.p = c3500bh.r();
        this.q = c3500bh.l();
        this.r = c3500bh.k();
        this.s = c3500bh.m();
        this.t = c3500bh.g();
        this.u = c3500bh.u();
        this.v = c3500bh.i();
        Boolean boolO = c3500bh.o();
        this.w = boolO.booleanValue();
        Boolean boolP = c3500bh.p();
        this.x = boolP.booleanValue();
    }

    public static final void C(C2951Zg c2951Zg, View view) {
        InterfaceC3778ch interfaceC3778ch = c2951Zg.v;
        if (interfaceC3778ch != null) {
            interfaceC3778ch.b(c2951Zg);
        }
    }

    public static final void F(C2951Zg c2951Zg) {
        List list;
        Arrow aVar;
        Object obj = c2951Zg.u.get();
        View view = (View) obj;
        if (c2951Zg.y == null) {
            return; // closed meanwhile
        }
        if (!c2951Zg.y(view)) {
            // not (wholly) on the screen any more: 1.2 goes on as if the tip were showing, and shows no other
            c2951Zg.j();
            if (c2951Zg.lost != null) {
                c2951Zg.lost.run();
            }
            return;
        }
        if (c2951Zg.t.isEmpty()) {
            VN0 vn0 = VN0.a;
            Object obj2 = c2951Zg.g.get();
            if (vn0.h((Activity) obj2, view)) {
                list = c2951Zg.t;
                aVar = Arrow.B;
            } else {
                list = c2951Zg.t;
                aVar = Arrow.C;
            }
            list.add(aVar);
            c2951Zg.z = c2951Zg.m();
        }
        if (!c2951Zg.y(view)) {
            c2951Zg.j();
            return;
        }
        c2951Zg.g(view, c2951Zg.y);
        C2535Vg.a aVar2 = c2951Zg.z;
        c2951Zg.e(view, aVar2, c2951Zg.y);
    }

    public static final void h(C2951Zg c2951Zg, View view) {
        if (!c2951Zg.q) {
            c2951Zg.j();
        }
        InterfaceC3778ch interfaceC3778ch = c2951Zg.v;
        if (interfaceC3778ch != null) {
            interfaceC3778ch.d(c2951Zg);
        }
    }

    public final void A(String str) {
        Object obj = this.g.get();
        SharedPreferences sharedPreferences = ((Activity) obj).getSharedPreferences(this.a, 0);
        D(sharedPreferences, str, str);
    }

    public final void B(RelativeLayout relativeLayout) {
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    C2951Zg.C(C2951Zg.this, view);
                }
            });
        }
    }

    public final void D(SharedPreferences sharedPreferences, String str, String str2) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public final void E() {
        String str = this.p;
        if (str != null) {
            if (w(str)) {
                z();
                return;
            }
            A(this.p);
        }
        Object obj = this.g.get();
        ViewGroup viewGroupT = t((Activity) obj);
        RelativeLayout relativeLayoutL = l();
        this.y = relativeLayoutL;
        B(relativeLayoutL);
        this.z = m();
        if (this.u == null || this.t.size() > 1) {
            C2535Vg.a aVar = this.z;
            f(aVar, this.y);
        } else {
            new Handler().postDelayed(new Runnable() {
                @Override
                public final void run() {
                    C2951Zg.F(C2951Zg.this);
                }
            }, this.d);
        }
        if (this.w) {
            C7270p7 c7270p7 = C7270p7.a;
            Animation animationA = c7270p7.a(0, this.d);
            RelativeLayout relativeLayout = this.y;
            if (relativeLayout != null) {
                viewGroupT.addView(c7270p7.c(relativeLayout, animationA));
            }
        }
    }

    public final Bitmap G(View view, Shot bVar) {
        return (bVar == null || bVar == Shot.B) ? H(view) : I(view);
    }

    public final Bitmap H(View view) {
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        Object obj = this.g.get();
        View childAt = t((Activity) obj).getChildAt(0);
        childAt.buildDrawingCache();
        if (childAt.getDrawingCache() == null) {
            return null;
        }
        Bitmap all = childAt.getDrawingCache();
        if (u(view) + view.getWidth() > all.getWidth() || v(view) + view.getHeight() > all.getHeight()) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(all, u(view), v(view), view.getWidth(), view.getHeight());
        childAt.setDrawingCacheEnabled(false);
        childAt.destroyDrawingCache();
        return bitmapCreateBitmap;
    }

    public final Bitmap I(View view) {
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        view.setDrawingCacheEnabled(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getDrawingCache());
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    public final void e(View view, C2535Vg.a aVar, RelativeLayout relativeLayout) {
        int iN;
        int iN2;
        int iR;
        int iN3;
        int iR2;
        int iN4;
        if (view == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        int i = aVar.g().get(0) == Arrow.D ? 1 : aVar.g().get(0) == Arrow.E ? 2 : aVar.g().get(0) == Arrow.B ? 3 : 4;
        if (i == 1) {
            layoutParams.addRule(9);
            VN0 vn0 = VN0.a;
            Object obj = this.g.get();
            if (vn0.h((Activity) obj, view)) {
                int iU = u(view) + view.getWidth();
                int iV = v(view);
                if (x()) {
                    Object obj2 = this.g.get();
                    int iR3 = r((Context) obj2) - (u(view) + view.getWidth());
                    Object obj3 = this.g.get();
                    iN2 = iR3 - n(r((Context) obj3) - (u(view) + view.getWidth()));
                } else {
                    iN2 = 0;
                }
                layoutParams.setMargins(iU, iV, iN2, 0);
                layoutParams.addRule(10);
            } else {
                int iU2 = u(view) + view.getWidth();
                if (x()) {
                    Object obj4 = this.g.get();
                    int iR4 = r((Context) obj4) - (u(view) + view.getWidth());
                    Object obj5 = this.g.get();
                    iN = iR4 - n(r((Context) obj5) - (u(view) + view.getWidth()));
                } else {
                    iN = 0;
                }
                Object obj6 = this.g.get();
                layoutParams.setMargins(iU2, 0, iN, (o((Context) obj6) - v(view)) - view.getHeight());
                layoutParams.addRule(12);
            }
        } else if (i == 2) {
            layoutParams.addRule(11);
            VN0 vn02 = VN0.a;
            Object obj7 = this.g.get();
            if (vn02.h((Activity) obj7, view)) {
                int iU3 = x() ? u(view) - n(u(view)) : 0;
                int iV2 = v(view);
                Object obj8 = this.g.get();
                layoutParams.setMargins(iU3, iV2, r((Context) obj8) - u(view), 0);
                layoutParams.addRule(10);
            } else {
                int iU4 = x() ? u(view) - n(u(view)) : 0;
                Object obj9 = this.g.get();
                int iR5 = r((Context) obj9) - u(view);
                Object obj10 = this.g.get();
                layoutParams.setMargins(iU4, 0, iR5, (o((Context) obj10) - v(view)) - view.getHeight());
                layoutParams.addRule(12);
            }
        } else if (i == 3) {
            layoutParams.addRule(10);
            VN0 vn03 = VN0.a;
            Object obj11 = this.g.get();
            if (vn03.g((Activity) obj11, view)) {
                int iU5 = x() ? u(view) : 0;
                int iV3 = v(view) + view.getHeight();
                if (x()) {
                    Object obj12 = this.g.get();
                    int iR6 = r((Context) obj12) - u(view);
                    Object obj13 = this.g.get();
                    iN3 = iR6 - n(r((Context) obj13) - u(view));
                } else {
                    iN3 = 0;
                }
                layoutParams.setMargins(iU5, iV3, iN3, 0);
            } else {
                int iU6 = x() ? (u(view) + view.getWidth()) - n(u(view)) : 0;
                int iV4 = v(view) + view.getHeight();
                if (x()) {
                    Object obj14 = this.g.get();
                    iR = (r((Context) obj14) - u(view)) - view.getWidth();
                } else {
                    iR = 0;
                }
                layoutParams.setMargins(iU6, iV4, iR, 0);
            }
        } else if (i == 4) {
            layoutParams.addRule(12);
            VN0 vn04 = VN0.a;
            Object obj15 = this.g.get();
            if (vn04.g((Activity) obj15, view)) {
                int iU7 = x() ? u(view) : 0;
                if (x()) {
                    Object obj16 = this.g.get();
                    int iR7 = r((Context) obj16) - u(view);
                    Object obj17 = this.g.get();
                    iN4 = iR7 - n(r((Context) obj17) - u(view));
                } else {
                    iN4 = 0;
                }
                Object obj18 = this.g.get();
                layoutParams.setMargins(iU7, 0, iN4, o((Context) obj18) - v(view));
            } else {
                int iU8 = x() ? (u(view) + view.getWidth()) - n(u(view)) : 0;
                if (x()) {
                    Object obj19 = this.g.get();
                    iR2 = (r((Context) obj19) - u(view)) - view.getWidth();
                } else {
                    iR2 = 0;
                }
                Object obj20 = this.g.get();
                layoutParams.setMargins(iU8, 0, iR2, o((Context) obj20) - v(view));
            }
        }
        C2535Vg c2535VgC = aVar.y(new RectF(u(view), v(view), u(view) + view.getWidth(), v(view) + view.getHeight())).c();
        c2535VgC.setId(i());
        C7270p7 c7270p7 = C7270p7.a;
        Animation animationB = c7270p7.b(0, this.c);
        if (relativeLayout != null) {
            relativeLayout.addView(c7270p7.c(c2535VgC, animationB), layoutParams);
        }
    }

    public final void f(C2535Vg.a aVar, RelativeLayout relativeLayout) {
        int iR;
        int iR2;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(15);
        C2535Vg c2535VgC = aVar.c();
        c2535VgC.setId(i());
        if (x()) {
            if (x()) {
                Object obj = this.g.get();
                iR = (r((Context) obj) / 2) - (VN0.a.a(this.f) / 2);
            } else {
                iR = 0;
            }
            if (x()) {
                Object obj2 = this.g.get();
                iR2 = (r((Context) obj2) / 2) - (VN0.a.a(this.f) / 2);
            } else {
                iR2 = 0;
            }
            layoutParams.setMargins(iR, 0, iR2, 0);
        }
        C7270p7 c7270p7 = C7270p7.a;
        Animation animationB = c7270p7.b(0, this.c);
        if (relativeLayout != null) {
            relativeLayout.addView(c7270p7.c(c2535VgC, animationB), layoutParams);
        }
    }

    public final void g(View view, RelativeLayout relativeLayout) {
        if (view == null) {
            return;
        }
        Bitmap bitmapG = G(view, this.s);
        Object obj = this.g.get();
        ImageView imageView = new ImageView((Context) obj);
        imageView.setImageBitmap(bitmapG);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                C2951Zg.h(C2951Zg.this, view2);
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int iU = u(view);
        int iV = v(view);
        Object obj2 = this.g.get();
        layoutParams.setMargins(iU, iV, r((Context) obj2) - (u(view) + view.getWidth()), 0);
        if (relativeLayout != null) {
            relativeLayout.addView(C7270p7.a.d(imageView, 0, this.e), layoutParams);
        }
    }

    public final int i() {
        return View.generateViewId();
    }

    public final void j() {
        RelativeLayout relativeLayout = this.y;
        if (relativeLayout != null && this.x) {
            k();
        } else if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        z();
    }

    public final void k() {
        Object obj = this.g.get();
        t((Activity) obj).removeView(this.y);
        this.y = null;
    }

    public final RelativeLayout l() {
        Object obj = this.g.get();
        if (((Activity) obj).findViewById(this.b) != null) {
            Object obj2 = this.g.get();
            View viewFindViewById = ((Activity) obj2).findViewById(this.b);
            return (RelativeLayout) viewFindViewById;
        }
        Object obj3 = this.g.get();
        RelativeLayout relativeLayout = new RelativeLayout((Context) obj3);
        relativeLayout.setId(this.b);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        Object obj4 = this.g.get();
        relativeLayout.setBackgroundColor(androidx.core.content.ContextCompat.getColor((Context) obj4, com.southbound.aveecooler.R.color.transparent_grey));
        relativeLayout.setClickable(true);
        return relativeLayout;
    }

    public final C2535Vg.a m() {
        C2535Vg.a aVar = new C2535Vg.a();
        Object obj = this.g.get();
        return aVar.f((Context) obj).a(this.t).b(this.l).z(this.m).B(this.n).x(this.o).A(this.i).w(this.j).t(this.h).d(this.k).e(this.r).u(new d());
    }

    public final int n(int i) {
        VN0 vn0 = VN0.a;
        return i > vn0.a(this.f) ? vn0.a(this.f) : i;
    }

    public final int o(Context context) {
        return VN0.a.d(context) - q();
    }

    public final int p() {
        RelativeLayout relativeLayout = this.y;
        if (relativeLayout == null) {
            return 0;
        }
        VN0 vn0 = VN0.a;
        return vn0.b(relativeLayout);
    }

    public final int q() {
        RelativeLayout relativeLayout = this.y;
        if (relativeLayout == null) {
            return 0;
        }
        VN0 vn0 = VN0.a;
        return vn0.c(relativeLayout);
    }

    public final int r(Context context) {
        return VN0.a.e(context) - p();
    }

    public final String s(SharedPreferences sharedPreferences, String str) {
        return sharedPreferences.getString(str, null);
    }

    public final ViewGroup t(Activity activity) {
        ViewParent parent = ((ViewGroup) activity.findViewById(android.R.id.content)).getParent().getParent();
        return (ViewGroup) parent;
    }

    public final int u(View view) {
        return VN0.a.b(view) - p();
    }

    public final int v(View view) {
        return VN0.a.c(view) - q();
    }

    public final boolean w(String str) {
        Object obj = this.g.get();
        SharedPreferences sharedPreferences = ((Activity) obj).getSharedPreferences(this.a, 0);
        return s(sharedPreferences, str) != null;
    }

    public final boolean x() {
        Object obj = this.g.get();
        return ((Activity) obj).getResources().getBoolean(com.southbound.aveecooler.R.bool.isTablet);
    }

    public final boolean y(View view) {
        if (view == null || !view.isAttachedToWindow() || u(view) < 0 || v(view) < 0) {
            return false;
        }
        if (u(view) + view.getWidth() > r(view.getContext()) || v(view) + view.getHeight() > o(view.getContext())) {
            return false;
        }
        return (u(view) == 0 && v(view) == 0) ? false : true;
    }

    public final void z() {
    }
}
