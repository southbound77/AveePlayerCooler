package com.daaw;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class LV {
    public final int maxAttempts;
    public final long hedgingDelayNanos;
    public final Set nonFatalStatusCodes;

    public LV(int i, long j, Set set) {
        this.maxAttempts = i;
        this.hedgingDelayNanos = j;
        this.nonFatalStatusCodes = PY.G(set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && LV.class == obj.getClass()) {
            LV lv = (LV) obj;
            if (this.maxAttempts == lv.maxAttempts && this.hedgingDelayNanos == lv.hedgingDelayNanos && AbstractC8301sp0.a(this.nonFatalStatusCodes, lv.nonFatalStatusCodes)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC8301sp0.b(Integer.valueOf(this.maxAttempts), Long.valueOf(this.hedgingDelayNanos), this.nonFatalStatusCodes);
    }

    public String toString() {
        return AbstractC6329ll0.b(this).b("maxAttempts", this.maxAttempts).c("hedgingDelayNanos", this.hedgingDelayNanos).d("nonFatalStatusCodes", this.nonFatalStatusCodes).toString();
    }
}
