package com.daaw;

/**
 * Vizee extra, from AveeCraft (SegmentAeSpectrumData). After-Effects-style Audio Spectrum data provider based on EffectCraft audio.rs
 * with familiar Avee AudioProvider properties.
 */
public class AeSpectrumSource implements AudioSampleSource, InterfaceC5414iX {
    public static final String typeName = "AESpectrum";

    private final AeAudioCapture capture = new AeAudioCapture();
    /** 1.2's own history of frames, as its Spectrum uses */
    private final C8185sQ history = new C8185sQ();

    private int fftSizePower = 11;
    private int barsCount = 64;
    private float loFreq = 20.0f;
    private float hiFreq = 2000.0f;
    private float freqLinFactor = 1.0f;
    private float freqShift = 0.0f;
    private boolean mirrorSampleValues = false;
    private int repeatSamples = 1;
    private int starAndEndGap = 0;
    private float preSmoothFactor = 1.0f;
    private float aweightFft = 0.0f;

    private float beatSmoothFactor = 0.4f;
    private float beatBarValueSmooth = 0.0f;
    private float peakBarIndex01Smooth = 0.0f;
    private final C7581qE0 beatRange = new C7581qE0(0.5f);
    private final C6242lS0 fftFilter = new C6242lS0().a(0, 1.0f);

    private double[] fftRe = new double[0];
    private double[] fftIm = new double[0];
    private double[] fftMag = new double[0];
    private double[] fftFiltered = new double[0];
    private float[] barValues = new float[64];
    private float[] barSmoothValues = new float[64];

    public AeSpectrumSource() {
        this.beatRange.h(0.0f, 0.2f, 0.7f, 35.0f);
    }

    public synchronized AeSpectrumSource setSampleOutCount(int count) {
        this.barsCount = Math.max(1, Math.min(512, count));
        return this;
    }

    public synchronized AeSpectrumSource setFreqRange(float lowerHz, float higherHz) {
        this.loFreq = Math.max(0.0f, lowerHz);
        this.hiFreq = Math.max(this.loFreq + 1.0f, higherHz);
        return this;
    }

    public synchronized AeSpectrumSource setAudioDurationMs(int ms) {
        this.capture.audioDurationMs = Math.max(10, Math.min(300, ms));
        return this;
    }

    public synchronized AeSpectrumSource setAudioOffsetMs(int ms) {
        this.capture.audioOffsetMs = Math.max(-200, Math.min(200, ms));
        return this;
    }

    public synchronized AeSpectrumSource setChannelMode(String mode) {
        this.capture.channelMode = mode;
        return this;
    }

