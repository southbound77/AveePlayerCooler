package com.daaw;

import android.view.ViewGroup;

/* JADX INFO: renamed from: com.daaw.rN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7895rN0 {
    public static AbstractC7895rN0 a(ViewGroup viewGroup) {
        AbstractC6314li0.a(viewGroup.getTag(RId.transition_current_scene));
        return null;
    }

    public static void b(ViewGroup viewGroup, AbstractC7895rN0 abstractC7895rN0) {
        viewGroup.setTag(RId.transition_current_scene, abstractC7895rN0);
    }
}
