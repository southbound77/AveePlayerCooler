package com.daaw;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SuspendLambda extends ContinuationImpl implements InterfaceC7353pR {
    public final int E;

    public SuspendLambda(int i, KContinuation kContinuation) {
        super(kContinuation);
        this.E = i;
    }

    @Override // com.daaw.InterfaceC7353pR
    public int getArity() {
        return this.E;
    }

    @Override // com.daaw.BaseContinuationImpl
    public String toString() {
        if (l() != null) {
            return super.toString();
        }
        String strI = AbstractC5624jG0.i(this);
        KotlinIntrinsics.f(strI, "renderLambdaToString(...)");
        return strI;
    }
}
