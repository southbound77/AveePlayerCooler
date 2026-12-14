package com.daaw;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.zzbw;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class RB2 implements InterfaceC1343Jz2 {
    public final String adsid;

    public RB2(String str) {
        this.adsid = str;
    }

    @Override // com.daaw.InterfaceC1343Jz2
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            if (TextUtils.isEmpty(this.adsid)) {
                return;
            }
            zzbw.zzf(jSONObject, "pii").put("adsid", this.adsid);
        } catch (JSONException e) {
            AbstractC4274eT1.zzk("Failed putting trustless token.", e);
        }
    }
}
