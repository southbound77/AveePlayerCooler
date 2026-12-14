package com.daaw;

/* JADX INFO: renamed from: com.daaw.kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ColorStyle implements Y11 {
    public final long b;

    public /* synthetic */ ColorStyle(long j, AbstractC2911Yw abstractC2911Yw) {
        this(j);
    }

    @Override // com.daaw.Y11
    public long a() {
        return this.b;
    }

    @Override // com.daaw.Y11
    public /* synthetic */ Y11 b(Y11 y11) {
        return X11.a(this, y11);
    }

    @Override // com.daaw.Y11
    public /* synthetic */ Y11 c(KFunction0 lq) {
        return X11.b(this, lq);
    }

    @Override // com.daaw.Y11
    public AbstractC2117Rg d() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ColorStyle) && C2559Vm.o(this.b, ((ColorStyle) obj).b);
    }

    public int hashCode() {
        return C2559Vm.u(this.b);
    }

    public String toString() {
        return "ColorStyle(value=" + ((Object) C2559Vm.v(this.b)) + ')';
    }

    public ColorStyle(long j) {
        this.b = j;
        if (j == C2559Vm.b.g()) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextDrawStyle.Unspecified instead.");
        }
    }
}
