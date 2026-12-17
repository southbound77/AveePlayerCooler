package com.daaw;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.daaw.zM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC10130zM0 {
    public static final Pattern a = Pattern.compile("[\\s,]*");
    public static final RectF b = new RectF();
    public static final Matrix c = new Matrix();
    public static final Matrix d = new Matrix();

    public static float a(float f, float f2, float f3, float f4) {
        return ((float) Math.toDegrees(Math.atan2(f, f2) - Math.atan2(f3, f4))) % 360.0f;
    }

    /** 1.2.252 code: jadx could not decompile this; rebuilt by hand from the APK bytecode (com.daaw.zM0.b). */
    public static Path b(String str) {
        int len = str.length();
        C3282at0 p = new C3282at0(str, 0);
        p.i();
        Path path = new Path();
        char cmd = 0;
        float curX = 0.0f, curY = 0.0f, startX = 0.0f, startY = 0.0f, lastX = 0.0f, lastY = 0.0f;
        while (p.d < len) {
            char ch = str.charAt(p.d);
            char saved;
            if (ch == '+' || ch == '-' || (ch >= '0' && ch <= '9')) {
                if (cmd == 'm' || cmd == 'M') {
                    saved = cmd;
                    cmd = (char) (cmd - 1);
                } else if ("lhvcsqta".indexOf(Character.toLowerCase(cmd)) >= 0) {
                    saved = cmd;
                } else {
                    p.a();
                    cmd = ch;
                    saved = cmd;
                }
            } else {
                p.a();
                cmd = ch;
                saved = cmd;
            }
            boolean curve = true;
            switch (cmd) {
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(startX, startY);
                    curX = startX;
                    lastX = curX;
                    curY = startY;
                    lastY = curY;
                    break;
                case 'V':
                case 'v': {
                    float y = p.d();
                    if (cmd == 'v') {
                        path.rLineTo(0.0f, y);
                        curY += y;
                    } else {
                        path.lineTo(curX, y);
                        curY = y;
                    }
                    curve = false;
                    break;
                }
                case 'Q':
                case 'S':
                case 'q':
                case 's': {
                    float x1 = p.d();
                    float y1 = p.d();
                    float x2 = p.d();
                    float y2 = p.d();
                    if (Character.isLowerCase(cmd)) {
                        x1 += curX;
                        x2 += curX;
                        y1 += curY;
                        y2 += curY;
                    }
                    float rx = (curX * 2.0f) - lastX;
                    float ry = (curY * 2.0f) - lastY;
                    path.cubicTo(rx, ry, x1, y1, x2, y2);
                    lastX = x1;
                    lastY = y1;
                    curX = x2;
                    curY = y2;
                    break;
                }
                case 'M':
                case 'm': {
                    float x = p.d();
                    float y = p.d();
                    if (cmd == 'm') {
                        startX += x;
                        startY += y;
                        path.rMoveTo(x, y);
                        curX += x;
                        curY += y;
                    } else {
                        path.moveTo(x, y);
                        curX = x;
                        startX = curX;
                        curY = y;
                        startY = curY;
                    }
                    curve = false;
                    break;
                }
                case 'L':
                case 'T':
                case 'l':
                case 't': {
                    float x = p.d();
                    float y = p.d();
                    if (cmd == 'l') {
                        path.rLineTo(x, y);
                        curX += x;
                        curY += y;
                    } else {
                        path.lineTo(x, y);
                        curX = x;
                        curY = y;
                    }
                    curve = false;
                    break;
                }
                case 'H':
                case 'h': {
                    float x = p.d();
                    if (cmd == 'h') {
                        path.rLineTo(x, 0.0f);
                        curX += x;
                    } else {
                        path.lineTo(x, curY);
                        curX = x;
                    }
                    curve = false;
                    break;
                }
                case 'C':
                case 'c': {
                    float x1 = p.d();
                    float y1 = p.d();
                    float x2 = p.d();
                    float y2 = p.d();
                    float x = p.d();
                    float y = p.d();
                    if (cmd == 'c') {
                        x1 += curX;
                        x2 += curX;
                        x += curX;
                        y1 += curY;
                        y2 += curY;
                        y += curY;
                    }
                    path.cubicTo(x1, y1, x2, y2, x, y);
                    lastX = x2;
                    lastY = y2;
                    curX = x;
                    curY = y;
                    break;
                }
                case 'A':
                case 'a': {
                    float rx = p.d();
                    float ry = p.d();
                    float rot = p.d();
                    int large = p.c();
                    int sweep = p.c();
                    float x = p.d();
                    float y = p.d();
                    if (cmd == 'a') {
                        x += curX;
                        y += curY;
                    }
                    c(path, curX, curY, x, y, rx, ry, rot, large, sweep);
                    curX = x;
                    curY = y;
                    curve = false;
                    break;
                }
                default:
                    p.a();
                    curve = false;
                    break;
            }
            if (!curve) {
                lastX = curX;
                lastY = curY;
            }
            p.i();
            cmd = saved;
        }
        return path;
    }

    public static void c(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, int i2) {
        if (f5 == 0.0f || f6 == 0.0f) {
            path.lineTo(f3, f4);
            return;
        }
        if (f3 == f && f4 == f2) {
            return;
        }
        float fAbs = Math.abs(f5);
        float fAbs2 = Math.abs(f6);
        double d2 = (3.1415927f * f7) / 180.0f;
        float fSin = (float) Math.sin(d2);
        float fCos = (float) Math.cos(d2);
        float f8 = (f - f3) / 2.0f;
        float f9 = (f2 - f4) / 2.0f;
        float f10 = (fCos * f8) + (fSin * f9);
        float f11 = ((-fSin) * f8) + (f9 * fCos);
        float f12 = f10 * f10;
        float f13 = f11 * f11;
        float f14 = fAbs * fAbs;
        float f15 = fAbs2 * fAbs2;
        float f16 = ((f12 / f14) + (f13 / f15)) * 1.001f;
        if (f16 > 1.0f) {
            float fSqrt = (float) Math.sqrt(f16);
            fAbs *= fSqrt;
            fAbs2 *= fSqrt;
            f14 = fAbs * fAbs;
            f15 = fAbs2 * fAbs2;
        }
        float f17 = f14 * f15;
        float f18 = f14 * f13;
        float f19 = f15 * f12;
        float fSqrt2 = ((float) Math.sqrt(((f17 - f18) - f19) / (f18 + f19))) * (i == i2 ? -1 : 1);
        float f20 = ((fSqrt2 * fAbs) * f11) / fAbs2;
        float f21 = (((-fSqrt2) * fAbs2) * f10) / fAbs;
        float f22 = ((fCos * f20) - (fSin * f21)) + ((f + f3) / 2.0f);
        float f23 = (fSin * f20) + (fCos * f21) + ((f2 + f4) / 2.0f);
        float f24 = (f10 - f20) / fAbs;
        float f25 = (f11 - f21) / fAbs2;
        float fA = a(1.0f, 0.0f, f24, f25);
        float fA2 = a(f24, f25, ((-f10) - f20) / fAbs, ((-f11) - f21) / fAbs2);
        if (i2 == 0 && fA2 > 0.0f) {
            fA2 -= 360.0f;
        } else if (i2 != 0 && fA2 < 0.0f) {
            fA2 += 360.0f;
        }
        if (f7 % 360.0f == 0.0f) {
            RectF rectF = b;
            rectF.set(f22 - fAbs, f23 - fAbs2, f22 + fAbs, f23 + fAbs2);
            path.arcTo(rectF, fA, fA2);
            return;
        }
        RectF rectF2 = b;
        rectF2.set(-fAbs, -fAbs2, fAbs, fAbs2);
        Matrix matrix = c;
        matrix.reset();
        matrix.postRotate(f7);
        matrix.postTranslate(f22, f23);
        Matrix matrix2 = d;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.arcTo(rectF2, fA, fA2);
        path.transform(matrix);
    }

    public static Path d(String str) {
        return b(str);
    }
}
