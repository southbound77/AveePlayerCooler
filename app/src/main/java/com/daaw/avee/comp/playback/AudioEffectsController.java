package com.daaw.avee.comp.playback;

import android.media.audiofx.AudioEffect;
import android.media.audiofx.Equalizer;
import android.media.audiofx.Virtualizer;
import com.daaw.AbstractC0405Bb1;
import com.daaw.AbstractC0441Bk1;

/* JADX INFO: loaded from: classes.dex */
public abstract class AudioEffectsController {
    public EqualizerState b;
    public Host c;
    public String d;
    public int a = 0;
    public boolean e = false;
    public int g = 0;
    public boolean h = false;
    public int j = 0;
    public Equalizer equalizer = null;
    public Virtualizer virtualizer = null;

    public class a implements AudioEffect.OnControlStatusChangeListener {
        public a() {
        }

        @Override // android.media.audiofx.AudioEffect.OnControlStatusChangeListener
        public void onControlStatusChange(AudioEffect audioEffect, boolean z) {
            b.this.h = z;
        }
    }

    public static class EqualizerSettings {
        public boolean a;
        public boolean b;
        public int c;
        public float[] d;
        public float e;
    }

    public interface Host {
        void c(EqualizerState c0153b);

        EqualizerSettings d(String str);

        boolean w(String str);
    }

    public AudioEffectsController(Host dVar, String str) {
        this.c = dVar;
        this.d = str;
        this.b = new EqualizerState(str);
    }

    public final void b(EqualizerSettings cVar, EqualizerState c0153b) {
        Equalizer equalizer = this.equalizer;
        if (equalizer == null || cVar == null) {
            return;
        }
        boolean enabled = equalizer.getEnabled();
        boolean z = cVar.a;
        if (enabled != z) {
            this.equalizer.setEnabled(z);
        }
        if (cVar.a) {
            try {
                if (cVar.b) {
                    short s = (short) cVar.c;
                    if (s < this.equalizer.getNumberOfPresets() && s >= 0) {
                        this.equalizer.usePreset(s);
                        return;
                    }
                    AbstractC0441Bk1.c("invalid preset: " + ((int) s));
                    return;
                }
                int i = (c0153b.d - c0153b.c) / 2;
                if (cVar.d.length != this.equalizer.getNumberOfBands()) {
                    AbstractC0441Bk1.c("invalid band count " + cVar.d.length);
                    return;
                }
                for (int i2 = 0; i2 < c0153b.f.length; i2++) {
                    this.equalizer.setBandLevel((short) i2, (short) (Math.round(cVar.d[i2] * i) + i + c0153b.c));
                }
            } catch (Exception e) {
                AbstractC0441Bk1.c("Equalizer exception");
                e.printStackTrace();
            }
        }
    }

    public final void c(EqualizerSettings cVar) {
        Virtualizer virtualizer = this.virtualizer;
        if (virtualizer == null) {
            return;
        }
        virtualizer.setEnabled(cVar.a && cVar.e > 0.0f);
        if (this.virtualizer.getStrengthSupported()) {
            this.virtualizer.setStrength((short) AbstractC0405Bb1.j(cVar.e * 1000.0f, 0.0f, 1000.0f));
        }
    }

    public EqualizerState d() {
        f(true, this.a);
        this.c.c(this.b);
        return this.b;
    }

    public String e() {
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f(boolean r7, int r8) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daaw.avee.comp.playback.b.f(boolean, int):boolean");
    }

    public final void g(boolean z, int i) {
        if (i == 0 || !z) {
            l();
            return;
        }
        if (this.virtualizer == null || this.j != i) {
            l();
            this.j = i;
            try {
                this.virtualizer = new Virtualizer(0, i);
            } catch (Exception unused) {
            }
        }
    }

    public void h(int i) {
        this.a = i;
        boolean z = false;
        if (this.c.w(e())) {
            EqualizerSettings cVarD = this.c.d(e());
            boolean z2 = cVarD.a;
            this.e = z2;
            f(z2, i);
            b(cVarD, this.b);
            if (cVarD.a && cVarD.e > 0.0f) {
                z = true;
            }
            g(z, i);
            c(cVarD);
        } else {
            f(false, i);
            g(false, i);
        }
        this.c.c(this.b);
    }

    public void i() {
        if (this.e) {
            return;
        }
        k();
    }

    public void j() {
        k();
        l();
    }

    public final void k() {
        try {
            Equalizer equalizer = this.equalizer;
            if (equalizer != null) {
                equalizer.setControlStatusListener(null);
                this.equalizer.release();
            }
        } catch (Exception unused) {
        }
        this.h = false;
        this.equalizer = null;
        this.g = 0;
    }

    public final void l() {
        try {
            Virtualizer virtualizer = this.virtualizer;
            if (virtualizer != null) {
                virtualizer.release();
            }
        } catch (Exception unused) {
        }
        this.virtualizer = null;
        this.j = 0;
    }

    public void m(EqualizerSettings cVar) {
        boolean z = cVar.a;
        this.e = z;
        f(z, this.a);
        b(cVar, this.b);
        g(cVar.a && cVar.e > 0.0f, this.a);
        c(cVar);
    }

    /* JADX INFO: renamed from: com.daaw.avee.comp.playback.b$b, reason: collision with other inner class name */
    public static class EqualizerState {
        public static final EqualizerState g = new EqualizerState("Default");
        public String a;
        public int b;
        public int c;
        public int d;
        public int[] e;
        public float[] f;

        public EqualizerState(String str) {
            this.a = str;
            this.b = 0;
            this.c = -1000;
            this.d = 1000;
            this.e = new int[0];
            this.f = new float[0];
        }

        public EqualizerState() {
        }
    }
}
