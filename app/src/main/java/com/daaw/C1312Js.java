package com.daaw;

import android.app.Activity;
import com.daaw.EventAction2;
import com.daaw.EventAction3;
import com.daaw.EventFunc0;
import com.daaw.EventFunc1;
import com.daaw.EventAction1;
import com.daaw.C5004h20;
import com.daaw.EventAction0;
import com.daaw.avee.MainActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Js, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1312Js {
    public boolean a = false;
    public HashMap b = new HashMap();
    public List c = new LinkedList();

    /* JADX INFO: renamed from: com.daaw.Js$a */
    public class a implements EventAction1.Listener {
        public a() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Boolean bool) {
            C1312Js.this.a = bool.booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Js$b */
    public class b implements EventAction2.Listener {
        public b() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(C5004h20.a aVar, Boolean bool) {
            C5004h20 c5004h20 = (C5004h20) C1312Js.this.b.get(aVar.c());
            if (c5004h20 == null) {
                c5004h20 = new C5004h20(aVar.c());
                C1312Js.this.b.put(aVar.c(), c5004h20);
            }
            if (bool.booleanValue()) {
                c5004h20.a(aVar);
            } else {
                c5004h20.c(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Js$c */
    public class c implements EventAction1.Listener {
        public c() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(InterfaceC5694jX interfaceC5694jX) {
            C1312Js.this.b.remove(interfaceC5694jX);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Js$d */
    public class d implements EventAction0.Listener {
        public d() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            Iterator it = new ArrayList(C1312Js.this.b.keySet()).iterator();
            while (it.hasNext()) {
                ItemActionRegistry.g.invoke((InterfaceC5694jX) it.next());
            }
            C1312Js.this.b.clear();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Js$e */
    public class e implements EventAction1.Listener {
        public e() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Activity activity) {
            ItemActionRegistry itemActionRegistryJ = ItemActionRegistry.j();
            if (itemActionRegistryJ != null) {
                itemActionRegistryJ.n();
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Js$f */
    public class f implements EventAction0.Listener {
        public f() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            ItemActionRegistry itemActionRegistryJ = ItemActionRegistry.j();
            if (itemActionRegistryJ != null) {
                itemActionRegistryJ.k();
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Js$g */
    public class g implements EventAction3.Listener {
        public g() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(AbstractC7524q2[] abstractC7524q2Arr, Boolean bool, C5004h20.a aVar) {
            ItemActionRegistry itemActionRegistryJ = ItemActionRegistry.j();
            if (itemActionRegistryJ != null) {
                itemActionRegistryJ.l(abstractC7524q2Arr, bool, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Js$h */
    public class h implements EventFunc0.Listener {
        public h() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke() {
            return Boolean.valueOf(C1312Js.this.a);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Js$i */
    public class i implements EventFunc1.Listener {
        public i() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(C5004h20.a aVar) {
            return Boolean.valueOf(C1312Js.this.d(aVar));
        }
    }

    public C1312Js() {
        ItemActionRegistry.e.subscribe(new a(), this.c);
        ItemActionRegistry.f.subscribe(new b(), this.c);
        ItemActionRegistry.g.subscribe(new c(), this.c);
        ItemActionRegistry.h.subscribe(new d(), this.c);
        MainActivity.J0.subscribe(new e(), this.c);
        MainActivity.P0.subscribe(new f(), this.c);
        AppFragmentBase.Z.subscribe(new g(), this.c);
        AppFragmentBase.a0.subscribe(new h(), this.c);
        AppFragmentBase.s0.subscribe(new i(), this.c);
    }

    public boolean d(C5004h20.a aVar) {
        C5004h20 c5004h20 = (C5004h20) this.b.get(aVar.c());
        return c5004h20 != null && c5004h20.b(aVar.d());
    }
}
