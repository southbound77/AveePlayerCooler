package com.daaw;

import com.daaw.QueueOrder;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.yC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class SequentialQueueOrder implements QueueOrder {
    public QueueOrder.a b = null;
    public int a = 0;

    @Override // com.daaw.QueueOrder
    public int a() {
        return this.a;
    }

    @Override // com.daaw.QueueOrder
    public void b(int i) {
        this.a = i;
    }

    @Override // com.daaw.QueueOrder
    public boolean c(List list, int i, int i2, boolean z, int i3) {
        boolean z2;
        int iF = PlaybackQueueManager.f(this.a, list, i, i2, z);
        this.a = iF;
        if (iF < 0) {
            this.a = PlaybackQueueManager.i(iF, list, i2);
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.a < 0) {
            this.a = 0;
            z2 = true;
        }
        if (this.a >= i3) {
            this.a = i3 - 1;
            z2 = true;
        }
        QueueOrder.a aVar = this.b;
        if (aVar != null) {
            aVar.a(this, true, z2);
        }
        return z2;
    }

    @Override // com.daaw.QueueOrder
    public boolean e(int i) {
        int iH = h(false);
        this.a = iH;
        if (iH < i) {
            return false;
        }
        this.a = i - 1;
        return true;
    }

    @Override // com.daaw.QueueOrder
    public void g() {
        int iM = m(false);
        this.a = iM;
        if (iM < 0) {
            this.a = 0;
        }
    }

    @Override // com.daaw.QueueOrder
    public int h(boolean z) {
        return this.a + 1;
    }

    @Override // com.daaw.QueueOrder
    public int i(boolean z) {
        return this.a;
    }

    @Override // com.daaw.QueueOrder
    public void j() {
        this.a = 0;
    }

    @Override // com.daaw.QueueOrder
    public boolean k(int i, int i2, int i3, boolean z, int i4) {
        boolean z2;
        int iH = PlaybackQueueManager.h(this.a, i, i2, i3, z);
        this.a = iH;
        if (iH < 0) {
            this.a = i - 1;
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.a < 0) {
            this.a = 0;
            z2 = true;
        }
        if (this.a >= i4) {
            this.a = i4 - 1;
            z2 = true;
        }
        QueueOrder.a aVar = this.b;
        if (aVar != null) {
            aVar.a(this, true, z2);
        }
        return z2;
    }

    @Override // com.daaw.QueueOrder
    public void l(int i) {
        this.a = i;
    }

    public int m(boolean z) {
        return this.a - 1;
    }

    public void n(int i, QueueOrder.a aVar) {
        this.b = aVar;
        this.a = 0;
        b(i);
        if (aVar != null) {
            aVar.a(this, false, true);
        }
    }

    @Override // com.daaw.QueueOrder
    public int d(int i) {
        return i;
    }

    @Override // com.daaw.QueueOrder
    public int f(int i, int i2) {
        return i;
    }
}
