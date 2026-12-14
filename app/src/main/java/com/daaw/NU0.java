package com.daaw;

import android.view.View;
import com.daaw.EventAction4;
import com.daaw.EventFunc2;
import com.daaw.EventAction1;
import com.daaw.EventFunc3;
import com.daaw.avee.MainActivity;
import java.io.File;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NU0 {
    public static final ObjectPair d = new ObjectPair(8, Integer.valueOf(RString2.sort_mode_Default));
    public static final ObjectPair e = new ObjectPair(0, Integer.valueOf(RString2.sort_mode_Title));
    public static final ObjectPair f = new ObjectPair(3, Integer.valueOf(RString2.sort_mode_Path_url));
    public static final ObjectPair g = new ObjectPair(9, Integer.valueOf(RString2.sort_mode_Bitrate));
    public C2138Rl0 a = new C2138Rl0();
    public C2138Rl0 b = new C2138Rl0();
    public List c = new LinkedList();

    public class a implements EventAction1.Listener {
        public a() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(View view) {
            OU0.b(view, "regular");
        }
    }

    public class b implements EventAction1.Listener {
        public b() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(View view) {
            OU0.b(view, "files");
        }
    }

    public class c implements EventAction1.Listener {
        public c() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(View view) {
            OU0.b(view, "stations");
        }
    }

    public class d implements EventFunc3.Listener {
        public d() {
        }

        @Override // com.daaw.C1058Hg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i invoke(Integer num, InterfaceC5694jX interfaceC5694jX, String str) {
            i iVarC = NU0.this.c();
            if (!str.equals("regular")) {
                if (str.equals("files")) {
                    return iVarC.a(8, 0, 3, 5, 7);
                }
                if (str.equals("stations")) {
                    iVarC.b(NU0.d, NU0.e, NU0.f, NU0.g);
                }
            }
            return iVarC;
        }
    }

    public class e implements EventAction4.Listener {
        public e() {
        }

        @Override // com.daaw.C0529Cg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(Integer num, InterfaceC5694jX interfaceC5694jX, Integer num2, Integer num3) {
            AppSettings.e().c0(AppSettings.M, num2.intValue());
            AppSettings.e().c0(AppSettings.N, num3.intValue());
            NU0.this.d();
        }
    }

    public class f implements EventFunc2.Listener {
        public f() {
        }

        @Override // com.daaw.C0954Gg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h invoke(Integer num, InterfaceC5694jX interfaceC5694jX) {
            int iK = AppSettings.e().k(AppSettings.M);
            int iK2 = AppSettings.e().k(AppSettings.N);
            h hVar = new h();
            hVar.a = iK;
            hVar.b = (iK2 & 1) != 0;
            return hVar;
        }
    }

    public class g implements EventFunc3.Listener {
        public g() {
        }

        @Override // com.daaw.C1058Hg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(Integer num, InterfaceC5694jX interfaceC5694jX, File file) {
            if (file.isDirectory()) {
                return Boolean.TRUE;
            }
            String strI = AbstractC0934Gb1.i(file);
            if (!strI.equals("mp3") && !strI.equals("wav") && !strI.equals("mp4") && !strI.equals("m4a") && !strI.equals("m4p") && !strI.equals("m4b") && !strI.equals("m4r") && !strI.equals("m4v") && !strI.equals("mp4v") && !strI.equals("3gp") && !strI.equals("3g2") && !strI.equals("3gp2") && !strI.equals("3gpp") && !strI.equals("3ga") && !strI.equals("webm") && !strI.equals("flv") && !strI.equals("aac") && !strI.equals("mkv") && !strI.equals("fmp4") && !strI.equals("ts") && !strI.equals("tsv") && !strI.equals("tsa") && !strI.equals("flac") && !strI.equals("mid") && !strI.equals("midi") && !strI.equals("rmi") && !strI.equals("xmf") && !strI.equals("mxmf") && !strI.equals("rtttl") && !strI.equals("rtx") && !strI.equals("ota") && !strI.equals("imy") && !strI.equals("ogg") && !strI.equals("asf") && !strI.equals("wma") && !strI.equals("wmv") && !strI.equals("wm") && !strI.equals("asx") && !strI.equals("wax") && !strI.equals("wvx") && !strI.equals("wmx") && !strI.equals("wpl") && !strI.equals("dvr-ms") && !strI.equals("wmd") && !strI.equals("avi") && !strI.equals("mpg") && !strI.equals("mpeg") && !strI.equals("m1v") && !strI.equals("mp2") && !strI.equals("mpa") && !strI.equals("mpe") && !strI.equals("mpga") && !strI.equals("aif") && !strI.equals("aifc") && !strI.equals("aiff") && !strI.equals("au") && !strI.equals("snd") && !strI.equals("cda") && !strI.equals("ivf") && !strI.equals("mov") && !strI.equals("adt") && !strI.equals("adts") && !strI.equals("m2ts") && !strI.equals("amr") && !strI.equals("aup") && !strI.equals("caf") && !strI.equals("kar") && !strI.equals("mmf") && !strI.equals("oma") && !strI.equals("opus") && !strI.equals("qcp") && !strI.equals("ra") && !strI.equals("ram") && !strI.equals("xspf") && !strI.equals("m3u") && !strI.equals("m3u8")) {
                return Boolean.FALSE;
            }
            return Boolean.TRUE;
        }
    }

    public static class h {
        public int a;
        public boolean b;
    }

    public static class i {
        public C2138Rl0 a;
        public C2138Rl0 b;
        public int c;
        public int d;

        public i a(int... iArr) {
            i iVar = new i();
            iVar.a = new C2138Rl0();
            for (ObjectPair objectPair : this.a) {
                if (NU0.b(iArr, ((Integer) objectPair.first).intValue())) {
                    iVar.a.add(objectPair);
                }
            }
            iVar.b = this.b;
            iVar.c = this.c;
            iVar.d = this.d;
            return iVar;
        }

        public void b(ObjectPair... b61Arr) {
            this.a = new C2138Rl0();
            for (ObjectPair objectPair : b61Arr) {
                this.a.add(objectPair);
            }
        }
    }

    public NU0() {
        this.a.p(8, Integer.valueOf(RString2.sort_mode_Default));
        this.a.p(0, Integer.valueOf(RString2.sort_mode_Title));
        this.a.p(1, Integer.valueOf(RString2.sort_mode_Artist));
        this.a.p(2, Integer.valueOf(RString2.sort_mode_Album));
        this.a.p(3, Integer.valueOf(RString2.sort_mode_Path));
        this.a.p(4, Integer.valueOf(RString2.sort_mode_DateAdded));
        this.a.p(5, Integer.valueOf(RString2.sort_mode_DateModified));
        this.a.p(6, Integer.valueOf(RString2.sort_mode_Duration));
        this.a.p(7, Integer.valueOf(RString2.sort_mode_Size));
        this.b.p(1, Integer.valueOf(RString2.sort_Descending));
        AppFragmentBase.i0.subscribe(new a(), this.c);
        AppFragmentBase.h0.subscribe(new b(), this.c);
        AppFragmentBase.g0.subscribe(new c(), this.c);
        OU0.c.subscribe(new d(), this.c);
        OU0.d.subscribe(new e(), this.c);
        AppFragmentBase.l0.subscribe(new f(), this.c);
        AppFragmentBase.m0.subscribe(new g(), this.c);
    }

    public static boolean b(int[] iArr, int i2) {
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public i c() {
        int iK = AppSettings.e().k(AppSettings.M);
        int iK2 = AppSettings.e().k(AppSettings.N);
        i iVar = new i();
        iVar.a = this.a;
        iVar.b = this.b;
        iVar.c = iK;
        iVar.d = iK2;
        return iVar;
    }

    public final void d() {
        LibraryFragment fpB1 = MainActivity.b1();
        if (fpB1 != null) {
            fpB1.B();
        }
    }
}
