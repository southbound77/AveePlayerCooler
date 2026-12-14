package com.daaw;

/* JADX INFO: renamed from: com.daaw.ab0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class LazyKt {

    /* JADX INFO: renamed from: com.daaw.ab0$a */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LazyThreadSafetyMode.values().length];
            try {
                iArr[LazyThreadSafetyMode.B.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LazyThreadSafetyMode.C.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LazyThreadSafetyMode.D.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static KLazy lazy(KFunction0 lq) {
        KotlinIntrinsics.g(lq, "initializer");
        return new C4148e01(lq, null, 2, null);
    }

    public static KLazy b(LazyThreadSafetyMode lazyThreadSafetyMode, KFunction0 lq) {
        KotlinIntrinsics.g(lazyThreadSafetyMode, "mode");
        KotlinIntrinsics.g(lq, "initializer");
        int i = a.a[lazyThreadSafetyMode.ordinal()];
        if (i == 1) {
            return new C4148e01(lq, null, 2, null);
        }
        if (i == 2) {
            return new KM0(lq);
        }
        if (i == 3) {
            return new Z91(lq);
        }
        throw new C6902no0();
    }
}
