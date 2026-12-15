package com.daaw;

import android.R;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.daaw.avee.comp.Common.View.InfiniteSeekBar;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.daaw.uv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C8887uv {
    public TextView a;
    public View b;
    public ViewGroup c;
    public Spinner d;
    public AdapterView.OnItemSelectedListener e;
    public int f = -1;
    public Map g = new HashMap();
    public Map h = new HashMap();
    public PropertyGroup i;

    /* JADX INFO: renamed from: com.daaw.uv$A */
    public static class A implements View.OnClickListener {
        public A() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC5075hI.a.invoke(view.getResources().getString(RString2.vis_customization_hold_to_reset_element));
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$B */
    public class B implements View.OnLongClickListener {
        public B() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (C8887uv.this.i == null) {
                return true;
            }
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return false;
            }
            customizeVisDialogK.f(C8887uv.this.i, null);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$D */
    public class D implements View.OnClickListener {
        public final /* synthetic */ ViewGroup B;
        public final /* synthetic */ View C;
        public final /* synthetic */ String D;

        public D(ViewGroup viewGroup, View view, String str) {
            this.B = viewGroup;
            this.C = view;
            this.D = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.B.getVisibility() == 0) {
                this.C.animate().rotation(0.0f);
                this.B.setVisibility(8);
                C8887uv.this.g.put(this.D, Boolean.FALSE);
            } else {
                this.C.animate().rotation(-90.0f);
                this.B.setVisibility(0);
                C8887uv.this.g.put(this.D, Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$E */
    public static class E implements Func0 {
        @Override // com.daaw.Func0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Action1 invoke() {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$G */
    public static class G implements View.OnClickListener {
        public final /* synthetic */ PropertyGroup B;
        public final /* synthetic */ String C;
        public final /* synthetic */ View D;
        public final /* synthetic */ Action1 E;

        public G(PropertyGroup propertyGroup, String str, View view, Action1 action1) {
            this.B = propertyGroup;
            this.C = str;
            this.D = view;
            this.E = action1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.v(this.B, this.C, this.D, this.E);
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$a, reason: case insensitive filesystem */
    public static class C8888a implements Action1 {
        public final /* synthetic */ PropertyGroup a;
        public final /* synthetic */ String b;
        public final /* synthetic */ CheckBox c;

        public C8888a(PropertyGroup propertyGroup, String str, CheckBox checkBox) {
            this.a = propertyGroup;
            this.b = str;
            this.c = checkBox;
        }

        @Override // com.daaw.Action1
        public void invoke(Object obj) {
            this.c.setChecked(this.a.getBool(this.b, false));
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$b, reason: case insensitive filesystem */
    public static class C8889b implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ PropertyGroup a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Func0 c;

        public C8889b(PropertyGroup propertyGroup, String str, Func0 kq) {
            this.a = propertyGroup;
            this.b = str;
            this.c = kq;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            this.a.setBool(this.b, z);
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            Action1 action1 = (Action1) this.c.invoke();
            if (action1 != null) {
                action1.invoke(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$c, reason: case insensitive filesystem */
    public static class C8890c implements Action1 {
        public boolean a = false;
        public final /* synthetic */ PropertyGroup b;
        public final /* synthetic */ String c;
        public final /* synthetic */ int d;
        public final /* synthetic */ TextView e;
        public final /* synthetic */ View f;
        public final /* synthetic */ View g;
        public final /* synthetic */ int h;
        public final /* synthetic */ boolean i;
        public final /* synthetic */ InfiniteSeekBar[] j;
        public final /* synthetic */ EditText[] k;

        public C8890c(PropertyGroup propertyGroup, String str, int i, TextView textView, View view, View view2, int i2, boolean z, InfiniteSeekBar[] infiniteSeekBarArr, EditText[] editTextArr) {
            this.b = propertyGroup;
            this.c = str;
            this.d = i;
            this.e = textView;
            this.f = view;
            this.g = view2;
            this.h = i2;
            this.i = z;
            this.j = infiniteSeekBarArr;
            this.k = editTextArr;
        }

        @Override // com.daaw.Action1
        public void invoke(Object obj) {
            if (this.a) {
                return;
            }
            this.a = true;
            int iS = this.b.getInt(this.c, this.d);
            this.e.setText("" + iS);
            View view = this.f;
            View view2 = this.g;
            int i = this.h;
            int i2 = this.d;
            AbstractC3995dT0.a(view, view2, i - i2, iS - i2);
            if (this.i) {
                if (!this.j[0].equals(obj)) {
                    this.j[0].setProgress(iS - this.d);
                }
                if (!this.k[0].equals(obj)) {
                    this.k[0].setText("" + iS);
                }
            }
            this.a = false;
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$d, reason: case insensitive filesystem */
    public static class C8891d implements InfiniteSeekBar.a {
        public final /* synthetic */ PropertyGroup a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Action1 c;
        public final /* synthetic */ InfiniteSeekBar[] d;
        public final /* synthetic */ Func0 e;

        public C8891d(PropertyGroup propertyGroup, String str, Action1 action1, InfiniteSeekBar[] infiniteSeekBarArr, Func0 kq) {
            this.a = propertyGroup;
            this.b = str;
            this.c = action1;
            this.d = infiniteSeekBarArr;
            this.e = kq;
        }

        @Override // com.daaw.avee.comp.Common.View.InfiniteSeekBar.a
        public void a(InfiniteSeekBar infiniteSeekBar, float f, boolean z) {
            this.a.setInt(this.b, (int) f);
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.c.invoke(this.d[0]);
            Action1 action1 = (Action1) this.e.invoke();
            if (action1 != null) {
                action1.invoke(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$f, reason: case insensitive filesystem */
    public static class C8893f implements Action1 {
        public boolean a = false;
        public final /* synthetic */ PropertyGroup b;
        public final /* synthetic */ String c;
        public final /* synthetic */ float d;
        public final /* synthetic */ TextView e;
        public final /* synthetic */ View f;
        public final /* synthetic */ View g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ boolean j;
        public final /* synthetic */ InfiniteSeekBar[] k;
        public final /* synthetic */ EditText[] l;

        public C8893f(PropertyGroup propertyGroup, String str, float f, TextView textView, View view, View view2, float f2, float f3, boolean z, InfiniteSeekBar[] infiniteSeekBarArr, EditText[] editTextArr) {
            this.b = propertyGroup;
            this.c = str;
            this.d = f;
            this.e = textView;
            this.f = view;
            this.g = view2;
            this.h = f2;
            this.i = f3;
            this.j = z;
            this.k = infiniteSeekBarArr;
            this.l = editTextArr;
        }

        @Override // com.daaw.Action1
        public void invoke(Object obj) {
            if (this.a) {
                return;
            }
            this.a = true;
            float fP = this.b.getFloat(this.c, this.d);
            TextView textView = this.e;
            Locale locale = Locale.US;
            textView.setText(String.format(locale, "%.3f", Float.valueOf(fP)));
            View view = this.f;
            View view2 = this.g;
            float f = this.h;
            float f2 = this.d;
            float f3 = this.i;
            AbstractC3995dT0.a(view, view2, (f - f2) / f3, (fP - f2) / f3);
            if (this.j) {
                if (!this.k[0].equals(obj)) {
                    this.k[0].setProgress(fP);
                }
                if (!this.l[0].equals(obj)) {
                    this.l[0].setText(String.format(locale, "%.3f", Float.valueOf(fP)));
                }
            }
            this.a = false;
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$g, reason: case insensitive filesystem */
    public static class C8894g implements InfiniteSeekBar.a {
        public final /* synthetic */ PropertyGroup a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Action1 c;
        public final /* synthetic */ InfiniteSeekBar[] d;
        public final /* synthetic */ Func0 e;

        public C8894g(PropertyGroup propertyGroup, String str, Action1 action1, InfiniteSeekBar[] infiniteSeekBarArr, Func0 kq) {
            this.a = propertyGroup;
            this.b = str;
            this.c = action1;
            this.d = infiniteSeekBarArr;
            this.e = kq;
        }

        @Override // com.daaw.avee.comp.Common.View.InfiniteSeekBar.a
        public void a(InfiniteSeekBar infiniteSeekBar, float f, boolean z) {
            this.a.setFloat(this.b, f);
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.c.invoke(this.d[0]);
            Action1 action1 = (Action1) this.e.invoke();
            if (action1 != null) {
                action1.invoke(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$i */
    public static class i implements Action1 {
        public boolean a = false;
        public final /* synthetic */ PropertyGroup b;
        public final /* synthetic */ String c;
        public final /* synthetic */ float d;
        public final /* synthetic */ TextView e;
        public final /* synthetic */ View f;
        public final /* synthetic */ View g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ View j;
        public final /* synthetic */ View k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ InfiniteSeekBar[] m;
        public final /* synthetic */ InfiniteSeekBar[] n;
        public final /* synthetic */ EditText[] o;
        public final /* synthetic */ EditText[] p;

        public i(PropertyGroup propertyGroup, String str, float f, TextView textView, View view, View view2, float f2, float f3, View view3, View view4, boolean z, InfiniteSeekBar[] infiniteSeekBarArr, InfiniteSeekBar[] infiniteSeekBarArr2, EditText[] editTextArr, EditText[] editTextArr2) {
            this.b = propertyGroup;
            this.c = str;
            this.d = f;
            this.e = textView;
            this.f = view;
            this.g = view2;
            this.h = f2;
            this.i = f3;
            this.j = view3;
            this.k = view4;
            this.l = z;
            this.m = infiniteSeekBarArr;
            this.n = infiniteSeekBarArr2;
            this.o = editTextArr;
            this.p = editTextArr2;
        }

        @Override // com.daaw.Action1
        public void invoke(Object obj) {
            if (this.a) {
                return;
            }
            this.a = true;
            PropertyGroup propertyGroup = this.b;
            String str = this.c;
            float f = this.d;
            Vec2 vec2A = propertyGroup.getVec2(str, new Vec2(f, f));
            TextView textView = this.e;
            Locale locale = Locale.US;
            textView.setText(String.format(locale, "%.3f   %.3f", Float.valueOf(vec2A.x), Float.valueOf(vec2A.y)));
            View view = this.f;
            View view2 = this.g;
            float f2 = this.h;
            float f3 = this.d;
            float f4 = this.i;
            AbstractC3995dT0.a(view, view2, (f2 - f3) / f4, (vec2A.x - f3) / f4);
            View view3 = this.j;
            View view4 = this.k;
            float f5 = this.h;
            float f6 = this.d;
            float f7 = this.i;
            AbstractC3995dT0.a(view3, view4, (f5 - f6) / f7, (vec2A.y - f6) / f7);
            if (this.l) {
                if (!this.m[0].equals(obj)) {
                    this.m[0].setProgress(vec2A.x);
                }
                if (!this.n[0].equals(obj)) {
                    this.n[0].setProgress(vec2A.y);
                }
                if (!this.o[0].equals(obj)) {
                    this.o[0].setText(String.format(locale, "%.3f", Float.valueOf(vec2A.x)));
                }
                if (!this.p[0].equals(obj)) {
                    this.p[0].setText(String.format(locale, "%.3f", Float.valueOf(vec2A.y)));
                }
            }
            this.a = false;
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$j */
    public static class j implements InfiniteSeekBar.a {
        public final /* synthetic */ PropertyGroup a;
        public final /* synthetic */ String b;
        public final /* synthetic */ float c;
        public final /* synthetic */ CustomizeVisDialog d;
        public final /* synthetic */ Action1 e;
        public final /* synthetic */ InfiniteSeekBar[] f;
        public final /* synthetic */ Func0 g;

        public j(PropertyGroup propertyGroup, String str, float f, CustomizeVisDialog customizeVisDialog, Action1 action1, InfiniteSeekBar[] infiniteSeekBarArr, Func0 kq) {
            this.a = propertyGroup;
            this.b = str;
            this.c = f;
            this.d = customizeVisDialog;
            this.e = action1;
            this.f = infiniteSeekBarArr;
            this.g = kq;
        }

        @Override // com.daaw.avee.comp.Common.View.InfiniteSeekBar.a
        public void a(InfiniteSeekBar infiniteSeekBar, float f, boolean z) {
            PropertyGroup propertyGroup = this.a;
            String str = this.b;
            float f2 = this.c;
            this.a.setVec2(this.b, new Vec2(f, propertyGroup.getVec2(str, new Vec2(f2, f2)).y));
            this.d.u();
            this.e.invoke(this.f[0]);
            Action1 action1 = (Action1) this.g.invoke();
            if (action1 != null) {
                action1.invoke(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$k */
    public static class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.m(0);
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$l */
    public static class l implements InfiniteSeekBar.a {
        public final /* synthetic */ PropertyGroup a;
        public final /* synthetic */ String b;
        public final /* synthetic */ float c;
        public final /* synthetic */ CustomizeVisDialog d;
        public final /* synthetic */ Action1 e;
        public final /* synthetic */ InfiniteSeekBar[] f;
        public final /* synthetic */ Func0 g;

        public l(PropertyGroup propertyGroup, String str, float f, CustomizeVisDialog customizeVisDialog, Action1 action1, InfiniteSeekBar[] infiniteSeekBarArr, Func0 kq) {
            this.a = propertyGroup;
            this.b = str;
            this.c = f;
            this.d = customizeVisDialog;
            this.e = action1;
            this.f = infiniteSeekBarArr;
            this.g = kq;
        }

        @Override // com.daaw.avee.comp.Common.View.InfiniteSeekBar.a
        public void a(InfiniteSeekBar infiniteSeekBar, float f, boolean z) {
            PropertyGroup propertyGroup = this.a;
            String str = this.b;
            float f2 = this.c;
            this.a.setVec2(this.b, new Vec2(propertyGroup.getVec2(str, new Vec2(f2, f2)).x, f));
            this.d.u();
            this.e.invoke(this.f[0]);
            Action1 action1 = (Action1) this.g.invoke();
            if (action1 != null) {
                action1.invoke(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$o */
    public static class o implements Action1 {
        public final /* synthetic */ PropertyGroup a;
        public final /* synthetic */ String b;
        public final /* synthetic */ TextView c;

        public o(PropertyGroup propertyGroup, String str, TextView textView) {
            this.a = propertyGroup;
            this.b = str;
            this.c = textView;
        }

        @Override // com.daaw.Action1
        public void invoke(Object obj) {
            this.c.setText(this.a.x(this.b, ""));
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$q */
    public static class q implements Action1 {
        public final /* synthetic */ PropertyGroup a;
        public final /* synthetic */ String b;
        public final /* synthetic */ TextView c;
        public final /* synthetic */ ImageButton d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ TextView[] g;

        public q(PropertyGroup propertyGroup, String str, TextView textView, ImageButton imageButton, boolean z, boolean z2, TextView[] textViewArr) {
            this.a = propertyGroup;
            this.b = str;
            this.c = textView;
            this.d = imageButton;
            this.e = z;
            this.f = z2;
            this.g = textViewArr;
        }

        @Override // com.daaw.Action1
        public void invoke(Object obj) {
            String strX = this.a.x(this.b, "");
            int iA = AbstractC4152e10.a(strX);
            if (iA <= 0) {
                int iI0 = CompositionElement.i0(strX);
                if (iI0 >= 0) {
                    this.c.setVisibility(0);
                    this.c.setText("" + iI0);
                    this.d.setImageResource(RDrawable.ic_visual1);
                } else if (strX == null || strX.length() <= 0) {
                    this.c.setVisibility(8);
                    this.d.setImageResource(0);
                } else {
                    this.c.setVisibility(8);
                    this.d.setImageResource(RDrawable.ic_visual3);
                    try {
                        File file = new File(EditorHost.workspaceDir(), AbstractC1353Kc0.a(strX));
                        if (file.exists()) {
                            this.d.setImageBitmap(BitmapFactory.decodeFile(file.getAbsolutePath()));
                        }
                    } catch (Exception unused) {
                        AbstractC0441Bk1.c("Error loading image file: " + strX);
                    }
                }
            } else {
                this.c.setVisibility(8);
                this.d.setImageResource(iA);
            }
            if (!this.e || this.f) {
                return;
            }
            if (!this.g[0].equals(obj)) {
                this.g[0].setText(strX);
            }
            if (strX == null) {
                this.g[1].setText("");
                return;
            }
            Matcher matcher = Pattern.compile("composition:((\\d*))").matcher(strX);
            Integer numE = matcher.find() ? AbstractC0405Bb1.E(matcher.group(1)) : null;
            TextView textView = this.g[1];
            textView.setText(numE != null ? textView.getContext().getResources().getQuantityString(RPlurals.vis_customization_composition_x, numE.intValue(), numE) : "");
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$r */
    public static class r implements View.OnClickListener {
        public final /* synthetic */ PropertyGroup B;
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;
        public final /* synthetic */ Action1 E;
        public final /* synthetic */ ImageButton F;
        public final /* synthetic */ Func0 G;

        public r(PropertyGroup propertyGroup, String str, String str2, Action1 action1, ImageButton imageButton, Func0 kq) {
            this.B = propertyGroup;
            this.C = str;
            this.D = str2;
            this.E = action1;
            this.F = imageButton;
            this.G = kq;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.B.l0(this.C, this.D);
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.E.invoke(this.F);
            Action1 action1 = (Action1) this.G.invoke();
            if (action1 != null) {
                action1.invoke(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$s */
    public static class s implements View.OnClickListener {
        public final /* synthetic */ PropertyGroup B;
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;
        public final /* synthetic */ Action1 E;
        public final /* synthetic */ ImageButton F;
        public final /* synthetic */ Func0 G;

        public s(PropertyGroup propertyGroup, String str, String str2, Action1 action1, ImageButton imageButton, Func0 kq) {
            this.B = propertyGroup;
            this.C = str;
            this.D = str2;
            this.E = action1;
            this.F = imageButton;
            this.G = kq;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.B.l0(this.C, this.D);
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.E.invoke(this.F);
            Action1 action1 = (Action1) this.G.invoke();
            if (action1 != null) {
                action1.invoke(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$t */
    public static class t implements View.OnClickListener {
        public final /* synthetic */ TextView B;
        public final /* synthetic */ PropertyGroup C;
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;

        public t(TextView textView, PropertyGroup propertyGroup, String str, String str2) {
            this.B = textView;
            this.C = propertyGroup;
            this.D = str;
            this.E = str2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            CustomizeVisDialog.V.invoke(customizeVisDialogK, this.B, this.C.k(), this.D, this.E);
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$u */
    public static class u implements View.OnClickListener {
        public final /* synthetic */ TextView B;
        public final /* synthetic */ PropertyGroup C;
        public final /* synthetic */ String D;
        public final /* synthetic */ Action1 E;
        public final /* synthetic */ Button F;
        public final /* synthetic */ Func0 G;

        public u(TextView textView, PropertyGroup propertyGroup, String str, Action1 action1, Button button, Func0 kq) {
            this.B = textView;
            this.C = propertyGroup;
            this.D = str;
            this.E = action1;
            this.F = button;
            this.G = kq;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TextView textView = this.B;
            if (textView != null) {
                textView.setText("");
            }
            this.C.l0(this.D, "");
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.E.invoke(this.F);
            Action1 action1 = (Action1) this.G.invoke();
            if (action1 != null) {
                action1.invoke(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$v */
    public class v implements View.OnClickListener {
        public v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C8887uv.this.i != null) {
                String strC = C8887uv.this.i.C();
                String strE = C8887uv.this.i.E();
                CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
                if (customizeVisDialogK == null) {
                    return;
                }
                customizeVisDialogK.g(strC, strE);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$x */
    public static class x implements Action1 {
        public final /* synthetic */ PropertyGroup a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String[] c;
        public final /* synthetic */ TextView d;
        public final /* synthetic */ ImageButton e;

        public x(PropertyGroup propertyGroup, String str, String[] strArr, TextView textView, ImageButton imageButton) {
            this.a = propertyGroup;
            this.b = str;
            this.c = strArr;
            this.d = textView;
            this.e = imageButton;
        }

        @Override // com.daaw.Action1
        public void invoke(Object obj) {
            int iX;
            String strX = this.a.x(this.b, "");
            int i = 0;
            while (true) {
                String[] strArr = this.c;
                if (i >= strArr.length) {
                    iX = -1;
                    break;
                }
                String[] strArr2 = new String[2];
                AbstractC0405Bb1.B(strArr[i], 58, strArr2);
                if (strX.equals(strArr2[0])) {
                    iX = AbstractC0405Bb1.x(strArr2[1], 0);
                    break;
                }
                i++;
            }
            if (iX <= 0) {
                this.d.setVisibility(8);
                this.e.setImageResource(0);
            } else {
                this.d.setVisibility(8);
                this.e.setImageResource(iX);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$y */
    public static class y implements View.OnClickListener {
        public final /* synthetic */ PropertyGroup B;
        public final /* synthetic */ String C;
        public final /* synthetic */ String[] D;
        public final /* synthetic */ ImageButton E;
        public final /* synthetic */ int F;
        public final /* synthetic */ TextView G;
        public final /* synthetic */ Func0 H;

        public y(PropertyGroup propertyGroup, String str, String[] strArr, ImageButton imageButton, int i, TextView textView, Func0 kq) {
            this.B = propertyGroup;
            this.C = str;
            this.D = strArr;
            this.E = imageButton;
            this.F = i;
            this.G = textView;
            this.H = kq;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.B.l0(this.C, this.D[0]);
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.E.setImageResource(this.F);
            this.G.setVisibility(8);
            Action1 action1 = (Action1) this.H.invoke();
            if (action1 != null) {
                action1.invoke(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$z */
    public static class z implements View.OnClickListener {
        public final /* synthetic */ TextView B;
        public final /* synthetic */ PropertyGroup C;
        public final /* synthetic */ String D;
        public final /* synthetic */ ImageButton E;
        public final /* synthetic */ TextView F;
        public final /* synthetic */ Func0 G;

        public z(TextView textView, PropertyGroup propertyGroup, String str, ImageButton imageButton, TextView textView2, Func0 kq) {
            this.B = textView;
            this.C = propertyGroup;
            this.D = str;
            this.E = imageButton;
            this.F = textView2;
            this.G = kq;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TextView textView = this.B;
            if (textView != null) {
                textView.setText("");
            }
            this.C.l0(this.D, "");
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.E.setImageResource(0);
            this.F.setVisibility(8);
            Action1 action1 = (Action1) this.G.invoke();
            if (action1 != null) {
                action1.invoke(this);
            }
        }
    }

    public static int D(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, ViewGroup viewGroup, Iterator it) {
        E e = new E();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            CustomizeVisDialog customizeVisDialog2 = customizeVisDialog;
            LayoutInflater layoutInflater2 = layoutInflater;
            PropertyGroup propertyGroup2 = propertyGroup;
            ViewGroup viewGroup2 = viewGroup;
            if (m(customizeVisDialog2, layoutInflater2, propertyGroup2, viewGroup2, (String) it.next(), false, e)) {
                i2 = i3;
            }
            customizeVisDialog = customizeVisDialog2;
            layoutInflater = layoutInflater2;
            propertyGroup = propertyGroup2;
            viewGroup = viewGroup2;
        }
        return i2;
    }

    public static /* synthetic */ void a(PropertyGroup propertyGroup, String str, boolean z2, boolean z3, com.flask.colorpicker.slider.AlphaSlider[] p3Arr, com.flask.colorpicker.ColorPickerView[] abstractC4654fnArr, TextView textView, View view, Object obj) {
        int iK = ColorUtils.k(propertyGroup.getFloatArray(str, new float[]{1.0f, 1.0f, 1.0f, 1.0f}));
        if (z2) {
            if (z3) {
                p3Arr[0].setVisibility(0);
            } else {
                p3Arr[0].setVisibility(8);
            }
            if (!abstractC4654fnArr[0].equals(obj)) {
                abstractC4654fnArr[0].setColor(iK, true);
            }
        }
        textView.setText(AbstractC0405Bb1.q(iK));
        view.setBackgroundColor(iK);
    }

    public static /* synthetic */ void b(boolean z2, PropertyGroup propertyGroup, String str, CustomizeVisDialog customizeVisDialog, Action1 action1, com.flask.colorpicker.ColorPickerView[] abstractC4654fnArr, Func0 kq, int i2) {
        if (z2) {
            float[] fArr = new float[4];
            ColorUtils.p(fArr, i2);
            propertyGroup.setFloatArray(str, fArr);
        } else {
            propertyGroup.setInt(str, i2);
        }
        customizeVisDialog.u();
        action1.invoke(abstractC4654fnArr[0]);
        Action1 action12 = (Action1) kq.invoke();
        if (action12 != null) {
            action12.invoke(null);
        }
    }

    public static /* synthetic */ void c(boolean z2, PropertyGroup propertyGroup, String str, CustomizeVisDialog customizeVisDialog, Action1 action1, com.flask.colorpicker.ColorPickerView[] abstractC4654fnArr, Func0 kq, int i2) {
        if (z2) {
            float[] fArr = new float[4];
            ColorUtils.p(fArr, i2);
            propertyGroup.setFloatArray(str, fArr);
        } else {
            propertyGroup.setInt(str, i2);
        }
        customizeVisDialog.u();
        action1.invoke(abstractC4654fnArr[0]);
        Action1 action12 = (Action1) kq.invoke();
        if (action12 != null) {
            action12.invoke(null);
        }
    }

    public static /* synthetic */ void d(PropertyGroup propertyGroup, String str, boolean z2, boolean z3, com.flask.colorpicker.slider.AlphaSlider[] p3Arr, com.flask.colorpicker.ColorPickerView[] abstractC4654fnArr, TextView textView, View view, Object obj) {
        int iS = propertyGroup.getInt(str, -1);
        if (z2) {
            if (z3) {
                p3Arr[0].setVisibility(0);
            } else {
                p3Arr[0].setVisibility(8);
            }
            if (!abstractC4654fnArr[0].equals(obj)) {
                abstractC4654fnArr[0].setColor(iS, true);
            }
        }
        textView.setText(AbstractC0405Bb1.q(iS));
        view.setBackgroundColor(iS);
    }

    public static String i(String str) {
        String str2 = "" + Character.toLowerCase(str.charAt(0));
        for (int i2 = 1; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            str2 = Character.isUpperCase(cCharAt) ? (str2 + '_') + Character.toLowerCase(cCharAt) : str2 + cCharAt;
        }
        return str2;
    }

    public static void j(boolean z2, CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, boolean z3, Func0 kq, ViewGroup viewGroup, String str, String str2, String[] strArr) {
        View viewInflate;
        ViewGroup viewGroup2;
        PropertyGroup propertyGroup2;
        String strV;
        String[] strArr2 = strArr;
        if (z2) {
            strV = propertyGroup.getString(str2, "");
            propertyGroup2 = null;
            viewGroup2 = null;
            viewInflate = layoutInflater.inflate(RLayout.dialog_customize_vis_element_sel, (ViewGroup) null);
        } else {
            PropertyGroup propertyGroupH = propertyGroup.getGroup(str2);
            String strC = propertyGroupH.C();
            View viewInflate2 = layoutInflater.inflate(RLayout.dialog_customize_vis_element_child, (ViewGroup) null);
            viewInflate = viewInflate2;
            viewGroup2 = (ViewGroup) viewInflate2.findViewById(RId2.linearLayoutContent);
            propertyGroup2 = propertyGroupH;
            strV = strC;
        }
        TextView textView = (TextView) viewInflate.findViewById(RId2.title);
        textView.setText(str);
        boolean[] zArr = {false};
        Spinner spinner = (Spinner) viewInflate.findViewById(RId2.spinnerType);
        int i2 = 0;
        while (true) {
            if (i2 >= strArr2.length) {
                i2 = -1;
                break;
            } else if (strV.equals(strArr2[i2])) {
                break;
            } else {
                i2++;
            }
        }
        String[] strArr3 = new String[strArr2.length];
        int i3 = 0;
        while (i3 < strArr2.length) {
            String str3 = strArr2[i3];
            int iV = v(str3);
            if (iV > 0) {
                strArr3[i3] = layoutInflater.getContext().getString(iV);
            } else {
                i(str2 + str3).replace(" ", "");
                strArr3[i3] = str3;
            }
            i3++;
            strArr2 = strArr;
        }
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(customizeVisDialog.getActivity(), R.layout.simple_spinner_item, strArr3));
        if (i2 >= 0) {
            spinner.setSelection(i2, false);
        }
        customizeVisDialog.e(spinner);
        zArr[0] = true;
        spinner.setOnItemSelectedListener(new F(zArr, strArr, z2, propertyGroup, str2, kq, propertyGroup2));
        if (strArr.length > 0) {
            spinner.setVisibility(0);
        } else {
            spinner.setVisibility(8);
            textView.setTextColor(textView.getResources().getColor(RColor.white_alpha_25));
        }
        if (z2) {
            viewGroup.addView(viewInflate);
            return;
        }
        int iD = D(customizeVisDialog, layoutInflater, propertyGroup2, viewGroup2, propertyGroup2.entries());
        if (strArr.length > 0 || iD > 0) {
            viewGroup.addView(viewInflate);
        }
        if (iD <= 0) {
            viewGroup2.setVisibility(8);
        }
    }

    public static void k(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, ViewGroup viewGroup, String str) {
        PropertyGroup propertyGroupH = propertyGroup.getGroup(str);
        D(customizeVisDialog, layoutInflater, propertyGroupH, viewGroup, propertyGroupH.entries());
    }

    public static Action1 l(CustomizeVisDialog customizeVisDialog, PropertyGroup propertyGroup, boolean z2, View view, String str, Action1 action1) {
        if (!z2) {
            customizeVisDialog.A(propertyGroup, str, action1);
        }
        if (z2) {
            View viewFindViewById = view.findViewById(RId2.elementDetailContent);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else {
            view.findViewById(RId2.elementRoot).setOnClickListener(new G(propertyGroup, str, view, action1));
        }
        if (action1 != null) {
            action1.invoke(null);
        }
        return action1;
    }

    public static boolean m(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, ViewGroup viewGroup, String str, boolean z2, Func0 kq) {
        String strY = propertyGroup.getPropType(str);
        String strR = propertyGroup.r(str);
        String[] strArrZ = PropertyGroup.splitWhitespace(strY);
        if (strArrZ[0].equals("i") && strArrZ.length >= 3) {
            r(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, AbstractC0405Bb1.x(strArrZ[1], 0), AbstractC0405Bb1.x(strArrZ[2], 100));
        } else if (strArrZ[0].equals("pb")) {
            o(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, true);
        } else if (strArrZ[0].equals("b")) {
            o(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, false);
        } else if (strArrZ[0].equals("crgb")) {
            s(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, false, false, y(str, strR, layoutInflater.getContext()), str);
        } else if (strArrZ[0].equals("crgba")) {
            s(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, true, false, y(str, strR, layoutInflater.getContext()), str);
        } else if (strArrZ[0].equals("crgb_hl")) {
            s(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, false, false, y(str, strR, layoutInflater.getContext()), str);
        } else if (strArrZ[0].equals("chsl4f")) {
            s(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, false, true, y(str, strR, layoutInflater.getContext()), str);
        } else if (strArrZ[0].equals("chsla4f")) {
            s(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, true, true, y(str, strR, layoutInflater.getContext()), str);
        } else if (strArrZ[0].equals("f") && strArrZ.length >= 3) {
            float fV = AbstractC0405Bb1.v(strArrZ[1], 0.0f);
            float fV2 = AbstractC0405Bb1.v(strArrZ[2], 100.0f);
            p(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, fV, fV2, (fV2 - fV) / 100.0f);
        } else if (strArrZ[0].equals("f2") && strArrZ.length >= 3) {
            float fV3 = AbstractC0405Bb1.v(strArrZ[1], 0.0f);
            float fV4 = AbstractC0405Bb1.v(strArrZ[2], 100.0f);
            u(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, fV3, fV4, (fV4 - fV3) / 40.0f);
        } else if (strArrZ[0].equals("mvarf") && strArrZ.length >= 3) {
            float fV5 = AbstractC0405Bb1.v(strArrZ[1], 0.0f);
            float fV6 = AbstractC0405Bb1.v(strArrZ[2], 100.0f);
            AbstractC9173vv.H(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, false, y(str, strR, layoutInflater.getContext()), str, fV5, fV6, (fV6 - fV5) / 40.0f);
        } else if (strArrZ[0].equals("mvarf2") && strArrZ.length >= 3) {
            float fV7 = AbstractC0405Bb1.v(strArrZ[1], 0.0f);
            float fV8 = AbstractC0405Bb1.v(strArrZ[2], 100.0f);
            AbstractC9173vv.H(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, true, y(str, strR, layoutInflater.getContext()), str, fV7, fV8, (fV8 - fV7) / 40.0f);
        } else if (strArrZ[0].equals("txt")) {
            t(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, false, false);
        } else if (strArrZ[0].equals("ptxt")) {
            t(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, true, false);
        } else if (strArrZ[0].equals("etxt")) {
            t(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, true, true);
        } else if (strArrZ[0].equals("img")) {
            int length = strArrZ.length - 1;
            String[] strArr = new String[length];
            System.arraycopy(strArrZ, 1, strArr, 0, length);
            q(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, strArr, false);
        } else if (strArrZ[0].equals("pimg")) {
            int length2 = strArrZ.length - 1;
            String[] strArr2 = new String[length2];
            System.arraycopy(strArrZ, 1, strArr2, 0, length2);
            q(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, strArr2, true);
        } else if (strArrZ[0].equals("asset")) {
            int length3 = strArrZ.length - 1;
            String[] strArr3 = new String[length3];
            System.arraycopy(strArrZ, 1, strArr3, 0, length3);
            n(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, strArr3, false);
        } else if (strArrZ[0].equals("passet")) {
            int length4 = strArrZ.length - 1;
            String[] strArr4 = new String[length4];
            System.arraycopy(strArrZ, 1, strArr4, 0, length4);
            n(customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, strArr4, true);
        } else if (strArrZ[0].equals("sel")) {
            int length5 = strArrZ.length - 1;
            String[] strArr5 = new String[length5];
            System.arraycopy(strArrZ, 1, strArr5, 0, length5);
            j(true, customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, strArr5);
        } else if (strArrZ[0].equals("_child")) {
            int length6 = strArrZ.length - 1;
            String[] strArr6 = new String[length6];
            System.arraycopy(strArrZ, 1, strArr6, 0, length6);
            j(false, customizeVisDialog, layoutInflater, propertyGroup, z2, kq, viewGroup, y(str, strR, layoutInflater.getContext()), str, strArr6);
        } else {
            if (!strArrZ[0].equals("_dyn")) {
                return false;
            }
            k(customizeVisDialog, layoutInflater, propertyGroup, viewGroup, str);
        }
        return true;
    }

    public static void n(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, boolean z2, Func0 kq, ViewGroup viewGroup, String str, String str2, String[] strArr, boolean z3) {
        View viewInflate;
        propertyGroup.x(str2, "");
        ViewGroup viewGroup2 = null;
        if (z3) {
            viewInflate = layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_image_pr : RLayout.dialog_customize_vis_element_image_pr, (ViewGroup) null);
        } else {
            viewInflate = layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_image : RLayout.dialog_customize_vis_element_image, (ViewGroup) null);
        }
        View view = viewInflate;
        ((TextView) view.findViewById(RId2.title)).setText(str);
        View viewFindViewById = view.findViewById(RId2.elemValue);
        ImageButton imageButton = (ImageButton) viewFindViewById.findViewById(RId2.btn0);
        TextView textView = (TextView) viewFindViewById.findViewById(RId2.txt0);
        int i2 = 0;
        imageButton.setClickable(false);
        x xVar = new x(propertyGroup, str2, strArr, textView, imageButton);
        TextView textView2 = textView;
        ImageButton imageButton2 = imageButton;
        l(customizeVisDialog, propertyGroup, z2, view, str2, xVar);
        if (z2) {
            LinearLayout linearLayout = (LinearLayout) view.findViewById(RId2.layoutContent);
            Button button = (Button) view.findViewById(RId2.btnValue);
            Button button2 = (Button) view.findViewById(RId2.btnResetValue);
            button.setVisibility(8);
            int i3 = 0;
            while (i3 < strArr.length) {
                String[] strArr2 = new String[2];
                AbstractC0405Bb1.B(strArr[i3], 58, strArr2);
                int iX = AbstractC0405Bb1.x(strArr2[1], i2);
                View viewInflate2 = z3 ? layoutInflater.inflate(RLayout.dialog_customize_vis_element_asset_pr_elem, viewGroup2) : layoutInflater.inflate(RLayout.dialog_customize_vis_element_asset_elem, viewGroup2);
                ImageButton imageButton3 = (ImageButton) viewInflate2.findViewById(RId2.btn0);
                imageButton3.setImageResource(iX);
                ImageButton imageButton4 = imageButton2;
                TextView textView3 = textView2;
                imageButton3.setOnClickListener(new y(propertyGroup, str2, strArr2, imageButton4, iX, textView3, kq));
                linearLayout.addView(viewInflate2);
                i3++;
                imageButton2 = imageButton4;
                textView2 = textView3;
                viewGroup2 = null;
                i2 = 0;
            }
            button2.setOnClickListener(new z(null, propertyGroup, str2, imageButton2, textView2, kq));
        }
        viewGroup.addView(view);
    }

    public static void o(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, boolean z2, Func0 kq, ViewGroup viewGroup, String str, String str2, boolean z3) {
        View viewInflate;
        if (z3) {
            viewInflate = layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_toggle_pr : RLayout.dialog_customize_vis_element_toggle_pr, (ViewGroup) null);
        } else {
            viewInflate = layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_toggle : RLayout.dialog_customize_vis_element_toggle, (ViewGroup) null);
        }
        View view = viewInflate;
        ((TextView) view.findViewById(RId2.title)).setText(str);
        CheckBox checkBox = (CheckBox) view.findViewById(RId2.checkbox);
        checkBox.setOnCheckedChangeListener(null);
        l(customizeVisDialog, propertyGroup, z2, view, str2, new C8888a(propertyGroup, str2, checkBox));
        checkBox.setOnCheckedChangeListener(new C8889b(propertyGroup, str2, kq));
        viewGroup.addView(view);
    }

    public static void p(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, boolean z2, Func0 kq, ViewGroup viewGroup, String str, String str2, float f, float f2, float f3) {
        float f4;
        View viewInflate = layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_bar : RLayout.dialog_customize_vis_element_bar, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(RId2.title)).setText(str);
        TextView textView = (TextView) viewInflate.findViewById(RId2.txtValue);
        View viewFindViewById = viewInflate.findViewById(RId2.lineBarBg);
        View viewFindViewById2 = viewInflate.findViewById(RId2.lineBarValue);
        InfiniteSeekBar[] infiniteSeekBarArr = {null};
        EditText[] editTextArr = {null};
        if (z2) {
            infiniteSeekBarArr[0] = (InfiniteSeekBar) viewInflate.findViewById(RId2.iSeekBar);
            editTextArr[0] = (EditText) viewInflate.findViewById(RId2.iEditTxt);
            f4 = f3;
            infiniteSeekBarArr[0].setStep(f4);
        } else {
            f4 = f3;
        }
        Action1 action1L = l(customizeVisDialog, propertyGroup, z2, viewInflate, str2, new C8893f(propertyGroup, str2, f, textView, viewFindViewById, viewFindViewById2, f2, f4, z2, infiniteSeekBarArr, editTextArr));
        if (z2) {
            infiniteSeekBarArr[0].setOnProgressChangeListener(new C8894g(propertyGroup, str2, action1L, infiniteSeekBarArr, kq));
            editTextArr[0].addTextChangedListener(new h(f, f2, propertyGroup, str2, action1L, editTextArr, kq));
        }
        viewGroup.addView(viewInflate);
    }

    public static void q(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, boolean z2, Func0 kq, ViewGroup viewGroup, String str, String str2, String[] strArr, boolean z3) {
        Action1 action1;
        Button button;
        int i2;
        LinearLayout linearLayout;
        ThemeData themeData = customizeVisDialog.K;
        int iC = themeData != null ? themeData.c() : 0;
        String strX = propertyGroup.x(str2, "");
        ViewGroup viewGroup2 = null;
        View viewInflate = z3 ? layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_image_pr : RLayout.dialog_customize_vis_element_image_pr, (ViewGroup) null) : layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_image : RLayout.dialog_customize_vis_element_image, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(RId2.title)).setText(str);
        View viewFindViewById = viewInflate.findViewById(RId2.elemValue);
        ImageButton imageButton = (ImageButton) viewFindViewById.findViewById(RId2.btn0);
        TextView textView = (TextView) viewFindViewById.findViewById(RId2.txt0);
        imageButton.setClickable(false);
        TextView[] textViewArr = {null, null};
        if (z2 && !z3) {
            textViewArr[0] = (EditText) viewInflate.findViewById(RId2.editTxt);
            textViewArr[1] = (TextView) viewInflate.findViewById(RId2.txtV);
        }
        View view = viewInflate;
        Action1 action1L = l(customizeVisDialog, propertyGroup, z2, view, str2, new q(propertyGroup, str2, textView, imageButton, z2, z3, textViewArr));
        if (z2) {
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(RId2.layoutContent);
            Button button2 = (Button) view.findViewById(RId2.btnValue);
            Button button3 = (Button) view.findViewById(RId2.btnResetValue);
            int i3 = 0;
            boolean z4 = false;
            while (i3 < strArr.length) {
                int i4 = i3;
                String str3 = strArr[i4];
                int iA = AbstractC4152e10.a(str3);
                if (iA <= 0) {
                    linearLayout = linearLayout2;
                    button = button2;
                    i2 = i4;
                    if (CompositionElement.i0(str3) >= 0) {
                        z4 = true;
                    }
                    action1 = action1L;
                } else {
                    View viewInflate2 = layoutInflater.inflate(RLayout.dialog_customize_vis_element_asset_elem, viewGroup2);
                    ImageButton imageButton2 = (ImageButton) viewInflate2.findViewById(RId2.btn0);
                    imageButton2.setImageResource(iA);
                    action1 = action1L;
                    button = button2;
                    i2 = i4;
                    linearLayout = linearLayout2;
                    imageButton2.setOnClickListener(new r(propertyGroup, str2, str3, action1, imageButton2, kq));
                    linearLayout.addView(viewInflate2);
                }
                i3 = i2 + 1;
                action1L = action1;
                linearLayout2 = linearLayout;
                button2 = button;
                viewGroup2 = null;
            }
            Action1 action12 = action1L;
            LinearLayout linearLayout3 = linearLayout2;
            Button button4 = button2;
            if (z4) {
                for (int i5 = 1; i5 < iC; i5++) {
                    String strO0 = CompositionElement.o0(i5);
                    View viewInflate3 = layoutInflater.inflate(RLayout.dialog_customize_vis_element_asset_elem, (ViewGroup) null);
                    TextView textView2 = (TextView) viewInflate3.findViewById(RId2.txt0);
                    textView2.setVisibility(0);
                    textView2.setText("" + i5);
                    ImageButton imageButton3 = (ImageButton) viewInflate3.findViewById(RId2.btn0);
                    imageButton3.setImageResource(RDrawable.ic_visual1);
                    imageButton3.setOnClickListener(new s(propertyGroup, str2, strO0, action12, imageButton3, kq));
                    linearLayout3.addView(viewInflate3);
                }
            }
            button4.setOnClickListener(new t(null, propertyGroup, str2, strX));
            button3.setOnClickListener(new u(null, propertyGroup, str2, action12, button3, kq));
            if (!z3) {
                textViewArr[0].addTextChangedListener(new w(propertyGroup, str2, action12, textViewArr, kq));
            }
        }
        viewGroup.addView(view);
    }

    public static void r(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, boolean z2, Func0 kq, ViewGroup viewGroup, String str, String str2, int i2, int i3) {
        propertyGroup.getInt(str2, i2);
        View viewInflate = layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_bar : RLayout.dialog_customize_vis_element_bar, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(RId2.title)).setText(str);
        TextView textView = (TextView) viewInflate.findViewById(RId2.txtValue);
        View viewFindViewById = viewInflate.findViewById(RId2.lineBarBg);
        View viewFindViewById2 = viewInflate.findViewById(RId2.lineBarValue);
        InfiniteSeekBar[] infiniteSeekBarArr = {null};
        EditText[] editTextArr = {null};
        if (z2) {
            infiniteSeekBarArr[0] = (InfiniteSeekBar) viewInflate.findViewById(RId2.iSeekBar);
            editTextArr[0] = (EditText) viewInflate.findViewById(RId2.iEditTxt);
            infiniteSeekBarArr[0].setStep(1);
        }
        Action1 action1L = l(customizeVisDialog, propertyGroup, z2, viewInflate, str2, new C8890c(propertyGroup, str2, i2, textView, viewFindViewById, viewFindViewById2, i3, z2, infiniteSeekBarArr, editTextArr));
        if (z2) {
            infiniteSeekBarArr[0].setOnProgressChangeListener(new C8891d(propertyGroup, str2, action1L, infiniteSeekBarArr, kq));
            editTextArr[0].addTextChangedListener(new C8892e(i2, i3, propertyGroup, str2, action1L, editTextArr, kq));
        }
        viewGroup.addView(viewInflate);
    }

    public static void s(final CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, final PropertyGroup propertyGroup, final boolean z2, final Func0 kq, ViewGroup viewGroup, final boolean z3, final boolean z4, String str, final String str2) {
        View viewInflate = layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_crgba : RLayout.dialog_customize_vis_element_crgba, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(RId2.title)).setText(str);
        final TextView textView = (TextView) viewInflate.findViewById(RId2.txtValue);
        final View viewFindViewById = viewInflate.findViewById(RId2.solidValue);
        final com.flask.colorpicker.ColorPickerView[] abstractC4654fnArr = {null};
        com.flask.colorpicker.slider.LightnessSlider[] abstractC2412Ub0Arr = {null};
        final com.flask.colorpicker.slider.AlphaSlider[] p3Arr = {null};
        if (z2) {
            abstractC4654fnArr[0] = (com.flask.colorpicker.ColorPickerView) viewInflate.findViewById(RId2.colorPicker);
            abstractC2412Ub0Arr[0] = (com.flask.colorpicker.slider.LightnessSlider) viewInflate.findViewById(RId2.lightnessSlider);
            p3Arr[0] = (com.flask.colorpicker.slider.AlphaSlider) viewInflate.findViewById(RId2.alphaSlider);
            abstractC4654fnArr[0].setLightnessSlider(abstractC2412Ub0Arr[0]);
            abstractC4654fnArr[0].setAlphaSlider(p3Arr[0]);
        }
        final Action1 action1L = z4 ? l(customizeVisDialog, propertyGroup, z2, viewInflate, str2, new Action1() { // from class: com.daaw.qv
            @Override // com.daaw.Action1
            public final void invoke(Object obj) {
                C8887uv.a(propertyGroup, str2, z2, z3, p3Arr, abstractC4654fnArr, textView, viewFindViewById, obj);
            }
        }) : l(customizeVisDialog, propertyGroup, z2, viewInflate, str2, new Action1() { // from class: com.daaw.rv
            @Override // com.daaw.Action1
            public final void invoke(Object obj) {
                C8887uv.d(propertyGroup, str2, z2, z3, p3Arr, abstractC4654fnArr, textView, viewFindViewById, obj);
            }
        });
        if (z2) {
            abstractC4654fnArr[0].addOnColorChangedListener(new com.flask.colorpicker.OnColorChangedListener() { // from class: com.daaw.sv
                @Override
                public final void onColorChanged(int i2) {
                    C8887uv.b(z4, propertyGroup, str2, customizeVisDialog, action1L, abstractC4654fnArr, kq, i2);
                }
            });
            abstractC4654fnArr[0].addOnColorSelectedListener(new com.flask.colorpicker.OnColorSelectedListener() { // from class: com.daaw.tv
                @Override
                public final void onColorSelected(int i2) {
                    C8887uv.c(z4, propertyGroup, str2, customizeVisDialog, action1L, abstractC4654fnArr, kq, i2);
                }
            });
        }
        viewGroup.addView(viewInflate);
    }

    public static void t(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, boolean z2, Func0 kq, ViewGroup viewGroup, String str, String str2, boolean z3, boolean z4) {
        View viewInflate;
        String strX = propertyGroup.x(str2, "");
        if (z3) {
            viewInflate = layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_txt_pr : RLayout.dialog_customize_vis_element_txt_pr, (ViewGroup) null);
        } else {
            viewInflate = layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_txt : RLayout.dialog_customize_vis_element_txt, (ViewGroup) null);
        }
        View view = viewInflate;
        ((TextView) view.findViewById(RId2.title)).setText(str);
        TextView textView = (TextView) view.findViewById(RId2.txtValue);
        l(customizeVisDialog, propertyGroup, z2, view, str2, new o(propertyGroup, str2, textView));
        if (z2) {
            EditText editText = (EditText) view.findViewById(RId2.editTxt);
            editText.setText(strX);
            if (z4) {
                editText.setSingleLine(false);
                editText.setImeOptions(1073741824);
                editText.setRawInputType(131073);
            }
            editText.addTextChangedListener(new p(textView, propertyGroup, str2, kq));
        }
        viewGroup.addView(view);
    }

    public static void u(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, boolean z2, Func0 kq, ViewGroup viewGroup, String str, String str2, float f, float f2, float f3) {
        propertyGroup.getVec2(str2, new Vec2(f, f));
        View viewInflate = layoutInflater.inflate(z2 ? RLayout.dialog_customize_vis_elementdetail_bar_xy : RLayout.dialog_customize_vis_element_bar_xy, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(RId2.title)).setText(str);
        TextView textView = (TextView) viewInflate.findViewById(RId2.txtValue);
        View viewFindViewById = viewInflate.findViewById(RId2.lineBarBgX);
        View viewFindViewById2 = viewInflate.findViewById(RId2.lineBarValueX);
        View viewFindViewById3 = viewInflate.findViewById(RId2.lineBarBgY);
        View viewFindViewById4 = viewInflate.findViewById(RId2.lineBarValueY);
        InfiniteSeekBar[] infiniteSeekBarArr = {null};
        InfiniteSeekBar[] infiniteSeekBarArr2 = {null};
        EditText[] editTextArr = {null};
        EditText[] editTextArr2 = {null};
        if (z2) {
            infiniteSeekBarArr[0] = (InfiniteSeekBar) viewInflate.findViewById(RId2.iSeekBarX);
            infiniteSeekBarArr2[0] = (InfiniteSeekBar) viewInflate.findViewById(RId2.iSeekBarY);
            editTextArr[0] = (EditText) viewInflate.findViewById(RId2.iEditTxt);
            editTextArr2[0] = (EditText) viewInflate.findViewById(RId2.editTxtY);
        }
        Action1 action1L = l(customizeVisDialog, propertyGroup, z2, viewInflate, str2, new i(propertyGroup, str2, f, textView, viewFindViewById, viewFindViewById2, f2, f3, viewFindViewById3, viewFindViewById4, z2, infiniteSeekBarArr, infiniteSeekBarArr2, editTextArr, editTextArr2));
        if (z2) {
            infiniteSeekBarArr[0].setOnProgressChangeListener(new j(propertyGroup, str2, f, customizeVisDialog, action1L, infiniteSeekBarArr, kq));
            infiniteSeekBarArr2[0].setOnProgressChangeListener(new l(propertyGroup, str2, f, customizeVisDialog, action1L, infiniteSeekBarArr2, kq));
            editTextArr[0].addTextChangedListener(new m(f, f2, propertyGroup, str2, action1L, editTextArr, kq));
            editTextArr2[0].addTextChangedListener(new n(f, f2, propertyGroup, str2, action1L, editTextArr2, kq));
        }
        viewGroup.addView(viewInflate);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    /** 1.2.252 code (jadx could not decompile this string switch; rebuilt from its bytecode). */
    public static int v(String str) {
        if (str == null) {
            return -1;
        }
        switch (str) {
            case "Spectrum":
                return com.southbound.aveecooler.R.string.sample_provider_spectrum;
            case "Letter":
                return com.southbound.aveecooler.R.string.shape_path_letter;
            case "Manual":
                return com.southbound.aveecooler.R.string.motion_source_manual;
            case "ConstantShake":
                return com.southbound.aveecooler.R.string.measure_constant_shake;
            case "Vertical":
                return com.southbound.aveecooler.R.string.mirror_mode_vertical;
            case "Screen":
                return com.southbound.aveecooler.R.string.blend_mode_screen;
            case "Transparency":
                return com.southbound.aveecooler.R.string.mask_mode_transparency;
            case "Vortex":
                return com.southbound.aveecooler.R.string.force_field_vortex;
            case "center":
                return com.southbound.aveecooler.R.string.anchor_center;
            case "ConstantShakeMore":
                return com.southbound.aveecooler.R.string.measure_constant_shake_more;
            case "AddAlpha":
                return com.southbound.aveecooler.R.string.intro_blend_mode_add_alpha;
            case "Rectangle":
                return com.southbound.aveecooler.R.string.spawn_area_rectangle;
            case "TrackPosition":
                return com.southbound.aveecooler.R.string.measure_track_position;
            case "BeatCamShakeLess":
                return com.southbound.aveecooler.R.string.measure_beat_cam_shake_less;
            case "BeatCamShakeMore":
                return com.southbound.aveecooler.R.string.measure_beat_cam_shake_more;
            case "Horizontal":
                return com.southbound.aveecooler.R.string.mirror_mode_horizontal;
            case "TotalTimeBackward":
                return com.southbound.aveecooler.R.string.measure_total_time_backward;
            case "InvertedTransparency":
                return com.southbound.aveecooler.R.string.mask_mode_inverted_transparency;
            case "Nothing":
                return com.southbound.aveecooler.R.string.measure_nothing;
            case "TotalTimeWhenPlaying":
                return com.southbound.aveecooler.R.string.measure_total_time_when_playing;
            case "PreMulAlpha":
                return com.southbound.aveecooler.R.string.blend_mode_pre_mul_alpha;
            case "Add":
                return com.southbound.aveecooler.R.string.blend_mode_add;
            case "end":
                return com.southbound.aveecooler.R.string.anchor_end;
            case "Bars":
                return com.southbound.aveecooler.R.string.segment_bars;
            case "Beat":
                return com.southbound.aveecooler.R.string.measure_beat;
            case "Line":
                return com.southbound.aveecooler.R.string.segment_line;
            case "None":
                return com.southbound.aveecooler.R.string.shape_none;
            case "Alpha":
                return com.southbound.aveecooler.R.string.intro_blend_mode_alpha;
            case "start":
                return com.southbound.aveecooler.R.string.anchor_start;
            case "unset":
                return com.southbound.aveecooler.R.string.anchor_unset;
            case "Spectrum2":
                return com.southbound.aveecooler.R.string.sample_provider_spectrum2;
            case "TransparencyAndBlacks":
                return com.southbound.aveecooler.R.string.mask_mode_transparency_and_blacks;
            case "ConstantShakeRotLess":
                return com.southbound.aveecooler.R.string.measure_constant_shake_rot_less;
            case "ConstantShakeRotMore":
                return com.southbound.aveecooler.R.string.measure_constant_shake_rot_more;
            case "SharpBars":
                return com.southbound.aveecooler.R.string.segment_sharp_bars;
            case "Waveform":
                return com.southbound.aveecooler.R.string.sample_provider_waveform;
            case "BeatCamShakeRotLess":
                return com.southbound.aveecooler.R.string.measure_beat_cam_shake_rot_less;
            case "BeatCamShakeRotMore":
                return com.southbound.aveecooler.R.string.measure_beat_cam_shake_rot_more;
            case "TransparencyAndWhites":
                return com.southbound.aveecooler.R.string.mask_mode_transparency_and_whites;
            case "HorizontalAndVertical":
                return com.southbound.aveecooler.R.string.mirror_mode_horizontal_and_vertical;
            case "EffectTransform":
                return com.southbound.aveecooler.R.string.motion_source_effect_transform;
            case "TotalTimeAndBeat":
                return com.southbound.aveecooler.R.string.measure_total_time_and_beat;
            case "TotalTime":
                return com.southbound.aveecooler.R.string.measure_total_time;
            case "SidedPolygon":
                return com.southbound.aveecooler.R.string.shape_sided_polygon;
            case "BeatRandomShake":
                return com.southbound.aveecooler.R.string.measure_beat_random_shake;
            case "BeatTriggerAnim":
                return com.southbound.aveecooler.R.string.measure_beat_trigger_anim;
            case "HorizontalLine":
                return com.southbound.aveecooler.R.string.shape_path_horizontal_line;
            case "RoundBars":
                return com.southbound.aveecooler.R.string.segment_round_bars;
            case "Circle":
                return com.southbound.aveecooler.R.string.shape_circle;
            default:
                return -1;
        }
    }

    public static int w(String str) {
        str.getClass();
        switch (str) {
            case "Y Speed":
                return RString2.hint_y_speed;
            case "X Amount":
                return RString2.hint_x_amount;
            case "X":
                return RString2.hint_x;
            case "Y":
                return RString2.hint_y;
            case "Speed":
                return RString2.hint_speed;
            case "Beat Amount":
                return RString2.hint_beat_amount;
            case "Smoothness":
                return RString2.hint_smoothness;
            case "Y Amount":
                return RString2.hint_y_amount;
            case "AppLogo":
                return RString2.hint_app_logo;
            case "X Speed":
                return RString2.hint_x_speed;
            case "Amount":
                return RString2.hint_amount;
            default:
                return 0;
        }
    }

    public static int x(String str) {
        str.getClass();
        switch (str) {
            case "spectrum":
                return RString2.spectrum;
            case "startSize":
                return RString2.start_size;
            case "targetImage":
            case "TargetImage":
                return RString2.target_image;
            case "introBlendMode":
                return RString2.intro_blend_mode;
            case "blurredBorder":
                return RString2.blurred_border;
            case "endSizeRandom":
                return RString2.end_size_random;
            case "sideSineWaveFreqRandom":
                return RString2.side_sine_wave_freq_random;
            case "preSmooth":
                return RString2.pre_smooth;
            case "measureWhat":
                return RString2.measure_what;
            case "customImage":
                return RString2.custom_image;
            case "barWidth":
                return RString2.bar_width;
            case "posBlurAmount":
                return RString2.pos_blur_amount;
            case "sourceCompositionIndex":
                return RString2.source_composition_index;
            case "sampleProvider":
                return RString2.sample_provider;
            case "higherHz":
                return RString2.higher_hz;
            case "ColorTo":
            case "colorTo":
                return RString2.color_to;
            case "reactionDelay":
                return RString2.reaction_delay;
            case "useRandomVectorInstead":
                return RString2.use_random_vector_instead;
            case "endSize":
                return RString2.end_size;
            case "3layerColor":
                return RString2._3layer_color;
            case "aWeight":
                return RString2.aweight;
            case "hzLinearFactor":
                return RString2.hz_linear_factor;
            case "3layerScale":
                return RString2._3layer_scale;
            case "blurMultiplier":
                return RString2.blur_multiplier;
            case "blurRadius":
                return RString2.blur_radius;
            case "generatedAlbumArtHintForceGen":
                return RString2.generated_album_art_hint_force_gen;
            case "showUnblurredContentUnder":
                return RString2.show_unblurred_content_under;
            case "beatRangeValueLower":
                return RString2.beat_range_value_lower;
            case "motionSource":
                return RString2.motion_source;
            case "sideSineWaveFreq":
                return RString2.side_sine_wave_freq;
            case "MeasureColorBlend":
                return RString2.measure_color_blend;
            case "introFadeDuration":
                return RString2.intro_fade_duration;
            case "barWidthAffectedByShape":
                return RString2.bar_width_affected_by_shape;
            case "sampleOutCountPower":
                return RString2.sample_out_count_power;
            case "sideSineWaveMagRandom":
                return RString2.side_sine_wave_mag_random;
            case "overall":
                return RString2.overall;
            case "mirror":
                return RString2.mirror;
            case "heightScale":
                return RString2.height_scale;
            case "outroFadeDuration":
                return RString2.outro_fade_duration;
            case "keepAspectRatio":
                return RString2.keep_aspect_ratio;
            case "radius":
                return RString2.radius;
            case "fftSize":
                return RString2.fft_size;
            case "smooth":
                return RString2.smooth;
            case "AudioCapture":
                return RString2.audio_capture;
            case "anchorX":
                return RString2.anchor_x;
            case "anchorY":
                return RString2.anchor_y;
            case "endSizeZFactor":
                return RString2.end_size_zfactor;
            case "sampleOutCount":
                return RString2.sample_out_count;
            case "motionBlur":
                return RString2.motion_blur;
            case "repeatSamples":
                return RString2.repeat_samples;
            case "typeFace":
                return RString2.type_face;
            case "spectrumHz":
                return RString2.spectrum_hz;
            case "colorKey":
            case "ColorKey":
                return RString2.color_key;
            case "blurDivider":
                return RString2.blur_divider;
            case "highQualityAudioCapture":
                return RString2.high_quality_audio_capture;
            case "fadeInAndOutTime":
                return RString2.fade_in_and_out_time;
            case "MeasureOverallSpeed":
                return RString2.measure_overall_speed;
            case "trailLength":
                return RString2.trail_length;
            case "MeasurePos":
                return RString2.measure_pos;
            case "behaviour":
                return RString2.behaviour;
            case "audioDurationMs":
                return RString2.audio_duration_ms;
            case "measureScale":
                return RString2.measure_scale;
            case "spawnTime":
                return RString2.spawn_time;
            case "beatSmooth":
                return RString2.beat_smooth;
            case "ColorFrom":
            case "colorFrom":
                return RString2.color_from;
            case "beatRangeBarFirst":
                return RString2.beat_range_bar_first;
            case "saturation":
                return RString2.saturation;
            case "freqShift":
                return RString2.freq_shift;
            case "general":
                return RString2.general;
            case "barHeightMultiplier":
                return RString2.bar_height_multiplier;
            case "rotation":
                return RString2.rotation;
            case "vectorAngleZ":
                return RString2.vector_angle_z;
            case "A":
                return RString2.a;
            case "B":
                return RString2.b;
            case "gap":
                return RString2.gap;
            case "tag":
                return RString2.tag;
            case "bars":
                return RString2.bars;
            case "beat":
                return RString2.beat;
            case "blur":
                return RString2.blur;
            case "text":
                return RString2.text;
            case "lowerFreqMagnitude":
                return RString2.lower_freq_magnitude;
            case "Color":
            case "color":
                return RString2.color;
            case "Shape":
                return RString2.shape;
            case "Speed":
                return RString2.speed;
            case "sideSineWaveMag":
                return RString2.side_sine_wave_mag;
            case "image":
                return RString2.image;
            case "scale":
                return RString2.scale;
            case "sides":
                return RString2.sides;
            case "nearCameraFadeOutDistance":
                return RString2.near_camera_fade_out_distance;
            case "Performance":
                return RString2.performance;
            case "generatedAlbumArtColor":
                return RString2.generated_album_art_color;
            case "2layerColor":
                return RString2._2layer_color;
            case "maskMode":
                return RString2.mask_mode;
            case "keepAspectRatioAndCropToFit":
                return RString2.keep_aspect_ratio_and_crop_to_fit;
            case "gravity":
                return RString2.gravity;
            case "2layerScale":
                return RString2._2layer_scale;
            case "scaleIsUniform":
                return RString2.scale_is_uniform;
            case "blendModeContent":
                return RString2.blend_mode_content;
            case "lowerHz":
                return RString2.lower_hz;
            case "ShapePath":
                return RString2.shape_path;
            case "fontSize":
                return RString2.font_size;
            case "blurEnabled":
                return RString2.blur_enabled;
            case "introFadeColor":
                return RString2.intro_fade_color;
            case "scaleBlurAmount":
                return RString2.scale_blur_amount;
            case "reactionAccumulatedDelay":
                return RString2.reaction_accumulated_delay;
            case "generatedAlbumArtHintNoText":
                return RString2.generated_album_art_hint_no_text;
            case "visible":
                return RString2.visible;
            case "colorBlendOffset":
                return RString2.color_blend_offset;
            case "transparencyStrength":
                return RString2.transparency_strength;
            case "colorKeyEnabled":
                return RString2.color_key_enabled;
            case "vectorAngle":
                return RString2.vector_angle;
            case "Waveform":
                return RString2.waveform;
            case "mirrorSamples":
                return RString2.mirror_samples;
            case "waveBehaviour":
                return RString2.wave_behaviour;
            case "flipMirror":
                return RString2.flip_mirror;
            case "fixedHeight":
                return RString2.fixed_height;
            case "position":
                return RString2.position;
            case "measureAnimationSpeed":
                return RString2.measure_animation_speed;
            case "beatRangeValueHigher":
                return RString2.beat_range_value_higher;
            case "splitMultiplier":
                return RString2.split_multiplier;
            case "blurAmountMultiplier":
                return RString2.blur_amount_multiplier;
            case "blendMode":
                return RString2.blend_mode;
            case "showUnblurredContent":
                return RString2.show_unblurred_content;
            case "CountLimit":
                return RString2.count_limit;
            case "lifetime":
                return RString2.lifetime;
            case "mirrorX":
                return RString2.mirror_x;
            case "mirrorY":
                return RString2.mirror_y;
            case "particleScale":
                return RString2.particle_scale;
            case "beatRangeBarLast":
                return RString2.beat_range_bar_last;
            case "starAndEndGap":
                return RString2.star_and_end_gap;
            case "Segment1":
                return RString2.segment_1;
            case "Segment2":
                return RString2.segment_2;
            case "introOutro":
                return RString2.intro_outro;
            case "maxHeightScale":
                return RString2.max_height_scale;
            case "alignmentPosition":
                return RString2.alignment_position;
            case "perspectiveDepth":
                return RString2.perspective_depth;
            case "softness":
                return RString2.softness;
            case "outputMultiplier":
                return RString2.output_multiplier;
            case "relativeMotionMode":
                return RString2.relative_motion_mode;
            case "splitAmount":
                return RString2.split_amount;
            case "sizeAspectRatio":
                return RString2.size_aspect_ratio;
            case "verticalOrientation":
                return RString2.vertical_orientation;
            case "flipInput":
                return RString2.flip_input;
            case "splitColor0":
                return RString2.split_color_0;
            case "splitColor1":
                return RString2.split_color_1;
            case "splitColor2":
                return RString2.split_color_2;
            case "Behavior":
                return RString2.behavior;
            case "autoDetectColorKey":
                return RString2.auto_detect_color_key;
            case "filterStrength":
                return RString2.filter_strength;
            case "splitEffect":
                return RString2.split_effect;
            case "SpawnArea":
                return RString2.spawn_area;
            case "inputSize":
                return RString2.input_size;
            case "opacityStrength":
                return RString2.opacity_strength;
            case "mirrorMode":
                return RString2.mirror_mode;
            case "vectorRelativeToCenter":
                return RString2.vector_relative_to_center;
            case "audioProviderIndex":
                return RString2.audio_provider_index;
            case "appearance":
                return RString2.appearance;
            case "generatedAlbumArt":
                return RString2.generated_album_art;
            case "measureRot":
                return RString2.measure_rot;
            case "generatedAlbumArtHintShiftHue":
                return RString2.generated_album_art_hint_shift_hue;
            case "velocityAngle":
                return RString2.velocity_angle;
            case "minHeightScale":
                return RString2.min_height_scale;
            case "MaskImage":
                return RString2.mask_image;
            case "flipEveryOther":
                return RString2.flip_every_other;
            case "perspectiveFov":
                return RString2.perspective_fov;
            case "fadeInSize":
                return RString2.fade_in_size;
            case "speedRandom":
                return RString2.speed_random;
            case "1layerColor":
                return RString2._1layer_color;
            case "1layerScale":
                return RString2._1layer_scale;
            case "filterRadius":
                return RString2.filter_radius;
            case "ForceField":
                return RString2.force_field;
            default:
                return 0;
        }
    }

    public static String y(String str, String str2, Context context) {
        String string;
        boolean zIsDigit;
        if (str2 == null || str2.length() <= 0) {
            string = null;
        } else {
            int iW = w(str2);
            if (iW > 0) {
                string = context.getString(iW);
            } else {
                ("hint_" + i(str2)).replace(" ", "");
                string = str2;
            }
        }
        StringBuilder sb = new StringBuilder();
        int iX = x(str);
        if (iX > 0) {
            sb.append(context.getString(iX));
            if (string != null) {
                sb.append(" (");
                sb.append(string);
                sb.append(")");
            }
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        if (str.length() > 0) {
            char upperCase = Character.toUpperCase(str.charAt(0));
            sb.append(upperCase);
            sb2.append(Character.toLowerCase(upperCase));
            zIsDigit = Character.isDigit(upperCase);
        } else {
            zIsDigit = false;
        }
        for (int i2 = 1; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            boolean z2 = Character.isUpperCase(cCharAt) || Character.isDigit(cCharAt);
            if (zIsDigit && z2) {
                sb.append(' ');
                sb2.append("_");
            }
            sb.append(cCharAt);
            sb2.append(Character.toLowerCase(cCharAt));
            zIsDigit = !z2;
        }
        if (str2 != null && str2.length() > 0) {
            sb.append(" (");
            sb.append(str2);
            sb.append(')');
        }
        return sb.toString();
    }

    public static String z(String str, String str2, Context context) {
        return y(AbstractC0405Bb1.D(str, 95, str), null, context);
    }

    public boolean A() {
        return this.a != null;
    }

    public void B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.b = viewGroup.findViewById(RId2.view1RootView);
        this.c = (ViewGroup) viewGroup.findViewById(RId2.linearLayoutContent);
        this.a = (TextView) viewGroup.findViewById(RId2.txtElementTitle);
        ((ImageButton) viewGroup.findViewById(RId2.btnBack)).setOnClickListener(new k());
        ((ImageButton) viewGroup.findViewById(RId2.btnInfo)).setOnClickListener(new v());
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(RId2.btnResetElement);
        imageButton.setOnClickListener(new A());
        imageButton.setOnLongClickListener(new B());
        this.d = (Spinner) viewGroup.findViewById(RId2.spinnerVersion);
        this.e = new C();
        this.h.clear();
    }

    public void C(TextView textView, List list, String str, String str2) {
        CustomizeVisDialog customizeVisDialogK;
        AbstractC0441Bk1.a("hierarchyPath" + list + " propertyName: " + str + " value: " + str2);
        String str3 = "";
        if (this.c != null && textView != null) {
            textView.setText(str2 != null ? str2 : "");
        }
        if (list == null || str == null || (customizeVisDialogK = CustomizeVisDialog.k()) == null) {
            return;
        }
        PropertyGroup propertyGroupI = customizeVisDialogK.K.i(list);
        if (propertyGroupI != null) {
            if (str2 == null) {
                str2 = "";
            }
            propertyGroupI.l0(str, str2);
            customizeVisDialogK.s();
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            str3 = str3 + ((String) it.next());
        }
        AbstractC0441Bk1.c("invalid hierarchyPath: [" + str3 + "]");
    }

    public void E(PropertyGroup propertyGroup) {
        String strI;
        String strE;
        CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK != null && customizeVisDialogK.p() && A()) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(customizeVisDialogK.getActivity());
            this.i = propertyGroup;
            if (propertyGroup == null) {
                this.a.setText(RString2.nothing_to_show);
                this.c.removeAllViews();
                this.h.clear();
                return;
            }
            this.a.setText(propertyGroup.getName());
            this.f = -2;
            this.d.setOnItemSelectedListener(null);
            PropertyGroup propertyGroup2 = this.i;
            if (propertyGroup2 != null) {
                strI = propertyGroup2.getName();
                strE = this.i.E();
            } else {
                strI = "";
                strE = "";
            }
            ObjectPair objectPairH = customizeVisDialogK.h(strI, strE);
            if (((String[]) objectPairH.first).length > 1) {
                this.d.setVisibility(0);
                int iE = AbstractC0405Bb1.e((String[]) objectPairH.first, strE);
                int length = ((String[]) objectPairH.first).length;
                String[] strArr = new String[length];
                for (int i2 = 0; i2 < length; i2++) {
                    strArr[i2] = customizeVisDialogK.getResources().getString(RString2.vis_customization_ver_x, ((String[]) objectPairH.first)[i2]);
                }
                this.d.setAdapter((SpinnerAdapter) new ArrayAdapter(customizeVisDialogK.getActivity(), R.layout.simple_spinner_item, strArr));
                this.f = iE;
                if (iE >= 0) {
                    this.d.setSelection(iE, false);
                }
                customizeVisDialogK.e(this.d);
                this.d.setOnItemSelectedListener(this.e);
            } else {
                this.d.setVisibility(4);
            }
            this.c.removeAllViews();
            this.h.clear();
            Map<String, Object> mapD = propertyGroup.getSortedEntries();
            for (String str : mapD.keySet()) {
                C2138Rl0 c2138Rl0 = (C2138Rl0) mapD.get(str);
                View viewInflate = layoutInflaterFrom.inflate(RLayout.dialog_customize_vis_element_group, (ViewGroup) null);
                ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(RId2.linearLayoutContent);
                TextView textView = (TextView) viewInflate.findViewById(RId2.groupTitle);
                View viewFindViewById = viewInflate.findViewById(RId2.btnExpand);
                ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(RId2.groupHeader);
                if (D(customizeVisDialogK, layoutInflaterFrom, propertyGroup, viewGroup, c2138Rl0.F()) > 0) {
                    textView.setText(z(str, null, layoutInflaterFrom.getContext()));
                    this.c.addView(viewInflate);
                    viewGroup2.setOnClickListener(new D(viewGroup, viewFindViewById, str));
                    Boolean bool = (Boolean) this.g.get(str);
                    if (bool != null && !bool.booleanValue()) {
                        viewFindViewById.setRotation(0.0f);
                        viewGroup.setVisibility(8);
                    } else if (bool != null && bool.booleanValue()) {
                        viewFindViewById.setRotation(-90.0f);
                        viewGroup.setVisibility(0);
                    }
                }
            }
        }
    }

    public void F(boolean z2) {
        this.b.setVisibility(z2 ? 8 : 0);
    }

    public void g(PropertyGroup propertyGroup, String str, Action1 action1) {
        this.h.put(PropertyGroup.f(propertyGroup.k(), str), action1);
    }

    public Action1 h(List list, String str) {
        if (list == null || str == null) {
            return null;
        }
        return (Action1) this.h.get(PropertyGroup.f(list, str));
    }

    /* JADX INFO: renamed from: com.daaw.uv$C */
    public class C implements AdapterView.OnItemSelectedListener {
        public C() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.d(adapterView);
            if (C8887uv.this.i != null) {
                String strI = C8887uv.this.i.getName();
                String strE = C8887uv.this.i.E();
                ObjectPair objectPairH = customizeVisDialogK.h(strI, strE);
                String[] strArr = (String[]) objectPairH.first;
                String str = (String) objectPairH.second;
                if (i >= 0 && i < strArr.length) {
                    str = strArr[i];
                }
                if (ThemeSearchFilter.b(strE, str)) {
                    return;
                }
                C8887uv.this.i.setVersion(str);
                customizeVisDialogK.q();
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$F */
    public static class F implements AdapterView.OnItemSelectedListener {
        public final /* synthetic */ boolean[] B;
        public final /* synthetic */ String[] C;
        public final /* synthetic */ boolean D;
        public final /* synthetic */ PropertyGroup E;
        public final /* synthetic */ String F;
        public final /* synthetic */ Func0 G;
        public final /* synthetic */ PropertyGroup H;

        public F(boolean[] zArr, String[] strArr, boolean z, PropertyGroup propertyGroup, String str, Func0 kq, PropertyGroup propertyGroup2) {
            this.B = zArr;
            this.C = strArr;
            this.D = z;
            this.E = propertyGroup;
            this.F = str;
            this.G = kq;
            this.H = propertyGroup2;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.d(adapterView);
            if (!this.B[0] || i < 0 || i >= this.C.length) {
                return;
            }
            if (!this.D) {
                if (this.H.C().equals(this.C[i])) {
                    return;
                }
                this.H.setObjType(this.C[i]);
                customizeVisDialogK.q();
                return;
            }
            if (this.E.getString(this.F, "").equals(this.C[i])) {
                return;
            }
            this.E.setString(this.F, this.C[i]);
            customizeVisDialogK.q();
            Action1 action1 = (Action1) this.G.invoke();
            if (action1 != null) {
                action1.invoke(this);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$e, reason: case insensitive filesystem */
    public static class C8892e implements TextWatcher {
        public final /* synthetic */ int B;
        public final /* synthetic */ int C;
        public final /* synthetic */ PropertyGroup D;
        public final /* synthetic */ String E;
        public final /* synthetic */ Action1 F;
        public final /* synthetic */ EditText[] G;
        public final /* synthetic */ Func0 H;

        public C8892e(int i, int i2, PropertyGroup propertyGroup, String str, Action1 action1, EditText[] editTextArr, Func0 kq) {
            this.B = i;
            this.C = i2;
            this.D = propertyGroup;
            this.E = str;
            this.F = action1;
            this.G = editTextArr;
            this.H = kq;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.D.setInt(this.E, AbstractC0405Bb1.x(editable.toString(), this.B + (this.C / 2)));
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.F.invoke(this.G[0]);
            Action1 action1 = (Action1) this.H.invoke();
            if (action1 != null) {
                action1.invoke(null);
            }
        }

        public int hashCode() {
            return super.hashCode();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$h */
    public static class h implements TextWatcher {
        public final /* synthetic */ float B;
        public final /* synthetic */ float C;
        public final /* synthetic */ PropertyGroup D;
        public final /* synthetic */ String E;
        public final /* synthetic */ Action1 F;
        public final /* synthetic */ EditText[] G;
        public final /* synthetic */ Func0 H;

        public h(float f, float f2, PropertyGroup propertyGroup, String str, Action1 action1, EditText[] editTextArr, Func0 kq) {
            this.B = f;
            this.C = f2;
            this.D = propertyGroup;
            this.E = str;
            this.F = action1;
            this.G = editTextArr;
            this.H = kq;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.D.setFloat(this.E, AbstractC0405Bb1.v(editable.toString(), this.B + (this.C * 0.5f)));
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.F.invoke(this.G[0]);
            Action1 action1 = (Action1) this.H.invoke();
            if (action1 != null) {
                action1.invoke(null);
            }
        }

        public int hashCode() {
            return super.hashCode();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$m */
    public static class m implements TextWatcher {
        public final /* synthetic */ float B;
        public final /* synthetic */ float C;
        public final /* synthetic */ PropertyGroup D;
        public final /* synthetic */ String E;
        public final /* synthetic */ Action1 F;
        public final /* synthetic */ EditText[] G;
        public final /* synthetic */ Func0 H;

        public m(float f, float f2, PropertyGroup propertyGroup, String str, Action1 action1, EditText[] editTextArr, Func0 kq) {
            this.B = f;
            this.C = f2;
            this.D = propertyGroup;
            this.E = str;
            this.F = action1;
            this.G = editTextArr;
            this.H = kq;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            float fV = AbstractC0405Bb1.v(editable.toString(), this.B + (this.C * 0.5f));
            PropertyGroup propertyGroup = this.D;
            String str = this.E;
            float f = this.B;
            this.D.setVec2(this.E, new Vec2(fV, propertyGroup.getVec2(str, new Vec2(f, f)).y));
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.F.invoke(this.G[0]);
            Action1 action1 = (Action1) this.H.invoke();
            if (action1 != null) {
                action1.invoke(null);
            }
        }

        public int hashCode() {
            return super.hashCode();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$n */
    public static class n implements TextWatcher {
        public final /* synthetic */ float B;
        public final /* synthetic */ float C;
        public final /* synthetic */ PropertyGroup D;
        public final /* synthetic */ String E;
        public final /* synthetic */ Action1 F;
        public final /* synthetic */ EditText[] G;
        public final /* synthetic */ Func0 H;

        public n(float f, float f2, PropertyGroup propertyGroup, String str, Action1 action1, EditText[] editTextArr, Func0 kq) {
            this.B = f;
            this.C = f2;
            this.D = propertyGroup;
            this.E = str;
            this.F = action1;
            this.G = editTextArr;
            this.H = kq;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            float fV = AbstractC0405Bb1.v(editable.toString(), this.B + (this.C * 0.5f));
            PropertyGroup propertyGroup = this.D;
            String str = this.E;
            float f = this.B;
            this.D.setVec2(this.E, new Vec2(propertyGroup.getVec2(str, new Vec2(f, f)).x, fV));
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.F.invoke(this.G[0]);
            Action1 action1 = (Action1) this.H.invoke();
            if (action1 != null) {
                action1.invoke(null);
            }
        }

        public int hashCode() {
            return super.hashCode();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$p */
    public static class p implements TextWatcher {
        public final /* synthetic */ TextView B;
        public final /* synthetic */ PropertyGroup C;
        public final /* synthetic */ String D;
        public final /* synthetic */ Func0 E;

        public p(TextView textView, PropertyGroup propertyGroup, String str, Func0 kq) {
            this.B = textView;
            this.C = propertyGroup;
            this.D = str;
            this.E = kq;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            this.B.setText(string);
            this.C.l0(this.D, string);
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            Action1 action1 = (Action1) this.E.invoke();
            if (action1 != null) {
                action1.invoke(this);
            }
        }

        public int hashCode() {
            return super.hashCode();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.uv$w */
    public static class w implements TextWatcher {
        public final /* synthetic */ PropertyGroup B;
        public final /* synthetic */ String C;
        public final /* synthetic */ Action1 D;
        public final /* synthetic */ TextView[] E;
        public final /* synthetic */ Func0 F;

        public w(PropertyGroup propertyGroup, String str, Action1 action1, TextView[] textViewArr, Func0 kq) {
            this.B = propertyGroup;
            this.C = str;
            this.D = action1;
            this.E = textViewArr;
            this.F = kq;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.B.l0(this.C, editable.toString());
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.u();
            this.D.invoke(this.E[0]);
            Action1 action1 = (Action1) this.F.invoke();
            if (action1 != null) {
                action1.invoke(null);
            }
        }

        public int hashCode() {
            return super.hashCode();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
