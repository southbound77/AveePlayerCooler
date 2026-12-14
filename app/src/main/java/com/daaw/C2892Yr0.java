package com.daaw;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Yr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2892Yr0 implements InterfaceC3277as0 {
    public final Collection a;

    public C2892Yr0(Collection collection) {
        KotlinIntrinsics.g(collection, "packageFragments");
        this.a = collection;
    }

    public static final AP f(InterfaceC2372Tr0 interfaceC2372Tr0) {
        KotlinIntrinsics.g(interfaceC2372Tr0, "it");
        return interfaceC2372Tr0.d();
    }

    public static final boolean g(AP ap, AP ap2) {
        KotlinIntrinsics.g(ap, "$fqName");
        KotlinIntrinsics.g(ap2, "it");
        return !ap2.d() && KotlinIntrinsics.c(ap2.e(), ap);
    }

    @Override // com.daaw.InterfaceC3277as0
    public boolean a(AP ap) {
        KotlinIntrinsics.g(ap, "fqName");
        Collection collection = this.a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (KotlinIntrinsics.c(((InterfaceC2372Tr0) it.next()).d(), ap)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.daaw.InterfaceC3277as0
    public void b(AP ap, Collection collection) {
        KotlinIntrinsics.g(ap, "fqName");
        KotlinIntrinsics.g(collection, "packageFragments");
        for (Object obj : this.a) {
            if (KotlinIntrinsics.c(((InterfaceC2372Tr0) obj).d(), ap)) {
                collection.add(obj);
            }
        }
    }

    @Override // com.daaw.InterfaceC2580Vr0
    public List c(AP ap) {
        KotlinIntrinsics.g(ap, "fqName");
        Collection collection = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (KotlinIntrinsics.c(((InterfaceC2372Tr0) obj).d(), ap)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.daaw.InterfaceC2580Vr0
    public Collection u(AP ap, KFunction1 nq) {
        KotlinIntrinsics.g(ap, "fqName");
        KotlinIntrinsics.g(nq, "nameFilter");
        return UP0.A(UP0.n(UP0.t(AbstractC2455Um.V(this.a), C2684Wr0.B), new C2788Xr0(ap)));
    }
}
