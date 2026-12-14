package com.daaw;

import android.content.Context;
import com.daaw.EventFunc1;
import com.daaw.avee.comp.Visualizer.VisualizerViewCore;

/* JADX INFO: loaded from: classes.dex */
public class V9 extends ListenerHolder {
    public static EventFunc2 c = new EventFunc2();
    public static EventFunc2 d = new EventFunc2();
    public static EventFunc1 e = new EventFunc1();
    public static EventFunc1 f = new EventFunc1();
    public static EventFunc1 g = new EventFunc1();
    public static EventFunc1 h = new EventFunc1();
    public com.daaw.avee.comp.playback.AudioSampleBuffer b = new com.daaw.avee.comp.playback.AudioSampleBuffer();

    public class a implements EventFunc1.Listener {
        public a() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.daaw.avee.comp.playback.AudioSampleBuffer invoke(Integer num) {
            com.daaw.avee.comp.playback.AudioSampleBuffer aVar = VisualizerVideoExporter.b0() ? (com.daaw.avee.comp.playback.AudioSampleBuffer) V9.c.a(V9.this.b, num, null) : (com.daaw.avee.comp.playback.AudioSampleBuffer) V9.d.invoke(V9.this.b, num, null);
            if (aVar != null) {
                V9.this.b = aVar;
            }
            return aVar;
        }
    }

    public class b implements EventFunc1.Listener {
        public b() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke(Context context) {
            return VisualizerVideoExporter.b0() ? (Integer) V9.e.invoke(context, 0) : (Integer) V9.f.invoke(context, 0);
        }
    }

    public class c implements EventFunc1.Listener {
        public c() {
        }

        @Override // com.daaw.C0850Fg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer invoke(Context context) {
            return VisualizerVideoExporter.b0() ? Integer.valueOf(((Integer) V9.g.invoke(context, 0)).intValue() | 2) : Integer.valueOf(((Integer) V9.h.invoke(context, 1)).intValue() | 2);
        }
    }

    public V9() {
        VisualizerViewCore.F.subscribe(new a(), this.listenerRefs);
        VisualizerViewCore.T.subscribe(new b(), this.listenerRefs);
        VisualizerViewCore.U.subscribe(new c(), this.listenerRefs);
    }

    public static long c() {
        return VisualizerVideoExporter.b0() ? VisualizerVideoExporter.Z() / 1000 : NowPlayingState.h.positionMs;
    }

    public static long d() {
        return VisualizerVideoExporter.b0() ? VisualizerVideoExporter.a0() / 1000 : NowPlayingState.i;
    }
}
