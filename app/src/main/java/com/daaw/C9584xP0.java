package com.daaw;

import java.util.List;

/* JADX INFO: renamed from: com.daaw.xP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9584xP0 {
    public static final C9584xP0 a = new C9584xP0();
    public static final SemanticsPropertyKey b = new SemanticsPropertyKey("ContentDescription", a.B);
    public static final SemanticsPropertyKey c = new SemanticsPropertyKey("StateDescription", null, 2, null);
    public static final SemanticsPropertyKey d = new SemanticsPropertyKey("ProgressBarRangeInfo", null, 2, null);
    public static final SemanticsPropertyKey e = new SemanticsPropertyKey("PaneTitle", e.B);
    public static final SemanticsPropertyKey f = new SemanticsPropertyKey("SelectableGroup", null, 2, null);
    public static final SemanticsPropertyKey g = new SemanticsPropertyKey("CollectionInfo", null, 2, null);
    public static final SemanticsPropertyKey h = new SemanticsPropertyKey("CollectionItemInfo", null, 2, null);
    public static final SemanticsPropertyKey i = new SemanticsPropertyKey("Heading", null, 2, null);
    public static final SemanticsPropertyKey j = new SemanticsPropertyKey("Disabled", null, 2, null);
    public static final SemanticsPropertyKey k = new SemanticsPropertyKey("LiveRegion", null, 2, null);
    public static final SemanticsPropertyKey l = new SemanticsPropertyKey("Focused", null, 2, null);
    public static final SemanticsPropertyKey m = new SemanticsPropertyKey("InvisibleToUser", b.B);
    public static final SemanticsPropertyKey n = new SemanticsPropertyKey("HorizontalScrollAxisRange", null, 2, null);
    public static final SemanticsPropertyKey o = new SemanticsPropertyKey("VerticalScrollAxisRange", null, 2, null);
    public static final SemanticsPropertyKey p = new SemanticsPropertyKey("IsPopup", d.B);
    public static final SemanticsPropertyKey q = new SemanticsPropertyKey("IsDialog", c.B);
    public static final SemanticsPropertyKey r = new SemanticsPropertyKey("Role", f.B);
    public static final SemanticsPropertyKey s = new SemanticsPropertyKey("TestTag", g.B);
    public static final SemanticsPropertyKey t = new SemanticsPropertyKey("Text", h.B);
    public static final SemanticsPropertyKey u = new SemanticsPropertyKey("EditableText", null, 2, null);
    public static final SemanticsPropertyKey v = new SemanticsPropertyKey("TextSelectionRange", null, 2, null);
    public static final SemanticsPropertyKey w = new SemanticsPropertyKey("ImeAction", null, 2, null);
    public static final SemanticsPropertyKey x = new SemanticsPropertyKey("Selected", null, 2, null);
    public static final SemanticsPropertyKey y = new SemanticsPropertyKey("ToggleableState", null, 2, null);
    public static final SemanticsPropertyKey z = new SemanticsPropertyKey("Password", null, 2, null);
    public static final SemanticsPropertyKey A = new SemanticsPropertyKey("Error", null, 2, null);
    public static final SemanticsPropertyKey B = new SemanticsPropertyKey("IndexForKey", null, 2, null);

    /* JADX INFO: renamed from: com.daaw.xP0$a */
    public static final class a extends Lambda implements KFunction2 {
        public static final a B = new a();

        public a() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke(List list, List list2) {
            List listO0;
            KotlinIntrinsics.g(list2, "childValue");
            if (list == null || (listO0 = AbstractC2455Um.O0(list)) == null) {
                return list2;
            }
            listO0.addAll(list2);
            return listO0;
        }
    }

    /* JADX INFO: renamed from: com.daaw.xP0$b */
    public static final class b extends Lambda implements KFunction2 {
        public static final b B = new b();

        public b() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            KotlinIntrinsics.g(unit2, "<anonymous parameter 1>");
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.daaw.xP0$c */
    public static final class c extends Lambda implements KFunction2 {
        public static final c B = new c();

        public c() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            KotlinIntrinsics.g(unit2, "<anonymous parameter 1>");
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    }

    /* JADX INFO: renamed from: com.daaw.xP0$d */
    public static final class d extends Lambda implements KFunction2 {
        public static final d B = new d();

        public d() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, Unit unit2) {
            KotlinIntrinsics.g(unit2, "<anonymous parameter 1>");
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    }

    /* JADX INFO: renamed from: com.daaw.xP0$e */
    public static final class e extends Lambda implements KFunction2 {
        public static final e B = new e();

        public e() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            KotlinIntrinsics.g(str2, "<anonymous parameter 1>");
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    }

    /* JADX INFO: renamed from: com.daaw.xP0$g */
    public static final class g extends Lambda implements KFunction2 {
        public static final g B = new g();

        public g() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, String str2) {
            KotlinIntrinsics.g(str2, "<anonymous parameter 1>");
            return str;
        }
    }

    /* JADX INFO: renamed from: com.daaw.xP0$h */
    public static final class h extends Lambda implements KFunction2 {
        public static final h B = new h();

        public h() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke(List list, List list2) {
            List listO0;
            KotlinIntrinsics.g(list2, "childValue");
            if (list == null || (listO0 = AbstractC2455Um.O0(list)) == null) {
                return list2;
            }
            listO0.addAll(list2);
            return listO0;
        }
    }

    public final SemanticsPropertyKey a() {
        return g;
    }

    public final SemanticsPropertyKey b() {
        return h;
    }

    public final SemanticsPropertyKey c() {
        return b;
    }

    public final SemanticsPropertyKey d() {
        return j;
    }

    public final SemanticsPropertyKey e() {
        return u;
    }

    public final SemanticsPropertyKey f() {
        return A;
    }

    public final SemanticsPropertyKey g() {
        return l;
    }

    public final SemanticsPropertyKey h() {
        return i;
    }

    public final SemanticsPropertyKey i() {
        return n;
    }

    public final SemanticsPropertyKey j() {
        return w;
    }

    public final SemanticsPropertyKey k() {
        return m;
    }

    public final SemanticsPropertyKey l() {
        return q;
    }

    public final SemanticsPropertyKey m() {
        return k;
    }

    public final SemanticsPropertyKey n() {
        return e;
    }

    public final SemanticsPropertyKey o() {
        return z;
    }

    public final SemanticsPropertyKey p() {
        return d;
    }

    public final SemanticsPropertyKey q() {
        return r;
    }

    public final SemanticsPropertyKey r() {
        return f;
    }

    public final SemanticsPropertyKey s() {
        return x;
    }

    public final SemanticsPropertyKey t() {
        return c;
    }

    public final SemanticsPropertyKey u() {
        return s;
    }

    public final SemanticsPropertyKey v() {
        return t;
    }

    public final SemanticsPropertyKey w() {
        return v;
    }

    public final SemanticsPropertyKey x() {
        return y;
    }

    public final SemanticsPropertyKey y() {
        return o;
    }

    /* JADX INFO: renamed from: com.daaw.xP0$f */
    public static final class f extends Lambda implements KFunction2 {
        public static final f B = new f();

        public f() {
            super(2);
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((OJ0) obj, ((OJ0) obj2).m());
        }

        public final OJ0 a(OJ0 oj0, int i) {
            return oj0;
        }
    }
}
