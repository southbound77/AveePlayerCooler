package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public final class SemanticsPropertyKey {
    public final String a;
    public final KFunction2 b;

    public static final class a extends Lambda implements KFunction2 {
        public static final a B = new a();

        public a() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        public final Object invoke(Object obj, Object obj2) {
            return obj == null ? obj2 : obj;
        }
    }

    public SemanticsPropertyKey(String str, KFunction2 kFunction2) {
        KotlinIntrinsics.g(str, "name");
        KotlinIntrinsics.g(kFunction2, "mergePolicy");
        this.a = str;
        this.b = kFunction2;
    }

    public final String a() {
        return this.a;
    }

    public final Object b(Object obj, Object obj2) {
        return this.b.invoke(obj, obj2);
    }

    public final void c(CP0 cp0, W60 w60, Object obj) {
        KotlinIntrinsics.g(cp0, "thisRef");
        KotlinIntrinsics.g(w60, "property");
        cp0.e(this, obj);
    }

    public String toString() {
        return "SemanticsPropertyKey: " + this.a;
    }

    public /* synthetic */ SemanticsPropertyKey(String str, KFunction2 kFunction2, int i, AbstractC2911Yw abstractC2911Yw) {
        this(str, (i & 2) != 0 ? a.B : kFunction2);
    }
}
