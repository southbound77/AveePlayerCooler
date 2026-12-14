package com.daaw;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.daaw.Tb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class AudioCapabilitiesReceiver {
    public final Context a;
    public final c b;
    public final BroadcastReceiver c;
    public AudioCapabilities d;

    /* JADX INFO: renamed from: com.daaw.Tb$b */
    public final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            AudioCapabilities audioCapabilitiesB = AudioCapabilities.b(intent);
            if (audioCapabilitiesB.equals(AudioCapabilitiesReceiver.this.d)) {
                return;
            }
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = AudioCapabilitiesReceiver.this;
            audioCapabilitiesReceiver.d = audioCapabilitiesB;
            audioCapabilitiesReceiver.b.a(audioCapabilitiesB);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Tb$c */
    public interface c {
        void a(AudioCapabilities audioCapabilities);
    }

    public AudioCapabilitiesReceiver(Context context, c cVar) {
        this.a = (Context) AbstractC7115ob.e(context);
        this.b = (c) AbstractC7115ob.e(cVar);
        this.c = ExoUtil.a >= 21 ? new b() : null;
    }
}
