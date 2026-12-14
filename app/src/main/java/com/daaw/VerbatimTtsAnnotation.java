package com.daaw;

/* JADX INFO: renamed from: com.daaw.vd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class VerbatimTtsAnnotation extends AbstractC10063z61 {
    public final String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerbatimTtsAnnotation(String str) {
        super(null);
        KotlinIntrinsics.g(str, "verbatim");
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VerbatimTtsAnnotation) && KotlinIntrinsics.c(this.a, ((VerbatimTtsAnnotation) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.a + ')';
    }
}
