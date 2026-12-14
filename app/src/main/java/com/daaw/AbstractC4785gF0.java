package com.daaw;

import com.daaw.AbstractC8869ur0;

/* JADX INFO: renamed from: com.daaw.gF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4785gF0 {
    public static final InterfaceC5391iR0 a = new RectangleShape();

    /* JADX INFO: renamed from: com.daaw.gF0$a */
    public static final class RectangleShape implements InterfaceC5391iR0 {
        @Override // com.daaw.InterfaceC5391iR0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC8869ur0.a a(long j, EnumC7560q90 enumC7560q90, InterfaceC4988gz interfaceC4988gz) {
            KotlinIntrinsics.g(enumC7560q90, "layoutDirection");
            KotlinIntrinsics.g(interfaceC4988gz, "density");
            return new AbstractC8869ur0.a(BT0.c(j));
        }

        public String toString() {
            return "RectangleShape";
        }
    }

    public static final InterfaceC5391iR0 a() {
        return a;
    }
}
