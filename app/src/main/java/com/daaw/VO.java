package com.daaw;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.daaw.NW;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class VO extends AbstractC6851ne implements NW.a {
    public TextView v;
    public TextView w;
    public String x;

    public VO(Context context, ViewGroup viewGroup) {
        super(StatusBarUtils.p(context).inflate(RLayout.footer_queue_item, viewGroup, false), 1, true);
        this.x = null;
        View view = this.a;
        this.v = (TextView) view.findViewById(RId2.textInfo);
        this.w = (TextView) view.findViewById(RId2.textInfoItems);
    }

    @Override // com.daaw.AbstractC6851ne, com.daaw.AbstractC1464Le
    public void Q(NW nw, int i) {
        super.Q(nw, i);
        this.v.setText("");
        this.w.setText("");
        nw.n(new WeakReference(this));
        R();
    }

    @Override // com.daaw.NW.a
    public void a(String str) {
        this.x = str;
    }

    @Override // com.daaw.NW.a
    public void b(int i, int i2, boolean z, boolean z2) {
        if (z) {
            this.v.setText(RString2.searching);
            this.w.setText(i >= 0 ? this.w.getResources().getQuantityString(RPlurals.showing_x_of_y_items3_item_count, i, Integer.valueOf(i)) : "");
        } else if (i == 0) {
            this.v.setText(RString2.nothing_to_show);
            this.w.setText("");
        } else {
            this.v.setText("");
            this.w.setText(this.w.getResources().getQuantityString(RPlurals.showing_x_of_y_items3_item_count, i, Integer.valueOf(i)));
        }
    }

    private void R() {
    }
}
