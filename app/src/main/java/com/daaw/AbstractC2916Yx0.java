package com.daaw;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.daaw.Yx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2916Yx0 {
    public static final EventFunc0 a = new EventFunc0();
    public static final EventFunc1 b = new EventFunc1();
    public static final EventFunc1 c = new EventFunc1();
    public static final EventFunc1 d = new EventFunc1();
    public static final EventFunc0 e = new EventFunc0();
    public static Drawable f = null;

    public static Drawable a() {
        Context contextI;
        if (((Boolean) a.invoke(Boolean.FALSE)).booleanValue()) {
            return null;
        }
        if (f == null && (contextI = com.daaw.avee.a.i()) != null) {
            f = ContextCompat.e(contextI, RDrawable.coinb3_s);
        }
        return f;
    }
}
