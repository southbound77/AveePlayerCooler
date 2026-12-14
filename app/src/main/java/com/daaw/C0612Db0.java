package com.daaw;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.daaw.AbstractC4157e20;
import com.daaw.EventAction2;
import com.daaw.EventAction3;
import com.daaw.EventAction4;
import com.daaw.EventFunc0;
import com.daaw.EventFunc1;
import com.daaw.EventAction1;
import com.daaw.EventFunc3;
import com.daaw.C1777Oe1;
import com.daaw.TrackCollection;
import com.daaw.C2267Sr;
import com.daaw.C5004h20;
import com.daaw.SingleEventAction3;
import com.daaw.EventAction0;
import com.daaw.avee.MainActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Db0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0612Db0 {
    public ObjectPair c;
    public ObjectPair d;
    public List a = new LinkedList();
    public boolean b = true;
    public int e = 0;

    /* JADX INFO: renamed from: com.daaw.Db0$A */
    public class A implements EventFunc1.Listener {
        public A() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(Integer num) {
            return Boolean.valueOf(AppSettings.e().h(num.intValue()));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$B */
    public class B implements EventAction0.Listener {
        public B() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            DialogFragmentC3611c41.a();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$C */
    public class C implements EventAction2.Listener {
        public C() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Boolean bool, Class cls) {
            if (cls.equals(C1100Hr.class)) {
                AppSettings.e().a0(AppSettings.v, bool.booleanValue());
            } else if (cls.equals(C1204Ir.class)) {
                AppSettings.e().a0(AppSettings.w, bool.booleanValue());
            }
            C0612Db0.this.x();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$D */
    public class D implements EventFunc0.Listener {
        public D() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2138Rl0 invoke() {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            return playbackQueueManagerC != null ? playbackQueueManagerC.l() : new C2138Rl0();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$E */
    public class E implements EventFunc0.Listener {
        public E() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC8771uX invoke() {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                return playbackQueueManagerC.p();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$F */
    public class F implements EventFunc0.Listener {
        public F() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke() {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                return Integer.valueOf(playbackQueueManagerC.o());
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$G */
    public class G implements EventAction1.Listener {
        public G() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(String str) {
            TrackCollection trackCollection = new TrackCollection(str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(trackCollection);
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                playbackQueueManagerC.E(arrayList, 0, 0, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$H */
    public class H implements EventAction2.Listener {
        public H() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(String str, String str2) {
            if (str.equals("/") && "6".equals(str2)) {
                C0612Db0.this.e = 1;
                C0612Db0.this.x();
            } else {
                LibraryFragment fpB1 = MainActivity.b1();
                if (fpB1 != null) {
                    fpB1.t(null, str2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$I */
    public class I implements EventAction2.Listener {
        public I() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, View view) {
            Context contextH = com.daaw.avee.a.h();
            if (contextH == null) {
                return;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 120) {
                DirectoryPickerDialog.g("libraryAddFolder", RString2.dialog_add_folder_title, "");
                return;
            }
            if (iIntValue == 125) {
                if (view != null) {
                    C1777Oe1.b(view, "");
                    return;
                }
                return;
            }
            if (iIntValue == 1110) {
                PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
                if (playbackQueueManagerC != null) {
                    playbackQueueManagerC.E(new ArrayList(), -1, -1, null);
                    return;
                }
                return;
            }
            switch (iIntValue) {
                case 110:
                    X2.c();
                    break;
                case 111:
                    AbstractC5075hI.a.invoke(contextH.getResources().getString(RString2.hold_to_clear_queue));
                    break;
                case 112:
                    PlaybackQueueManager playbackQueueManagerC2 = PlaybackQueueManager.getInstance();
                    if (playbackQueueManagerC2 != null) {
                        DialogFragmentC1536Lw0.c(playbackQueueManagerC2.l().L(), Boolean.TRUE);
                    }
                    break;
                case 113:
                    C0612Db0.this.t();
                    break;
                case 114:
                    AppSettings.e().k0(AppSettings.q);
                    break;
                case 115:
                    AppSettings.e().k0(AppSettings.s);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$a, reason: case insensitive filesystem */
    public class C0613a implements EventAction2.Listener {
        public C0613a() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(String str, String str2) {
            AppSettings.e().I(str, str2);
            C0612Db0.this.x();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$b, reason: case insensitive filesystem */
    public class C0614b implements EventAction1.Listener {
        public C0614b() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(List list) {
            C0612Db0.this.n(list);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$c, reason: case insensitive filesystem */
    public class C0615c implements EventFunc0.Listener {
        public C0615c() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke() {
            return Boolean.valueOf(AppSettings.e().h(AppSettings.q));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$d, reason: case insensitive filesystem */
    public class C0616d implements EventAction4.Listener {
        public C0616d() {
        }

        @Override // com.daaw.C0529Cg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(G3 g3, ImageView imageView, Boolean bool, Boolean bool2) {
            new E3().o(g3.a, g3.b, g3.c, imageView, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$e, reason: case insensitive filesystem */
    public class C0617e implements EventAction4.Listener {
        public C0617e() {
        }

        @Override // com.daaw.C0529Cg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(G3 g3, ImageView imageView, Boolean bool, Boolean bool2) {
            C0612Db0.this.p(g3, imageView, bool);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$f, reason: case insensitive filesystem */
    public class C0618f implements EventFunc0.Listener {
        public C0618f() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke() {
            return Boolean.valueOf(AppSettings.e().h(AppSettings.s));
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$g, reason: case insensitive filesystem */
    public class C0619g implements EventAction1.Listener {
        public C0619g() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(List list) {
            TrackCollection trackCollectionA;
            Context contextI;
            if (list.size() < 1 || (trackCollectionA = ((AbstractC4157e20.d) list.get(list.size() - 1)).a()) == null || (contextI = com.daaw.avee.a.i()) == null) {
                return;
            }
            KU0.a(contextI, trackCollectionA);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$h, reason: case insensitive filesystem */
    public class C0620h implements EventFunc1.Listener {
        public C0620h() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObjectPair invoke(NW nw) {
            return "/".equals(nw.e()) ? C0612Db0.this.q() : C0612Db0.this.r();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$i, reason: case insensitive filesystem */
    public class C0621i implements EventFunc0.Listener {
        public C0621i() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke() {
            return Integer.valueOf(C0612Db0.this.e);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$j */
    public class j implements EventAction2.Listener {
        public j() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, Boolean bool) {
            if (num.intValue() == AppSettings.q) {
                AppFragmentBase.i(bool.booleanValue());
                return;
            }
            if (num.intValue() == AppSettings.s) {
                AppFragmentBase.j(bool.booleanValue());
                C0612Db0.this.x();
                C0612Db0.this.y();
            } else if (num.intValue() == AppSettings.C) {
                C0612Db0.this.x();
                C0612Db0.this.y();
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$k */
    public class k implements SingleEventAction3.Listener {
        public k() {
        }

        @Override // com.daaw.C8536tg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(C6363ls c6363ls, TrackCollection.TrackInfo bVar, Boolean bool) {
            C0612Db0.this.w(c6363ls, bVar, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$l */
    public class l implements EventAction3.Listener {
        public l() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, Integer num2, Boolean bool) {
            if (num.intValue() == AppSettings.V) {
                ObjectPair objectPairU = C0612Db0.this.u(num2);
                if (objectPairU != null) {
                    C0612Db0.this.d = objectPairU;
                }
                C0612Db0.this.x();
                C0612Db0.this.y();
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$m */
    public class m implements EventAction2.Listener {
        public m() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(String str, String str2) {
            if (str2.equals("libraryAddFolder")) {
                C0612Db0.this.o(new String[]{str});
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$n */
    public class n implements EventAction2.Listener {
        public n() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(C5004h20.a aVar, Boolean bool) {
            C0612Db0.this.v(aVar.c());
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$o */
    public class o implements EventAction1.Listener {
        public o() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(InterfaceC5694jX interfaceC5694jX) {
            C0612Db0.this.v(interfaceC5694jX);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$p */
    public class p implements EventAction2.Listener {
        public p() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Collection collection, Integer num) {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                playbackQueueManagerC.d(collection, num.intValue(), 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$q */
    public class q implements EventAction3.Listener {
        public q() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num, Integer num2, List list) {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                playbackQueueManagerC.r(num.intValue(), num2.intValue(), list, 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$r */
    public class r implements EventAction3.Listener {
        public r() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(List list, Integer num, InterfaceC8771uX interfaceC8771uX) {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                playbackQueueManagerC.E(list, num.intValue(), -1, interfaceC8771uX);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$s */
    public class s implements EventAction3.Listener {
        public s() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(List list, Integer num, InterfaceC8771uX interfaceC8771uX) {
            C0612Db0.this.s(list, num, interfaceC8771uX);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$t */
    public class t implements EventAction3.Listener {
        public t() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(List list, Integer num, InterfaceC8771uX interfaceC8771uX) {
            C0612Db0.this.s(list, num, interfaceC8771uX);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$u */
    public class u implements EventAction1.Listener {
        public u() {
        }

        @Override // com.daaw.C10217zg1.a
        public void invoke(Object obj) {
            if (obj instanceof C2267Sr.s) {
                C2267Sr.s sVar = (C2267Sr.s) obj;
                PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
                if (playbackQueueManagerC != null) {
                    playbackQueueManagerC.Q(sVar.c, 0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$v */
    public class v implements EventFunc1.Listener {
        public v() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(Class cls) {
            return cls.equals(C1100Hr.class) ? Boolean.valueOf(AppSettings.e().h(AppSettings.v)) : cls.equals(C1204Ir.class) ? Boolean.valueOf(AppSettings.e().h(AppSettings.w)) : Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$w */
    public class w implements EventAction1.Listener {
        public w() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(List list) {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                playbackQueueManagerC.M(list);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$x */
    public class x implements EventAction1.Listener {
        public x() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num) {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                playbackQueueManagerC.R(num.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$y */
    public class y implements EventAction1.Listener {
        public y() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(InterfaceC6540mX interfaceC6540mX) {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                playbackQueueManagerC.O(interfaceC6540mX);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Db0$z */
    public class z implements EventAction2.Listener {
        public z() {
        }

        @Override // com.daaw.C0321Ag1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(C2138Rl0 c2138Rl0, InterfaceC8771uX interfaceC8771uX) {
            PlaylistFragment gpC1 = MainActivity.c1();
            if (gpC1 != null) {
                gpC1.v(c2138Rl0);
            }
        }
    }

    public C0612Db0() {
        this.c = null;
        this.d = null;
        this.d = r();
        this.c = q();
        AppFragmentBase.x0.subscribe(new k(), this.a);
        AppFragmentBase.n0.subscribe(new v(), this.a);
        AppFragmentBase.o0.subscribe(new C(), this.a);
        AppFragmentBase.H.subscribe(new D(), this.a);
        AppFragmentBase.G.subscribe(new E(), this.a);
        AppFragmentBase.B.subscribe(new F(), this.a);
        X2.C.subscribe(new G(), this.a);
        AppFragmentBase.C.subscribe(new H(), this.a);
        AppFragmentBase.c0.subscribe(new I(), this.a);
        AppFragmentBase.X.subscribe(new C0613a(), this.a);
        AppFragmentBase.Y.subscribe(new C0614b(), this.a);
        AppFragmentBase.f0.subscribe(new C0615c(), this.a);
        KU0.B.subscribe(new C0616d(), this.a);
        AppFragmentBase.q0.subscribe(new C0617e(), this.a);
        AppFragmentBase.r0.subscribe(new C0618f(), this.a);
        AppFragmentBase.M.subscribe(new C0619g(), this.a);
        AppFragmentBase.w0.subscribe(new C0620h(), this.a);
        AppFragmentBase.E.subscribe(new C0621i(), this.a);
        AppSettings.h.subscribe(new j(), this.a);
        AppSettings.g.subscribe(new l(), this.a);
        DirectoryPickerDialog.F.subscribe(new m(), this.a);
        ItemActionRegistry.f.subscribe(new n(), this.a);
        ItemActionRegistry.g.subscribe(new o(), this.a);
        AppFragmentBase.K.subscribe(new p(), this.a);
        AppFragmentBase.p0.subscribe(new q(), this.a);
        AppFragmentBase.L.subscribe(new r(), this.a);
        AppFragmentBase.S.subscribe(new s(), this.a);
        AppFragmentBase.T.subscribe(new t(), this.a);
        AppFragmentBase.b0.subscribe(new u(), this.a);
        AppFragmentBase.P.subscribe(new w(), this.a);
        AppFragmentBase.I.subscribe(new x(), this.a);
        AppFragmentBase.O.subscribe(new y(), this.a);
        PlaybackQueueManager.H.subscribe(new z(), this.a);
        AppFragmentBase.Q.subscribe(new A(), this.a);
        AppFragmentBase.R.subscribe(new B(), this.a);
        C1777Oe1.c.b(new EventFunc3.Listener() { // from class: com.daaw.Ab0
            @Override // com.daaw.C1058Hg1.a
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C0612Db0.a((Integer) obj, (InterfaceC5694jX) obj2, (String) obj3);
            }
        }, this.a);
        C1777Oe1.d.subscribe(new EventAction3.Listener() { // from class: com.daaw.Bb0
            @Override // com.daaw.C0425Bg1.a
            public final void invoke(Object obj, Object obj2, Object obj3) {
                C0612Db0.c((Integer) obj, (InterfaceC5694jX) obj2, (C1777Oe1.c) obj3);
            }
        }, this.a);
        MainActivity.K0.subscribe(new EventAction1.Listener() { // from class: com.daaw.Cb0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                C0612Db0.b((Activity) obj);
            }
        }, this.a);
    }

    public static /* synthetic */ C1777Oe1.c a(Integer num, InterfaceC5694jX interfaceC5694jX, String str) {
        C1777Oe1.c cVar = new C1777Oe1.c();
        cVar.a = AppSettings.e().k(AppSettings.V);
        cVar.b = AppSettings.e().h(AppSettings.s);
        return cVar;
    }

    public static /* synthetic */ void b(Activity activity) {
        Context contextI = com.daaw.avee.a.i();
        if (contextI != null && PermissionHelper.a(contextI, null) && PlaybackQueueManager.getInstance().l().isEmpty()) {
            PlaybackQueueManager.getInstance().D(C9154vr.h0(contextI, 0, null), -1, 2, null, null, 0, false);
        }
    }

    public static /* synthetic */ void c(Integer num, InterfaceC5694jX interfaceC5694jX, C1777Oe1.c cVar) {
        AppSettings.e().c0(AppSettings.V, cVar.a);
        AppSettings.e().a0(AppSettings.s, cVar.b);
    }

    public final void n(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            AppSettings.e().D((String) it.next());
        }
        x();
    }

    public final void o(String[] strArr) {
        for (String str : strArr) {
            AppSettings.e().D(str);
        }
        x();
    }

    public final void p(G3 g3, ImageView imageView, Boolean bool) {
        new E3().o(g3.a, g3.b, g3.c, imageView, bool.booleanValue());
    }

    public ObjectPair q() {
        if (this.c == null) {
            this.c = u(-1);
        }
        if (this.c == null) {
            this.c = new ObjectPair(56, Boolean.TRUE);
        }
        return this.c;
    }

    public ObjectPair r() {
        if (this.d == null) {
            this.d = u(-1);
        }
        if (this.d == null) {
            this.d = new ObjectPair(56, Boolean.TRUE);
        }
        return this.d;
    }

    public final void s(List list, Integer num, InterfaceC8771uX interfaceC8771uX) {
        if (list == null) {
            Context contextI = com.daaw.avee.a.i();
            if (contextI != null) {
                AbstractC5075hI.a.invoke(contextI.getResources().getString(RString2.failed_to_open_network_error));
                return;
            }
            return;
        }
        PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
        if (playbackQueueManagerC != null) {
            playbackQueueManagerC.L(-1);
            playbackQueueManagerC.D(list, num.intValue(), 0, null, null, -1, false);
        }
    }

    public final void t() {
        PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
        int i = 0;
        int iO = playbackQueueManagerC != null ? playbackQueueManagerC.o() : 0;
        if (iO == 0) {
            i = 1;
        } else if (iO != 1) {
            i = iO;
        }
        if (playbackQueueManagerC != null) {
            playbackQueueManagerC.T(i, true);
        }
    }

    public final ObjectPair u(Integer num) {
        int iIntValue = num.intValue();
        int i = iIntValue != 0 ? (iIntValue == 1 || iIntValue != 2) ? 56 : 112 : 28;
        Context contextI = com.daaw.avee.a.i();
        if (contextI == null) {
            return null;
        }
        return new ObjectPair(Integer.valueOf((int) TypedValue.applyDimension(1, i, contextI.getResources().getDisplayMetrics())), Boolean.valueOf(i >= 56));
    }

    public final void v(InterfaceC5694jX interfaceC5694jX) {
        LibraryFragment fpB1 = MainActivity.b1();
        if (fpB1 != null) {
            fpB1.y(interfaceC5694jX);
        }
        PlaylistFragment gpC1 = MainActivity.c1();
        if (gpC1 != null) {
            gpC1.q(interfaceC5694jX);
        }
    }

    public void w(C6363ls c6363ls, TrackCollection.TrackInfo bVar, boolean z2) {
        if (z2) {
            c6363ls.y.setVisibility(0);
            c6363ls.X(-1);
            p(new G3(bVar.a, bVar.d(), bVar.b()), c6363ls.y, Boolean.TRUE);
        } else {
            c6363ls.y.setVisibility(8);
            c6363ls.W(null);
        }
        if (bVar.i()) {
            c6363ls.A.setText(bVar.e);
            c6363ls.f0(0);
            if (bVar.g()) {
                c6363ls.e0(bVar.h + "   |   " + bVar.f);
            } else {
                c6363ls.e0(bVar.h);
            }
        } else {
            c6363ls.A.setText(bVar.e);
            c6363ls.f0(8);
        }
        if (bVar.c) {
            c6363ls.C.setText("");
        } else {
            c6363ls.C.setText(AbstractC0405Bb1.o(bVar.j / 1000));
        }
    }

    public void x() {
        LibraryFragment fpB1 = MainActivity.b1();
        if (fpB1 != null) {
            fpB1.B();
        }
    }

    public void y() {
        PlaylistFragment gpC1 = MainActivity.c1();
        if (gpC1 != null) {
            gpC1.r();
        }
    }
}
