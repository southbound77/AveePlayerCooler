package com.daaw;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.yM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9851yM0 {

    /* JADX INFO: renamed from: com.daaw.yM0$a */
    public interface a {
        void a(float f, float f2);

        void b(float f, float f2, float f3, float f4, float f5, float f6);

        void c(float f, float f2);

        void close();

        void d(float f, float f2);

        void e(float f, float f2);
    }

    /** 1.2.252 code: jadx could not decompile this; rebuilt by hand from the APK bytecode (com.daaw.yM0.a). */
    public static a a(String str, a out) {
        int len = str.length();
        C3282at0 p = new C3282at0(str, 0);
        p.i();
        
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
                    out.close();
                    out.a(startX, startY);
                    curX = startX;
                    lastX = curX;
                    curY = startY;
                    lastY = curY;
                    break;
                case 'V':
                case 'v': {
                    float y = p.d();
                    if (cmd == 'v') {
                        out.e(0.0f, y);
                        curY += y;
                    } else {
                        out.c(curX, y);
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
                    out.b(rx, ry, x1, y1, x2, y2);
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
                        out.d(x, y);
                        curX += x;
                        curY += y;
                    } else {
                        out.a(x, y);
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
                        out.e(x, y);
                        curX += x;
                        curY += y;
                    } else {
                        out.c(x, y);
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
                        out.e(x, 0.0f);
                        curX += x;
                    } else {
                        out.c(x, curY);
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
                    out.b(x1, y1, x2, y2, x, y);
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
                    b(out, curX, curY, x, y, rx, ry, rot, large, sweep);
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
        return out;
    }

    public static List c(String str) {
        b bVar = new b();
        a(str, bVar);
        return bVar.f();
    }

    /* JADX INFO: renamed from: com.daaw.yM0$b */
    public static class b implements a {
        public List a = new ArrayList();
        public List b = new ArrayList();
        public boolean c = false;
        public float d = 0.0f;
        public float e = 0.0f;

        @Override // com.daaw.AbstractC9851yM0.a
        public void a(float f, float f2) {
            this.d = f;
            this.e = f2;
            this.c = true;
        }

        @Override // com.daaw.AbstractC9851yM0.a
        public void c(float f, float f2) {
            if (!this.c) {
                this.d = 0.0f;
                this.e = 0.0f;
                this.c = true;
            }
            this.b.add(new C1769Oc1(this.d, this.e, f, f2));
            this.d = f;
            this.e = f2;
        }

        @Override // com.daaw.AbstractC9851yM0.a
        public void close() {
            if (this.b.size() > 0) {
                this.a.add(new MO0(this.b));
            }
            this.b.clear();
            this.c = false;
        }

        @Override // com.daaw.AbstractC9851yM0.a
        public void d(float f, float f2) {
            this.d += f;
            this.e += f2;
            this.c = true;
        }

        @Override // com.daaw.AbstractC9851yM0.a
        public void e(float f, float f2) {
            if (!this.c) {
                this.d = 0.0f;
                this.e = 0.0f;
                this.c = true;
            }
            List list = this.b;
            float f3 = this.d;
            float f4 = this.e;
            list.add(new C1769Oc1(f3, f4, f3 + f, f4 + f2));
            this.d += f;
            this.e += f2;
        }

        public List f() {
            return this.a;
        }

        @Override // com.daaw.AbstractC9851yM0.a
        public void b(float f, float f2, float f3, float f4, float f5, float f6) {
        }
    }

    public static void b(a aVar, float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, int i2) {
    }
}
