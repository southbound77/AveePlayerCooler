package com.daaw;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.bZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3462bZ0 implements InterfaceC6549mZ0 {
    public final C1631Mu[] B;
    public final long[] C;

    public C3462bZ0(C1631Mu[] c1631MuArr, long[] jArr) {
        this.B = c1631MuArr;
        this.C = jArr;
    }

    @Override // com.daaw.InterfaceC6549mZ0
    public int a(long j) {
        int iC = ExoUtil.c(this.C, j, false, false);
        if (iC < this.C.length) {
            return iC;
        }
        return -1;
    }

    @Override // com.daaw.InterfaceC6549mZ0
    public long c(int i) {
        AbstractC7115ob.a(i >= 0);
        AbstractC7115ob.a(i < this.C.length);
        return this.C[i];
    }

    @Override // com.daaw.InterfaceC6549mZ0
    public List g(long j) {
        C1631Mu c1631Mu;
        int iE = ExoUtil.e(this.C, j, true, false);
        return (iE == -1 || (c1631Mu = this.B[iE]) == null) ? Collections.EMPTY_LIST : Collections.singletonList(c1631Mu);
    }

    @Override // com.daaw.InterfaceC6549mZ0
    public int h() {
        return this.C.length;
    }
}
