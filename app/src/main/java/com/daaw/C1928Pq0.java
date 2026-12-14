package com.daaw;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;

/* JADX INFO: renamed from: com.daaw.Pq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1928Pq0 {
    public final Context a;
    public final RemoteConfigManager b;
    public final PremiumManager c;
    public AppOpenAd d;
    public boolean e;
    public boolean f;
    public final InterfaceC1396Kn g;

    /* JADX INFO: renamed from: com.daaw.Pq0$a */
    public static final class a extends AppOpenAd.AppOpenAdLoadCallback {
        public final /* synthetic */ Activity b;

        public a(Activity activity) {
            this.b = activity;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(AppOpenAd appOpenAd) {
            KotlinIntrinsics.g(appOpenAd, "ad");
            C1928Pq0.this.d = appOpenAd;
            C1928Pq0.this.e = false;
            C1928Pq0.this.g(this.b);
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            KotlinIntrinsics.g(loadAdError, "loadAdError");
            C1928Pq0.this.e = false;
            C1928Pq0.this.d().B0(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Pq0$b */
    public static final class b extends FullScreenContentCallback {
        public b() {
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdDismissedFullScreenContent() {
            C1928Pq0.this.d = null;
            C1928Pq0.this.f = false;
            C1928Pq0.this.d().B0(Unit.a);
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdFailedToShowFullScreenContent(AdError adError) {
            KotlinIntrinsics.g(adError, "adError");
            C1928Pq0.this.d = null;
            C1928Pq0.this.f = false;
            C1928Pq0.this.d().B0(Unit.a);
        }
    }

    public C1928Pq0(Context context, RemoteConfigManager remoteConfigManager, PremiumManager premiumManager) {
        KotlinIntrinsics.g(context, "context");
        KotlinIntrinsics.g(remoteConfigManager, "firebaseConfig");
        KotlinIntrinsics.g(premiumManager, "purchaseService");
        this.a = context;
        this.b = remoteConfigManager;
        this.c = premiumManager;
        this.g = AbstractC1603Mn.b(null, 1, null);
    }

    public final InterfaceC1396Kn d() {
        return this.g;
    }

    public final boolean e() {
        return this.d != null;
    }

    public final void f(Activity activity) {
        if (this.e || e()) {
            this.g.B0(Unit.a);
            return;
        }
        this.e = true;
        AdRequest adRequestBuild = new AdRequest.Builder().build();
        KotlinIntrinsics.f(adRequestBuild, "build(...)");
        AppOpenAd.load(this.a, "ca-app-pub-3759586557634138/8656952978", adRequestBuild, 1, new a(activity));
    }

    public final void g(Activity activity) {
        KotlinIntrinsics.g(activity, "activity");
        if (!((Boolean) this.b.i().e().b()).booleanValue()) {
            this.g.B0(Unit.a);
            return;
        }
        if (this.f || !e()) {
            boolean zK = AppSettings.e().K(this.a, "pref_disableHeaderAds", false);
            if (e() || zK) {
                this.g.B0(Unit.a);
                return;
            } else {
                f(activity);
                return;
            }
        }
        AppOpenAd appOpenAd = this.d;
        if (appOpenAd != null) {
            appOpenAd.setFullScreenContentCallback(new b());
        }
        this.f = true;
        AppOpenAd appOpenAd2 = this.d;
        if (appOpenAd2 != null) {
            appOpenAd2.show(activity);
        }
    }
}
