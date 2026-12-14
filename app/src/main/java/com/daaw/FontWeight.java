package com.daaw;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class FontWeight implements Comparable {
    public static final a C = new a(null);
    public static final FontWeight D;
    public static final FontWeight E;
    public static final FontWeight F;
    public static final FontWeight G;
    public static final FontWeight H;
    public static final FontWeight I;
    public static final FontWeight J;
    public static final FontWeight K;
    public static final FontWeight L;
    public static final FontWeight M;
    public static final FontWeight N;
    public static final FontWeight O;
    public static final FontWeight P;
    public static final FontWeight Q;
    public static final FontWeight R;
    public static final FontWeight S;
    public static final FontWeight T;
    public static final FontWeight U;
    public static final List V;
    public final int B;

    public static final class a {
        public /* synthetic */ a(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public final FontWeight a() {
            return FontWeight.S;
        }

        public final FontWeight b() {
            return FontWeight.O;
        }

        public final FontWeight c() {
            return FontWeight.Q;
        }

        public final FontWeight d() {
            return FontWeight.P;
        }

        public final FontWeight e() {
            return FontWeight.G;
        }

        public final FontWeight f() {
            return FontWeight.H;
        }

        public final FontWeight g() {
            return FontWeight.I;
        }

        public a() {
        }
    }

    static {
        FontWeight so = new FontWeight(100);
        D = so;
        FontWeight so2 = new FontWeight(RCHTTPStatusCodes.SUCCESS);
        E = so2;
        FontWeight so3 = new FontWeight(RCHTTPStatusCodes.UNSUCCESSFUL);
        F = so3;
        FontWeight so4 = new FontWeight(RCHTTPStatusCodes.BAD_REQUEST);
        G = so4;
        FontWeight so5 = new FontWeight(500);
        H = so5;
        FontWeight so6 = new FontWeight(600);
        I = so6;
        FontWeight so7 = new FontWeight(700);
        J = so7;
        FontWeight so8 = new FontWeight(800);
        K = so8;
        FontWeight so9 = new FontWeight(900);
        L = so9;
        M = so;
        N = so2;
        O = so3;
        P = so4;
        Q = so5;
        R = so6;
        S = so7;
        T = so8;
        U = so9;
        V = AbstractC1599Mm.n(so, so2, so3, so4, so5, so6, so7, so8, so9);
    }

    public FontWeight(int i) {
        this.B = i;
        if (1 > i || i >= 1001) {
            throw new IllegalArgumentException(("Font weight can be in range [1, 1000]. Current value: " + i).toString());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FontWeight) && this.B == ((FontWeight) obj).B;
    }

    public int hashCode() {
        return this.B;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int compareTo(FontWeight so) {
        KotlinIntrinsics.g(so, "other");
        return KotlinIntrinsics.h(this.B, so.B);
    }

    public final int o() {
        return this.B;
    }

    public String toString() {
        return "FontWeight(weight=" + this.B + ')';
    }
}
