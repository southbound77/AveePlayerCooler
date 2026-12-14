package com.daaw;

import com.daaw.EventAction3;
import com.daaw.EventAction1;
import com.daaw.SingleEventFunc2;
import com.daaw.EventAction0;
import com.daaw.avee.comp.playback.MediaPlaybackService;
import com.daaw.avee.comp.playback.AudioSampleBuffer;

/* JADX INFO: renamed from: com.daaw.Et0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class AudioFrameProvider extends ListenerHolder {
    public volatile AudioSampleQueue b = null;
    public AudioBufferChunk d = new AudioBufferChunk();
    public final Object e = new Object();
    public C0693Dt0 c = null;

    /* JADX INFO: renamed from: com.daaw.Et0$a */
    public class a implements EventAction1.Listener {
        public a() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(AudioBufferChunk ui) {
            AudioFrameProvider.this.d = ui;
            if (ui.a) {
                AudioSampleQueue audioSampleQueue = AudioFrameProvider.this.b;
                if (audioSampleQueue != null) {
                    audioSampleQueue.d(ui.b, ui.c, ui.d, ui.e, ui.f, ui.g);
                }
                C0693Dt0 c0693Dt0 = AudioFrameProvider.this.c;
                if (c0693Dt0 != null) {
                    c0693Dt0.e(ui.b, ui.c, ui.d, ui.e, ui.f, ui.g);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Et0$b */
    public class b implements EventAction0.Listener {
        public b() {
        }

        @Override // com.daaw.C9938yg1.a
        public void invoke() {
            AudioSampleQueue audioSampleQueue = AudioFrameProvider.this.b;
            if (audioSampleQueue != null) {
                audioSampleQueue.c();
            }
            C0693Dt0 c0693Dt0 = AudioFrameProvider.this.c;
            if (c0693Dt0 != null) {
                c0693Dt0.d();
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Et0$c */
    public class c implements EventAction3.Listener {
        public c() {
        }

        @Override // com.daaw.C0425Bg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(Boolean bool, Long l, Boolean bool2) {
            if (bool.booleanValue()) {
                AudioFrameProvider.this.c = new C0693Dt0("tempexport", l.longValue() * 1000);
            } else {
                if (AudioFrameProvider.this.c != null) {
                    AudioFrameProvider.this.c.b();
                }
                AudioFrameProvider.this.c = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Et0$d */
    public class d implements SingleEventFunc2.Listener {
        public d() {
        }

        @Override // com.daaw.C9659xg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.daaw.avee.comp.playback.AudioSampleBuffer invoke(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, a.g gVar) {
            return AudioFrameProvider.this.f(aVar, gVar, false);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Et0$e */
    public class e implements SingleEventFunc2.Listener {
        public e() {
        }

        @Override // com.daaw.C9659xg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.daaw.avee.comp.playback.AudioSampleBuffer invoke(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, a.g gVar) {
            return AudioFrameProvider.this.f(aVar, gVar, true);
        }
    }

    public AudioFrameProvider() {
        MediaPlaybackService.N0.subscribe(new a(), this.listenerRefs);
        MediaPlaybackService.M0.subscribe(new b(), this.listenerRefs);
        VisualizerVideoExporter.Q.subscribe(new c(), this.listenerRefs);
        VisualizerController.w.b(new d(), this.listenerRefs);
        VisualizerVideoExporter.R.subscribe(new e(), this.listenerRefs);
    }

    public final com.daaw.avee.comp.playback.AudioSampleBuffer f(com.daaw.avee.comp.playback.AudioSampleBuffer aVar, a.g gVar, boolean z) {
        com.daaw.avee.comp.playback.AudioSampleBuffer aVar2 = (com.daaw.avee.comp.playback.AudioSampleBuffer) com.daaw.avee.comp.playback.PlaybackCommands.d.a(aVar, gVar, null);
        if (aVar2 == null) {
            if (z) {
                AbstractC0441Bk1.c("AudioFrameData is null, MediaService not started?");
            }
            return aVar2;
        }
        if (!aVar2.r) {
            return aVar2;
        }
        C0693Dt0 c0693Dt0 = this.c;
        if (c0693Dt0 == null) {
            return g(aVar2.s, aVar, gVar);
        }
        long j = gVar.g;
        if (j < 0) {
            j = aVar2.s;
        }
        return c0693Dt0.c(j, gVar, aVar, this.d.g);
    }

    public com.daaw.avee.comp.playback.AudioSampleBuffer g(long j, com.daaw.avee.comp.playback.AudioSampleBuffer aVar, a.g gVar) {
        com.daaw.avee.comp.playback.AudioSampleBuffer aVarB;
        if (aVar == null) {
            return null;
        }
        synchronized (this.e) {
            try {
                AudioSampleQueue audioSampleQueue = this.b;
                if (audioSampleQueue == null) {
                    audioSampleQueue = new AudioSampleQueue();
                }
                AudioSampleQueue audioSampleQueue2 = audioSampleQueue;
                long j2 = gVar.g;
                if (j2 < 0) {
                    j2 = j;
                }
                aVarB = audioSampleQueue2.b(j2, gVar, aVar, gVar.h);
                this.b = audioSampleQueue2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVarB;
    }
}
