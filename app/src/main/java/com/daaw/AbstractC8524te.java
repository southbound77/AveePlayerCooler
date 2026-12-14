package com.daaw;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: renamed from: com.daaw.te, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8524te extends AbstractC6851ne {
    public static EventFunc0 v = new EventFunc0();
    public static EventAction1 w = new EventAction1();
    public static EventAction1 x = new EventAction1();
    public static EventAction1 y = new EventAction1();
    public static EventAction2 z = new EventAction2();
    public static EventAction0 A = new EventAction0();
    public static EventAction2 B = new EventAction2();

    public AbstractC8524te(View view, boolean z2) {
        super(view, 0, z2);
    }

    public static void R(TextView[] textViewArr, Context context) {
        boolean zL = AppSettings.L(AppSettings.e().p(context), "pref_toolButtonsShowTexts", true);
        for (TextView textView : textViewArr) {
            if (textView != null) {
                textView.setVisibility(zL ? 0 : 8);
            }
        }
    }

    public AbstractC8524te(View view) {
        super(view, 0, true);
    }
}
