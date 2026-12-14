package com.daaw;

/* JADX INFO: renamed from: com.daaw.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4998h1 {
    public final String a;
    public final KFunction b;

    public C4998h1(String str, KFunction kFunction) {
        this.a = str;
        this.b = kFunction;
    }

    public final KFunction a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4998h1)) {
            return false;
        }
        C4998h1 c4998h1 = (C4998h1) obj;
        return KotlinIntrinsics.c(this.a, c4998h1.a) && KotlinIntrinsics.c(this.b, c4998h1.b);
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        KFunction kFunction = this.b;
        return iHashCode + (kFunction != null ? kFunction.hashCode() : 0);
    }

    public String toString() {
        return "AccessibilityAction(label=" + this.a + ", action=" + this.b + ')';
    }
}
