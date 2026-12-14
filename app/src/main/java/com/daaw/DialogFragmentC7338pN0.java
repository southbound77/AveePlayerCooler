package com.daaw;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.daaw.EventAction1;
import com.daaw.C2600Vw0;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.pN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC7338pN0 extends DialogFragment {
    public static EventFunc0 D = new EventFunc0();
    public static EventAction0 E = new EventAction0();
    public static EventAction1 F = new EventAction1();
    public TextView B;
    public List C = new LinkedList();

    /* JADX INFO: renamed from: com.daaw.pN0$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DialogFragmentC7338pN0.E.invoke();
        }
    }

    /* JADX INFO: renamed from: com.daaw.pN0$b */
    public class b implements EventAction1.Listener {
        public b() {
        }

        @Override // com.daaw.C10217zg1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void invoke(C2600Vw0.p pVar) {
            DialogFragmentC7338pN0.this.e(pVar);
        }
    }

    public static DialogFragmentC7338pN0 b() {
        DialogFragmentC7338pN0 dialogFragmentC7338pN0 = new DialogFragmentC7338pN0();
        StatusBarUtils.w(dialogFragmentC7338pN0, "ScanPlaylistFilesDialog");
        return dialogFragmentC7338pN0;
    }

    public static void d(C2600Vw0.p pVar) {
        F.invoke(pVar);
    }

    public boolean c() {
        return this.B != null;
    }

    public final void e(C2600Vw0.p pVar) {
        if (c()) {
            if (pVar.b) {
                this.B.setText(pVar.a);
            } else {
                this.B.setText("..");
                StatusBarUtils.j(this);
            }
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F.subscribe(new b(), this.C);
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = View.inflate(getActivity(), RLayout.dialog_scan_playlists, null);
        builder.setView(viewInflate);
        this.B = (TextView) viewInflate.findViewById(RId2.txtInfo);
        builder.setTitle(RString2.dialog_scan_playlists);
        builder.setNegativeButton(RString2.dialog_cancel, new a());
        C2600Vw0.p pVar = (C2600Vw0.p) D.invoke(null);
        if (pVar != null) {
            e(pVar);
        }
        return builder.create();
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        F.unsubscribeAll(this.C);
        this.C.clear();
        super.onDestroy();
    }
}
