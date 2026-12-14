package com.daaw;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.daaw.C1773Od1;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.mp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C6627mp implements C1773Od1.a {
    public WeakReference a = new WeakReference(null);
    public b[] b;
    public C1773Od1.a[] c;
    public NW[] d;
    public GW[] e;

    /* JADX INFO: renamed from: com.daaw.mp$a */
    public class a implements GW {
        public int a;

        public a(int i) {
            this.a = i;
        }

        @Override // com.daaw.GW
        public void a() {
            GW gwB = C6627mp.this.b();
            if (gwB != null) {
                gwB.a();
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.mp$b */
    public static class b {
        public final int a;

        public b(int i) {
            this.a = i;
        }

        public int a() {
            return this.a;
        }
    }

    public C6627mp(b[] bVarArr, C1773Od1.a[] aVarArr, NW[] nwArr) {
        this.d = nwArr;
        this.b = bVarArr;
        this.c = aVarArr;
        this.e = new GW[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            this.e[i] = new a(i);
            aVarArr[i].f(this.e[i]);
        }
    }

    @Override // com.daaw.C1773Od1.a
    public int a() {
        int iA = 0;
        for (int i = 0; i < this.c.length; i++) {
            iA = this.d[i].z() ? iA + this.c[i].a() + 1 : iA + 1;
        }
        return iA;
    }

    public GW b() {
        return (GW) this.a.get();
    }

    public ObjectPair c(int i) {
        int i2 = 0;
        int iA = 0;
        int i3 = 0;
        while (i2 < this.c.length) {
            iA = this.d[i2].z() ? iA + this.c[i2].a() + 1 : iA + 1;
            if (i < iA) {
                return new ObjectPair(Integer.valueOf((i - i3) - 1), Integer.valueOf(i2));
            }
            i2++;
            i3 = iA;
        }
        return new ObjectPair(-1, -1);
    }

    @Override // com.daaw.C1773Od1.a
    public void f(GW gw) {
        this.a = new WeakReference(gw);
    }

    @Override // com.daaw.C1773Od1.a
    public long getItemId(int i) {
        ObjectPair objectPairC = c(i);
        if (((Integer) objectPairC.first).intValue() < 0) {
            return -1L;
        }
        return this.c[((Integer) objectPairC.second).intValue()].getItemId(((Integer) objectPairC.first).intValue());
    }

    @Override // com.daaw.C1773Od1.a
    public int getItemViewType(int i) {
        ObjectPair objectPairC = c(i);
        return ((Integer) objectPairC.first).intValue() < 0 ? this.b[((Integer) objectPairC.second).intValue()].a() : this.c[((Integer) objectPairC.second).intValue()].getItemViewType(((Integer) objectPairC.first).intValue());
    }

    @Override // com.daaw.C1773Od1.a
    public void i(int i, int i2, List list) {
        ObjectPair objectPairC = c(i);
        ObjectPair objectPairC2 = c(i2);
        if (((Integer) objectPairC.second).equals(objectPairC.first)) {
            this.c[((Integer) objectPairC2.second).intValue()].i(((Integer) objectPairC.first).intValue(), ((Integer) objectPairC2.first).intValue(), list);
        } else {
            AbstractC0441Bk1.c("Assert posFrom.obj2 != posFrom.obj1");
            this.c[((Integer) objectPairC2.second).intValue()].i(((Integer) objectPairC.first).intValue(), -1, list);
        }
    }

    @Override // com.daaw.C1773Od1.a
    public void j() {
        for (C1773Od1.a aVar : this.c) {
            aVar.j();
        }
    }

    @Override // com.daaw.C1773Od1.a
    public RecyclerView.D r(ViewGroup viewGroup, int i) {
        return AbstractC5728je1.a(viewGroup.getContext(), viewGroup, i, this.d[0]);
    }

    @Override // com.daaw.C1773Od1.a
    public int t(int i) {
        return 0;
    }

    @Override // com.daaw.C1773Od1.a
    public void v(RecyclerView.D d, int i) {
        ObjectPair objectPairC = c(i);
        if (((Integer) objectPairC.first).intValue() < 0) {
            ((AbstractC1464Le) d).Q(this.d[((Integer) objectPairC.second).intValue()], ((Integer) objectPairC.second).intValue());
        } else {
            this.c[((Integer) objectPairC.second).intValue()].v(d, ((Integer) objectPairC.first).intValue());
        }
    }
}
