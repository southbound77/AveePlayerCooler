package com.daaw;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class BH {
    public static final BH a = new BH();
    public static final InterfaceC2968Zk0 b = C8428tH.B;
    public static final C6755nH c;
    public static final I80 d;
    public static final I80 e;
    public static final InterfaceC4476fA0 f;
    public static final Set g;

    static {
        String str = String.format(EnumC7592qH.C.c(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        KotlinIntrinsics.f(str, "format(...)");
        C2352Tm0 c2352Tm0O = C2352Tm0.o(str);
        KotlinIntrinsics.f(c2352Tm0O, "special(...)");
        c = new C6755nH(c2352Tm0O);
        d = d(AH.W, new String[0]);
        e = d(AH.T0, new String[0]);
        C8707uH c8707uH = new C8707uH();
        f = c8707uH;
        g = AbstractC9588xQ0.c(c8707uH);
    }

    public static final ErrorScope a(EnumC9551xH enumC9551xH, boolean z, String... strArr) {
        KotlinIntrinsics.g(enumC9551xH, "kind");
        KotlinIntrinsics.g(strArr, "formatParams");
        return z ? new ThrowingScope(enumC9551xH, (String[]) Arrays.copyOf(strArr, strArr.length)) : new ErrorScope(enumC9551xH, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final ErrorScope b(EnumC9551xH enumC9551xH, String... strArr) {
        KotlinIntrinsics.g(enumC9551xH, "kind");
        KotlinIntrinsics.g(strArr, "formatParams");
        return a(enumC9551xH, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final C9830yH d(AH ah, String... strArr) {
        KotlinIntrinsics.g(ah, "kind");
        KotlinIntrinsics.g(strArr, "formatParams");
        return a.g(ah, AbstractC1599Mm.k(), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final boolean m(InterfaceC8612tw interfaceC8612tw) {
        if (interfaceC8612tw == null) {
            return false;
        }
        BH bh = a;
        return bh.n(interfaceC8612tw) || bh.n(interfaceC8612tw.b()) || interfaceC8612tw == b;
    }

    public static final boolean o(I80 i80) {
        if (i80 == null) {
            return false;
        }
        C71 c71N0 = i80.N0();
        return (c71N0 instanceof C10109zH) && ((C10109zH) c71N0).f() == AH.Z;
    }

    public final C9830yH c(AH ah, C71 c71, String... strArr) {
        KotlinIntrinsics.g(ah, "kind");
        KotlinIntrinsics.g(c71, "typeConstructor");
        KotlinIntrinsics.g(strArr, "formatParams");
        return f(ah, AbstractC1599Mm.k(), c71, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final C10109zH e(AH ah, String... strArr) {
        KotlinIntrinsics.g(ah, "kind");
        KotlinIntrinsics.g(strArr, "formatParams");
        return new C10109zH(ah, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final C9830yH f(AH ah, List list, C71 c71, String... strArr) {
        KotlinIntrinsics.g(ah, "kind");
        KotlinIntrinsics.g(list, "arguments");
        KotlinIntrinsics.g(c71, "typeConstructor");
        KotlinIntrinsics.g(strArr, "formatParams");
        return new C9830yH(c71, b(EnumC9551xH.I, c71.toString()), ah, list, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final C9830yH g(AH ah, List list, String... strArr) {
        KotlinIntrinsics.g(ah, "kind");
        KotlinIntrinsics.g(list, "arguments");
        KotlinIntrinsics.g(strArr, "formatParams");
        return f(ah, list, e(ah, (String[]) Arrays.copyOf(strArr, strArr.length)), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final C6755nH h() {
        return c;
    }

    public final InterfaceC2968Zk0 i() {
        return b;
    }

    public final Set j() {
        return g;
    }

    public final I80 k() {
        return e;
    }

    public final I80 l() {
        return d;
    }

    public final boolean n(InterfaceC8612tw interfaceC8612tw) {
        return interfaceC8612tw instanceof C6755nH;
    }

    public final String p(I80 i80) {
        KotlinIntrinsics.g(i80, "type");
        H81.z(i80);
        C71 c71N0 = i80.N0();
        KotlinIntrinsics.e(c71N0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((C10109zH) c71N0).g(0);
    }
}
