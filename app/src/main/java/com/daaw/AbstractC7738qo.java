package com.daaw;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: renamed from: com.daaw.qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7738qo {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static final void a(ComponentActivity componentActivity, AbstractC1300Jp abstractC1300Jp, KFunction2 kFunction2) {
        View childAt = ((ViewGroup) componentActivity.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(abstractC1300Jp);
            composeView.setContent(kFunction2);
            return;
        }
        ComposeView composeView2 = new ComposeView(componentActivity, null, 0, 6, null);
        composeView2.setParentCompositionContext(abstractC1300Jp);
        composeView2.setContent(kFunction2);
        c(componentActivity);
        componentActivity.setContentView(composeView2, a);
    }

    public static /* synthetic */ void b(ComponentActivity componentActivity, AbstractC1300Jp abstractC1300Jp, KFunction2 kFunction2, int i, Object obj) {
        if ((i & 1) != 0) {
            abstractC1300Jp = null;
        }
        a(componentActivity, abstractC1300Jp, kFunction2);
    }

    public static final void c(ComponentActivity componentActivity) {
        View decorView = componentActivity.getWindow().getDecorView();
        if (AbstractC2217Se1.a(decorView) == null) {
            AbstractC2217Se1.b(decorView, componentActivity);
        }
        if (AbstractC2529Ve1.a(decorView) == null) {
            AbstractC2529Ve1.b(decorView, componentActivity);
        }
        if (AbstractC2425Ue1.a(decorView) == null) {
            AbstractC2425Ue1.b(decorView, componentActivity);
        }
    }
}
