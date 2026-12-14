package com.daaw;

import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: com.daaw.nk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C6882nk0 {
    public final d type;
    public final String fullMethodName;
    public final String c;
    public final c requestMarshaller;
    public final c responseMarshaller;
    public final Object schemaDescriptor;
    public final boolean idempotent;
    public final boolean safe;
    public final boolean sampledToLocalTracing;
    public final AtomicReferenceArray j;

    /* JADX INFO: renamed from: com.daaw.nk0$b */
    public static final class b {
        public c a;
        public c b;
        public d c;
        public String d;
        public boolean e;
        public boolean f;
        public Object g;
        public boolean h;

        public C6882nk0 a() {
            return new C6882nk0(this.c, this.d, this.a, this.b, this.g, this.e, this.f, this.h);
        }

        public b b(String str) {
            this.d = str;
            return this;
        }

        public b c(c cVar) {
            this.a = cVar;
            return this;
        }

        public b d(c cVar) {
            this.b = cVar;
            return this;
        }

        public b e(boolean z) {
            this.h = z;
            return this;
        }

        public b f(d dVar) {
            this.c = dVar;
            return this;
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.nk0$c */
    public interface c {
        Object a(InputStream inputStream);

        InputStream b(Object obj);
    }

    /* JADX INFO: renamed from: com.daaw.nk0$d */
    public enum d {
        UNARY,
        CLIENT_STREAMING,
        SERVER_STREAMING,
        BIDI_STREAMING,
        UNKNOWN;

        public final boolean a() {
            return this == UNARY || this == SERVER_STREAMING;
        }
    }

    public static String a(String str) {
        int iLastIndexOf = ((String) AbstractC7785qy0.o(str, "fullMethodName")).lastIndexOf(47);
        if (iLastIndexOf == -1) {
            return null;
        }
        return str.substring(0, iLastIndexOf);
    }

    public static String b(String str, String str2) {
        return ((String) AbstractC7785qy0.o(str, "fullServiceName")) + "/" + ((String) AbstractC7785qy0.o(str2, "methodName"));
    }

    public static b g() {
        return h(null, null);
    }

    public static b h(c cVar, c cVar2) {
        return new b().c(cVar).d(cVar2);
    }

    public String c() {
        return this.fullMethodName;
    }

    public String d() {
        return this.c;
    }

    public d e() {
        return this.type;
    }

    public boolean f() {
        return this.safe;
    }

    public Object i(InputStream inputStream) {
        return this.responseMarshaller.a(inputStream);
    }

    public InputStream j(Object obj) {
        return this.requestMarshaller.b(obj);
    }

    public String toString() {
        return AbstractC6329ll0.b(this).d("fullMethodName", this.fullMethodName).d("type", this.type).e("idempotent", this.idempotent).e("safe", this.safe).e("sampledToLocalTracing", this.sampledToLocalTracing).d("requestMarshaller", this.requestMarshaller).d("responseMarshaller", this.responseMarshaller).d("schemaDescriptor", this.schemaDescriptor).k().toString();
    }

    public C6882nk0(d dVar, String str, c cVar, c cVar2, Object obj, boolean z, boolean z2, boolean z3) {
        this.j = new AtomicReferenceArray(2);
        this.type = (d) AbstractC7785qy0.o(dVar, "type");
        this.fullMethodName = (String) AbstractC7785qy0.o(str, "fullMethodName");
        this.c = a(str);
        this.requestMarshaller = (c) AbstractC7785qy0.o(cVar, "requestMarshaller");
        this.responseMarshaller = (c) AbstractC7785qy0.o(cVar2, "responseMarshaller");
        this.schemaDescriptor = obj;
        this.idempotent = z;
        this.safe = z2;
        this.sampledToLocalTracing = z3;
    }
}
