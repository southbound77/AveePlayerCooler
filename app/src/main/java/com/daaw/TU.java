package com.daaw;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class TU extends AbstractC8524te {
    public final View[] C;

    public TU(Context context, ViewGroup viewGroup) {
        super(StatusBarUtils.p(context).inflate(RLayout.header_playlists_item, viewGroup, false));
        this.C = new View[]{view.findViewById(RId2.group1), view.findViewById(RId2.group2), view.findViewById(RId2.group7)};
        View view = this.a;
        AbstractC8524te.R(new TextView[]{(TextView) view.findViewById(RId2.txt1), (TextView) view.findViewById(RId2.txt2), (TextView) view.findViewById(RId2.txt7)}, context);
    }

    @Override // com.daaw.AbstractC6851ne, com.daaw.AbstractC1464Le
    public void Q(NW nw, int i) {
        super.Q(nw, i);
        this.C[0].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.QU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC8524te.B.invoke(null, null);
            }
        });
        this.C[1].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.RU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC8524te.A.invoke();
            }
        });
        this.C[2].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.SU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC8524te.z.invoke(125, view);
            }
        });
    }
}
