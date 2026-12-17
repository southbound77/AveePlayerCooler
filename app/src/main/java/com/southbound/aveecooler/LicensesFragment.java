package com.southbound.aveecooler;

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

/** 1.2's com.daaw.LicensesFragment: the two "Third party" pages of Settings. */
@SuppressWarnings("deprecation")
public class LicensesFragment extends DialogFragment {
    public AsyncTask B;
    public int licenseResId = R.raw.licenses;
    public String extraUrl = "";
    public WebView E;
    public ProgressBar F;

    public class a extends WebViewClient {
        public a() {
        }

        @Override
        public void onLoadResource(WebView webView, String str) {
            super.onLoadResource(webView, str);
        }

        @Override
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class c extends AsyncTask<Void, Void, String> {
        public final int a;

        public c(int i) {
            this.a = i;
        }

        @Override
        public String doInBackground(Void... voidArr) {
            StringBuilder sb = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(getActivity().getResources().openRawResource(this.a)))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                    sb.append("\n");
                }
            } catch (IOException unused) {
            }
            return sb.toString();
        }

        @Override
        public void onPostExecute(String str) {
            super.onPostExecute(str);
            if (LicensesFragment.this.getActivity() == null || isCancelled()) {
                return;
            }
            LicensesFragment.this.F.setVisibility(View.INVISIBLE);
            LicensesFragment.this.E.setVisibility(View.VISIBLE);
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

    @Override
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        f(this.licenseResId);
    }

    @Override
    public Dialog onCreateDialog(Bundle bundle) {
        boolean z;
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.licenses_fragment, (ViewGroup) null);
        WebView webView = (WebView) viewInflate.findViewById(R.id.licensesFragmentWebView);
        this.E = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.F = (ProgressBar) viewInflate.findViewById(R.id.licensesFragmentIndeterminateProgress);
        this.E.setWebViewClient(new a());
        Bundle arguments = getArguments();
        int i = 0;
        if (arguments != null) {
            z = arguments.getBoolean("keyShowCloseButton");
            this.licenseResId = arguments.getInt("licenseResId", R.raw.licenses);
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
            builder.setNegativeButton(getActivity().getResources().getString(R.string.dialog_close), new b());
        }
        h(builder);
        return builder.create();
    }

    @Override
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
