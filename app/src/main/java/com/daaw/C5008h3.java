package com.daaw;

import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: renamed from: com.daaw.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5008h3 implements OnUserEarnedRewardListener {
    public final /* synthetic */ AdManager a;

    public /* synthetic */ C5008h3(AdManager adManager) {
        this.a = adManager;
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public final void onUserEarnedReward(RewardItem rewardItem) {
        this.a.t(rewardItem);
    }
}
