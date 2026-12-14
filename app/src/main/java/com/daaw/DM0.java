package com.daaw;

import com.daaw.AbstractC4512fJ0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class DM0 implements KContinuation, InterfaceC8320st {
    public static final a C = new a(null);
    public static final AtomicReferenceFieldUpdater D = AtomicReferenceFieldUpdater.newUpdater(DM0.class, Object.class, "result");
    public final KContinuation B;
    private volatile Object result;

    public static final class a {
        public /* synthetic */ a(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public a() {
        }
    }

    public DM0(KContinuation kContinuation, Object obj) {
        KotlinIntrinsics.g(kContinuation, "delegate");
        this.B = kContinuation;
        this.result = obj;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        EnumC8041rt enumC8041rt = EnumC8041rt.C;
        if (obj == enumC8041rt) {
            if (AbstractC5549j0.a(D, this, enumC8041rt, I10.c())) {
                return I10.c();
            }
            obj = this.result;
        }
        if (obj == EnumC8041rt.D) {
            return I10.c();
        }
        if (obj instanceof AbstractC4512fJ0.b) {
            throw ((AbstractC4512fJ0.b) obj).B;
        }
        return obj;
    }

    @Override // com.daaw.KContinuation
    public InterfaceC4684ft getContext() {
        return this.B.getContext();
    }

    @Override // com.daaw.InterfaceC8320st
    public InterfaceC8320st h() {
        KContinuation kContinuation = this.B;
        if (kContinuation instanceof InterfaceC8320st) {
            return (InterfaceC8320st) kContinuation;
        }
        return null;
    }

    public String toString() {
        return "SafeContinuation for " + this.B;
    }

    @Override // com.daaw.KContinuation
    public void x(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC8041rt enumC8041rt = EnumC8041rt.C;
            if (obj2 == enumC8041rt) {
                if (AbstractC5549j0.a(D, this, enumC8041rt, obj)) {
                    return;
                }
            } else {
                if (obj2 != I10.c()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (AbstractC5549j0.a(D, this, I10.c(), EnumC8041rt.D)) {
                    this.B.x(obj);
                    return;
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DM0(KContinuation kContinuation) {
        this(kContinuation, EnumC8041rt.C);
        KotlinIntrinsics.g(kContinuation, "delegate");
    }
}
