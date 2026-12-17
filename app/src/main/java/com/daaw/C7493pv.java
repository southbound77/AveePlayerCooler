package com.daaw;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.daaw.C3290av;
import com.daaw.C3569bv;
import com.daaw.C9814yD;
import com.daaw.CustomizeVisDialog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.pv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C7493pv {
    public ScrollView a;
    public RecyclerView b;
    public View c;
    public View d;
    public View e;
    public ImageButton f;
    public ImageButton g;
    public GridLayout h;
    public C3290av i;
    public C3569bv j;
    public final List k = new ArrayList();
    public int l = -1;

    /* JADX INFO: renamed from: com.daaw.pv$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7493pv.this.e.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7493pv.this.a.fullScroll(130);
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7493pv.this.d.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7493pv.this.a.fullScroll(130);
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7493pv.this.h();
            C7493pv.this.A();
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7493pv.this.g();
            C7493pv.this.B();
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$g */
    public static class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            CustomizeVisDialog.Q.invoke(Integer.valueOf(customizeVisDialogK.arg1), customizeVisDialogK.K);
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$h */
    public class h implements View.OnClickListener {
        public final /* synthetic */ String[] B;

        public h(String[] strArr) {
            this.B = strArr;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            int iIntValue = ((Integer) view.getTag()).intValue();
            String[] strArr = this.B;
            if (iIntValue < strArr.length) {
                CustomizeVisDialog.R.invoke(Integer.valueOf(customizeVisDialogK.arg1), Integer.valueOf(C7493pv.this.l), customizeVisDialogK.K, strArr[iIntValue]);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$i */
    public class i implements Func0 {
        public i() {
        }

        @Override // com.daaw.Func0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean invoke() {
            return Boolean.valueOf(C7493pv.this.i.A());
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$j */
    public class j implements C9814yD.b {
        public j() {
        }

        @Override // com.daaw.C9814yD.b
        public void a(int i, int i2) {
            int iMin = Math.min(C7493pv.this.k.size() - 1, Math.max(i2, 1));
            if (i == iMin) {
                return;
            }
            C7493pv c7493pv = C7493pv.this;
            int i3 = c7493pv.l;
            CustomizeVisDialog.i iVar = (i3 < 0 || i3 >= c7493pv.k.size()) ? null : (CustomizeVisDialog.i) C7493pv.this.k.get(C7493pv.this.l);
            CustomizeVisDialog.i iVar2 = (CustomizeVisDialog.i) C7493pv.this.k.get(i);
            C7493pv.this.k.remove(i);
            C7493pv.this.k.add(iMin, iVar2);
            C7493pv c7493pv2 = C7493pv.this;
            c7493pv2.l = iVar != null ? c7493pv2.k.indexOf(iVar) : -1;
            C7493pv c7493pv3 = C7493pv.this;
            c7493pv3.D(c7493pv3.k, true);
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$k */
    public static class k implements C3290av.c {
        public final /* synthetic */ C9814yD a;

        public k(C9814yD c9814yD) {
            this.a = c9814yD;
        }

        @Override // com.daaw.C3290av.c
        public void a(View view) {
            this.a.m(view);
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$l */
    public class l implements C3290av.d {
        public l() {
        }

        @Override // com.daaw.C3290av.d
        public boolean a(int i, View view) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return false;
            }
            customizeVisDialogK.m(1);
            C7493pv.this.s(i, true);
            C7493pv.this.j.J(i, view);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.daaw.pv$m */
    public class m implements C3290av.d {
        public m() {
        }

        @Override // com.daaw.C3290av.d
        public boolean a(int i, View view) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return false;
            }
            customizeVisDialogK.m(1);
            C7493pv.this.s(i, true);
            C7493pv.this.j.J(i, view);
            return true;
        }
    }

    public static String C(String str, Context context) {
        int i2;
        return (context != null && (i2 = i(str)) > 0) ? context.getString(i2) : str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    /** 1.2.252 code (jadx could not decompile this string switch; rebuilt from its bytecode). */
    public static int i(String str) {
        if (str == null) {
            return -1;
        }
        switch (str) {
            case "AudioProvider":
                return com.southbound.aveecooler.R.string.add_audio_data_provider;
            case "Bars":
                return com.southbound.aveecooler.R.string.add_segment;
            case "Text":
                return com.southbound.aveecooler.R.string.add_text;
            case "RgbSplitEffect":
                return com.southbound.aveecooler.R.string.add_rgb_split_effect;
            case "Image":
                return com.southbound.aveecooler.R.string.add_image;
            case "BlurEffect":
                return com.southbound.aveecooler.R.string.add_blur_effect;
            case "Particles":
                return com.southbound.aveecooler.R.string.add_particles;
            case "Composition":
                return com.southbound.aveecooler.R.string.add_composition;
            case "AppLogo":
                return com.southbound.aveecooler.R.string.title_app_logo;
            case "MirrorEffect":
                return com.southbound.aveecooler.R.string.add_mirror_effect;
            case "MotionBlurEffect":
                return com.southbound.aveecooler.R.string.add_motion_blur_effect;
            case "AudioProviderAE":
                return com.southbound.aveecooler.R.string.add_audio_provider_ae;
            case "ColorCorrection":
                return com.southbound.aveecooler.R.string.add_color_correction;
            default:
                return -1;
        }
    }

    public static void p(ElementProperties elementProperties, List list) {
        int iC = elementProperties.c();
        for (int i2 = 0; i2 < iC; i2++) {
            PropertyGroup propertyGroupA = elementProperties.a(i2);
            if (propertyGroupA == null) {
                AbstractC0441Bk1.c("CustomPropertiesList is null");
            } else {
                list.add(new CustomizeVisDialog.i(C(propertyGroupA.C(), EditorHost.context()), propertyGroupA, propertyGroupA.getInt("_id", -1)));
            }
        }
    }

    public final void A() {
        if (this.e.getVisibility() == 0) {
            g();
        } else {
            n();
        }
    }

    public final void B() {
        if (this.d.getVisibility() == 0) {
            h();
        } else {
            o();
        }
    }

    public final void D(List list, boolean z) {
        CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK == null) {
            return;
        }
        t(customizeVisDialogK.K, list);
        y(this.l);
        customizeVisDialogK.r(z);
    }

    public void E(int i2) {
        if (i2 < 0 || i2 >= this.k.size()) {
            return;
        }
        CustomizeVisDialog.i iVar = (CustomizeVisDialog.i) this.k.get(i2);
        this.j.D(i2, new ObjectPair(iVar.a, iVar.c()));
    }

    public final void g() {
        if (CustomizeVisDialog.k() == null) {
            return;
        }
        this.g.animate().rotation(0.0f).setDuration(CustomizeVisDialog.k().B);
        this.e.animate().alpha(0.0f).setDuration(CustomizeVisDialog.k().B).withEndAction(new a());
    }

    public final void h() {
        if (CustomizeVisDialog.k() == null) {
            return;
        }
        this.f.animate().rotation(0.0f).setDuration(CustomizeVisDialog.k().B);
        this.d.animate().alpha(0.0f).setDuration(CustomizeVisDialog.k().B).withEndAction(new c());
    }

    public CustomizeVisDialog.i j(int i2) {
        if (i2 < 0 || i2 >= this.k.size()) {
            return null;
        }
        return (CustomizeVisDialog.i) this.k.get(i2);
    }

    public boolean k() {
        C3290av c3290av = this.i;
        boolean z = c3290av == null || c3290av.A();
        View view = this.c;
        return (view == null || view.getVisibility() == 8) && z;
    }

    public boolean l() {
        return this.g != null;
    }

    public void m(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, Activity activity, String[] strArr) {
        this.c = viewGroup.findViewById(RId2.actionsElements);
        this.e = viewGroup.findViewById(RId2.expandAddElements);
        this.d = viewGroup.findViewById(RId2.expandReset);
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(RId2.btnExpandAdd);
        this.g = imageButton;
        imageButton.setOnClickListener(new e());
        ImageButton imageButton2 = (ImageButton) viewGroup.findViewById(RId2.btnExpandReset);
        this.f = imageButton2;
        imageButton2.setOnClickListener(new f());
        ((Button) viewGroup.findViewById(RId2.btnReset)).setOnClickListener(new g());
        GridLayout gridLayout = (GridLayout) this.e;
        this.h = gridLayout;
        gridLayout.removeAllViews();
        h hVar = new h(strArr);
        CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK == null) {
            return;
        }
        for (int i2 = 0; i2 < strArr.length; i2++) {
            try {
                View viewInflate = customizeVisDialogK.n(strArr[i2]) ? View.inflate(activity, RLayout.dialog_custom_vis_add_element_pr, null) : View.inflate(activity, RLayout.dialog_custom_vis_add_element, null);
                Button button = (Button) viewInflate.findViewById(RId2.btnElement);
                button.setOnClickListener(hVar);
                button.setText(C(strArr[i2], viewInflate.getContext()));
                button.setTag(Integer.valueOf(i2));
                this.h.addView(viewInflate);
            } catch (Exception e2) {
                AbstractC0441Bk1.b(e2, "error inflating");
            }
        }
        this.a = (ScrollView) viewGroup.findViewById(RId2.scrollView1);
        RecyclerView recyclerView = (RecyclerView) viewGroup.findViewById(RId2.recyclerViewItems);
        this.b = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        C3290av c3290av = new C3290av(activity, null, this.a);
        this.i = c3290av;
        C3569bv c3569bv = new C3569bv(activity, RLayout.custom_section, 0, c3290av, new i());
        this.j = c3569bv;
        this.b.setAdapter(c3569bv);
        C9814yD c9814yD = new C9814yD();
        c9814yD.y(RId2.btnItemMore);
        c9814yD.u(0.4f);
        c9814yD.v(activity.getResources().getColor(RColor.white_alpha_1));
        c9814yD.s(0.3f);
        c9814yD.t(0.1f);
        c9814yD.x(new j());
        this.b.addItemDecoration(c9814yD);
        this.b.addOnItemTouchListener(c9814yD);
        this.b.addOnScrollListener(c9814yD.r());
        this.i.G(new k(c9814yD));
        this.i.H(new l());
        this.j.G(new m());
    }

    public final void n() {
        if (CustomizeVisDialog.k() == null) {
            return;
        }
        this.g.animate().rotation(-45.0f).setDuration(CustomizeVisDialog.k().B);
        this.e.setVisibility(0);
        this.e.animate().alpha(1.0f).setDuration(CustomizeVisDialog.k().B);
        this.a.post(new b());
    }

    public final void o() {
        if (CustomizeVisDialog.k() == null) {
            return;
        }
        this.f.animate().rotation(-45.0f).setDuration(CustomizeVisDialog.k().B);
        this.d.setVisibility(0);
        this.d.animate().alpha(1.0f).setDuration(CustomizeVisDialog.k().B);
        this.a.post(new d());
    }

    public void q(ThemeData themeData) {
        CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK != null && customizeVisDialogK.p() && l()) {
            int iC = themeData.c();
            this.k.clear();
            int i2 = 0;
            while (i2 < iC) {
                ElementProperties elementPropertiesA = themeData.a(i2);
                if (elementPropertiesA == null) {
                    AbstractC0441Bk1.c("CustomPropertiesList is null");
                } else {
                    this.k.add(new CustomizeVisDialog.i(i2 == 0 ? customizeVisDialogK.getString(RString2.vis_customization_composition_final) : customizeVisDialogK.getResources().getQuantityString(RPlurals.vis_customization_composition_x, i2, Integer.valueOf(i2)), elementPropertiesA, elementPropertiesA.getInt("_id", -1), true));
                    p(elementPropertiesA, this.k);
                }
                i2++;
            }
            y(this.l);
        }
    }

    public void r(int i2) {
        s(i2, false);
    }

    public void s(int i2, boolean z) {
        CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK == null) {
            return;
        }
        this.l = i2;
        customizeVisDialogK.w(i2, z);
        C3569bv c3569bv = this.j;
        if (c3569bv != null) {
            c3569bv.I(i2);
        }
        if (i2 < 0 || i2 >= this.k.size()) {
            customizeVisDialogK.y(null);
            return;
        }
        CustomizeVisDialog.i iVar = (CustomizeVisDialog.i) this.k.get(i2);
        PropertyGroup propertyGroupB = iVar.b();
        ElementProperties elementPropertiesA = iVar.a();
        if (propertyGroupB != null) {
            customizeVisDialogK.y(propertyGroupB);
        } else {
            customizeVisDialogK.y(elementPropertiesA);
        }
    }

    public void t(ThemeData themeData, List list) {
        themeData.m();
        ElementProperties elementProperties = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            CustomizeVisDialog.i iVar = (CustomizeVisDialog.i) list.get(i4);
            ElementProperties elementPropertiesA = iVar.a();
            PropertyGroup propertyGroupB = iVar.b();
            if (elementPropertiesA != null) {
                elementPropertiesA.G0();
                themeData.r(i2, elementPropertiesA);
                i2++;
                elementProperties = elementPropertiesA;
                i3 = 0;
            } else if (propertyGroupB != null && elementProperties != null) {
                elementProperties.I0(i3, propertyGroupB);
                i3++;
            }
        }
    }

    public void u(int i2) {
        CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK != null && customizeVisDialogK.p() && l()) {
            if (i2 < this.k.size()) {
                this.k.remove(i2);
                D(this.k, false);
            }
            int i3 = this.l;
            if (i2 == i3) {
                r(-1);
            } else {
                r(i3);
            }
        }
    }

    public void v() {
        CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK != null && customizeVisDialogK.p() && l() && this.k.size() > 0) {
            this.b.scrollToPosition(this.k.size() - 1);
            r(this.k.size() - 1);
        }
    }

    public void w(int i2) {
        CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK != null && customizeVisDialogK.p() && l()) {
            int i3 = -1;
            int i4 = -1;
            for (int i5 = 0; i5 < this.k.size(); i5++) {
                if (((CustomizeVisDialog.i) this.k.get(i5)).a() != null) {
                    i3++;
                }
                if (i3 > i2) {
                    break;
                }
                i4 = i5;
            }
            if (i4 <= 0 || this.k.size() <= i4) {
                return;
            }
            this.b.scrollToPosition(i4);
            r(i4);
        }
    }

    public void x(boolean z) {
        View view = this.c;
        if (view != null) {
            view.setVisibility(z ? 8 : 0);
        }
        C3290av c3290av = this.i;
        if (c3290av != null) {
            c3290av.E(z);
        }
        if (z) {
            h();
            g();
        }
    }

    public void y(int i2) {
        z(this.k, i2);
    }

    public void z(List list, int i2) {
        CustomizeVisDialog customizeVisDialogK;
        if (this.i == null || (customizeVisDialogK = CustomizeVisDialog.k()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            CustomizeVisDialog.i iVar = (CustomizeVisDialog.i) list.get(i3);
            if (iVar.d()) {
                arrayList2.add(new C3569bv.d(arrayList.size(), iVar.a));
            } else {
                arrayList.add(new ObjectPair(iVar.a, iVar.c()));
            }
        }
        this.i.D(arrayList);
        this.j.H(arrayList2);
        this.j.I(i2);
        customizeVisDialogK.w(this.l, false);
    }
}
