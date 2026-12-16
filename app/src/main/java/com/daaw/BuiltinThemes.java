package com.daaw;

import android.content.Context;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Wf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class BuiltinThemes {
    public static String c = "10";
    public static BuiltinThemes d;
    public List a = new ArrayList();
    public List b = new ArrayList();

    /* JADX INFO: renamed from: com.daaw.Wf1$a */
    public class a {
        public a() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$b */
    public class b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$c */
    public class c {
        public c() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$d */
    public class d {
        public d() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$e */
    public class e {
        public e() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$f */
    public class f {
        public f() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$g */
    public class g {
        public g() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$h */
    public class h {
        public h() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$i */
    public class i {
        public i() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$j */
    public class j {
        public j() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$k */
    public class k {
        public k() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$l */
    public class l {
        public l() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$m */
    public class m {
        public m() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$n */
    public class n {
        public n() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$o */
    public class o {
        public o() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$p */
    public class p {
        public p() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$q */
    public class q {
        public q() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$r */
    public class r {
        public r() {
        }
    }

    /* JADX INFO: renamed from: com.daaw.Wf1$s */
    public class s {
        public s() {
        }
    }

    public BuiltinThemes() {
        d = this;
        List list = this.a;
        list.add(new ObjectPair(new ThemeSearchFilter(list.size()), new k()));
        List list2 = this.a;
        list2.add(new ObjectPair(new ThemeSearchFilter(list2.size()), new l()));
        List list3 = this.a;
        list3.add(new ObjectPair(new ThemeSearchFilter(list3.size()), new m()));
        List list4 = this.a;
        list4.add(new ObjectPair(new ThemeSearchFilter(list4.size()), new n()));
        List list5 = this.a;
        list5.add(new ObjectPair(new ThemeSearchFilter(list5.size()), new o()));
        List list6 = this.a;
        list6.add(new ObjectPair(new ThemeSearchFilter(list6.size()), new p()));
        List list7 = this.a;
        list7.add(new ObjectPair(new ThemeSearchFilter(list7.size()), new q()));
        List list8 = this.a;
        list8.add(new ObjectPair(new ThemeSearchFilter(list8.size()), new r()));
        List list9 = this.a;
        list9.add(new ObjectPair(new ThemeSearchFilter(list9.size()), new s()));
        List list10 = this.a;
        list10.add(new ObjectPair(new ThemeSearchFilter(list10.size()), new a()));
        List list11 = this.a;
        list11.add(new ObjectPair(new ThemeSearchFilter(list11.size()), new b()));
        List list12 = this.a;
        list12.add(new ObjectPair(new ThemeSearchFilter(list12.size()), new c()));
        List list13 = this.a;
        list13.add(new ObjectPair(new ThemeSearchFilter(list13.size()), new d()));
        List list14 = this.a;
        list14.add(new ObjectPair(new ThemeSearchFilter(list14.size()), new e()));
        List list15 = this.a;
        list15.add(new ObjectPair(new ThemeSearchFilter(list15.size()), new f()));
        List list16 = this.a;
        list16.add(new ObjectPair(new ThemeSearchFilter(list16.size()), new g()));
        List list17 = this.a;
        list17.add(new ObjectPair(new ThemeSearchFilter(list17.size()), new h()));
        List list18 = this.a;
        list18.add(new ObjectPair(new ThemeSearchFilter(list18.size()), new i()));
        for (int i2 = 0; i2 < 18; i2++) {
            List list19 = this.b;
            list19.add(new ObjectPair(new ThemeSearchFilter(list19.size()), new j()));
        }
    }

    public static RootElement a(int i2) {
        RootElement rootElement = new RootElement(c, i2);
        rootElement.addChild(new CompositionElement(true));
        return rootElement;
    }

    public static BuiltinThemes getInstance() {
        if (d == null) {
            new BuiltinThemes();
        }
        return d;
    }

    public ThemeData b(int i2) {
        return c(i2, false);
    }

    public final ThemeData c(int i2, boolean z) {
        ThemeData themeDataD = d(i2, z);
        if (themeDataD != null) {
            themeDataD.q(i2);
        }
        return themeDataD;
    }

    public final ThemeData d(int i2, boolean z) {
        Context contextI = com.daaw.avee.a.i();
        if (contextI == null) {
            return null;
        }
        Resources resources = contextI.getResources();
        // 1.2.252 code: jadx dropped this switch's cases; rebuilt from the APK bytecode (com.daaw.Wf1.d):
        // built-in visualizer i is the raw resource visualizer_i (GD0.H..Y), read as text and parsed with Wu.e.
        switch (i2) {
            case 0:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_0));
            case 1:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_1));
            case 2:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_2));
            case 3:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_3));
            case 4:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_4));
            case 5:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_5));
            case 6:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_6));
            case 7:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_7));
            case 8:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_8));
            case 9:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_9));
            case 10:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_10));
            case 11:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_11));
            case 12:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_12));
            case 13:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_13));
            case 14:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_14));
            case 15:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_15));
            case 16:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_16));
            case 17:
                return ThemeData.fromSavedString(AbstractC0934Gb1.q(resources, RRaw.visualizer_17));
            default:
                return null;
        }
    }

    public RootElement e(int i2, boolean z, String str) {
        return h(a(i2), null, false);
    }

    public List f() {
        return this.b;
    }

    public boolean g(int i2) {
        return i2 < this.b.size();
    }

    public static RootElement h(RootElement rootElement, InterfaceC5414iX interfaceC5414iX, boolean z) {
        return rootElement;
    }
}
