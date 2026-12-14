package com.daaw;

import android.os.Bundle;

/* JADX INFO: renamed from: com.daaw.jS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C5676jS1 {
    public long topen = -1;
    public long tclose = -1;
    public final /* synthetic */ C5955kS1 c;

    public C5676jS1(C5955kS1 c5955kS1) {
        this.c = c5955kS1;
    }

    public final long a() {
        return this.tclose;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putLong("topen", this.topen);
        bundle.putLong("tclose", this.tclose);
        return bundle;
    }

    public final void c() {
        this.tclose = this.c.a.b();
    }

    public final void d() {
        this.topen = this.c.a.b();
    }
}
