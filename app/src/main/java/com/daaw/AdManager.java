package com.daaw;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.daaw.EventFunc0;
import com.daaw.EventFunc1;
import com.daaw.EventAction1;
import com.daaw.EventAction0;
import com.daaw.avee.MainActivity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.daaw.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class AdManager {
    public static int f;
    public static boolean g;
    public final List a;
    public final HashMap b;
    public final List c;
    public static final a d = new a(null);
    public static final int e = 8;
    public static int h = -1;

    /* JADX INFO: renamed from: com.daaw.j3$a */
    public static final class a {
        public /* synthetic */ a(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public final void b(boolean z) {
            AdManager.g = z;
        }

        public final String c(int i, Context context) {
            String string = context.getString(i == RId2.editTxtWidth ? RString2.ads_reward_width : i == RId2.editTxtHeight ? RString2.ads_reward_height : i == RId2.editTxtFramerate ? RString2.ads_reward_fps : i == RId2.editTxtBitrate ? RString2.ads_reward_video_bitrate : i == RId2.editAudioBitrate ? RString2.ads_reward_audio_bitrate : i == RId2.btnEndTime ? RString2.ads_reward_end_at : RString2.ads_reward_logo);
            KotlinIntrinsics.f(string, "let(...)");
            return string;
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.j3$b */
    public static final class b extends RewardedAdLoadCallback {
        public final /* synthetic */ int b;

        public b(int i) {
            this.b = i;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(RewardedAd rewardedAd) {
            KotlinIntrinsics.g(rewardedAd, "ad");
            super.onAdLoaded(rewardedAd);
            AdManager.this.b.put(Integer.valueOf(this.b), rewardedAd);
            AdManager.d.b(false);
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            KotlinIntrinsics.g(loadAdError, "error");
            super.onAdFailedToLoad(loadAdError);
            AdManager.this.u(loadAdError);
        }
    }

    public AdManager() {
        LinkedList linkedList = new LinkedList();
        this.a = linkedList;
        this.b = new HashMap();
        this.c = new ArrayList();
        q();
        MainActivity.J0.subscribe(new EventAction1.Listener() { // from class: com.daaw.b3
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                AdManager.i(this.a, (Activity) obj);
            }
        }, linkedList);
        MainActivity.P0.subscribe(new EventAction0.Listener() { // from class: com.daaw.c3
            @Override // com.daaw.C9938yg1.a
            public final void invoke() {
                AdManager.j(this.a);
            }
        }, linkedList);
        AbstractC2916Yx0.e.subscribe(new EventFunc0.Listener() { // from class: com.daaw.d3
            @Override // com.daaw.C0746Eg1.a
            public final Object invoke() {
                return AdManager.k();
            }
        }, linkedList);
        AbstractC2916Yx0.b.subscribe(new EventFunc1.Listener() { // from class: com.daaw.e3
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return AdManager.l(this.a, (Integer) obj);
            }
        }, linkedList);
        AbstractC2916Yx0.c.subscribe(new EventFunc1.Listener() { // from class: com.daaw.f3
            @Override // com.daaw.C0850Fg1.a
            public final Object invoke(Object obj) {
                return AdManager.m(this.a, (Integer) obj);
            }
        }, linkedList);
        VisualizerVideoExporter.S.subscribe(new EventAction1.Listener() { // from class: com.daaw.g3
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                AdManager.n(this.a, (Boolean) obj);
            }
        }, linkedList);
    }

    public static void h(AdManager adManager, Integer num) {
        KotlinIntrinsics.g(adManager, "this$0");
        RewardedAd rewardedAd = (RewardedAd) adManager.b.get(num);
        if (rewardedAd == null) {
            adManager.r(RString2.reward_ad_still_loading);
            return;
        }
        MainActivity mainActivityE = MainActivity.INSTANCE.e();
        if (mainActivityE != null) {
            rewardedAd.show(mainActivityE, new C5008h3(adManager));
        }
    }

    public static final void i(AdManager adManager, Activity activity) {
        KotlinIntrinsics.g(adManager, "this$0");
        adManager.q();
        Set setKeySet = adManager.b.keySet();
        KotlinIntrinsics.f(setKeySet, "<get-keys>(...)");
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            adManager.s(((Number) it.next()).intValue());
        }
    }

    public static final void j(AdManager adManager) {
        KotlinIntrinsics.g(adManager, "this$0");
        adManager.b.clear();
    }

    public static final Boolean k() {
        Object objA = PremiumManager.m.invoke(Boolean.FALSE);
        KotlinIntrinsics.f(objA, "invoke(...)");
        return Boolean.valueOf(((Boolean) objA).booleanValue() && PromoManager.a.e());
    }

    public static final Boolean l(final AdManager adManager, final Integer num) {
        KotlinIntrinsics.g(adManager, "this$0");
        if (adManager.c.contains(num)) {
            return Boolean.TRUE;
        }
        int i = f;
        if (i > 0) {
            f = i - 1;
            List list = adManager.c;
            KotlinIntrinsics.d(num);
            list.add(num);
            return Boolean.TRUE;
        }
        KotlinIntrinsics.d(num);
        h = num.intValue();
        RewardedAd rewardedAd = (RewardedAd) adManager.b.get(num);
        if (rewardedAd != null) {
            MainActivity mainActivityE = MainActivity.INSTANCE.e();
            if (mainActivityE != null) {
                rewardedAd.show(mainActivityE, new C5008h3(adManager));
            }
        } else if (g) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.daaw.i3
                @Override // java.lang.Runnable
                public final void run() {
                    AdManager.h(this.B, num);
                }
            }, 1000L);
        } else {
            adManager.s(num.intValue());
            adManager.r(RString2.reward_ad_failed_load);
        }
        return Boolean.FALSE;
    }

    public static final Boolean m(AdManager adManager, Integer num) {
        KotlinIntrinsics.g(adManager, "this$0");
        return Boolean.valueOf(adManager.c.contains(num));
    }

    public static final void n(AdManager adManager, Boolean bool) {
        KotlinIntrinsics.g(adManager, "this$0");
        if (bool.booleanValue()) {
            return;
        }
        Iterator it = adManager.c.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            adManager.b.put(Integer.valueOf(iIntValue), null);
            adManager.s(iIntValue);
        }
        adManager.c.clear();
    }

    public final void q() {
        this.b.put(Integer.valueOf(RId2.chkHideAppLogo), null);
    }

    public final void r(int i) {
        Context contextA = com.daaw.avee.a.d.a();
        if (contextA == null) {
            return;
        }
        Boast.b(contextA, i).f(true);
    }

    public final void s(int i) {
        Context contextA = com.daaw.avee.a.d.a();
        if (contextA == null) {
            return;
        }
        g = true;
        RewardedAd.load(contextA, d.c(i, contextA), P2.a.b(), new b(i));
    }

    public final void t(RewardItem rewardItem) {
        int i = h;
        if (i <= 0) {
            f++;
        } else {
            this.c.add(Integer.valueOf(i));
            AbstractC2916Yx0.d.invoke(Integer.valueOf(h), Boolean.FALSE);
        }
    }

    public final void u(LoadAdError loadAdError) {
        KotlinIntrinsics.g(loadAdError, "loadAdError");
        g = false;
        loadAdError.getCode();
        loadAdError.toString();
    }
}
