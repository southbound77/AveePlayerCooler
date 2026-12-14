package com.daaw;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class LU extends AbstractC8524te {
    public final View[] C;

    public LU(Context context, ViewGroup viewGroup) {
        super(StatusBarUtils.p(context).inflate(RLayout.header_folder_item, viewGroup, false));
        this.C = new View[]{view.findViewById(RId2.group1), view.findViewById(RId2.group7)};
        View view = this.a;
        AbstractC8524te.R(new TextView[]{(TextView) view.findViewById(RId2.txt1), (TextView) view.findViewById(RId2.txt7)}, context);
    }

    @Override // com.daaw.AbstractC6851ne, com.daaw.AbstractC1464Le
    public void Q(NW nw, int i) {
        super.Q(nw, i);
        this.C[0].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.JU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC8524te.z.invoke(120, view);
            }
        });
        this.C[1].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.KU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC8524te.z.invoke(125, view);
            }
        });
    }
}
