package com.daaw;

import android.view.View;
import com.daaw.EventAction3;
import com.daaw.EventFunc0;
import com.daaw.EventAction1;
import com.daaw.EventAction0;
import com.daaw.avee.MainActivity;
import com.daaw.avee.MediaControlsView;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.yw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C10015yw0 {
    public List a = new LinkedList();

    /* JADX INFO: renamed from: com.daaw.yw0$a */
    public class a implements EventAction1.Listener {
        public a() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Boolean bool) {
            PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
            if (bool.booleanValue()) {
                if (playbackUiControllerQ != null) {
                    playbackUiControllerQ.p(0);
                    return;
                }
                return;
            }
            MainActivity mainActivityE1 = MainActivity.e1();
            if ((mainActivityE1 != null ? mainActivityE1.currentFragmentPage : 0) == 0) {
                if (playbackUiControllerQ != null) {
                    playbackUiControllerQ.p(1);
                }
            } else if (playbackUiControllerQ != null) {
                playbackUiControllerQ.p(2);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.yw0$b */
    public class b implements EventAction3.Listener {
        public b() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(View view, View view2, View view3) {
            PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
            if (playbackUiControllerQ != null) {
                playbackUiControllerQ.t(view, view2, view3);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.yw0$c */
    public class c implements EventAction0.Listener {
        public c() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                playbackQueueManagerC.H();
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.yw0$d */
    public class d implements EventAction0.Listener {
        public d() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                playbackQueueManagerC.t();
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.yw0$e */
    public class e implements EventAction0.Listener {
        public e() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            com.daaw.avee.comp.playback.PlaybackCommands.f.a(4);
        }
    }

    /* JADX INFO: renamed from: com.daaw.yw0$f */
    public class f implements EventFunc0.Listener {
        public f() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long invoke() {
            return Long.valueOf(NowPlayingState.i);
        }
    }

    /* JADX INFO: renamed from: com.daaw.yw0$g */
    public class g implements EventAction1.Listener {
        public g() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Long l) {
            com.daaw.avee.comp.playback.PlaybackCommands.i.a(l);
        }
    }

    /* JADX INFO: renamed from: com.daaw.yw0$h */
    public class h implements EventFunc0.Listener {
        public h() {
        }

        @Override // com.daaw.C0746Eg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke() {
            MainActivity mainActivityE1 = MainActivity.e1();
            return Integer.valueOf(C10015yw0.this.a(true, mainActivityE1 != null ? mainActivityE1.currentFragmentPage : 0));
        }
    }

    /* JADX INFO: renamed from: com.daaw.yw0$i */
    public class i implements EventFunc0.Listener {
        public i() {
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

    /* JADX INFO: renamed from: com.daaw.yw0$j */
    public class j implements EventAction1.Listener {
        public j() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num) {
            PlaybackQueueManager playbackQueueManagerC = PlaybackQueueManager.getInstance();
            if (playbackQueueManagerC != null) {
                playbackQueueManagerC.T(num.intValue(), true);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.yw0$k */
    public class k implements EventAction1.Listener {
        public k() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Integer num) {
            PlaybackUiController playbackUiControllerQ = PlaybackUiController.getInstance();
            if (playbackUiControllerQ != null) {
                playbackUiControllerQ.x(num.intValue());
            }
            AppFragmentBase.k(num.intValue());
        }
    }

    public C10015yw0() {
        PlaybackUiController.I.subscribe(new c(), this.a);
        PlaybackUiController.J.subscribe(new d(), this.a);
        PlaybackUiController.K.subscribe(new e(), this.a);
        PlaybackUiController.L.subscribe(new f(), this.a);
        PlaybackUiController.O.subscribe(new g(), this.a);
        PlaybackUiController.H.subscribe(new h(), this.a);
        PlaybackUiController.b0.subscribe(new i(), this.a);
        PlaybackUiController.c0.subscribe(new j(), this.a);
        PlaybackQueueManager.I.subscribe(new k(), this.a);
        MainActivity.c1.subscribe(new a(), this.a);
        MediaControlsView.INSTANCE.a().subscribe(new b(), this.a);
    }

    public int a(boolean z, int i2) {
        if (com.daaw.avee.a.i() == null) {
            return 2;
        }
        if (z) {
            return i2 == 0 ? 1 : 2;
        }
        return 0;
    }
}
