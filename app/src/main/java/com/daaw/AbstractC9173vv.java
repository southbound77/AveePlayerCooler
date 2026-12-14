package com.daaw;

import android.R;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.daaw.MeasureTypes;
import java.util.Locale;

/* JADX INFO: renamed from: com.daaw.vv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9173vv extends C8887uv {

    /* JADX INFO: renamed from: com.daaw.vv$a */
    public class a implements View.OnClickListener {
        public final /* synthetic */ PropertyGroup B;
        public final /* synthetic */ String C;
        public final /* synthetic */ ValueCurve D;
        public final /* synthetic */ float E;
        public final /* synthetic */ CustomizeVisDialog F;

        public a(PropertyGroup propertyGroup, String str, ValueCurve valueCurve, float f, CustomizeVisDialog customizeVisDialog) {
            this.B = propertyGroup;
            this.C = str;
            this.D = valueCurve;
            this.E = f;
            this.F = customizeVisDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ValueCurve valueCurveT = this.B.getCurve(this.C, new ValueCurve(this.D));
            float f = this.E;
            this.B.setCurve(this.C, new ValueCurve(valueCurveT, new MeasureBinding("Constant", f, f)));
            this.F.q();
        }
    }

    /* JADX INFO: renamed from: com.daaw.vv$b */
    public class b implements View.OnClickListener {
        public final /* synthetic */ PropertyGroup B;
        public final /* synthetic */ String C;
        public final /* synthetic */ ValueCurve D;
        public final /* synthetic */ CustomizeVisDialog E;

        public b(PropertyGroup propertyGroup, String str, ValueCurve valueCurve, CustomizeVisDialog customizeVisDialog) {
            this.B = propertyGroup;
            this.C = str;
            this.D = valueCurve;
            this.E = customizeVisDialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ValueCurve valueCurveT = this.B.getCurve(this.C, new ValueCurve(this.D));
            if (valueCurveT.h() > 1) {
                this.B.setCurve(this.C, new ValueCurve(valueCurveT, 0, valueCurveT.h() - 1));
                this.E.q();
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.vv$c */
    public class c implements Action1 {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ PropertyGroup b;
        public final /* synthetic */ String c;
        public final /* synthetic */ ValueCurve d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ TextView f;
        public final /* synthetic */ ViewGroup g;
        public final /* synthetic */ View h;
        public final /* synthetic */ View i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float l;
        public final /* synthetic */ boolean m;
        public final /* synthetic */ int n;
        public final /* synthetic */ SeekBar[] o;
        public final /* synthetic */ SeekBar[] p;
        public final /* synthetic */ EditText[] q;
        public final /* synthetic */ EditText[] r;
        public final /* synthetic */ Spinner[] s;
        public final /* synthetic */ String[] t;
        public final /* synthetic */ TextView[] u;
        public final /* synthetic */ TextView[] v;

        public c(boolean[] zArr, PropertyGroup propertyGroup, String str, ValueCurve valueCurve, boolean z, TextView textView, ViewGroup viewGroup, View view, View view2, float f, float f2, float f3, boolean z2, int i, SeekBar[] seekBarArr, SeekBar[] seekBarArr2, EditText[] editTextArr, EditText[] editTextArr2, Spinner[] spinnerArr, String[] strArr, TextView[] textViewArr, TextView[] textViewArr2) {
            this.a = zArr;
            this.b = propertyGroup;
            this.c = str;
            this.d = valueCurve;
            this.e = z;
            this.f = textView;
            this.g = viewGroup;
            this.h = view;
            this.i = view2;
            this.j = f;
            this.k = f2;
            this.l = f3;
            this.m = z2;
            this.n = i;
            this.o = seekBarArr;
            this.p = seekBarArr2;
            this.q = editTextArr;
            this.r = editTextArr2;
            this.s = spinnerArr;
            this.t = strArr;
            this.u = textViewArr;
            this.v = textViewArr2;
        }

        @Override // com.daaw.Action1
        public void invoke(Object obj) {
            boolean[] zArr = this.a;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            ValueCurve valueCurveT = this.b.getCurve(this.c, new ValueCurve(this.d));
            if (this.e) {
                this.f.setText(valueCurveT.d(this.g.getContext()));
            } else {
                this.f.setText(valueCurveT.e(this.g.getContext()));
            }
            AbstractC3995dT0.a(this.h, this.i, (this.j - this.k) / this.l, (valueCurveT.f() - this.k) / this.l);
            if (this.m) {
                for (int i = 0; i < this.n; i++) {
                    MeasureBinding measureBindingG = valueCurveT.g(i);
                    MeasureTypes.a aVarE = MeasureTypes.e(measureBindingG.e());
                    boolean z = aVarE == null || this.e || aVarE.d;
                    if (z) {
                        Vec2 vec2G = measureBindingG.g();
                        if (!this.o[i].equals(obj)) {
                            this.o[i].setProgress((int) ((vec2G.x - this.k) / this.l));
                        }
                        if (!this.p[i].equals(obj)) {
                            this.p[i].setProgress((int) ((vec2G.y - this.k) / this.l));
                        }
                        if (!this.q[i].equals(obj)) {
                            this.q[i].setText(String.format(Locale.US, "%.3f", Float.valueOf(vec2G.x)));
                        }
                        if (!this.r[i].equals(obj)) {
                            this.r[i].setText(String.format(Locale.US, "%.3f", Float.valueOf(vec2G.y)));
                        }
                    } else {
                        float f = measureBindingG.f();
                        if (!this.o[i].equals(obj)) {
                            this.o[i].setProgress((int) ((f - this.k) / this.l));
                        }
                        if (!this.q[i].equals(obj)) {
                            this.q[i].setText(String.format(Locale.US, "%.3f", Float.valueOf(f)));
                        }
                    }
                    if (!this.s[i].equals(obj)) {
                        this.s[i].setSelection(AbstractC0405Bb1.e(this.t, measureBindingG.e()), false);
                    }
                    if (aVarE != null) {
                        this.u[i].setText(AbstractC9173vv.I(aVarE.b, this.g.getContext()));
                        this.v[i].setText(AbstractC9173vv.I(aVarE.c, this.g.getContext()));
                    } else {
                        this.u[i].setText("");
                        this.v[i].setText("");
                    }
                    int i2 = 8;
                    this.p[i].setVisibility(z ? 0 : 8);
                    this.r[i].setVisibility(z ? 0 : 8);
                    TextView textView = this.v[i];
                    if (z) {
                        i2 = 0;
                    }
                    textView.setVisibility(i2);
                }
            }
            this.a[0] = false;
        }
    }

    public static void H(CustomizeVisDialog customizeVisDialog, LayoutInflater layoutInflater, PropertyGroup propertyGroup, boolean z, Func0 kq, ViewGroup viewGroup, boolean z2, String str, String str2, float f2, float f3, float f4) {
        EditText[] editTextArr;
        Spinner[] spinnerArr;
        EditText[] editTextArr2;
        TextView[] textViewArr;
        String str3 = str2;
        ValueCurve valueCurve = new ValueCurve(new MeasureBinding("Constant", f2, f2));
        String[] strArr = z2 ? MeasureTypes.b : MeasureTypes.a;
        ValueCurve valueCurveT = propertyGroup.getCurve(str3, new ValueCurve(valueCurve));
        if (valueCurveT.h() == 0) {
            valueCurveT = new ValueCurve(valueCurve);
            propertyGroup.setCurve(str3, valueCurveT);
        }
        ValueCurve valueCurve2 = valueCurveT;
        View viewInflate = View.inflate(customizeVisDialog.getActivity(), z ? RLayout.dialog_customize_vis_elementdetail_var_bar : RLayout.dialog_customize_vis_element_var_bar, null);
        ((TextView) viewInflate.findViewById(RId2.title)).setText(str);
        TextView textView = (TextView) viewInflate.findViewById(RId2.txtValue);
        View viewFindViewById = viewInflate.findViewById(RId2.lineBarBg);
        View viewFindViewById2 = viewInflate.findViewById(RId2.lineBarValue);
        int iH = valueCurve2.h();
        SeekBar[] seekBarArr = new SeekBar[iH];
        SeekBar[] seekBarArr2 = new SeekBar[iH];
        EditText[] editTextArr3 = new EditText[iH];
        EditText[] editTextArr4 = new EditText[iH];
        TextView[] textViewArr2 = new TextView[iH];
        TextView[] textViewArr3 = new TextView[iH];
        Spinner[] spinnerArr2 = new Spinner[iH];
        if (z) {
            Button button = (Button) viewInflate.findViewById(RId2.btnAdd);
            Button button2 = (Button) viewInflate.findViewById(RId2.btnRemove);
            ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(RId2.varContainer);
            textViewArr = textViewArr3;
            editTextArr2 = editTextArr4;
            spinnerArr = spinnerArr2;
            editTextArr = editTextArr3;
            a aVar = new a(propertyGroup, str3, valueCurve, f2, customizeVisDialog);
            str3 = str3;
            button.setOnClickListener(aVar);
            button2.setOnClickListener(new b(propertyGroup, str3, valueCurve, customizeVisDialog));
            int i = 0;
            while (i < iH) {
                MeasureBinding measureBindingG = valueCurve2.g(i);
                int i2 = i;
                View viewInflate2 = View.inflate(customizeVisDialog.getActivity(), RLayout.dialog_customize_vis_element_var_bar_elem, null);
                seekBarArr[i2] = (SeekBar) viewInflate2.findViewById(RId2.seekBar);
                seekBarArr2[i2] = (SeekBar) viewInflate2.findViewById(RId2.seekBar2);
                editTextArr[i2] = (EditText) viewInflate2.findViewById(RId2.editTxt);
                editTextArr2[i2] = (EditText) viewInflate2.findViewById(RId2.editTxt2);
                textViewArr2[i2] = (TextView) viewInflate2.findViewById(RId2.hintA);
                textViewArr[i2] = (TextView) viewInflate2.findViewById(RId2.hintB);
                spinnerArr[i2] = (Spinner) viewInflate2.findViewById(RId2.spinnerType);
                viewGroup2.addView(viewInflate2);
                int i3 = (int) ((f3 - f2) / f4);
                seekBarArr[i2].setMax(i3);
                seekBarArr2[i2].setMax(i3);
                int iE = AbstractC0405Bb1.e(strArr, measureBindingG.e());
                String[] strArr2 = new String[strArr.length];
                ValueCurve valueCurve3 = valueCurve;
                for (int i4 = 0; i4 < strArr.length; i4++) {
                    int iA = MeasureTypes.a(strArr[i4]);
                    if (iA > 0) {
                        strArr2[i4] = viewInflate2.getContext().getString(iA);
                    } else {
                        String str4 = strArr[i4];
                        strArr2[i4] = strArr[i4];
                    }
                }
                spinnerArr[i2].setAdapter((SpinnerAdapter) new ArrayAdapter(customizeVisDialog.getActivity(), R.layout.simple_spinner_item, strArr2));
                if (iE >= 0) {
                    spinnerArr[i2].setSelection(iE, false);
                }
                customizeVisDialog.e(spinnerArr[i2]);
                i = i2 + 1;
                valueCurve = valueCurve3;
            }
        } else {
            editTextArr = editTextArr3;
            spinnerArr = spinnerArr2;
            editTextArr2 = editTextArr4;
            textViewArr = textViewArr3;
        }
        ValueCurve valueCurve4 = valueCurve;
        boolean[] zArr = {false};
        String str5 = str3;
        Spinner[] spinnerArr3 = spinnerArr;
        EditText[] editTextArr5 = editTextArr2;
        c cVar = new c(zArr, propertyGroup, str5, valueCurve4, z2, textView, viewGroup, viewFindViewById, viewFindViewById2, f3, f2, f4, z, iH, seekBarArr, seekBarArr2, editTextArr, editTextArr5, spinnerArr3, strArr, textViewArr2, textViewArr);
        boolean[] zArr2 = zArr;
        ValueCurve valueCurve5 = valueCurve4;
        SeekBar[] seekBarArr3 = seekBarArr;
        Action1 action1L = C8887uv.l(customizeVisDialog, propertyGroup, z, viewInflate, str5, cVar);
        if (z) {
            int i5 = 0;
            while (i5 < iH) {
                boolean[] zArr3 = zArr2;
                int i6 = i5;
                seekBarArr3[i5].setOnSeekBarChangeListener(new d(zArr3, f4, f2, propertyGroup, str2, valueCurve5, i6, customizeVisDialog, action1L, seekBarArr3, kq));
                seekBarArr2[i6].setOnSeekBarChangeListener(new e(zArr3, f4, f2, propertyGroup, str2, valueCurve5, i6, customizeVisDialog, action1L, seekBarArr2, kq));
                editTextArr[i6].addTextChangedListener(new f(zArr3, f2, f3, propertyGroup, str2, valueCurve5, i6, customizeVisDialog, action1L, editTextArr, kq));
                editTextArr5[i6].addTextChangedListener(new g(zArr3, f2, f3, propertyGroup, str2, valueCurve5, i6, customizeVisDialog, action1L, editTextArr5, kq));
                Spinner spinner = spinnerArr3[i6];
                ValueCurve valueCurve6 = valueCurve5;
                Action1 action1 = action1L;
                action1L = action1;
                valueCurve5 = valueCurve6;
                spinner.setOnItemSelectedListener(new h(customizeVisDialog, strArr, propertyGroup, str2, valueCurve6, i6, action1, spinnerArr3, kq));
                i5 = i6 + 1;
                zArr2 = zArr3;
                seekBarArr3 = seekBarArr3;
            }
        }
        viewGroup.addView(viewInflate);
    }

    public static String I(String str, Context context) {
        int iW = C8887uv.w(str);
        return (iW <= 0 || context == null) ? str : context.getString(iW);
    }

    /* JADX INFO: renamed from: com.daaw.vv$d */
    public class d implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ PropertyGroup d;
        public final /* synthetic */ String e;
        public final /* synthetic */ ValueCurve f;
        public final /* synthetic */ int g;
        public final /* synthetic */ CustomizeVisDialog h;
        public final /* synthetic */ Action1 i;
        public final /* synthetic */ SeekBar[] j;
        public final /* synthetic */ Func0 k;

        public d(boolean[] zArr, float f, float f2, PropertyGroup propertyGroup, String str, ValueCurve valueCurve, int i, CustomizeVisDialog customizeVisDialog, Action1 action1, SeekBar[] seekBarArr, Func0 kq) {
            this.a = zArr;
            this.b = f;
            this.c = f2;
            this.d = propertyGroup;
            this.e = str;
            this.f = valueCurve;
            this.g = i;
            this.h = customizeVisDialog;
            this.i = action1;
            this.j = seekBarArr;
            this.k = kq;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (!this.a[0] && z) {
                float f = (i * this.b) + this.c;
                ValueCurve valueCurveT = this.d.getCurve(this.e, new ValueCurve(this.f));
                if (this.g >= valueCurveT.h()) {
                    return;
                }
                MeasureBinding measureBindingG = valueCurveT.g(this.g);
                valueCurveT.k(this.g, new MeasureBinding(measureBindingG.e(), f, measureBindingG.g().y));
                this.d.setCurve(this.e, valueCurveT);
                this.h.u();
                this.i.invoke(this.j[this.g]);
                Action1 action1 = (Action1) this.k.invoke();
                if (action1 != null) {
                    action1.invoke(null);
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.vv$e */
    public class e implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ boolean[] a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ PropertyGroup d;
        public final /* synthetic */ String e;
        public final /* synthetic */ ValueCurve f;
        public final /* synthetic */ int g;
        public final /* synthetic */ CustomizeVisDialog h;
        public final /* synthetic */ Action1 i;
        public final /* synthetic */ SeekBar[] j;
        public final /* synthetic */ Func0 k;

        public e(boolean[] zArr, float f, float f2, PropertyGroup propertyGroup, String str, ValueCurve valueCurve, int i, CustomizeVisDialog customizeVisDialog, Action1 action1, SeekBar[] seekBarArr, Func0 kq) {
            this.a = zArr;
            this.b = f;
            this.c = f2;
            this.d = propertyGroup;
            this.e = str;
            this.f = valueCurve;
            this.g = i;
            this.h = customizeVisDialog;
            this.i = action1;
            this.j = seekBarArr;
            this.k = kq;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (!this.a[0] && z) {
                float f = (i * this.b) + this.c;
                ValueCurve valueCurveT = this.d.getCurve(this.e, new ValueCurve(this.f));
                if (this.g >= valueCurveT.h()) {
                    return;
                }
                MeasureBinding measureBindingG = valueCurveT.g(this.g);
                valueCurveT.k(this.g, new MeasureBinding(measureBindingG.e(), measureBindingG.g().x, f));
                this.d.setCurve(this.e, valueCurveT);
                this.h.u();
                this.i.invoke(this.j[this.g]);
                Action1 action1 = (Action1) this.k.invoke();
                if (action1 != null) {
                    action1.invoke(null);
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.vv$h */
    public class h implements AdapterView.OnItemSelectedListener {
        public final /* synthetic */ CustomizeVisDialog B;
        public final /* synthetic */ String[] C;
        public final /* synthetic */ PropertyGroup D;
        public final /* synthetic */ String E;
        public final /* synthetic */ ValueCurve F;
        public final /* synthetic */ int G;
        public final /* synthetic */ Action1 H;
        public final /* synthetic */ Spinner[] I;
        public final /* synthetic */ Func0 J;

        public h(CustomizeVisDialog customizeVisDialog, String[] strArr, PropertyGroup propertyGroup, String str, ValueCurve valueCurve, int i, Action1 action1, Spinner[] spinnerArr, Func0 kq) {
            this.B = customizeVisDialog;
            this.C = strArr;
            this.D = propertyGroup;
            this.E = str;
            this.F = valueCurve;
            this.G = i;
            this.H = action1;
            this.I = spinnerArr;
            this.J = kq;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
        @Override // android.widget.AdapterView.OnItemSelectedListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onItemSelected(android.widget.AdapterView r1, android.view.View r2, int r3, long r4) {
            /*
                r0 = this;
                com.daaw.ov r2 = r0.B
                r2.d(r1)
                if (r3 < 0) goto Lf
                java.lang.String[] r1 = r0.C
                int r2 = r1.length
                if (r3 >= r2) goto Lf
                r1 = r1[r3]
                goto L11
            Lf:
                java.lang.String r1 = "Constant"
            L11:
                com.daaw.Vu r2 = r0.D
                java.lang.String r3 = r0.E
                com.daaw.Lf0 r4 = new com.daaw.Lf0
                com.daaw.Lf0 r5 = r0.F
                r4.<init>(r5)
                com.daaw.Lf0 r2 = r2.t(r3, r4)
                int r3 = r0.G
                int r4 = r2.h()
                if (r3 < r4) goto L29
                goto L62
            L29:
                int r3 = r0.G
                com.daaw.Lh0 r3 = r2.g(r3)
                int r4 = r0.G
                com.daaw.Lh0 r5 = new com.daaw.Lh0
                com.daaw.Lc1 r3 = r3.g()
                r5.<init>(r1, r3)
                r2.k(r4, r5)
                com.daaw.Vu r1 = r0.D
                java.lang.String r3 = r0.E
                r1.c0(r3, r2)
                com.daaw.ov r1 = r0.B
                r1.u()
                com.daaw.j2 r1 = r0.H
                android.widget.Spinner[] r2 = r0.I
                int r3 = r0.G
                r2 = r2[r3]
                r1.a(r2)
                com.daaw.Func0 r1 = r0.J
                java.lang.Object r1 = r1.a()
                com.daaw.j2 r1 = (com.daaw.Action1) r1
                if (r1 == 0) goto L62
                r2 = 0
                r1.a(r2)
            L62:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.daaw.AbstractC9173vv.h.onItemSelected(android.widget.AdapterView, android.view.View, int, long):void");
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: renamed from: com.daaw.vv$f */
    public class f implements TextWatcher {
        public final /* synthetic */ boolean[] B;
        public final /* synthetic */ float C;
        public final /* synthetic */ float D;
        public final /* synthetic */ PropertyGroup E;
        public final /* synthetic */ String F;
        public final /* synthetic */ ValueCurve G;
        public final /* synthetic */ int H;
        public final /* synthetic */ CustomizeVisDialog I;
        public final /* synthetic */ Action1 J;
        public final /* synthetic */ EditText[] K;
        public final /* synthetic */ Func0 L;

        public f(boolean[] zArr, float f, float f2, PropertyGroup propertyGroup, String str, ValueCurve valueCurve, int i, CustomizeVisDialog customizeVisDialog, Action1 action1, EditText[] editTextArr, Func0 kq) {
            this.B = zArr;
            this.C = f;
            this.D = f2;
            this.E = propertyGroup;
            this.F = str;
            this.G = valueCurve;
            this.H = i;
            this.I = customizeVisDialog;
            this.J = action1;
            this.K = editTextArr;
            this.L = kq;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (this.B[0]) {
                return;
            }
            float fV = AbstractC0405Bb1.v(editable.toString(), this.C + (this.D * 0.5f));
            ValueCurve valueCurveT = this.E.getCurve(this.F, new ValueCurve(this.G));
            if (this.H >= valueCurveT.h()) {
                return;
            }
            MeasureBinding measureBindingG = valueCurveT.g(this.H);
            valueCurveT.k(this.H, new MeasureBinding(measureBindingG.e(), fV, measureBindingG.g().y));
            this.E.setCurve(this.F, valueCurveT);
            this.I.u();
            this.J.invoke(this.K[this.H]);
            Action1 action1 = (Action1) this.L.invoke();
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

    /* JADX INFO: renamed from: com.daaw.vv$g */
    public class g implements TextWatcher {
        public final /* synthetic */ boolean[] B;
        public final /* synthetic */ float C;
        public final /* synthetic */ float D;
        public final /* synthetic */ PropertyGroup E;
        public final /* synthetic */ String F;
        public final /* synthetic */ ValueCurve G;
        public final /* synthetic */ int H;
        public final /* synthetic */ CustomizeVisDialog I;
        public final /* synthetic */ Action1 J;
        public final /* synthetic */ EditText[] K;
        public final /* synthetic */ Func0 L;

        public g(boolean[] zArr, float f, float f2, PropertyGroup propertyGroup, String str, ValueCurve valueCurve, int i, CustomizeVisDialog customizeVisDialog, Action1 action1, EditText[] editTextArr, Func0 kq) {
            this.B = zArr;
            this.C = f;
            this.D = f2;
            this.E = propertyGroup;
            this.F = str;
            this.G = valueCurve;
            this.H = i;
            this.I = customizeVisDialog;
            this.J = action1;
            this.K = editTextArr;
            this.L = kq;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (this.B[0]) {
                return;
            }
            float fV = AbstractC0405Bb1.v(editable.toString(), this.C + (this.D * 0.5f));
            ValueCurve valueCurveT = this.E.getCurve(this.F, new ValueCurve(this.G));
            if (this.H >= valueCurveT.h()) {
                return;
            }
            MeasureBinding measureBindingG = valueCurveT.g(this.H);
            valueCurveT.k(this.H, new MeasureBinding(measureBindingG.e(), measureBindingG.g().x, fV));
            this.E.setCurve(this.F, valueCurveT);
            this.I.u();
            this.J.invoke(this.K[this.H]);
            Action1 action1 = (Action1) this.L.invoke();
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
