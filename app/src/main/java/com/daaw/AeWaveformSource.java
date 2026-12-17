package com.daaw;

/**
 * Vizee extra, from AveeCraft (SegmentAeWaveformData). After-Effects-style Audio Waveform data provider based on EffectCraft audio.rs
 * with familiar Avee Waveform properties.
 */
public class AeWaveformSource implements AudioSampleSource, InterfaceC5414iX {
    public static final String typeName = "AEWaveform";
    static final String[] WAVEFORM_MODES = {"EnvelopePeak", "EnvelopeSpread", "SignedSample"};

    private final AeAudioCapture capture = new AeAudioCapture();

    private int sampleInCountPower = 11;
    private int sampleOutCountPower = 7;
    private String waveformMode = WAVEFORM_MODES[0];
    private float[] barVals = new float[128];
    private float beat = 0.0f;

    private final EX barValsList = new EX() {
        @Override
        public int size() {
            return AeWaveformSource.this.barVals.length;
        }

        @Override
        public float get(int i) {
            return AeWaveformSource.this.barVals[i];
        }
    };

    public AeWaveformSource setAudioDurationMs(int ms) {
        this.capture.audioDurationMs = Math.max(10, Math.min(300, ms));
        return this;
    }

    public AeWaveformSource setSampleOutCountPower(int p) {
        this.sampleOutCountPower = Math.max(3, Math.min(9, p));
        return this;
    }

    public AeWaveformSource setWaveformMode(String mode) {
        for (String m : WAVEFORM_MODES) {
            if (m.equals(mode)) {
                this.waveformMode = m;
                return this;
            }
        }
        return this;
    }

    @Override
    public float j() {
        return 0.0f;
    }

    @Override
    public float c() {
        return this.beat;
    }

    @Override
    public void p(RenderTarget renderTarget, VisualizerHost host) {
        int fallback = Math.min(16384, Math.max(32, 1 << this.sampleInCountPower));
        int m = this.capture.captureNormalizedSamples(renderTarget, host, fallback);
        int outCount = Math.min(512, Math.max(8, 1 << this.sampleOutCountPower));
        if (this.barVals.length != outCount) {
            this.barVals = new float[outCount];
        }

        float dt = Math.max(0.008f, renderTarget.d());
        boolean instant = this.capture.smoothFactor >= 0.999f;
        float alpha = instant ? 1.0f : Math.min(1.0f, 20.0f * dt * this.capture.smoothFactor);
        float scale = AeAudioCapture.AVEE_SCALE * this.capture.outputMultiplier;
        int modeIdx = WAVEFORM_MODES[1].equals(this.waveformMode) ? 1 : (WAVEFORM_MODES[2].equals(this.waveformMode) ? 2 : 0);

        float peakBeat = 0.0f;
        for (int i = 0; i < outCount; i++) {
            double u0 = (double) i / (double) Math.max(1, outCount - 1);
            int a = Math.min(m - 1, (int) (u0 * (m - 1)));
            int b = Math.max(a, Math.min(m - 1, (int) (((double) (i + 1) / (double) outCount) * (m - 1))));
            double lo = 0.0d;
            double hi = 0.0d;
            for (int k = a; k <= b; k++) {
                double s = this.capture.samplesTmp[k];
                if (s < lo) lo = s;
                if (s > hi) hi = s;
            }
            float raw;
            if (modeIdx == 2) {
                raw = (float) this.capture.samplesTmp[a] * scale;
            } else if (modeIdx == 1) {
                raw = (float) ((hi - lo) * 0.5d) * scale;
            } else {
                raw = (float) Math.max(-lo, hi) * scale;
            }
            peakBeat = Math.max(peakBeat, Math.abs(raw) / AeAudioCapture.AVEE_SCALE);
            this.barVals[i] = this.barVals[i] + ((raw - this.barVals[i]) * alpha);
        }
        this.beat = Math.min(1.0f, peakBeat);
    }

    @Override
    public EX f(int i, int i2, int i3, EX existing) {
        return this.barValsList;
    }

    @Override
    public void readProperties(PropertyGroup props) {
        this.sampleInCountPower = Math.max(5, Math.min(13, props.getInt("inputSize", 11)));
        this.capture.applyCaptureProperties(props);
        this.sampleOutCountPower = Math.max(3, Math.min(9, props.getInt("sampleOutCountPower", 7)));
        setWaveformMode(props.x("waveformMode", WAVEFORM_MODES[0]));
    }

    @Override
    public void q(PropertyGroup props) {
        props.putIntRange("inputSize", this.sampleInCountPower, "Performance", 5, 13);
        this.capture.readCaptureProperties(props);
        props.putIntRange("sampleOutCountPower", this.sampleOutCountPower, "Waveform", 3, 9);
        props.putEnum("waveformMode", this.waveformMode, "Waveform", WAVEFORM_MODES);
        props.putFloat("smooth", this.capture.smoothFactor, "Waveform", 0.1f, 1.0f);
        props.putFloat("outputMultiplier", this.capture.outputMultiplier, "Waveform", 0.1f, 5.0f);
    }
}
