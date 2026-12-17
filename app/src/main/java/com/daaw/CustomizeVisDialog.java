package com.daaw;

import android.R;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;
import com.daaw.EventAction2;
import com.daaw.EventAction1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.ov, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class CustomizeVisDialog extends DialogFragment {
    public static EventAction2 Q = new EventAction2();
    public static EventAction4 R = new EventAction4();
    public static EventAction4 S = new EventAction4();
    public static EventAction3 T = new EventAction3();
    public static EventAction3 U = new EventAction3();
    public static EventAction5 V = new EventAction5();
    public static EventAction3 W = new EventAction3();
    public static EventAction0 X = new EventAction0();
    public static EventAction0 Y = new EventAction0();
    public static EventAction3 Z = new EventAction3();
    public static EventFunc3 a0 = new EventFunc3();
    public static EventFunc1 b0 = new EventFunc1();
    public static EventAction2 c0 = new EventAction2();
    public static EventAction2 d0 = new EventAction2();
    public static EventAction4 e0 = new EventAction4();
    public static EventFunc1 f0 = new EventFunc1();
    public static WeakReference g0 = new WeakReference(null);
    public C7493pv E;
    public C8887uv F;
    public C9452wv G;
    public int J;
    public ThemeData K;
    public int arg1;
    public int B = 0;
    public int C = 268435455;
    public boolean D = false;
    public EventAction2 H = new EventAction2();
    public List I = new LinkedList();
    public boolean M = false;
    public C8696uE0 N = new C8696uE0(80);
    public ArrayList arg5 = null;
    public String arg6 = null;

    /* JADX INFO: renamed from: com.daaw.ov$a */
    public class a implements Func0 {
        public a() {
        }

        @Override // com.daaw.Func0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Action1 invoke() {
            CustomizeVisDialog customizeVisDialog = CustomizeVisDialog.this;
            return customizeVisDialog.F.h(customizeVisDialog.arg5, CustomizeVisDialog.this.arg6);
        }
    }

    /* JADX INFO: renamed from: com.daaw.ov$c */
    public class c implements EventAction1.Listener {
        public c() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0) {
        Integer num = (Integer) _p0;
            CustomizeVisDialog.d0.invoke(num, CustomizeVisDialog.this.K);
        }
    }

    /* JADX INFO: renamed from: com.daaw.ov$d */
    public class d implements EventAction1.Listener {
        public d() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0) {
        Integer num = (Integer) _p0;
            CustomizeVisDialog.c0.invoke(num, CustomizeVisDialog.this.K);
        }
    }

    /* JADX INFO: renamed from: com.daaw.ov$e */
    public static class e extends Dialog {
        public e(Context context, int i) {
            super(context, i);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            if (((Boolean) CustomizeVisDialog.b0.invoke(CustomizeVisDialog.k(), Boolean.FALSE)).booleanValue()) {
                return;
            }
            super.onBackPressed();
        }
    }

    /* JADX INFO: renamed from: com.daaw.ov$f */
    public class f implements Func0 {
        public f() {
        }

        @Override // com.daaw.Func0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Action1 invoke() {
            CustomizeVisDialog customizeVisDialog = CustomizeVisDialog.this;
            return customizeVisDialog.F.h(customizeVisDialog.arg5, CustomizeVisDialog.this.arg6);
        }
    }

    /* JADX INFO: renamed from: com.daaw.ov$g */
    public class g implements InterfaceC6408m2 {
        public g() {
        }

        @Override // com.daaw.InterfaceC6408m2
        public void a() {
            EventAction4 eventAction4 = CustomizeVisDialog.S;
            Integer numValueOf = Integer.valueOf(CustomizeVisDialog.this.arg1);
            CustomizeVisDialog customizeVisDialog = CustomizeVisDialog.this;
            eventAction4.invoke(numValueOf, customizeVisDialog.K, Integer.valueOf(customizeVisDialog.J), null);
        }
    }

    /* JADX INFO: renamed from: com.daaw.ov$h */
    public class h implements Func0 {
        public h() {
        }

        @Override // com.daaw.Func0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Action1 invoke() {
            CustomizeVisDialog customizeVisDialog = CustomizeVisDialog.this;
            return customizeVisDialog.F.h(customizeVisDialog.arg5, CustomizeVisDialog.this.arg6);
        }
    }

    public CustomizeVisDialog() {
        setStyle(2, 0);
        g0 = new WeakReference(this);
        this.E = new C7493pv();
        this.F = new C8887uv();
        this.G = new C9452wv();
    }

    public static CustomizeVisDialog j(Integer num, ThemeData themeData, String[] strArr) {
        CustomizeVisDialog customizeVisDialog = new CustomizeVisDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("arg1", num.intValue());
        bundle.putStringArray("arg2", strArr);
        bundle.putString("arg3", themeData.o());
        customizeVisDialog.setArguments(bundle);
        EditorHost.show(customizeVisDialog, "CustomizeVisDialog");
        return customizeVisDialog;
    }

    public static CustomizeVisDialog k() {
        return (CustomizeVisDialog) g0.get();
    }

    public static boolean o(FragmentManager fragmentManager) {
        fragmentManager.executePendingTransactions();
        return (k() == null || fragmentManager.findFragmentByTag("CustomizeVisDialog") == null) ? false : true;
    }

    public void A(PropertyGroup propertyGroup, String str, Action1 action1) {
        this.F.g(propertyGroup, str, action1);
    }

    public void d(AdapterView adapterView) {
        TextView textView = (TextView) adapterView.getChildAt(0);
        if (textView != null) {
            textView.setTextSize(2, 12.0f);
            textView.setTextColor(this.C);
        }
    }

    public void e(Spinner spinner) {
        TextView textView = (TextView) spinner.getSelectedView();
        if (textView != null) {
            textView.setTextSize(2, 12.0f);
            textView.setTextColor(this.C);
        }
    }

    public void f(PropertyGroup propertyGroup, String str) {
        CustomizeVisDialog customizeVisDialogK = k();
        if (customizeVisDialogK == null) {
            return;
        }
        e0.invoke(customizeVisDialogK, this.K, propertyGroup, str);
    }

    public void g(String str, String str2) {
        CustomizeVisDialog customizeVisDialogK = k();
        if (customizeVisDialogK == null) {
            return;
        }
        Z.invoke(customizeVisDialogK, str, str2);
    }

    public ObjectPair h(String str, String str2) {
        return (ObjectPair) a0.invoke(k(), str, str2, new ObjectPair(new String[0], ""));
    }

    public boolean i() {
        boolean z = this.G.c() && (this.D || this.E.k());
        v(null, null, null, null);
        return z;
    }

    public i l(int i2) {
        return this.E.j(i2);
    }

    public boolean m(int i2) {
        boolean z = false;
        boolean z2 = i2 == 1 && !this.D;
        boolean z3 = z2 != this.E.k();
        this.E.x(z2);
        if (!z2 && !this.D) {
            z = true;
        }
        this.F.F(z);
        i();
        return z3;
    }

    public boolean n(String str) {
        return ((Boolean) f0.invoke(str, Boolean.TRUE)).booleanValue();
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            W.invoke(k(), Integer.valueOf(i2), intent);
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, 0);
        this.H.subscribe(new b(), this.I);
        AbstractC2487Uu.evB.subscribe(new c(), this.I);
        AbstractC2487Uu.evA.subscribe(new d(), this.I);
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new e(getActivity(), getTheme());
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.B = getResources().getInteger(android.R.integer.config_shortAnimTime);
        this.C = androidx.core.content.ContextCompat.getColor(getActivity(), RColor.white_alpha_2);
        this.D = getResources().getBoolean(MC0.a);
        Bundle arguments = getArguments();
        this.arg1 = arguments.getInt("arg1");
        String[] stringArray = arguments.getStringArray("arg2");
        this.K = ThemeData.fromJson(arguments.getString("arg3"));
        this.J = 0;
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(RLayout.dialog_customize_vis, viewGroup, false);
        this.G.e(layoutInflater, viewGroup2, bundle, getActivity());
        if (bundle != null) {
            this.E.r(bundle.getInt("arg4", -1));
            this.arg5 = bundle.getStringArrayList("arg5");
            this.arg6 = bundle.getString("arg6");
            this.G.g(this.K.i(this.arg5), this.arg6, new f());
        }
        this.E.m(layoutInflater, viewGroup2, bundle, getActivity(), stringArray);
        this.M = false;
        C7493pv c7493pv = this.E;
        c7493pv.y(c7493pv.l);
        this.M = true;
        this.F.B(layoutInflater, viewGroup2, bundle);
        this.M = false;
        C7493pv c7493pv2 = this.E;
        c7493pv2.r(c7493pv2.l);
        this.M = false;
        this.E.q(this.K);
        this.M = true;
        return viewGroup2;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        this.H.unsubscribeAll(this.I);
        AbstractC2487Uu.evB.unsubscribeAll(this.I);
        AbstractC2487Uu.evA.unsubscribeAll(this.I);
        this.I.clear();
        super.onDestroy();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDestroyView() {
        if (this.K != null) {
            getArguments().putString("arg3", this.K.o());
        }
        super.onDestroyView();
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        s();
        Y.invoke();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        CustomizeVisDialog customizeVisDialogK = k();
        if (customizeVisDialogK == null || !customizeVisDialogK.equals(this)) {
            return;
        }
        X.invoke();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("arg4", this.E.l);
        bundle.putStringArrayList("arg5", this.arg5);
        bundle.putString("arg6", this.arg6);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(-1, -1);
                if (android.os.Build.VERSION.SDK_INT >= 35) {
                    // what Android 15+ gives 1.2's window (built for Android 16): it reaches beside the camera notch
                    android.view.WindowManager.LayoutParams lp = window.getAttributes();
                    lp.layoutInDisplayCutoutMode = android.view.WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS;
                    window.setAttributes(lp);
                }
            }
            dialog.setCancelable(true);
            dialog.setCanceledOnTouchOutside(true);
        }
    }

    public boolean p() {
        return getActivity() != null;
    }

    public void q() {
        if (this.M && this.K != null) {
            S.invoke(Integer.valueOf(this.arg1), this.K, Integer.valueOf(this.J), this.H);
        }
    }

    public void r(boolean z) {
        if (this.M && this.K != null) {
            AbstractC0441Bk1.c("onCompositionChanged invoke");
            S.invoke(Integer.valueOf(this.arg1), this.K, Integer.valueOf(this.J), z ? this.H : null);
        }
    }

    public void s() {
        T.invoke(Integer.valueOf(this.arg1), this.K, Integer.valueOf(this.J));
    }

    public void t(TextView textView, List list, String str, String str2) {
        this.F.C(textView, list, str, str2);
        C7493pv c7493pv = this.E;
        c7493pv.r(c7493pv.l);
        Action1 action1H = this.F.h(list, str);
        if (action1H != null) {
            action1H.invoke(null);
        }
    }

    public void u() {
        if (this.M && this.K != null) {
            this.N.a(new g());
            C7493pv c7493pv = this.E;
            c7493pv.E(c7493pv.l);
        }
    }

    public void v(PropertyGroup propertyGroup, String str, View view, Action1 action1) {
        this.arg5 = propertyGroup != null ? propertyGroup.k() : null;
        this.arg6 = str;
        this.G.g(propertyGroup, str, new h());
    }

    public void w(int i2, boolean z) {
        i iVarL = l(i2);
        U.invoke(Integer.valueOf(this.arg1), Integer.valueOf(iVarL != null ? iVarL.b : -1), Boolean.valueOf(z));
    }

    public void x(ThemeData themeData, boolean z, int i2) {
        this.K = themeData;
        this.M = false;
        this.E.q(themeData);
        C7493pv c7493pv = this.E;
        c7493pv.r(c7493pv.l);
        this.G.g(themeData.i(this.arg5), this.arg6, new a());
        this.M = true;
        if (z) {
            this.E.v();
        } else if (i2 > -1) {
            this.E.w(i2);
        }
    }

    public void y(PropertyGroup propertyGroup) {
        this.F.E(propertyGroup);
    }

    public void z(int i2) {
        this.E.u(i2);
    }

    /* JADX INFO: renamed from: com.daaw.ov$i */
    public static class i {
        public String a;
        public int b;
        public ElementProperties c;
        public PropertyGroup d;

        public i(String str, ElementProperties elementProperties, int i, boolean z) {
            this.a = str;
            this.b = i;
            this.c = elementProperties;
        }

        public ElementProperties a() {
            return this.c;
        }

        public PropertyGroup b() {
            return this.d;
        }

        public String c() {
            PropertyGroup propertyGroup = this.d;
            return propertyGroup == null ? "" : propertyGroup.getTagValue();
        }

        public boolean d() {
            return this.c != null;
        }

        public i(String str, PropertyGroup propertyGroup, int i) {
            this.a = str;
            this.b = i;
            this.d = propertyGroup;
        }
    }

    /* JADX INFO: renamed from: com.daaw.ov$b */
    public static class b implements EventAction2.Listener {
        public b() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Object _p0, Object _p1) {
        Integer num = (Integer) _p0;
        ThemeData themeData = (ThemeData) _p1;
        }
    }
}
