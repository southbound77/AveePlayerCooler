package com.daaw;

/* JADX INFO: renamed from: com.daaw.Fh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class MeasureTypes {
    public static final String[] a = {"Constant", "Beat", "TotalTime", "TotalTimeBackward", "TotalTimeWhenPlaying", "TotalTimeAndBeat", "TrackPosition", "BeatRandomShake", "BeatCamShakeRotMore", "BeatCamShakeRotLess", "ConstantShakeRotMore", "ConstantShakeRotLess", "PeakBarIndex", "BeatTriggerAnim"};
    public static final String[] b = {"Constant", "Beat", "TotalTime", "TotalTimeBackward", "TotalTimeWhenPlaying", "TotalTimeAndBeat", "TrackPosition", "BeatRandomShake", "BeatCamShakeMore", "BeatCamShakeLess", "ConstantShakeMore", "ConstantShake"};
    public static final String[] c = {"Nothing", "Beat", "TotalTime", "TotalTimeBackward", "TotalTimeWhenPlaying", "TotalTimeAndBeat", "TrackPosition", "BeatRandomShake", "BeatCamShakeRotMore", "BeatCamShakeRotLess", "ConstantShakeRotMore", "ConstantShakeRotLess", "BeatTriggerAnim"};
    public static final a[] d = {new a("IsPlaying", "", ""), new a("Constant", "X", "Y"), new a("Nothing", "X", "Y"), new a("Beat", "X Amount", "Y Amount"), new a("TotalTime", "X Speed", "Y Speed"), new a("TotalTimeBackward", "X Speed", "Y Speed"), new a("TotalTimeWhenPlaying", "X Speed", "Y Speed"), new a("TotalTimeAndBeat", "Speed", "Beat Amount", true), new a("TrackPosition", "Amount", "Amount"), new a("BeatRandomShake", "Amount", "Speed", true), new a("BeatCamShakeMore", "Amount", "Speed", true), new a("BeatCamShakeLess", "Amount", "Speed", true), new a("BeatCamShakeRotMore", "Amount", "Speed", true), new a("BeatCamShakeRotLess", "Amount", "Speed", true), new a("ConstantShake", "Amount", "Speed", true), new a("ConstantShake", "Amount", "Speed", true), new a("ConstantShakeRotMore", "Amount", "Speed", true), new a("ConstantShakeRotLess", "Amount", "Speed", true), new a("PeakBarIndex", "Amount", "Smoothness", true), new a("BeatTriggerAnim", "Threshold", "Speed", true)};

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    /** 1.2.252 code (jadx could not decompile this string switch; rebuilt from its bytecode). */
    public static int a(String str) {
        if (str == null) {
            return -1;
        }
        switch (str) {
            case "ConstantShake":
                return com.southbound.aveecooler.R.string.constant_cam_shake_less;
            case "ConstantShakeMore":
                return com.southbound.aveecooler.R.string.constant_cam_shake_more;
            case "TrackPosition":
                return com.southbound.aveecooler.R.string.track_position;
            case "BeatCamShakeLess":
                return com.southbound.aveecooler.R.string.beat_cam_shake_less;
            case "BeatCamShakeMore":
                return com.southbound.aveecooler.R.string.beat_cam_shake_more;
            case "TotalTimeBackward":
                return com.southbound.aveecooler.R.string.total_time_backward;
            case "Constant":
                return com.southbound.aveecooler.R.string.constant;
            case "TotalTimeWhenPlaying":
                return com.southbound.aveecooler.R.string.total_time_when_playing;
            case "Beat":
                return com.southbound.aveecooler.R.string.beat;
            case "ConstantShakeRotLess":
                return com.southbound.aveecooler.R.string.constant_cam_shake_rot_less;
            case "ConstantShakeRotMore":
                return com.southbound.aveecooler.R.string.constant_cam_shake_rot_more;
            case "BeatCamShakeRotLess":
                return com.southbound.aveecooler.R.string.beat_cam_shake_rot_less;
            case "BeatCamShakeRotMore":
                return com.southbound.aveecooler.R.string.beat_cam_shake_rot_more;
            case "IsPlaying":
                return com.southbound.aveecooler.R.string.is_playing;
            case "PeakBarIndex":
                return com.southbound.aveecooler.R.string.peak_bar_index;
            case "TotalTimeAndBeat":
                return com.southbound.aveecooler.R.string.total_time_and_beat;
            case "TotalTime":
                return com.southbound.aveecooler.R.string.total_time;
            case "BeatRandomShake":
                return com.southbound.aveecooler.R.string.beat_random_shake;
            case "BeatTriggerAnim":
                return com.southbound.aveecooler.R.string.beat_trigger_anim;
            default:
                return -1;
        }
    }

    public static String b(String str) {
        a aVarE = e(str);
        if (aVarE != null) {
            return aVarE.b;
        }
        return null;
    }

    public static String c(String str) {
        a aVarE = e(str);
        if (aVarE != null) {
            return aVarE.c;
        }
        return null;
    }

    public static boolean d(String str) {
        a aVarE = e(str);
        if (aVarE != null) {
            return aVarE.d;
        }
        return false;
    }

    public static a e(String str) {
        int i = 0;
        while (true) {
            a[] aVarArr = d;
            if (i >= aVarArr.length) {
                return null;
            }
            if (aVarArr[i].a.equals(str)) {
                return aVarArr[i];
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Fh0$a */
    public static class a {
        public final String a;
        public final String b;
        public final String c;
        public boolean d;

        public a(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = false;
        }

        public a(String str, String str2, String str3, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = z;
        }
    }
}
