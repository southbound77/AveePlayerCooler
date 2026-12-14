package com.daaw;

import java.util.HashMap;

/* JADX INFO: renamed from: com.daaw.uV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC8765uV1 implements Runnable {
    public final /* synthetic */ String src;
    public final /* synthetic */ String cachedSrc;
    public final /* synthetic */ long D;
    public final /* synthetic */ AbstractC9330wV1 E;

    public RunnableC8765uV1(AbstractC9330wV1 abstractC9330wV1, String str, String str2, long j) {
        this.E = abstractC9330wV1;
        this.src = str;
        this.cachedSrc = str2;
        this.D = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheComplete");
        map.put("src", this.src);
        map.put("cachedSrc", this.cachedSrc);
        map.put("totalDuration", Long.toString(this.D));
        AbstractC9330wV1.j(this.E, "onPrecacheEvent", map);
    }
}
