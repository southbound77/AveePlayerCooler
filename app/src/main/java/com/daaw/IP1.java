package com.daaw;

import com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivity;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class IP1 {
    public final List a;
    public final String baseUri;
    public final String postParameters;
    public final String type;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String fetchedAd;
    public final String url;
    public final int j;
    public final JSONObject k;
    public final String analyticsQueryAdEventId;
    public final String poolKey;

    public IP1(JSONObject jSONObject) {
        this.url = jSONObject.optString("url");
        this.baseUri = jSONObject.optString("base_uri");
        this.postParameters = jSONObject.optString("post_parameters");
        this.e = j(jSONObject.optString("drt_include"));
        this.f = j(jSONObject.optString("cookies_include", "true"));
        this.g = jSONObject.optString(ProxyAmazonBillingActivity.EXTRAS_REQUEST_ID);
        this.type = jSONObject.optString("type");
        String strOptString = jSONObject.optString("errors");
        this.a = strOptString == null ? null : Arrays.asList(strOptString.split(","));
        this.j = jSONObject.optInt("valid", 0) == 1 ? -2 : 1;
        this.fetchedAd = jSONObject.optString("fetched_ad");
        jSONObject.optBoolean("render_test_ad_label");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("preprocessor_flags");
        this.k = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        this.analyticsQueryAdEventId = jSONObject.optString("analytics_query_ad_event_id");
        jSONObject.optBoolean("is_analytics_logging_enabled");
        this.poolKey = jSONObject.optString("pool_key");
    }

    public static boolean j(String str) {
        if (str != null) {
            return str.equals("1") || str.equals("true");
        }
        return false;
    }

    public final int a() {
        return this.j;
    }

    public final String b() {
        return this.baseUri;
    }

    public final String c() {
        return this.poolKey;
    }

    public final String d() {
        return this.postParameters;
    }

    public final String e() {
        return this.url;
    }

    public final List f() {
        return this.a;
    }

    public final JSONObject g() {
        return this.k;
    }

    public final boolean h() {
        return this.f;
    }

    public final boolean i() {
        return this.e;
    }
}
