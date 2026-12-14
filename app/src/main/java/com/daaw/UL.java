package com.daaw;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class UL {
    public final String apiKey;
    public final String applicationId;
    public final String databaseUrl;
    public final String d;
    public final String gcmSenderId;
    public final String storageBucket;
    public final String projectId;

    public UL(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        AbstractC7506py0.p(!AbstractC7661qY0.b(str), "ApplicationId must be set.");
        this.applicationId = str;
        this.apiKey = str2;
        this.databaseUrl = str3;
        this.d = str4;
        this.gcmSenderId = str5;
        this.storageBucket = str6;
        this.projectId = str7;
    }

    public static UL a(Context context) {
        C5419iY0 c5419iY0 = new C5419iY0(context);
        String strA = c5419iY0.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new UL(strA, c5419iY0.a("google_api_key"), c5419iY0.a("firebase_database_url"), c5419iY0.a("ga_trackingId"), c5419iY0.a("gcm_defaultSenderId"), c5419iY0.a("google_storage_bucket"), c5419iY0.a("project_id"));
    }

    public String b() {
        return this.apiKey;
    }

    public String c() {
        return this.applicationId;
    }

    public String d() {
        return this.gcmSenderId;
    }

    public String e() {
        return this.projectId;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UL)) {
            return false;
        }
        UL ul = (UL) obj;
        return AbstractC8022rp0.a(this.applicationId, ul.applicationId) && AbstractC8022rp0.a(this.apiKey, ul.apiKey) && AbstractC8022rp0.a(this.databaseUrl, ul.databaseUrl) && AbstractC8022rp0.a(this.d, ul.d) && AbstractC8022rp0.a(this.gcmSenderId, ul.gcmSenderId) && AbstractC8022rp0.a(this.storageBucket, ul.storageBucket) && AbstractC8022rp0.a(this.projectId, ul.projectId);
    }

    public int hashCode() {
        return AbstractC8022rp0.b(this.applicationId, this.apiKey, this.databaseUrl, this.d, this.gcmSenderId, this.storageBucket, this.projectId);
    }

    public String toString() {
        return AbstractC8022rp0.c(this).a("applicationId", this.applicationId).a("apiKey", this.apiKey).a("databaseUrl", this.databaseUrl).a("gcmSenderId", this.gcmSenderId).a("storageBucket", this.storageBucket).a("projectId", this.projectId).toString();
    }
}
