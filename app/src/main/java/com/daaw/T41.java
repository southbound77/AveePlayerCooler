package com.daaw;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public abstract class T41 {
    public static void a(String str) {
        if (ExoUtil.a >= 18) {
            b(str);
        }
    }

    public static void b(String str) {
        Trace.beginSection(str);
    }

    public static void c() {
        if (ExoUtil.a >= 18) {
            d();
        }
    }

    public static void d() {
        Trace.endSection();
    }
}