    @Override
    public synchronized void p(RenderTarget renderTarget, VisualizerHost host) {
        int m = this.capture.captureNormalizedSamples(renderTarget, host, 64);
        int minFft = 1 << Math.max(7, Math.min(13, this.fftSizePower));
        int n = Math.max(AeAudioCapture.nextPowerOfTwo(m), minFft);

        if (this.fftRe.length != n) {
            this.fftRe = new double[n];
            this.fftIm = new double[n];
        } else {
            java.util.Arrays.fill(this.fftRe, 0.0d);
            java.util.Arrays.fill(this.fftIm, 0.0d);
        }

        double denom = Math.max(2, m) - 1;
        for (int i = 0; i < m; i++) {
            double hann = 0.5d - (0.5d * Math.cos((2.0d * Math.PI * i) / denom));
            this.fftRe[i] = this.capture.samplesTmp[i] * hann;
        }
        AeAudioCapture.fft(this.fftRe, this.fftIm);

        int numBins = (n / 2) + 1;
        double scale = 4.0d / Math.max(1, m);
        double hzPerBin = (double) this.capture.lastSampleRate / (double) n;
        if (this.fftMag.length != numBins) {
            this.fftMag = new double[numBins];
            this.fftFiltered = new double[numBins];
        }
        for (int k = 0; k < numBins; k++) {
            double r = this.fftRe[k];
            double im = this.fftIm[k];
            double mag = Math.sqrt((r * r) + (im * im)) * scale;
            if (this.aweightFft > 0.0f) {
                float w = (float) FE.c(FE.b(k, numBins, this.capture.lastSampleRate));
                float aw = this.aweightFft;
                mag *= (1.0f - aw) + (aw * w * w * w);
            }
            this.fftFiltered[k] = mag;
        }

        int rad = this.fftFilter.b();
        double str = this.fftFilter.d();
        for (int k = 0; k < numBins; k++) {
            double val = this.fftFiltered[k];
            if (rad > 0) {
                int lo = Math.max(0, k - rad);
                int hi = Math.min(numBins - 1, k + rad);
                double avg = 0.0d;
                for (int j = lo; j <= hi; j++) {
                    avg += this.fftFiltered[j];
                }
                avg /= (hi - lo + 1);
                val = Math.max(0.0d, val - (avg * str * 0.5d));
            }
            double prev = this.fftMag[k];
            double ps = this.preSmoothFactor;
            this.fftMag[k] = (prev * (1.0d - ps)) + (val * ps);
        }

        if (this.barValues.length != this.barsCount) {
            this.barValues = new float[this.barsCount];
        }
        if (this.barSmoothValues.length != this.barsCount) {
            this.barSmoothValues = new float[this.barsCount];
        }

        fillBands(hzPerBin);

        float dt = Math.max(0.008f, renderTarget.d());
        boolean instant = this.capture.smoothFactor >= 0.999f;
        float alpha = instant ? 1.0f : Math.min(1.0f, 20.0f * dt * this.capture.smoothFactor);

        this.beatRange.g(this.barsCount);
        float peakVal = -1.0f;
        int peakIdx = 0;
        for (int i = 0; i < this.barsCount; i++) {
            if (this.barValues[i] > peakVal) {
                peakVal = this.barValues[i];
                peakIdx = i;
            }
            float cur = this.barSmoothValues[i];
            float next = cur + ((this.barValues[i] - cur) * alpha);
            this.barSmoothValues[i] = Math.max(0.0f, next);
            this.beatRange.a(i, this.barSmoothValues[i]);
        }

        float beatRaw = this.beatRange.b();
        this.beatBarValueSmooth = (this.beatBarValueSmooth * (1.0f - this.beatSmoothFactor)) + (beatRaw * this.beatSmoothFactor);
        float peak01 = this.barsCount > 0 ? ((float) peakIdx / (float) this.barsCount) : 0.0f;
        this.peakBarIndex01Smooth = (this.peakBarIndex01Smooth * 0.5f) + (peak01 * 0.5f);

        this.history.b(this.barSmoothValues);
    }

    private void fillBands(double hzPerBin) {
        int n = this.barsCount;
        java.util.Arrays.fill(this.barValues, 0.0f);
        boolean mirror = this.mirrorSampleValues && n > 1;
        int activeTotal = mirror ? (n / 2) : n;
        int gap = Math.max(0, Math.min(activeTotal / 3, this.starAndEndGap));
        int span = Math.max(1, activeTotal - (2 * gap));
        int cycle = Math.max(1, span / Math.max(1, this.repeatSamples));
        int shift = Math.round(span * this.freqShift);
        int maxBin = Math.max(0, this.fftMag.length - 1);

        double f0 = Math.max(0.0d, this.loFreq);
        double f1 = Math.max(f0 + 1.0d, this.hiFreq);
        double f0Log = Math.max(1.0d, f0);
        double totalGain = AeAudioCapture.AVEE_SCALE * this.capture.outputMultiplier;

        for (int i = 0; i < span; i++) {
            int local = (((i - shift) % cycle) + cycle) % cycle;
            double u = cycle > 1 ? ((double) local / (double) (cycle - 1)) : 0.5d;
            double fcLin = f0 + ((f1 - f0) * u);
            double fcLog = f0Log * Math.pow(f1 / f0Log, u);
            double fc = (fcLog * (1.0d - this.freqLinFactor)) + (fcLin * this.freqLinFactor);

            double v = 0.0d;
            if (maxBin > 0 && hzPerBin > 0.0d) {
                double kFloat = Math.max(0.0d, Math.min(maxBin, fc / hzPerBin));
                int k0 = Math.min(maxBin - 1, (int) Math.floor(kFloat));
                int k1 = Math.min(maxBin, k0 + 1);
                double frac = Math.max(0.0d, Math.min(1.0d, kFloat - k0));
                v = (this.fftMag[k0] * (1.0d - frac)) + (this.fftMag[k1] * frac);
            }
            this.barValues[gap + i] = (!Double.isNaN(v) && !Double.isInfinite(v)) ? Math.max(0.0f, (float) (v * totalGain)) : 0.0f;
        }

        if (mirror) {
            int srcIdx = 0;
            for (int k = n - 1; k >= activeTotal; k--) {
                this.barValues[k] = this.barValues[Math.min(srcIdx, n - 1)];
                srcIdx++;
            }
        }
    }

