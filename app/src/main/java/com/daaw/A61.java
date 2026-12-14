package com.daaw;

import android.text.style.TtsSpan;

/* JADX INFO: loaded from: classes.dex */
public abstract class A61 {
    public static final TtsSpan a(AbstractC10063z61 abstractC10063z61) {
        KotlinIntrinsics.g(abstractC10063z61, "<this>");
        if (abstractC10063z61 instanceof VerbatimTtsAnnotation) {
            return b((VerbatimTtsAnnotation) abstractC10063z61);
        }
        throw new C6902no0();
    }

    public static final TtsSpan b(VerbatimTtsAnnotation verbatimTtsAnnotation) {
        KotlinIntrinsics.g(verbatimTtsAnnotation, "<this>");
        TtsSpan ttsSpanBuild = new TtsSpan.VerbatimBuilder(verbatimTtsAnnotation.a()).build();
        KotlinIntrinsics.f(ttsSpanBuild, "builder.build()");
        return ttsSpanBuild;
    }
}
