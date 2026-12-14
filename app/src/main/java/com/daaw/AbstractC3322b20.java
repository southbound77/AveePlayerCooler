package com.daaw;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.b20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3322b20 {
    public static EventAction2 a = new EventAction2();
    public static EventAction1 b = new EventAction1();

    /* JADX INFO: renamed from: com.daaw.b20$a */
    public static class a extends AbstractC3043a20 {
        public static AbstractC3043a20 g = new a();

        /* JADX INFO: renamed from: com.daaw.b20$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0155a extends AbstractC7524q2 {
            public AbstractC0155a() {
                super(a.g);
            }

            public abstract void c(Object obj, List list);
        }

        public a() {
            super(4, true, RDrawable.ic_add2, RString2.libItemAction_addToFolders);
        }

        @Override // com.daaw.AbstractC3043a20
        public void b(List list, List list2) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                ((AbstractC0155a) list2.get(i)).c(list.get(i), arrayList);
            }
            AbstractC3322b20.b.a(arrayList);
        }
    }

    /* JADX INFO: renamed from: com.daaw.b20$b */
    public static class b extends AbstractC3043a20 {
        public static AbstractC3043a20 g = new b();

        /* JADX INFO: renamed from: com.daaw.b20$b$a */
        public static abstract class a extends AbstractC7524q2 {
            public a() {
                super(b.g);
            }

            public abstract void c(Object obj, C2138Rl0 c2138Rl0);
        }

        public b() {
            super(4, false, true, RDrawable.ic_close, RString2.libItemAction_removeFolder);
        }

        @Override // com.daaw.AbstractC3043a20
        public void b(List list, List list2) {
            C2138Rl0 c2138Rl0 = new C2138Rl0();
            for (int i = 0; i < list.size(); i++) {
                ((a) list2.get(i)).c(list.get(i), c2138Rl0);
            }
            ObjectPair objectPair = c2138Rl0.size() > 0 ? c2138Rl0.get(c2138Rl0.size() - 1) : null;
            if (objectPair != null) {
                AbstractC3322b20.a.a((String) objectPair.first, (String) objectPair.second);
            }
        }
    }
}
