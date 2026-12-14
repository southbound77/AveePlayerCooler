package com.daaw;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.zzbw;
import com.google.android.gms.ads.internal.util.zze;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class QA2 implements InterfaceC1343Jz2 {
    public final String pvid;
    public final int pvidS;

    public QA2(String str, int i) {
        this.pvid = str;
        this.pvidS = i;
    }

    @Override // com.daaw.InterfaceC1343Jz2
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (TextUtils.isEmpty(this.pvid) || this.pvidS == -1) {
            return;
        }
        try {
            JSONObject jSONObjectZzf = zzbw.zzf(jSONObject, "pii");
            jSONObjectZzf.put("pvid", this.pvid);
            jSONObjectZzf.put("pvid_s", this.pvidS);
        } catch (JSONException e) {
            zze.zzb("Failed putting gms core app set ID info.", e);
        }
    }
}
