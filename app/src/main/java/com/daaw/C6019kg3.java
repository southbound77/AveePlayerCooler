package com.daaw;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: renamed from: com.daaw.kg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C6019kg3 {
    public final PowerManager power;

    public C6019kg3(Context context) {
        this.power = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
