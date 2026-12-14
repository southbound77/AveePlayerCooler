package com.daaw;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NP0 {
    public abstract Object b(Object obj, KContinuation kContinuation);

    public final Object d(KP0 kp0, KContinuation kContinuation) {
        Object objE = e(kp0.iterator(), kContinuation);
        return objE == I10.c() ? objE : Unit.a;
    }

    public abstract Object e(Iterator it, KContinuation kContinuation);
}
