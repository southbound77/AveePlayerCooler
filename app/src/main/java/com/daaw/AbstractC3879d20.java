package com.daaw;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.d20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3879d20 {
    public static EventFunc1 a = new EventFunc1();
    public static EventAction0 b = new EventAction0();
    public static EventAction1 c = new EventAction1();
    public static EventAction1 d = new EventAction1();

    /* JADX INFO: renamed from: com.daaw.d20$a */
    public static class a extends AbstractC3043a20 {
        public static AbstractC3043a20 g = new a();

        /* JADX INFO: renamed from: com.daaw.d20$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0162a extends AbstractC7524q2 {
            public AbstractC0162a() {
                super(a.g);
            }

            public abstract InterfaceC6540mX c(Object obj);
        }

        public a() {
            super(1, false, RDrawable.ic_playlist4, RString2.libItemAction_playQueue);
        }

        @Override // com.daaw.AbstractC3043a20
        public void b(List list, List list2) {
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            AbstractC3879d20.d.invoke(((AbstractC0162a) list2.get(size)).c(list.get(size)));
        }
    }

    /* JADX INFO: renamed from: com.daaw.d20$b */
    public static class b extends AbstractC3043a20 {
        public static AbstractC3043a20 g = new b();

        /* JADX INFO: renamed from: com.daaw.d20$b$a */
        public static abstract class a extends AbstractC7524q2 {
            public a() {
                super(b.g);
            }

            public abstract void c(Object obj, List list, List list2);
        }

        public b() {
            super(5, true, RDrawable.ic_playlist4, RString2.libItemAction_removeQueueItem);
        }

        @Override // com.daaw.AbstractC3043a20
        public void b(List list, List list2) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                ((a) list2.get(i)).c(list.get(i), arrayList, arrayList2);
            }
            AbstractC3879d20.c.a(arrayList2);
        }
    }

    /* JADX INFO: renamed from: com.daaw.d20$c */
    public static class c extends AbstractC3043a20 {
        public static AbstractC3043a20 g = new c();

        /* JADX INFO: renamed from: com.daaw.d20$c$a */
        public static abstract class a extends AbstractC7524q2 {
            public a() {
                super(c.g);
            }
        }

        public c() {
            super(5, true, RDrawable.ic_info2, RString2.libItemAction_tipReorder);
        }

        @Override // com.daaw.AbstractC3043a20
        public void b(List list, List list2) {
            AbstractC3879d20.b.a();
        }

        @Override // com.daaw.AbstractC3043a20
        public boolean e() {
            return ((Boolean) AbstractC3879d20.a.a(Integer.valueOf(AppSettings.t), Boolean.FALSE)).booleanValue();
        }
    }
}
