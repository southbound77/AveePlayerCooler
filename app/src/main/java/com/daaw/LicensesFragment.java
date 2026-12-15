package com.daaw;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.daaw.Hb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class LicensesFragment extends DialogFragment {
    public static EventFunc1 G = new EventFunc1();
    public AsyncTask B;
    public int licenseResId = RRaw.licenses;
    public String extraUrl = "";
    public WebView E;
    public ProgressBar F;

    /* JADX INFO: renamed from: com.daaw.Hb0$a */
    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            super.onLoadResource(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("local:")) {
                String[] strArr = new String[2];
                AbstractC0405Bb1.C(str, "//", strArr);
                int iIntValue = ((Integer) LicensesFragment.G.invoke(strArr[1], 0)).intValue();
                if (iIntValue > 0) {
                    LicensesFragment.this.f(iIntValue);
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* JADX INFO: renamed from: com.daaw.Hb0$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.daaw.Hb0$c */
    public class c extends AsyncTask<Void, Void, String> {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(Void... voidArr) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(LicensesFragment.this.getActivity().getResources().openRawResource(this.a)));
            StringBuilder sb = new StringBuilder();
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append("\n");
                } catch (IOException unused) {
                }
                return sb.toString();
            }
            bufferedReader.close();
            return sb.toString();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            super.onPostExecute(str);
            if (LicensesFragment.this.getActivity() == null || isCancelled()) {
                return;
            }
            LicensesFragment.this.F.setVisibility(4);
            LicensesFragment.this.E.setVisibility(0);
            LicensesFragment.this.E.loadDataWithBaseURL("file:///android_asset/" + LicensesFragment.this.extraUrl, str, "text/html", "utf-8", null);
            LicensesFragment.this.B = null;
        }
    }

    public static void e(FragmentManager fragmentManager, boolean z, int i, int i2, String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("nz.net.speakman.androidlicensespage.LicensesFragment");
        if (fragmentFindFragmentByTag != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
        }
        fragmentTransactionBeginTransaction.addToBackStack(null);
        g(z, i, i2, str).show(fragmentTransactionBeginTransaction, "nz.net.speakman.androidlicensespage.LicensesFragment");
    }

    public static LicensesFragment g(boolean z, int i, int i2, String str) {
        LicensesFragment licensesFragment = new LicensesFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("keyShowCloseButton", z);
        bundle.putInt("licenseResId", i);
        bundle.putInt("titleResId", i2);
        bundle.putString("extraUrl", str);
        licensesFragment.setArguments(bundle);
        return licensesFragment;
    }

    public final void f(int i) {
        this.B = new c(i).execute(new Void[0]);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        f(this.licenseResId);
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        boolean z;
        View viewInflate = LayoutInflater.from(getActivity()).inflate(RLayout.licenses_fragment, (ViewGroup) null);
        WebView webView = (WebView) viewInflate.findViewById(RId2.licensesFragmentWebView);
        this.E = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.F = (ProgressBar) viewInflate.findViewById(RId2.licensesFragmentIndeterminateProgress);
        this.E.setWebViewClient(new a());
        Bundle arguments = getArguments();
        int i = 0;
        if (arguments != null) {
            z = arguments.getBoolean("keyShowCloseButton");
            this.licenseResId = arguments.getInt("licenseResId", RRaw.licenses);
            i = arguments.getInt("titleResId", 0);
            this.extraUrl = arguments.getString("extraUrl", "");
        } else {
            z = false;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        if (i != 0) {
            builder.setTitle(getString(i));
        }
        builder.setView(viewInflate);
        if (z) {
            builder.setNegativeButton(getActivity().getResources().getString(RString2.dialog_close), new b());
        }
        h(builder);
        return builder.create();
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AsyncTask asyncTask = this.B;
        if (asyncTask != null) {
            asyncTask.cancel(true);
        }
    }

    public void h(AlertDialog.Builder builder) {
    }
}
