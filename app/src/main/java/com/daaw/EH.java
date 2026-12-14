package com.daaw;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class EH extends LicensesFragment {
    public static EventAction1 H = new EventAction1();
    public static EventAction1 I = new EventAction1();
    public static EventAction1 J = new EventAction1();
    public static String K = "EulaDialog";

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            EH.I.invoke(EH.this);
            dialogInterface.dismiss();
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            EH.H.invoke(EH.this);
            dialogInterface.dismiss();
        }
    }

    public static void i(boolean z) {
        EH eh = new EH();
        Bundle bundle = new Bundle();
        bundle.putBoolean("keyShowCloseButton", false);
        bundle.putInt("licenseResId", RRaw.eula_english);
        bundle.putInt("titleResId", 0);
        bundle.putString("extraUrl", "");
        eh.setArguments(bundle);
        eh.setCancelable(false);
        StatusBarUtils.l(eh, K);
    }

    @Override // com.daaw.LicensesFragment
    public void h(AlertDialog.Builder builder) {
        super.h(builder);
        builder.setNegativeButton(RString2.eula_decline, new a());
        builder.setPositiveButton(RString2.eula_agree, new b());
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        J.invoke(this);
    }
}
