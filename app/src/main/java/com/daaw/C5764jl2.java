package com.daaw;

import com.google.android.gms.ads.internal.client.zzba;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.daaw.jl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C5764jl2 {
    public final String adapterClassName;
    public final String sdkVersion;
    public final String version;
    public final int status;
    public final String description;
    public final int initializationLatencyMillis;
    public final boolean supportsInitialization;

    public C5764jl2(String str, String str2, String str3, int i, String str4, int i2, boolean z) {
        this.adapterClassName = str;
        this.sdkVersion = str2;
        this.version = str3;
        this.status = i;
        this.description = str4;
        this.initializationLatencyMillis = i2;
        this.supportsInitialization = z;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adapterClassName", this.adapterClassName);
        jSONObject.put("version", this.version);
        if (((Boolean) zzba.zzc().b(AbstractC9820yE1.b9)).booleanValue()) {
            jSONObject.put("sdkVersion", this.sdkVersion);
        }
        jSONObject.put("status", this.status);
        jSONObject.put("description", this.description);
        jSONObject.put("initializationLatencyMillis", this.initializationLatencyMillis);
        if (((Boolean) zzba.zzc().b(AbstractC9820yE1.c9)).booleanValue()) {
            jSONObject.put("supportsInitialization", this.supportsInitialization);
        }
        return jSONObject;
    }
}
