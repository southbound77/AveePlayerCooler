package com.daaw;

/**
 * Vizee extra, from AveeCraft (SegmentAeAudioCommon). Shared EffectCraft AE audio windowing, stereo channel selection, optional AGC, and radix-2 FFT.
 */
final class AeAudioCapture {
    static final float AVEE_SCALE = 35.0f;
    /** "Both" is AveeCraft's "Left & Right": 1.2's lists cannot hold names with spaces; the old name still loads as Both */
    static final String[] CHANNEL_MODES = {"Both", "Left", "Right"};

    int audioDurationMs = 40;
    int audioOffsetMs = 0;
    String channelMode = CHANNEL_MODES[0];
    boolean agcNormalized = false;
    float outputMultiplier = 1.0f;
    float smoothFactor = 1.0f;

    private float rangeHiSmooth = 1000.0f;
    private float rangeLoSmooth = 0.0f;
    private float rangeSmoothMul = 1.0f;

    int lastSampleRate = 44100;
    float lastRms = 0.0f;
    double[] samplesTmp = new double[0];

    void applyCaptureProperties(PropertyGroup props) {
        this.audioDurationMs = Math.max(10, Math.min(300, props.getInt("audioDurationMs", 40)));
        this.audioOffsetMs = Math.max(-200, Math.min(200, props.getInt("audioOffsetMs", 0)));
        String ch = props.x("channelMode", CHANNEL_MODES[0]);
        this.channelMode = isValidChannel(ch) ? ch : CHANNEL_MODES[0];
        this.agcNormalized = props.getBool("agcNormalized", false);
        this.outputMultiplier = Math.max(0.05f, props.getFloat("outputMultiplier", 1.0f));
        this.smoothFactor = Math.max(0.05f, Math.min(1.0f, props.getFloat("smooth", 1.0f)));
    }

    void readCaptureProperties(PropertyGroup props) {
        props.putIntRange("audioDurationMs", this.audioDurationMs, "1_AudioCapture", 10, 300);
        props.putIntRange("audioOffsetMs", this.audioOffsetMs, "1_AudioCapture", -200, 200);
        props.putEnum("channelMode", this.channelMode, "1_AudioCapture", CHANNEL_MODES);
        props.putBool("agcNormalized", this.agcNormalized, "1_AudioCapture");
    }

    private static boolean isValidChannel(String s) {
        for (String m : CHANNEL_MODES) {
            if (m.equals(s)) return true;
        }
        return false;
    }

    /** The stereo samples around the playing position, read from 1.2's own sample queue (AveeAudio). */
    private com.daaw.avee.comp.playback.AudioSampleBuffer buffer = new com.daaw.avee.comp.playback.AudioSampleBuffer();

    int captureNormalizedSamples(RenderTarget renderTarget, VisualizerHost host, int minFallbackSamples) {
        int overrideCount = host.b();
        int wanted = Math.max(minFallbackSamples, Math.round(this.lastSampleRate * (this.audioDurationMs / 1000.0f)));
        if (overrideCount > 0) wanted = overrideCount;
        wanted = Math.max(16, Math.min(16384, wanted));

        // the pictures in the template list are drawn without music: they bring their own samples
        com.daaw.avee.comp.playback.AudioSampleBuffer fd = renderTarget instanceof SoftwareRenderTarget
                ? host.j(wanted) : VisualizerController.get().readSamples(wanted, 2, this.audioOffsetMs, this.buffer);
        if (fd == null || !fd.a()) {
            this.lastRms = 0.0f;
            if (this.samplesTmp.length != wanted) this.samplesTmp = new double[wanted];
            else java.util.Arrays.fill(this.samplesTmp, 0.0d);
            return wanted;
        }

        this.lastSampleRate = fd.f > 0 ? fd.f : 44100;
        this.lastRms = fd.g;
        updateRange(0.0f, fd.e);

        int requestedFrames = Math.max(16, Math.min(16384, Math.round(this.lastSampleRate * (this.audioDurationMs / 1000.0f))));
        if (overrideCount > 0) requestedFrames = Math.min(16384, overrideCount);

        int available = Math.min(fd.i, fd.c.length / fd.b);
        int count = Math.max(16, Math.min(requestedFrames, available > 0 ? available : requestedFrames));
        if (this.samplesTmp.length != count) this.samplesTmp = new double[count];
        if (available <= 0) {
            java.util.Arrays.fill(this.samplesTmp, 0.0d);
            return count;
        }

        int startFrame = Math.max(0, (available - count) / 2);
        int chMode = CHANNEL_MODES[1].equals(this.channelMode) ? 1 : (CHANNEL_MODES[2].equals(this.channelMode) ? 2 : 0);
        double agcScale = this.agcNormalized ? (this.rangeSmoothMul * (32768.0d / 25600.0d)) : 1.0d;
        double invNorm = agcScale / 32768.0d;
        for (int i = 0; i < count; i++) {
            int at = Math.min(available - 1, startFrame + i) * fd.b;
            double l = fd.c[at];
            double r = fd.b > 1 ? fd.c[at + 1] : l;
            double s = chMode == 1 ? l : (chMode == 2 ? r : ((l + r) * 0.5d));
            this.samplesTmp[i] = s * invNorm;
        }
        return count;
    }

    private void updateRange(float lo, float hi) {
        this.rangeLoSmooth = (this.rangeLoSmooth * 0.100000024f) + (lo * 0.9f);
        if (hi > this.rangeHiSmooth) {
            this.rangeHiSmooth = (this.rangeHiSmooth * 0.100000024f) + (hi * 0.9f);
        } else {
            this.rangeHiSmooth = (this.rangeHiSmooth * 0.99f) + (hi * 0.01f);
        }
        float diff = this.rangeHiSmooth - this.rangeLoSmooth;
        this.rangeSmoothMul = 300.0f / (diff < 1.0f ? 1.0f : diff);
    }

    static int nextPowerOfTwo(int v) {
        int n = 64;
        while (n < v && n < (1 << 16)) {
            n <<= 1;
        }
        return n;
    }

    /**
     * EffectCraft audio.rs radix-2 complex FFT (re, im lengths must be power of two).
     */
    static void fft(double[] re, double[] im) {
        int n = re.length;
        if (n < 2) return;
        int j = 0;
        for (int i = 1; i < n; i++) {
            int bit = n >> 1;
            while ((j & bit) != 0) {
                j ^= bit;
                bit >>= 1;
            }
            j |= bit;
            if (i < j) {
                double tr = re[i];
                double ti = im[i];
                re[i] = re[j];
                im[i] = im[j];
                re[j] = tr;
                im[j] = ti;
            }
        }
        for (int len = 2; len <= n; len <<= 1) {
            double ang = (-2.0d * Math.PI) / len;
            double ws = Math.sin(ang);
            double wc = Math.cos(ang);
            int half = len >> 1;
            for (int start = 0; start < n; start += len) {
                double cr = 1.0d;
                double ci = 0.0d;
                for (int k = 0; k < half; k++) {
                    int a = start + k;
                    int b = a + half;
                    double tr = (re[b] * cr) - (im[b] * ci);
                    double ti = (re[b] * ci) + (im[b] * cr);
                    re[b] = re[a] - tr;
                    im[b] = im[a] - ti;
                    re[a] += tr;
                    im[a] += ti;
                    double ncr = (cr * wc) - (ci * ws);
                    ci = (cr * ws) + (ci * wc);
                    cr = ncr;
                }
            }
        }
    }
}
