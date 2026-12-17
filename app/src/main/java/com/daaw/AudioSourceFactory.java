package com.daaw;

/* JADX INFO: loaded from: classes.dex */
public abstract class AudioSourceFactory {
    public static final String[] a = {"Waveform", "Spectrum", "Spectrum2"};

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
        AbstractC0441Bk1.c("unknown instance type");
        return str;
    }
}
