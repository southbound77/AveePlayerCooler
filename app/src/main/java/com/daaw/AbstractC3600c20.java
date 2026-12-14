package com.daaw;

import java.util.List;

/* JADX INFO: renamed from: com.daaw.c20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3600c20 {
    public static EventAction2 a = new EventAction2();
    public static EventAction2 b = new EventAction2();
    public static EventAction2 c = new EventAction2();

    /* JADX INFO: renamed from: com.daaw.c20$a */
    public static class a extends AbstractC3043a20 {
        public static AbstractC3043a20 g = new a();

        /* JADX INFO: renamed from: com.daaw.c20$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0157a extends AbstractC7524q2 {
            public AbstractC0157a() {
                super(a.g);
            }

            public abstract void c(Object obj, C2138Rl0 c2138Rl0);
        }

        public a() {
            super(4, false, true, RDrawable.ic_close, RString2.libItemAction_deletePlaylist);
        }

        @Override // com.daaw.AbstractC3043a20
        public void b(List list, List list2) {
            C2138Rl0 c2138Rl0 = new C2138Rl0();
            for (int i = 0; i < list.size(); i++) {
                ((AbstractC0157a) list2.get(i)).c(list.get(i), c2138Rl0);
            }
            ObjectPair objectPair = c2138Rl0.size() > 0 ? c2138Rl0.get(c2138Rl0.size() - 1) : null;
            if (objectPair != null) {
                Long l = (Long) objectPair.first;
                l.longValue();
                AbstractC3600c20.c.a(l, (String) objectPair.second);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.c20$b */
    public static class b extends AbstractC3043a20 {
        public static AbstractC3043a20 g = new b();

        /* JADX INFO: renamed from: com.daaw.c20$b$a */
        public static abstract class a extends AbstractC7524q2 {
            public a() {
                super(b.g);
            }

            public abstract void c(Object obj, C2138Rl0 c2138Rl0);
        }

        public b() {
            super(4, true, true, RDrawable.ic_close, RString2.libItemAction_removeStandalonePlaylist);
        }

        @Override // com.daaw.AbstractC3043a20
        public void b(List list, List list2) {
            C2138Rl0 c2138Rl0 = new C2138Rl0();
            for (int i = 0; i < list.size(); i++) {
                ((a) list2.get(i)).c(list.get(i), c2138Rl0);
            }
            ObjectPair objectPair = c2138Rl0.size() > 0 ? c2138Rl0.get(c2138Rl0.size() - 1) : null;
            if (objectPair != null) {
                AbstractC3600c20.a.a((String) objectPair.first, (String) objectPair.second);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.c20$c */
    public static class c extends AbstractC3043a20 {
        public static AbstractC3043a20 g = new c();

        /* JADX INFO: renamed from: com.daaw.c20$c$a */
        public static abstract class a extends AbstractC7524q2 {
            public a() {
                super(c.g);
            }

            public abstract void c(Object obj, C2138Rl0 c2138Rl0);
        }

        public c() {
            super(4, false, true, RDrawable.ic_pencil, RString2.libItemAction_rename);
        }

        @Override // com.daaw.AbstractC3043a20
        public void b(List list, List list2) {
            C2138Rl0 c2138Rl0 = new C2138Rl0();
            for (int i = 0; i < list.size(); i++) {
                ((a) list2.get(i)).c(list.get(i), c2138Rl0);
            }
            ObjectPair objectPair = c2138Rl0.size() > 0 ? c2138Rl0.get(c2138Rl0.size() - 1) : null;
            if (objectPair != null) {
                Long l = (Long) objectPair.first;
                l.longValue();
                AbstractC3600c20.b.a(l, (String) objectPair.second);
            }
        }
    }
}
