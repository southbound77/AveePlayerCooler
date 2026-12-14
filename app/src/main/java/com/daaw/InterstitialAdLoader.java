package com.daaw;

import android.content.Context;
import com.daaw.EventAction3;
import com.daaw.EventAction1;
import com.daaw.avee.MainActivity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Vx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class InterstitialAdLoader extends InterstitialAdLoadCallback {
    public final EventFunc0 a;
    public final List b;
    public InterstitialAd c;

    public InterstitialAdLoader(EventFunc0 eventFunc0) {
        KotlinIntrinsics.g(eventFunc0, "isPremium");
        this.a = eventFunc0;
        LinkedList linkedList = new LinkedList();
        this.b = linkedList;
        VisualizerVideoExporter.Q.subscribe(new EventAction3.Listener() { // from class: com.daaw.Tx0
            @Override // com.daaw.C0425Bg1.a
            public final void invoke(Object obj, Object obj2, Object obj3) {
                InterstitialAdLoader.c(this.a, ((Boolean) obj).booleanValue(), (Long) obj2, (Boolean) obj3);
            }
        }, linkedList);
        VisualizerVideoExporter.S.subscribe(new EventAction1.Listener() { // from class: com.daaw.Ux0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                InterstitialAdLoader.d(this.a, (Boolean) obj);
            }
        }, linkedList);
    }

    public static final void c(InterstitialAdLoader interstitialAdLoader, boolean z, Long l, Boolean bool) {
        Context contextD;
        KotlinIntrinsics.g(interstitialAdLoader, "this$0");
        if ((((Boolean) interstitialAdLoader.a.invoke(Boolean.FALSE)).booleanValue() && PromoManager.a.e()) || !z || (contextD = PromoManager.a.d()) == null) {
            return;
        }
        InterstitialAd.load(contextD, contextD.getString(RString2.ads_interstitial), P2.a.b(), interstitialAdLoader);
    }

    public static final void d(InterstitialAdLoader interstitialAdLoader, Boolean bool) {
        KotlinIntrinsics.g(interstitialAdLoader, "this$0");
        if (((Boolean) interstitialAdLoader.a.invoke(Boolean.FALSE)).booleanValue() && PromoManager.a.e()) {
            return;
        }
        interstitialAdLoader.f();
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(InterstitialAd interstitialAd) {
        KotlinIntrinsics.g(interstitialAd, "ad");
        super.onAdLoaded(interstitialAd);
        this.c = interstitialAd;
    }

    public final void f() {
        InterstitialAd interstitialAd;
        MainActivity mainActivityE = MainActivity.INSTANCE.e();
        if (mainActivityE == null || (interstitialAd = this.c) == null) {
            return;
        }
        interstitialAd.show(mainActivityE);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public void onAdFailedToLoad(LoadAdError loadAdError) {
        KotlinIntrinsics.g(loadAdError, "error");
        super.onAdFailedToLoad(loadAdError);
        loadAdError.getCode();
    }
}
