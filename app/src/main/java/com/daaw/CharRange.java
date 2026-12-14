package com.daaw;

/* JADX INFO: renamed from: com.daaw.wk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class CharRange {
    public final char a;
    public final char b;
    public final int c;

    public CharRange(char c, char c2) {
        this.a = c;
        this.b = c2;
        this.c = (c2 - c) + 1;
    }

    public static CharRange b() {
        return new CharRange((char) 1536, (char) 1791);
    }

    public static CharRange c() {
        return new CharRange(' ', '~');
    }

    public static CharRange d() {
        return new CharRange('0', 'Z');
    }

    public static CharRange e() {
        return new CharRange((char) 1024, (char) 1279);
    }

    public static CharRange f() {
        return new CharRange((char) 2304, (char) 2431);
    }

    public static CharRange g() {
        return new CharRange((char) 2688, (char) 2815);
    }

    public static CharRange h() {
        return new CharRange((char) 4352, (char) 4607);
    }

    public static CharRange i() {
        return new CharRange((char) 12352, (char) 12447);
    }

    public static CharRange j() {
        return new CharRange((char) 12448, (char) 12543);
    }

    public static CharRange k() {
        return new CharRange((char) 6016, (char) 6143);
    }

    public static CharRange l() {
        return new CharRange((char) 191, (char) 382);
    }

    public int a() {
        return this.c;
    }

    public char m(int i) {
        if (i >= this.c) {
            i = 0;
        }
        return (char) (this.a + i);
    }

    public int n(char c) {
        char c2 = this.a;
        if (c - c2 < this.c && c - c2 >= 0) {
            return c - c2;
        }
        return 0;
    }
}
