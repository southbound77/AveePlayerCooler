package com.daaw;

/** The two static helpers of 1.2.252's CompositionElement that the editor uses (copied as-is). */
public final class CompositionElement {
    public static int i0(String str) {
        String[] strArr = new String[2];
        AbstractC0405Bb1.B(str, 58, strArr);
        if ("composition".equals(strArr[0])) {
            return AbstractC0405Bb1.x(strArr[1], -1);
        }
        return -1;
    }

    public static String o0(int i) {
        return "composition:" + i;
    }
}
