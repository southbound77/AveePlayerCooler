package com.daaw;

import android.content.Context;
import com.daaw.EventAction5;
import com.daaw.avee.comp.playback.MediaPlaybackService;

/* JADX INFO: renamed from: com.daaw.iX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5415iX0 extends ListenerHolder {
    public C5415iX0() {
        MediaPlaybackService.s0.subscribe(new a(), this.listenerRefs);
    }

    public boolean a(TrackCollection trackCollection) {
        if (trackCollection == null || !trackCollection.p() || AppSettings.e().k(AppSettings.K) == 1) {
            return false;
        }
        Context contextI = com.daaw.avee.a.i();
        if (contextI != null) {
            AbstractC5075hI.a.invoke(contextI.getResources().getString(RString2.switched_to_x, contextI.getResources().getString(RString2.musicSys_short_exo)));
        }
        AppSettings.e().c0(AppSettings.K, 1);
        return true;
    }

    /* JADX INFO: renamed from: com.daaw.iX0$a */
    public class a implements EventAction5.Listener {
        public a() {
        }

        @Override // com.daaw.C0642Dg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void e(Boolean bool, Boolean bool2, Integer num, String str, TrackCollection trackCollection) {
        }
    }
}
