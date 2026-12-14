package com.daaw;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.daaw.sj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8270sj {
    public static final C8270sj a = new C8270sj();
    public static Method insertReorderBarrier;
    public static Method insertInorderBarrier;
    public static boolean d;

    public final void a(Canvas canvas, boolean z) {
        Method method;
        KotlinIntrinsics.g(canvas, "canvas");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            C9114vj.a.a(canvas, z);
            return;
        }
        if (!d) {
            try {
                if (i == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    insertReorderBarrier = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    insertInorderBarrier = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    insertReorderBarrier = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    insertInorderBarrier = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = insertReorderBarrier;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = insertInorderBarrier;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            d = true;
        }
        if (z) {
            try {
                Method method4 = insertReorderBarrier;
                if (method4 != null) {
                    KotlinIntrinsics.d(method4);
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = insertInorderBarrier) == null) {
            return;
        }
        KotlinIntrinsics.d(method);
        method.invoke(canvas, null);
    }
}
