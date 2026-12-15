package com.daaw;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

/* JADX INFO: renamed from: com.daaw.wv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C9452wv {
    public ViewGroup a;
    public ViewGroup b;

    /* JADX INFO: renamed from: com.daaw.wv$a */
    public static class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
            if (customizeVisDialogK == null) {
                return;
            }
            customizeVisDialogK.i();
        }
    }

    /* JADX INFO: renamed from: com.daaw.wv$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C9452wv.this.a.setVisibility(8);
        }
    }

    public void b(CustomizeVisDialog customizeVisDialog) {
        this.a.animate().alpha(0.0f).setDuration(customizeVisDialog.B).withEndAction(new b());
    }

    public boolean c() {
        return this.a.getVisibility() == 0;
    }

    public boolean d() {
        return this.b != null;
    }

    public void e(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, Activity activity) {
        this.a = (ViewGroup) viewGroup.findViewById(RId2.propertyViewRoot);
        this.b = (ViewGroup) viewGroup.findViewById(RId2.layoutPropertyContent);
        ((ImageButton) viewGroup.findViewById(RId2.btnClose)).setOnClickListener(new a());
    }

    public void f(CustomizeVisDialog customizeVisDialog) {
        this.a.setVisibility(0);
        this.a.animate().alpha(1.0f).setDuration(customizeVisDialog.B);
    }

    public void g(PropertyGroup propertyGroup, String str, Func0 kq) {
        CustomizeVisDialog customizeVisDialogK = CustomizeVisDialog.k();
        if (customizeVisDialogK != null && customizeVisDialogK.p() && d()) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(customizeVisDialogK.getActivity());
            if (propertyGroup == null || str == null) {
                this.b.removeAllViews();
                b(customizeVisDialogK);
                return;
            }
            this.b.removeAllViews();
            this.a.setAlpha(0.0f);
            f(customizeVisDialogK);
            propertyGroup.r(str);
            C8887uv.m(customizeVisDialogK, layoutInflaterFrom, propertyGroup, this.b, str, true, kq);
        }
    }
}
