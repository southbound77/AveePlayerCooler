package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public abstract class AudioSourceFactory {
    public static final String[] a = {"Waveform", "Spectrum", "Spectrum2"};

    /** Vizee: 1.2's list, plus AveeCraft's two while "Extra features" is on. A part that already uses one keeps it in its list. */
    public static String[] offered(AudioSampleSource current) {
        java.util.ArrayList<String> out = new java.util.ArrayList<>(java.util.Arrays.asList(a));
        for (String s : new String[]{AeSpectrumSource.typeName, AeWaveformSource.typeName}) {
            if (ElementFactory.extras || s.equals(b(current, ""))) out.add(s);
        }
        return out.toArray(new String[0]);
    }

    public static AudioSampleSource create(String str, AudioSampleSource audioSampleSource) {
        if (b(audioSampleSource, "None").equals(str)) {
            return audioSampleSource;
        }
        str.getClass();
        switch (str) {
            case "Spectrum":
                return new HO0();
            case "None":
                return null;
            case "Spectrum2":
                return new IO0();
            case "Waveform":
                return new KO0();
            case AeSpectrumSource.typeName:
                return new AeSpectrumSource();
            case AeWaveformSource.typeName:
                return new AeWaveformSource();
            default:
                AbstractC0441Bk1.c("unknown typeName: " + str);
                return audioSampleSource == null ? new IO0() : audioSampleSource;
        }
    }

    public static String b(AudioSampleSource audioSampleSource, String str) {
        if (audioSampleSource == null) {
            return str;
        }
        if (audioSampleSource instanceof KO0) {
            return "Waveform";
        }
        if (audioSampleSource instanceof HO0) {
            return "Spectrum";
        }
        if (audioSampleSource instanceof IO0) {
            return "Spectrum2";
        }
        if (audioSampleSource instanceof AeSpectrumSource) {
            return AeSpectrumSource.typeName;
        }
        if (audioSampleSource instanceof AeWaveformSource) {
            return AeWaveformSource.typeName;
        }
        AbstractC0441Bk1.c("unknown instance type");
        return str;
    }
}
