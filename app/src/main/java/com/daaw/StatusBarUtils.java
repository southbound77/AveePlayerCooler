package com.daaw;

import android.os.Looper;

/** Glue: the thread checks of 1.2.252's StatusBarUtils that the engine uses (copied as-is). */
public final class StatusBarUtils {
    private StatusBarUtils() {
    }

    public static void b() {
        AbstractC6278lb.i(Looper.myLooper() != Looper.getMainLooper());
    }

    public static void c() {
        AbstractC6278lb.i(Looper.myLooper() == Looper.getMainLooper());
    }

    public static boolean d() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
