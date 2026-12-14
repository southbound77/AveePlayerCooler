package com.daaw;

import android.view.RenderNode;

/* JADX INFO: loaded from: classes.dex */
public final class OH0 {
    public static final OH0 a = new OH0();

    public final void a(RenderNode renderNode) {
        KotlinIntrinsics.g(renderNode, "renderNode");
        renderNode.destroyDisplayListData();
    }
}
