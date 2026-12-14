package com.daaw;

import com.daaw.EventAction5;
import com.daaw.TrackCollection;
import com.daaw.avee.MainActivity;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.xv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C9732xv0 {
    public static volatile TrackCollection b = TrackCollection.k;
    public static volatile InterfaceC6540mX c = null;
    public static volatile TrackCollection.TrackInfo d = TrackCollection.h;
    public static volatile int e = -1;
    public List a = new LinkedList();

    /* JADX INFO: renamed from: com.daaw.xv0$a */
    public class a implements EventAction5.Listener {
        public a() {
        }

        @Override // com.daaw.C0642Dg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void e(ObjectPair objectPair, Integer num, Boolean bool, Boolean bool2, Object obj) {
            TrackCollection trackCollection;
            InterfaceC6540mX interfaceC6540mX;
            Object obj2;
            if (objectPair != null) {
                trackCollection = (TrackCollection) objectPair.first;
                interfaceC6540mX = (InterfaceC6540mX) objectPair.second;
            } else {
                trackCollection = null;
                interfaceC6540mX = null;
            }
            if (trackCollection == null) {
                trackCollection = TrackCollection.k;
            }
            TrackCollection.TrackInfo bVarJ = trackCollection.j(com.daaw.avee.a.k());
            C9732xv0.c = interfaceC6540mX;
            C9732xv0.e = num.intValue();
            C9732xv0.b = trackCollection;
            C9732xv0.d = bVarJ;
            LibraryFragment fpB1 = MainActivity.b1();
            if (fpB1 != null) {
                fpB1.F();
            }
            PlaylistFragment gpC1 = MainActivity.c1();
            if (gpC1 != null) {
                gpC1.u(C9732xv0.e, trackCollection, bVarJ, C9732xv0.c);
            }
            if (bool2.booleanValue()) {
                if (bool.booleanValue()) {
                    com.daaw.avee.comp.playback.PlaybackCommands.f.a(3);
                } else {
                    com.daaw.avee.comp.playback.PlaybackCommands.e.a((objectPair == null || (obj2 = objectPair.first) == null) ? "" : ((TrackCollection) obj2).g(), Boolean.TRUE, 0L, (Long) obj);
                }
            }
        }
    }

    public C9732xv0() {
        e = PlaybackQueueManager.getInstance().m();
        ObjectPair objectPairK = PlaybackQueueManager.getInstance().k();
        if (objectPairK != null) {
            b = (TrackCollection) objectPairK.first;
            c = (InterfaceC6540mX) objectPairK.second;
            d = b.j(com.daaw.avee.a.k());
        }
        PlaybackQueueManager.G.subscribe(new a(), this.a);
    }
}
