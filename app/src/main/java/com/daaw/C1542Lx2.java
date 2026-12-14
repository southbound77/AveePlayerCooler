package com.daaw;

import android.os.Bundle;

/* JADX INFO: renamed from: com.daaw.Lx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1542Lx2 implements InterfaceC1343Jz2 {
    public final String consentString;
    public final String fcConsent;
    public final Bundle iabConsentInfo;

    public /* synthetic */ C1542Lx2(String str, String str2, Bundle bundle, AbstractC1439Kx2 abstractC1439Kx2) {
        this.consentString = str;
        this.fcConsent = str2;
        this.iabConsentInfo = bundle;
    }

    @Override // com.daaw.InterfaceC1343Jz2
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("consent_string", this.consentString);
        bundle.putString("fc_consent", this.fcConsent);
        bundle.putBundle("iab_consent_info", this.iabConsentInfo);
    }
}
