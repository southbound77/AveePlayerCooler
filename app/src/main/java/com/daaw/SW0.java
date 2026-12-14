package com.daaw;

import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public final class SW0 {
    public static final SW0 a = new SW0();

    public final void a(StaticLayout.Builder builder, boolean z) {
        KotlinIntrinsics.g(builder, "builder");
        builder.setUseLineSpacingFromFallbacks(z);
    }
}
