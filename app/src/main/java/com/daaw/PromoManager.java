package com.daaw;

import android.content.Context;

/* JADX INFO: renamed from: com.daaw.gz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class PromoManager {
    public static final PromoManager a = new PromoManager();

    public final boolean a() {
        return b().K(d(), "pref_alwaysHideAppLogo", false);
    }

    public final AppSettings b() {
        AppSettings appSettingsE = AppSettings.e();
        KotlinIntrinsics.f(appSettingsE, "createOrGetInstance(...)");
        return appSettingsE;
    }

    public final String c() {
        return b().O(d(), "pref_claimedPromoEmail", null);
    }

    public final Context d() {
        return com.daaw.avee.a.d.d();
    }

    public final boolean e() {
        return b().K(d(), "pref_disableHeaderAds", true);
    }

    public final void f(String str) {
        b().p(d()).edit().putString("pref_claimedPromoEmail", str).apply();
    }

    public final void g(boolean z) {
        b().Q(d(), "pref_promoAttempted", z);
    }
}
