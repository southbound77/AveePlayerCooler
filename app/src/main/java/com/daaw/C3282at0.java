package com.daaw;

/* JADX INFO: renamed from: com.daaw.at0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3282at0 {
    public static final double[] e = new double[128];
    public final char[] a;
    public final int b;
    public char c;
    public int d;

    static {
        for (int i = 0; i < e.length; i++) {
            e[i] = Math.pow(10.0d, i);
        }
    }

    public C3282at0(String str, int i) {
        try {
            char[] charArray = str.toCharArray();
            this.a = charArray;
            this.d = i;
            this.b = charArray.length;
            this.c = charArray[i];
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public static float b(int i, int i2) {
        if (i2 < -125 || i == 0) {
            return 0.0f;
        }
        if (i2 >= 128) {
            return i > 0 ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
        }
        if (i2 == 0) {
            return i;
        }
        if (i >= 67108864) {
            i++;
        }
        double d = i;
        double[] dArr = e;
        return (float) (i2 > 0 ? d * dArr[i2] : d / dArr[-i2]);
    }

    public void a() {
        this.c = f();
    }

    public int c() {
        i();
        int i = this.c - '0';
        this.c = f();
        h();
        return i;
    }

    public float d() {
        i();
        float fE = e();
        h();
        return fE;
    }

    /** 1.2.252 code: jadx could not decompile this; rebuilt by hand from the APK bytecode (com.daaw.at0.e). */
    public float e() {
        boolean pos = true;
        if (this.c == '+' || this.c == '-') {
            pos = this.c == '+';
            this.c = f();
        }
        int digits = 0;   // v5
        int expAdj = 0;   // v11
        int mant = 0;     // v12
        boolean mantRead; // v13
        char ch = this.c;
        if (ch == '.') {
            mantRead = false;
        } else if (ch >= '0' && ch <= '9') {
            if (ch == '0') {
                while (true) {
                    ch = f();
                    this.c = ch;
                    if (ch == '.' || ch == 'E' || ch == 'e') {
                        break;
                    }
                    if (ch == '0') {
                        continue;
                    }
                    if (ch >= '1' && ch <= '9') {
                        break;
                    }
                    return 0.0f;
                }
            }
            if (this.c >= '1' && this.c <= '9') {
                while (true) {
                    if (digits < 9) {
                        digits++;
                        mant = (mant * 10) + (this.c - '0');
                    } else {
                        expAdj++;
                    }
                    this.c = f();
                    if (this.c < '0' || this.c > '9') {
                        break;
                    }
                }
            }
            mantRead = true;
        } else {
            return Float.NaN;
        }
        if (this.c == '.') {
            this.c = f();
            char d = this.c;
            boolean toDigits;
            if (d == '0') {
                if (digits == 0) {
                    while (true) {
                        this.c = f();
                        expAdj--;
                        if (this.c == '0') {
                            continue;
                        }
                        break;
                    }
                    if (this.c >= '1' && this.c <= '9') {
                        toDigits = true;
                    } else {
                        if (!mantRead) {
                            return 0.0f;
                        }
                        toDigits = false;
                    }
                } else {
                    toDigits = true;
                }
            } else if (d >= '1' && d <= '9') {
                toDigits = true;
            } else {
                if (!mantRead) {
                    g(d);
                    return 0.0f;
                }
                toDigits = false;
            }
            if (toDigits) {
                while (true) {
                    if (digits < 9) {
                        digits++;
                        mant = (mant * 10) + (this.c - '0');
                        expAdj--;
                    }
                    this.c = f();
                    if (this.c < '0' || this.c > '9') {
                        break;
                    }
                }
            }
        }
        int exp = 0;
        boolean expPos = true;
        if (this.c == 'E' || this.c == 'e') {
            this.c = f();
            if (this.c == '+' || this.c == '-') {
                expPos = this.c == '+';
                this.c = f();
                if (this.c < '0' || this.c > '9') {
                    g(this.c);
                    return 0.0f;
                }
            } else if (this.c < '0' || this.c > '9') {
                g(this.c);
                return 0.0f;
            }
            while (this.c == '0') {
                this.c = f();
            }
            if (this.c >= '1' && this.c <= '9') {
                int count = 0;
                int acc = 0;
                while (true) {
                    if (count < 3) {
                        count++;
                        acc = (acc * 10) + (this.c - '0');
                    }
                    this.c = f();
                    if (this.c < '0' || this.c > '9') {
                        break;
                    }
                }
                exp = acc;
            }
        }
        if (!expPos) {
            exp = -exp;
        }
        int e10 = exp + expAdj;
        if (!pos) {
            mant = -mant;
        }
        return b(mant, e10);
    }

    public final char f() {
        int i = this.d;
        int i2 = this.b;
        if (i < i2) {
            this.d = i + 1;
        }
        int i3 = this.d;
        if (i3 == i2) {
            return (char) 0;
        }
        return this.a[i3];
    }

    public final void g(char c) {
        throw new RuntimeException("Unexpected char '" + c + "'.");
    }

    public void h() {
        while (true) {
            int i = this.d;
            if (i >= this.b) {
                return;
            }
            char c = this.a[i];
            if (c != '\t' && c != '\n' && c != ' ' && c != ',') {
                return;
            } else {
                a();
            }
        }
    }

    public void i() {
        while (true) {
            int i = this.d;
            if (i >= this.b || !Character.isWhitespace(this.a[i])) {
                return;
            } else {
                a();
            }
        }
    }
}
