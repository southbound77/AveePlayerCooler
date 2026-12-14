package com.daaw;

/* JADX INFO: loaded from: classes4.dex */
public abstract class KF0 {
    public static final Class a(ClassLoader classLoader, String str) {
        KotlinIntrinsics.g(classLoader, "<this>");
        KotlinIntrinsics.g(str, "fqName");
        try {
            return Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
