package com.daaw;

/* JADX INFO: renamed from: com.daaw.Rw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2181Rw extends AbstractC8670u80 {
    public static final a h = new a(null);
    public static final KLazy i = LazyKt.lazy(C2077Qw.B);

    /* JADX INFO: renamed from: com.daaw.Rw$a */
    public static final class a {
        public /* synthetic */ a(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public final C2181Rw a() {
            return (C2181Rw) C2181Rw.i.getValue();
        }

        public a() {
        }
    }

    public C2181Rw(boolean z) {
        super(new C9085vd0("DefaultBuiltIns"));
        if (z) {
            f(false);
        }
    }

    public static final C2181Rw F0() {
        return new C2181Rw(false, 1, null);
    }

    public /* synthetic */ C2181Rw(boolean z, int i2, AbstractC2911Yw abstractC2911Yw) {
        this((i2 & 1) != 0 ? true : z);
    }
}
