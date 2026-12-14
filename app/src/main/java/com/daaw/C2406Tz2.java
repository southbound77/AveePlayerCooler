package com.daaw;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.daaw.Tz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2406Tz2 implements InterfaceC1343Jz2 {
    public final boolean cog;
    public final boolean coh;
    public final String c;
    public final boolean simulator;
    public final boolean isLatchsky;
    public final boolean isSidewinder;
    public final String g;
    public final ArrayList hlList;
    public final String i;
    public final String packageVersion;
    public final String build;
    public final boolean isBrowserCustomTabsCapable;
    public final String submodel;
    public final long remainingDataPartitionSpace;
    public final boolean isBstar;
    public final String vUnity;
    public final int buildApiLevel;

    public C2406Tz2(boolean z, boolean z2, String str, boolean z3, boolean z4, boolean z5, String str2, ArrayList arrayList, String str3, String str4, String str5, boolean z6, String str6, long j, boolean z7, String str7, int i) {
        this.cog = z;
        this.coh = z2;
        this.c = str;
        this.simulator = z3;
        this.isLatchsky = z4;
        this.isSidewinder = z5;
        this.g = str2;
        this.hlList = arrayList;
        this.i = str3;
        this.packageVersion = str4;
        this.build = str5;
        this.isBrowserCustomTabsCapable = z6;
        this.submodel = str6;
        this.remainingDataPartitionSpace = j;
        this.isBstar = z7;
        this.vUnity = str7;
        this.buildApiLevel = i;
    }

    @Override // com.daaw.InterfaceC1343Jz2
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putBoolean("cog", this.cog);
        bundle.putBoolean("coh", this.coh);
        bundle.putString("gl", this.c);
        bundle.putBoolean("simulator", this.simulator);
        bundle.putBoolean("is_latchsky", this.isLatchsky);
        bundle.putInt("build_api_level", this.buildApiLevel);
        if (!((Boolean) zzba.zzc().b(AbstractC9820yE1.ea)).booleanValue()) {
            bundle.putBoolean("is_sidewinder", this.isSidewinder);
        }
        bundle.putString("hl", this.g);
        if (!this.hlList.isEmpty()) {
            bundle.putStringArrayList("hl_list", this.hlList);
        }
        bundle.putString("mv", this.i);
        bundle.putString("submodel", this.submodel);
        Bundle bundleA = RF2.a(bundle, "device");
        bundle.putBundle("device", bundleA);
        bundleA.putString("build", this.build);
        bundleA.putLong("remaining_data_partition_space", this.remainingDataPartitionSpace);
        Bundle bundleA2 = RF2.a(bundleA, "browser");
        bundleA.putBundle("browser", bundleA2);
        bundleA2.putBoolean("is_browser_custom_tabs_capable", this.isBrowserCustomTabsCapable);
        if (!TextUtils.isEmpty(this.packageVersion)) {
            Bundle bundleA3 = RF2.a(bundleA, "play_store");
            bundleA.putBundle("play_store", bundleA3);
            bundleA3.putString("package_version", this.packageVersion);
        }
        if (((Boolean) zzba.zzc().b(AbstractC9820yE1.ra)).booleanValue()) {
            bundle.putBoolean("is_bstar", this.isBstar);
        }
        if (!TextUtils.isEmpty(this.vUnity)) {
            bundle.putString("v_unity", this.vUnity);
        }
        if (((Boolean) zzba.zzc().b(AbstractC9820yE1.pa)).booleanValue()) {
            RF2.g(bundle, "gotmt_l", true, ((Boolean) zzba.zzc().b(AbstractC9820yE1.ma)).booleanValue());
            RF2.g(bundle, "gotmt_i", true, ((Boolean) zzba.zzc().b(AbstractC9820yE1.la)).booleanValue());
        }
    }
}
