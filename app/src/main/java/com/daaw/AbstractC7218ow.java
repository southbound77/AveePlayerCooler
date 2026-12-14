package com.daaw;

import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.daaw.ow, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7218ow {
    public static final void a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    public static final InterfaceC6939nw b(BaseContinuationImpl baseContinuationImpl) {
        return (InterfaceC6939nw) baseContinuationImpl.getClass().getAnnotation(InterfaceC6939nw.class);
    }

    public static final int c(BaseContinuationImpl baseContinuationImpl) {
        try {
            Field declaredField = baseContinuationImpl.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(baseContinuationImpl);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(BaseContinuationImpl baseContinuationImpl) {
        String strC;
        KotlinIntrinsics.g(baseContinuationImpl, "<this>");
        InterfaceC6939nw interfaceC6939nwB = b(baseContinuationImpl);
        if (interfaceC6939nwB == null) {
            return null;
        }
        a(1, interfaceC6939nwB.v());
        int iC = c(baseContinuationImpl);
        int i = iC < 0 ? -1 : interfaceC6939nwB.l()[iC];
        String strB = C4356el0.a.b(baseContinuationImpl);
        if (strB == null) {
            strC = interfaceC6939nwB.c();
        } else {
            strC = strB + '/' + interfaceC6939nwB.c();
        }
        return new StackTraceElement(strC, interfaceC6939nwB.m(), interfaceC6939nwB.f(), i);
    }
}