    @Override
    public EX f(int i, int i2, int i3, EX existing) {
        return this.history.c(i, i2, i3, existing);
    }

    @Override
    public synchronized float c() {
        return this.beatBarValueSmooth;
    }

    @Override
    public synchronized float j() {
        return this.peakBarIndex01Smooth;
    }

    @Override
    public synchronized void readProperties(PropertyGroup props) {
        this.fftSizePower = Math.max(7, Math.min(13, props.getInt("fftSize", 11)));
        this.capture.applyCaptureProperties(props);
        this.barsCount = Math.max(1, Math.min(512, props.getInt("sampleOutCount", 64)));
        setFreqRange(props.getFloat("lowerHz", 20.0f), props.getFloat("higherHz", 2000.0f));
        this.freqLinFactor = Math.max(0.0f, Math.min(1.0f, props.getFloat("hzLinearFactor", 1.0f)));
        this.freqShift = Math.max(0.0f, Math.min(1.0f, props.getFloat("freqShift", 0.0f)));
        this.mirrorSampleValues = props.getBool("mirrorSamples", false);
        this.repeatSamples = Math.max(1, Math.min(6, props.getInt("repeatSamples", 1)));
        this.starAndEndGap = Math.max(0, Math.min(30, props.getInt("starAndEndGap", 0)));
        this.preSmoothFactor = Math.max(0.1f, Math.min(1.0f, props.getFloat("preSmooth", 1.0f)));
        this.fftFilter.a(Math.max(0, Math.min(20, props.getInt("filterRadius", 0))),
                Math.max(0.1f, Math.min(2.0f, props.getFloat("filterStrength", 1.0f))));
        this.aweightFft = Math.max(0.0f, Math.min(1.0f, props.getFloat("aWeight", 0.0f)));
        this.beatSmoothFactor = Math.max(0.1f, Math.min(1.0f, props.getFloat("beatSmooth", 0.4f)));
        this.beatRange.h(
                props.getFloat("beatRangeBarFirst", 0.0f),
                props.getFloat("beatRangeBarLast", 0.2f),
                props.getFloat("beatRangeValueLower", 0.7f),
                props.getFloat("beatRangeValueHigher", 35.0f));
    }

    @Override
    public synchronized void q(PropertyGroup props) {
        props.putIntRange("fftSize", this.fftSizePower, "Performance", 7, 13);
        this.capture.readCaptureProperties(props);
        props.putIntRange("sampleOutCount", this.barsCount, "1_spectrum", 1, 512);
        props.putFloat("lowerHz", this.loFreq, "1_spectrumHz", 0.0f, 500.0f);
        props.putFloat("higherHz", this.hiFreq, "1_spectrumHz", 100.0f, 20000.0f);
        props.putFloat("hzLinearFactor", this.freqLinFactor, "1_spectrumHz", 0.0f, 1.0f);
        props.putFloat("freqShift", this.freqShift, "1_spectrumHz", 0.0f, 1.0f);
        props.putBool("mirrorSamples", this.mirrorSampleValues, "1_spectrum");
        props.putIntRange("repeatSamples", this.repeatSamples, "1_spectrum", 1, 6);
        props.putIntRange("starAndEndGap", this.starAndEndGap, "1_spectrum", 0, 30);
        props.putFloat("smooth", this.capture.smoothFactor, "1_spectrum", 0.1f, 1.0f);
        props.putFloat("preSmooth", this.preSmoothFactor, "1_spectrum", 0.1f, 1.0f);
        props.putIntRange("filterRadius", this.fftFilter.b(), "1_spectrum", 0, 20);
        props.putFloat("filterStrength", this.fftFilter.d(), "1_spectrum", 0.1f, 2.0f);
        props.putFloat("aWeight", this.aweightFft, "1_spectrum", 0.0f, 1.0f);
        props.putFloat("outputMultiplier", this.capture.outputMultiplier, "1_spectrum", 0.1f, 5.0f);
        props.putFloat("beatSmooth", this.beatSmoothFactor, "beat", 0.1f, 1.0f);
        props.putFloat("beatRangeBarFirst", this.beatRange.c(), "beat", 0.0f, 1.0f);
        props.putFloat("beatRangeBarLast", this.beatRange.d(), "beat", 0.0f, 1.0f);
        props.putFloat("beatRangeValueLower", this.beatRange.e(), "beat", 0.0f, 50.0f);
        props.putFloat("beatRangeValueHigher", this.beatRange.f(), "beat", 0.0f, 100.0f);
    }
}
