package com.daaw;

import android.app.Activity;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.daaw.AsyncTaskC2517Vb1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Hf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class VisualizerChooseDialog extends DialogFragment {
    public static EventAction3 J = new EventAction3();
    public static EventFunc1 K = new EventFunc1();
    public static EventAction1 L = new EventAction1();
    public static EventAction1 M = new EventAction1();
    public static EventAction1 N = new EventAction1();
    public static EventAction2 O = new EventAction2();
    public static EventAction2 P = new EventAction2();
    public static EventAction2 Q = new EventAction2();
    public static EventFunc1 R = new EventFunc1();
    public static WeakReference S = new WeakReference(null);
    public C6572me B;
    public GridLayout C;
    public Group D;
    public TextView E;
    public ImageView F;
    public ThemeSearchFilter G = null;
    public List H = null;
    public final View[] I = {null};

    /* JADX INFO: renamed from: com.daaw.Hf1$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VisualizerChooseDialog.O.invoke(VisualizerChooseDialog.this.G, VisualizerChooseDialog.this.H);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Hf1$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VisualizerChooseDialog.M.invoke(VisualizerChooseDialog.this.G);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Hf1$c */
    public class c implements View.OnLongClickListener {
        public c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            VisualizerChooseDialog.N.invoke(VisualizerChooseDialog.this.G);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Hf1$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VisualizerChooseDialog.P.invoke(VisualizerChooseDialog.e(), VisualizerChooseDialog.this.G);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Hf1$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VisualizerChooseDialog.Q.invoke(VisualizerChooseDialog.e(), VisualizerChooseDialog.this.H);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Hf1$f */
    public class f implements View.OnClickListener {
        public final /* synthetic */ List B;

        public f(List list) {
            this.B = list;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (iIntValue < this.B.size()) {
                ThemeSearchFilter themeSearchFilter = (ThemeSearchFilter) this.B.get(iIntValue);
                VisualizerChooseDialog visualizerChooseDialog = VisualizerChooseDialog.this;
                visualizerChooseDialog.h(visualizerChooseDialog.I, view, themeSearchFilter);
                VisualizerChooseDialog.L.invoke(themeSearchFilter);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Hf1$g */
    public class g implements AsyncTaskC2517Vb1.b {
        public final /* synthetic */ List a;

        public g(List list) {
            this.a = list;
        }

        @Override // com.daaw.AsyncTaskC2517Vb1.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List list, boolean z) {
            int iMin = Math.min(this.a.size(), list.size());
            for (int i = 0; i < iMin; i++) {
                ((ImageButton) this.a.get(i)).setImageBitmap((Bitmap) list.get(i));
            }
        }
    }

    public VisualizerChooseDialog() {
        setStyle(2, 0);
        S = new WeakReference(this);
    }

    public static VisualizerChooseDialog d() {
        VisualizerChooseDialog visualizerChooseDialogF = f();
        StatusBarUtils.w(visualizerChooseDialogF, "VisualizerChooseDialog");
        return visualizerChooseDialogF;
    }

    public static VisualizerChooseDialog e() {
        return (VisualizerChooseDialog) S.get();
    }

    public static VisualizerChooseDialog f() {
        VisualizerChooseDialog visualizerChooseDialog = new VisualizerChooseDialog();
        visualizerChooseDialog.setArguments(new Bundle());
        return visualizerChooseDialog;
    }

    public void g() {
        ArrayList arrayList = new ArrayList();
        ObjectPair objectPair = (ObjectPair) K.invoke(arrayList, new ObjectPair(-1, new ArrayList()));
        i(((Integer) objectPair.first).intValue(), (List) objectPair.second, arrayList);
    }

    public final void h(View[] viewArr, View view, ThemeSearchFilter themeSearchFilter) {
        this.G = themeSearchFilter;
        StatusBarUtils.s(viewArr, view);
        if (themeSearchFilter.b) {
            this.D.setEnabled(false);
            this.E.setAlpha(0.5f);
            this.F.setAlpha(0.5f);
        } else {
            this.D.setEnabled(true);
            this.E.setAlpha(1.0f);
            this.F.setAlpha(1.0f);
        }
    }

    public void i(int i, List list, List list2) {
        GridLayout gridLayout;
        Activity activity = getActivity();
        if (activity == null || (gridLayout = this.C) == null) {
            return;
        }
        gridLayout.removeAllViews();
        this.H = list;
        if (list == null) {
            this.H = new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list2.size());
        if (list2.size() > 0) {
            f fVar = new f(list2);
            for (int i2 = 0; i2 < list2.size(); i2++) {
                ThemeSearchFilter themeSearchFilter = (ThemeSearchFilter) list2.get(i2);
                View viewInflate = View.inflate(activity, RLayout.dialog_choose_vizstyle_element, null);
                ImageButton imageButton = (ImageButton) viewInflate.findViewById(RId2.btnElement);
                imageButton.setOnClickListener(fVar);
                imageButton.setTag(Integer.valueOf(i2));
                if (i == themeSearchFilter.a) {
                    h(this.I, imageButton, themeSearchFilter);
                }
                this.C.addView(viewInflate);
                arrayList.add(imageButton);
            }
        }
        ((AsyncTaskC2517Vb1) R.invoke(list2, null)).a(new g(arrayList));
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            J.invoke(this, Integer.valueOf(i), intent);
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, 0);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(RLayout.dialog_choose_vizstyle, viewGroup, false);
        this.C = (GridLayout) viewInflate.findViewById(RId2.gridLayoutElements);
        ((Group) viewInflate.findViewById(RId2.btnDuplicate)).setOnClickListener(new a());
        Group group = (Group) viewInflate.findViewById(RId2.btnRemove);
        this.D = group;
        group.setOnClickListener(new b());
        this.D.setOnLongClickListener(new c());
        this.E = (TextView) viewInflate.findViewById(RId2.btnRemoveTxt);
        this.F = (ImageView) viewInflate.findViewById(RId2.btnRemoveIcon);
        ((Group) viewInflate.findViewById(RId2.btnSaveToFile)).setOnClickListener(new d());
        ((Group) viewInflate.findViewById(RId2.btnLoadFromFile)).setOnClickListener(new e());
        C6572me c6572me = new C6572me(2, viewInflate.findViewById(RId2.adView));
        this.B = c6572me;
        c6572me.d(25);
        getDialog().setCanceledOnTouchOutside(true);
        g();
        return viewInflate;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        NavigationDrawerController.h.n().invoke();
        super.onDismiss(dialogInterface);
    }

    @Override // android.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        NavigationDrawerController.h.t(true);
    }
}
