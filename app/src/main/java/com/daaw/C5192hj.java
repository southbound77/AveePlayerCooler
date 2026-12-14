package com.daaw;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.daaw.hj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C5192hj extends C2395Tx {
    public final Runnable c;
    public final KFunction1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5192hj(Lock lock, Runnable runnable, KFunction1 nq) {
        super(lock);
        KotlinIntrinsics.g(lock, "lock");
        KotlinIntrinsics.g(runnable, "checkCancelled");
        KotlinIntrinsics.g(nq, "interruptedExceptionHandler");
        this.c = runnable;
        this.d = nq;
    }

    @Override // com.daaw.C2395Tx, com.daaw.MS0
    public void b() {
        while (!c().tryLock(50L, TimeUnit.MILLISECONDS)) {
            try {
                this.c.run();
            } catch (InterruptedException e) {
                this.d.invoke(e);
                return;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5192hj(Runnable runnable, KFunction1 nq) {
        this(new ReentrantLock(), runnable, nq);
        KotlinIntrinsics.g(runnable, "checkCancelled");
        KotlinIntrinsics.g(nq, "interruptedExceptionHandler");
    }
}
