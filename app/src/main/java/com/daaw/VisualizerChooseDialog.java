package com.daaw;

import com.southbound.aveecooler.R;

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
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * 1.2.252's template chooser. Its events (handled in 1.2 by VisualizerController's listeners e-j and ThemePackageIO)
 * go to {@link Host}; the advert under the buttons is left out.
 */
@SuppressWarnings("deprecation")
public class VisualizerChooseDialog extends DialogFragment {
    public interface Host {
        /** K: the list to fill; returns the one in use. */
        int list(List<ThemeSearchFilter> out);
        /** R: the tiles' pictures, in the list's order; [done] runs on the main thread. */
        void pictures(List<ThemeSearchFilter> of, Action1 done);
        /** L: tapped. */
        void use(ThemeSearchFilter one);
        /** M: Remove tapped. */
        void removeTapped(ThemeSearchFilter one);
        /** N: Remove held. */
        void remove(ThemeSearchFilter one);
        /** O: Duplicate. */
        void duplicate(ThemeSearchFilter one);
        /** P: Save to File. */
        void save(ThemeSearchFilter one);
        /** Q + J: a file was picked. */
        void load(android.net.Uri file);
        void shown();
        void closed();
    }

    public static Host host;

    public static WeakReference S = new WeakReference(null);
    public GridLayout C;
    public Group D;
    public TextView E;
    public ImageView F;
    public ThemeSearchFilter G = null;
    public final View[] I = {null};

    
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override
        public void onClick(View view) {
            host.duplicate(VisualizerChooseDialog.this.G);
        }
    }

    
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override
        public void onClick(View view) {
            host.removeTapped(VisualizerChooseDialog.this.G);
        }
    }

    
    public class c implements View.OnLongClickListener {
        public c() {
        }

        @Override
        public boolean onLongClick(View view) {
            host.remove(VisualizerChooseDialog.this.G);
            return true;
        }
    }

    
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override
        public void onClick(View view) {
            host.save(VisualizerChooseDialog.this.G);
        }
    }

    
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override
        public void onClick(View view) {
            // ThemePackageIO.b
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            startActivityForResult(Intent.createChooser(intent, getResources().getString(R.string.vis_action_loadFromFile_title)), 64);
        }
    }

    
    public class f implements View.OnClickListener {
        public final  List B;

        public f(List list) {
            this.B = list;
        }

        @Override
        public void onClick(View view) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (iIntValue < this.B.size()) {
                ThemeSearchFilter themeSearchFilter = (ThemeSearchFilter) this.B.get(iIntValue);
                VisualizerChooseDialog visualizerChooseDialog = VisualizerChooseDialog.this;
                visualizerChooseDialog.h(visualizerChooseDialog.I, view, themeSearchFilter);
                host.use(themeSearchFilter);
            }
        }
    }

    
    public class g implements Action1 {
        public final  List a;

        public g(List list) {
            this.a = list;
        }

        @Override
        
        public void invoke(Object pictures) {
            List list = (List) pictures;
            int iMin = Math.min(this.a.size(), list.size());
            for (int i = 0; i < iMin; i++) {
                if (list.get(i) != null) ((ImageButton) this.a.get(i)).setImageBitmap((Bitmap) list.get(i));
            }
        }
    }

    public VisualizerChooseDialog() {
        setStyle(2, 0);
        S = new WeakReference(this);
    }

    public static VisualizerChooseDialog d() {
        VisualizerChooseDialog visualizerChooseDialogF = f();
        EditorHost.show(visualizerChooseDialogF, "VisualizerChooseDialog");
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
        if (host == null) {
            return;
        }
        i(host.list(arrayList), arrayList);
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

    public void i(int i, List list2) {
        GridLayout gridLayout;
        Activity activity = getActivity();
        if (activity == null || (gridLayout = this.C) == null) {
            return;
        }
        gridLayout.removeAllViews();
        ArrayList arrayList = new ArrayList(list2.size());
        if (list2.size() > 0) {
            f fVar = new f(list2);
            for (int i2 = 0; i2 < list2.size(); i2++) {
                ThemeSearchFilter themeSearchFilter = (ThemeSearchFilter) list2.get(i2);
                View viewInflate = View.inflate(activity, R.layout.dialog_choose_vizstyle_element, null);
                ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.btnElement);
                imageButton.setOnClickListener(fVar);
                imageButton.setTag(Integer.valueOf(i2));
                if (i == themeSearchFilter.a) {
                    h(this.I, imageButton, themeSearchFilter);
                }
                this.C.addView(viewInflate);
                arrayList.add(imageButton);
            }
        }
        host.pictures(list2, new g(arrayList));
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 64 && intent != null && intent.getData() != null && host != null) host.load(intent.getData());
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, 0);
    }

    @Override
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_choose_vizstyle, viewGroup, false);
        this.C = (GridLayout) viewInflate.findViewById(R.id.gridLayoutElements);
        ((Group) viewInflate.findViewById(R.id.btnDuplicate)).setOnClickListener(new a());
        Group group = (Group) viewInflate.findViewById(R.id.btnRemove);
        this.D = group;
        group.setOnClickListener(new b());
        this.D.setOnLongClickListener(new c());
        this.E = (TextView) viewInflate.findViewById(R.id.btnRemoveTxt);
        this.F = (ImageView) viewInflate.findViewById(R.id.btnRemoveIcon);
        ((Group) viewInflate.findViewById(R.id.btnSaveToFile)).setOnClickListener(new d());
        ((Group) viewInflate.findViewById(R.id.btnLoadFromFile)).setOnClickListener(new e());
        getDialog().setCanceledOnTouchOutside(true);
        g();
        return viewInflate;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void onDismiss(DialogInterface dialogInterface) {
        if (host != null) host.closed();
        super.onDismiss(dialogInterface);
    }

    @Override
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (host != null) host.shown();
    }
}
