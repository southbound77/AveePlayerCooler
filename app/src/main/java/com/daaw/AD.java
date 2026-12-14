package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AD {
    public static /* synthetic */ Object a(BD bd, EnumC9130vm0 enumC9130vm0, KFunction2 kFunction2, KContinuation kContinuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drag");
        }
        if ((i & 1) != 0) {
            enumC9130vm0 = EnumC9130vm0.Default;
        }
        return bd.a(enumC9130vm0, kFunction2, kContinuation);
    }
}
