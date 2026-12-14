package com.daaw;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: renamed from: com.daaw.kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class Boast {
    public static volatile Boast b;
    public Toast toast;

    public Boast(Toast toast) {
        if (toast == null) {
            throw new NullPointerException("Boast.Boast(Toast) requires a non-null parameter.");
        }
        this.toast = toast;
    }

    public static Boast b(Context context, int i) {
        return new Boast(Toast.makeText(context, i, 0));
    }

    public static Boast c(Context context, CharSequence charSequence) {
        return new Boast(Toast.makeText(context, charSequence, 0));
    }

    public static Boast d(Context context, CharSequence charSequence, int i) {
        return new Boast(Toast.makeText(context, charSequence, i));
    }

    public void a() {
        this.toast.cancel();
    }

    public void e() {
        f(true);
    }

    public void f(boolean z) {
        if (z && b != null) {
            b.a();
        }
        b = this;
        this.toast.show();
    }
}
