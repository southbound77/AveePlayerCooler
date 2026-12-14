package com.daaw;

import java.util.Set;

/* JADX INFO: renamed from: com.daaw.mJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C6485mJ0 {
    public final int maxAttempts;
    public final long initialBackoffNanos;
    public final long maxBackoffNanos;
    public final double backoffMultiplier;
    public final Long perAttemptRecvTimeoutNanos;
    public final Set retryableStatusCodes;

    public C6485mJ0(int i, long j, long j2, double d, Long l, Set set) {
        this.maxAttempts = i;
        this.initialBackoffNanos = j;
        this.maxBackoffNanos = j2;
        this.backoffMultiplier = d;
        this.perAttemptRecvTimeoutNanos = l;
        this.retryableStatusCodes = PY.G(set);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6485mJ0)) {
            return false;
        }
        C6485mJ0 c6485mJ0 = (C6485mJ0) obj;
        return this.maxAttempts == c6485mJ0.maxAttempts && this.initialBackoffNanos == c6485mJ0.initialBackoffNanos && this.maxBackoffNanos == c6485mJ0.maxBackoffNanos && Double.compare(this.backoffMultiplier, c6485mJ0.backoffMultiplier) == 0 && AbstractC8301sp0.a(this.perAttemptRecvTimeoutNanos, c6485mJ0.perAttemptRecvTimeoutNanos) && AbstractC8301sp0.a(this.retryableStatusCodes, c6485mJ0.retryableStatusCodes);
    }

    public int hashCode() {
        return AbstractC8301sp0.b(Integer.valueOf(this.maxAttempts), Long.valueOf(this.initialBackoffNanos), Long.valueOf(this.maxBackoffNanos), Double.valueOf(this.backoffMultiplier), this.perAttemptRecvTimeoutNanos, this.retryableStatusCodes);
    }

    public String toString() {
        return AbstractC6329ll0.b(this).b("maxAttempts", this.maxAttempts).c("initialBackoffNanos", this.initialBackoffNanos).c("maxBackoffNanos", this.maxBackoffNanos).a("backoffMultiplier", this.backoffMultiplier).d("perAttemptRecvTimeoutNanos", this.perAttemptRecvTimeoutNanos).d("retryableStatusCodes", this.retryableStatusCodes).toString();
    }
}
