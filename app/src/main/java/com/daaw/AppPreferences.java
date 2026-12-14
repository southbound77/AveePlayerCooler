package com.daaw;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class AppPreferences {
    public final Context context;
    public final SharedPreferences prefs;
    public final C5255hw c;
    public final PreferenceValue d;
    public final PreferenceValue e;
    public final PreferenceValue f;
    public final PreferenceValue g;

    public AppPreferences(Context context) {
        KotlinIntrinsics.g(context, "context");
        this.context = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("app_preferences", 0);
        KotlinIntrinsics.f(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        this.c = new C5255hw("premium_offer_execution", null, sharedPreferences, null, 8, null);
        Class cls = Integer.TYPE;
        this.d = new PreferenceValue(AbstractC5624jG0.k(cls), "app_open_count", 0, sharedPreferences);
        this.e = new PreferenceValue(AbstractC5624jG0.k(cls), "last_donation_dialog_app_open_count", 0, sharedPreferences);
        this.f = new PreferenceValue(AbstractC5624jG0.k(cls), "last_more_template_dialog_app_open_count", 0, sharedPreferences);
        this.g = new PreferenceValue(AbstractC5624jG0.k(Boolean.TYPE), "permissions_asked", Boolean.FALSE, sharedPreferences);
    }

    public final PreferenceValue a() {
        return this.d;
    }

    public final PreferenceValue b() {
        return this.e;
    }

    public final PreferenceValue c() {
        return this.f;
    }

    public final PreferenceValue d() {
        return this.g;
    }

    public final SharedPreferences e() {
        return this.prefs;
    }

    public final C5255hw f() {
        return this.c;
    }
}
