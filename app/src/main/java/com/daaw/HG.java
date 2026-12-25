package com.daaw;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** 1.2.252's list of video encoders for the export dialog. a(int[]) was rebuilt from the APK's bytecode (jadx could not decompile it). */
public final class HG {
    public static final class a {
        public final String a;
        public final String b;
        public final boolean c;

        public a(String str, String str2, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = z;
        }

        public String a() {
            return this.b;
        }

        public String b() {
            return this.a;
        }

        public boolean c() {
            return this.c;
        }
    }

    private HG() {
    }

    /** Every encoder worth offering; preferred[0] becomes the index of the one to start with. */
    public static List<a> a(int[] preferred) {
        ArrayList<a> list = new ArrayList<>();
        int start = 0;
        int count = MediaCodecList.getCodecCount();
        for (int i = 0; i < count; i++) {
            MediaCodecInfo info = MediaCodecList.getCodecInfoAt(i);
            if (!info.isEncoder()) {
                continue;
            }
            String name = info.getName();
            boolean vendor = !name.contains(".google.") && !name.contains(".android.");
            for (String type : info.getSupportedTypes()) {
                boolean avc = type.equals("video/avc");
                if (!avc && !(vendor && (type.equals("video/3gpp") || type.equals("video/hevc") || type.equals("video/mp4v-es")))) {
                    continue;
                }
                boolean high = false;
                if (Build.VERSION.SDK_INT >= 27) {
                    for (MediaCodecInfo.CodecProfileLevel level : info.getCapabilitiesForType(type).profileLevels) {
                        if (level.profile == 0x80000) {
                            high = true;
                            break;
                        }
                    }
                }
                if (name.contains("OMX.google") && avc) {
                    start = list.size();
                }
                list.add(new a(name, type, high));
            }
        }
        preferred[0] = start;
        return list;
    }

    public static ArrayList<String> b() {
        return new ArrayList<>(Arrays.asList("Baseline", "Main"));
    }

    public static String[] c(List<a> list) {
        String[] names = new String[list.size()];
        for (int i = 0; i < names.length; i++) {
            names[i] = list.get(i).b();
        }
        return names;
    }
}
