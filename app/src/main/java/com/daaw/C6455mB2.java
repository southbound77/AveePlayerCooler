package com.daaw;

import com.google.android.gms.ads.internal.util.zzbw;
import com.google.android.gms.ads.internal.util.zze;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.daaw.mB2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C6455mB2 implements InterfaceC1343Jz2 {
    public final String doritos;
    public final String doritosV2;

    public C6455mB2(String str, String str2) {
        this.doritos = str;
        this.doritosV2 = str2;
    }

    @Override // com.daaw.InterfaceC1343Jz2
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        try {
            JSONObject jSONObjectZzf = zzbw.zzf((JSONObject) obj, "pii");
            jSONObjectZzf.put("doritos", this.doritos);
            jSONObjectZzf.put("doritos_v2", this.doritosV2);
        } catch (JSONException unused) {
            zze.zza("Failed putting doritos string.");
        }
    }
}
