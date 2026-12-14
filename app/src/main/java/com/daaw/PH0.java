package com.daaw;

import android.view.RenderNode;

/* JADX INFO: loaded from: classes.dex */
public final class PH0 {
    public static final PH0 a = new PH0();

    public final void a(RenderNode renderNode) {
        KotlinIntrinsics.g(renderNode, "renderNode");
        renderNode.discardDisplayList();
    }
}
