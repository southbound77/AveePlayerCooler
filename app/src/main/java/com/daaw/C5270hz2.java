package com.daaw;

import android.os.Bundle;

/* JADX INFO: renamed from: com.daaw.hz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C5270hz2 implements InterfaceC1343Jz2 {
    public final String rtb;
    public final Bundle adapterInitializationStatus;

    public C5270hz2(String str, Bundle bundle) {
        this.rtb = str;
        this.adapterInitializationStatus = bundle;
    }

    @Override // com.daaw.InterfaceC1343Jz2
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("rtb", this.rtb);
        if (this.adapterInitializationStatus.isEmpty()) {
            return;
        }
        bundle.putBundle("adapter_initialization_status", this.adapterInitializationStatus);
    }
}
