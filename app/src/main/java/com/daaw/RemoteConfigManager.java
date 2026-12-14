package com.daaw;

import com.daaw.C5091hM;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.daaw.gM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteConfigManager {
    public final HL a;
    public final InterfaceC0412Bd0 b;
    public final C3130aM c;
    public C5091hM d;

    /* JADX INFO: renamed from: com.daaw.gM$a */
    public static final class a implements InterfaceC9149vq {
        public a() {
        }

        @Override // com.daaw.InterfaceC9149vq
        public void a(AbstractC8863uq abstractC8863uq) {
            KotlinIntrinsics.g(abstractC8863uq, "configUpdate");
            RemoteConfigManager.this.f(abstractC8863uq.b());
        }

        @Override // com.daaw.InterfaceC9149vq
        public void b(C3687cM c3687cM) {
            KotlinIntrinsics.g(c3687cM, "error");
            RemoteConfigManager.this.b.f("Config update error with code: " + c3687cM.a(), c3687cM);
        }
    }

    public RemoteConfigManager(AppPreferences appPreferences) {
        KotlinIntrinsics.g(appPreferences, "sharedPrefs");
        this.a = new HL(appPreferences.e());
        this.b = AbstractC0837Fd0.a(RemoteConfigManager.class);
        C3130aM c3130aMJ = C3130aM.j();
        KotlinIntrinsics.f(c3130aMJ, "getInstance(...)");
        this.c = c3130aMJ;
        C5091hM c5091hMC = new C5091hM.b().d(3600L).c();
        KotlinIntrinsics.f(c5091hMC, "build(...)");
        this.d = c5091hMC;
        c3130aMJ.o(c5091hMC);
        g(this, null, 1, null);
        d();
    }

    public static /* synthetic */ void g(RemoteConfigManager remoteConfigManager, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            set = null;
        }
        remoteConfigManager.f(set);
    }

    public static final void h(RemoteConfigManager remoteConfigManager, Set set, AbstractC6963o11 abstractC6963o11) {
        KotlinIntrinsics.g(remoteConfigManager, "this$0");
        KotlinIntrinsics.g(abstractC6963o11, "fetch");
        if (abstractC6963o11.n()) {
            remoteConfigManager.b.e("Remote config fetch successful");
            remoteConfigManager.j(remoteConfigManager.c, set);
            return;
        }
        InterfaceC0412Bd0 interfaceC0412Bd0 = remoteConfigManager.b;
        Exception excJ = abstractC6963o11.j();
        interfaceC0412Bd0.h("Remote config fetch failed: " + (excJ != null ? excJ.getMessage() : null));
    }

    public final void d() {
        this.c.g(new a());
    }

    public final List e() {
        Collection collectionA = AbstractC5303i60.a(AbstractC5624jG0.b(this.a.getClass()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionA) {
            if (obj instanceof InterfaceC3347b70) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1703Nm.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((GL) ((InterfaceC3347b70) it.next()).get(this.a));
        }
        return arrayList2;
    }

    public final void f(final Set set) {
        this.c.i().b(new InterfaceC5228hq0() { // from class: com.daaw.fM
            @Override // com.daaw.InterfaceC5228hq0
            public final void a(AbstractC6963o11 abstractC6963o11) {
                RemoteConfigManager.h(this.a, set, abstractC6963o11);
            }
        });
    }

    public final HL i() {
        return this.a;
    }

    public final void j(C3130aM c3130aM, Set set) {
        Iterable<String> iterable;
        Object next;
        if (set != null) {
            iterable = set;
        } else {
            List listE = e();
            ArrayList arrayList = new ArrayList(AbstractC1703Nm.v(listE, 10));
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                arrayList.add(((GL) it.next()).a());
            }
            iterable = arrayList;
        }
        for (String str : iterable) {
            Iterator it2 = e().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (KotlinIntrinsics.c(((GL) next).a(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            GL gl = (GL) next;
            if (gl != null) {
                gl.c(c3130aM);
            }
        }
    }
}
