package com.daaw;

/* JADX INFO: renamed from: com.daaw.yP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9863yP0 {
    public static final C9863yP0 a = new C9863yP0();
    public static final SemanticsPropertyKey b = new SemanticsPropertyKey("TestTagsAsResourceId", a.B);

    public final SemanticsPropertyKey a() {
        return b;
    }

    /* JADX INFO: renamed from: com.daaw.yP0$a */
    public static final class a extends Lambda implements KFunction2 {
        public static final a B = new a();

        public a() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Boolean) obj, ((Boolean) obj2).booleanValue());
        }

        public final Boolean a(Boolean bool, boolean z) {
            return bool;
        }
    }
}
