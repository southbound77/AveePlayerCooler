package com.daaw;

/* JADX INFO: renamed from: com.daaw.h10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4999h10 {
    public final String description;
    public final b severity;
    public final long timestampNanos;
    public final InterfaceC8921v10 channelRef;
    public final InterfaceC8921v10 subchannelRef;

    /* JADX INFO: renamed from: com.daaw.h10$a */
    public static final class a {
        public String a;
        public b b;
        public Long c;
        public InterfaceC8921v10 d;
        public InterfaceC8921v10 e;

        public C4999h10 a() {
            AbstractC7785qy0.o(this.a, "description");
            AbstractC7785qy0.o(this.b, "severity");
            AbstractC7785qy0.o(this.c, "timestampNanos");
            AbstractC7785qy0.u(this.d == null || this.e == null, "at least one of channelRef and subchannelRef must be null");
            return new C4999h10(this.a, this.b, this.c.longValue(), this.d, this.e);
        }

        public a b(String str) {
            this.a = str;
            return this;
        }

        public a c(b bVar) {
            this.b = bVar;
            return this;
        }

        public a d(InterfaceC8921v10 interfaceC8921v10) {
            this.e = interfaceC8921v10;
            return this;
        }

        public a e(long j) {
            this.c = Long.valueOf(j);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.daaw.h10$b */
    public enum b {
        CT_UNKNOWN,
        CT_INFO,
        CT_WARNING,
        CT_ERROR
    }

    public boolean equals(Object obj) {
        if (obj instanceof C4999h10) {
            C4999h10 c4999h10 = (C4999h10) obj;
            if (AbstractC8301sp0.a(this.description, c4999h10.description) && AbstractC8301sp0.a(this.severity, c4999h10.severity) && this.timestampNanos == c4999h10.timestampNanos && AbstractC8301sp0.a(this.channelRef, c4999h10.channelRef) && AbstractC8301sp0.a(this.subchannelRef, c4999h10.subchannelRef)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC8301sp0.b(this.description, this.severity, Long.valueOf(this.timestampNanos), this.channelRef, this.subchannelRef);
    }

    public String toString() {
        return AbstractC6329ll0.b(this).d("description", this.description).d("severity", this.severity).c("timestampNanos", this.timestampNanos).d("channelRef", this.channelRef).d("subchannelRef", this.subchannelRef).toString();
    }

    public C4999h10(String str, b bVar, long j, InterfaceC8921v10 interfaceC8921v10, InterfaceC8921v10 interfaceC8921v102) {
        this.description = str;
        this.severity = (b) AbstractC7785qy0.o(bVar, "severity");
        this.timestampNanos = j;
        this.channelRef = interfaceC8921v10;
        this.subchannelRef = interfaceC8921v102;
    }
}
