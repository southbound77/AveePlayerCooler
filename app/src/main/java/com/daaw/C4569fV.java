package com.daaw;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.daaw.EventAction1;
import com.daaw.NW;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.fV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4569fV extends AbstractC8524te {
    public final ImageView[] C;
    public final int D;
    public final List E;

    public C4569fV(Context context, ViewGroup viewGroup) {
        super(StatusBarUtils.p(context).inflate(RLayout.header_queue_item, viewGroup, false));
        ImageView[] imageViewArr = new ImageView[7];
        this.C = imageViewArr;
        this.E = new LinkedList();
        View view = this.a;
        this.D = StatusBarUtils.n(view, RAttr2.containerFG);
        TextView[] textViewArr = {(TextView) view.findViewById(RId2.txt1), (TextView) view.findViewById(RId2.txt2), (TextView) view.findViewById(RId2.txt3), (TextView) view.findViewById(RId2.txt4), (TextView) view.findViewById(RId2.txt5), (TextView) view.findViewById(RId2.txt6), (TextView) view.findViewById(RId2.txt6)};
        imageViewArr[3] = (ImageView) view.findViewById(RId2.btn4);
        imageViewArr[4] = (ImageView) view.findViewById(RId2.btn5);
        imageViewArr[5] = (ImageView) view.findViewById(RId2.btn6);
        imageViewArr[6] = (ImageView) view.findViewById(RId2.btn7);
        AbstractC8524te.R(textViewArr, context);
        View[] viewArr = {view.findViewById(RId2.group1), view.findViewById(RId2.group2), view.findViewById(RId2.group3), view.findViewById(RId2.group4), view.findViewById(RId2.group5), view.findViewById(RId2.group6), view.findViewById(RId2.group7)};
        viewArr[0].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.UU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbstractC8524te.z.invoke(110, view2);
            }
        });
        viewArr[1].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.WU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbstractC8524te.z.invoke(111, view2);
            }
        });
        viewArr[1].setOnLongClickListener(new View.OnLongClickListener() { // from class: com.daaw.XU
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return C4569fV.V(view2);
            }
        });
        viewArr[2].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.YU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbstractC8524te.z.invoke(112, view2);
            }
        });
        viewArr[3].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.ZU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbstractC8524te.z.invoke(113, view2);
            }
        });
        viewArr[4].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.aV
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbstractC8524te.z.invoke(114, view2);
            }
        });
        viewArr[5].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.bV
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbstractC8524te.z.invoke(115, view2);
            }
        });
        viewArr[6].setOnClickListener(new View.OnClickListener() { // from class: com.daaw.cV
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbstractC8524te.z.invoke(125, view2);
            }
        });
    }

    public static /* synthetic */ boolean V(View view) {
        AbstractC8524te.z.invoke(1110, view);
        return true;
    }

    @Override // com.daaw.AbstractC6851ne, com.daaw.AbstractC1464Le
    public void Q(NW nw, int i) {
        super.Q(nw, i);
        this.E.clear();
        nw.w().b(new EventAction1.Listener() { // from class: com.daaw.dV
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                this.a.c0(((Integer) obj).intValue());
            }
        }, this.E);
        nw.w().e(new EventAction1.Listener() { // from class: com.daaw.eV
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                this.a.a0(((Boolean) obj).booleanValue());
            }
        }, this.E);
        nw.w().g(new EventAction1.Listener() { // from class: com.daaw.VU
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                this.a.b0(((Boolean) obj).booleanValue());
            }
        }, this.E);
        boolean zBooleanValue = ((Boolean) AbstractC8524te.v.invoke(Boolean.FALSE)).booleanValue();
        boolean zB = nw.b();
        a0(zBooleanValue);
        b0(zB);
        NW.b bVarW = nw.w();
        if (bVarW != null) {
            c0(bVarW.c());
        }
    }

    public void a0(boolean z) {
        if (!z) {
            this.C[4].setColorFilter(this.D);
        } else {
            ImageView imageView = this.C[4];
            imageView.setColorFilter(StatusBarUtils.n(imageView, RAttr2.containerHighLight));
        }
    }

    public void b0(boolean z) {
        if (!z) {
            this.C[5].setColorFilter(this.D);
        } else {
            ImageView imageView = this.C[5];
            imageView.setColorFilter(StatusBarUtils.n(imageView, RAttr2.containerHighLight));
        }
    }

    public void c0(int i) {
        if (i == 0) {
            this.C[3].setColorFilter(this.D);
        } else {
            ImageView imageView = this.C[3];
            imageView.setColorFilter(StatusBarUtils.n(imageView, RAttr2.containerHighLight));
        }
    }
}
