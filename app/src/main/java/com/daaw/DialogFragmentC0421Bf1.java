package com.daaw;

import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.southbound.aveecooler.R;

/** 1.2.252's export progress ring (com.daaw.Bf1), without the ads next to it. */
public class DialogFragmentC0421Bf1 extends DialogFragment {
    public ProgressBar B;
    public TextView C;
    public TextView D;

    public static DialogFragmentC0421Bf1 g() {
        return new DialogFragmentC0421Bf1();
    }

    /** StatusBarUtils.m / n */
    static int color(Context context, int attr) {
        TypedArray a = context.getTheme().obtainStyledAttributes(new int[]{attr});
        int color = a.getColor(0, -1);
        a.recycle();
        return color;
    }

    public final void d() {
        VisualizerVideoExporter.get().j0(false, new C7378pX0(), false);
    }

    public void h(VisExportDialog.f fVar) {
        TextView textView = this.D;
        if (textView == null) {
            return;
        }
        if (fVar.b) {
            textView.setVisibility(View.VISIBLE);
            textView.setText(R.string.vis_export_status_loading);
            if (!TextUtils.isEmpty(this.C.getText())) {
                return;
            }
        } else {
            textView.setVisibility(View.GONE);
        }
        this.B.getProgressDrawable().setColorFilter(color(getActivity(), android.R.attr.colorAccent), PorterDuff.Mode.SRC_IN);
        this.B.setMax(fVar.d);
        this.B.setProgress(fVar.c);
        float percent = (float) fVar.c / fVar.d * 100.0f;
        this.C.setText(getResources().getQuantityString(R.plurals.vis_progress_x, (int) percent, percent));
    }

    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        final Activity activity = getActivity();
        Dialog dialog = new Dialog(activity) {
            @Override
            public void onBackPressed() {
                DialogFragmentC0421Bf1.this.d();
            }
        };
        dialog.requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);
        dialog.setCanceledOnTouchOutside(false);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        return dialog;
    }

    @Override
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.dialog_export_vis_progress, viewGroup, false);
    }

    @Override
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.B != null) {
            this.B.setProgress(0);
            this.C.setText("");
        }
        super.onDismiss(dialogInterface);
    }

    @Override
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(R.id.progressBarRenderGroup).setBackgroundTintList(ColorStateList.valueOf(color(getActivity(), R.attr.dialogBackground)));
        this.D = view.findViewById(R.id.txtRender);
        this.B = view.findViewById(R.id.progressBarRender);
        this.C = view.findViewById(R.id.txtRenderValue);
        ImageButton stop = view.findViewById(R.id.btnStopExport);
        stop.setColorFilter(color(getActivity(), android.R.attr.colorAccent));
        stop.setOnClickListener(v -> d());
    }
}
