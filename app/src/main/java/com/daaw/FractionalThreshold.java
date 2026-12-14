package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public final class FractionalThreshold implements InterfaceC8367t31 {
    public final float a;

    public FractionalThreshold(float f) {
        this.a = f;
    }

    @Override // com.daaw.InterfaceC8367t31
    public float a(InterfaceC4988gz interfaceC4988gz, float f, float f2) {
        KotlinIntrinsics.g(interfaceC4988gz, "<this>");
        return AbstractC7425ph0.a(f, f2, this.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FractionalThreshold) && KotlinIntrinsics.c(Float.valueOf(this.a), Float.valueOf(((FractionalThreshold) obj).a));
    }

    public int hashCode() {
        return Float.floatToIntBits(this.a);
    }

    public String toString() {
        return "FractionalThreshold(fraction=" + this.a + ')';
    }
}
