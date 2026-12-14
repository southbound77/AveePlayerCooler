package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public final class FixedThreshold implements InterfaceC8367t31 {
    public final float a;

    public /* synthetic */ FixedThreshold(float f, AbstractC2911Yw abstractC2911Yw) {
        this(f);
    }

    @Override // com.daaw.InterfaceC8367t31
    public float a(InterfaceC4988gz interfaceC4988gz, float f, float f2) {
        KotlinIntrinsics.g(interfaceC4988gz, "<this>");
        return f + (interfaceC4988gz.O(this.a) * Math.signum(f2 - f));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FixedThreshold) && C6460mD.n(this.a, ((FixedThreshold) obj).a);
    }

    public int hashCode() {
        return C6460mD.o(this.a);
    }

    public String toString() {
        return "FixedThreshold(offset=" + ((Object) C6460mD.p(this.a)) + ')';
    }

    public FixedThreshold(float f) {
        this.a = f;
    }
}
