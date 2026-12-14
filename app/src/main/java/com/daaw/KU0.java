package com.daaw;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TableRow;
import android.widget.TextView;
import com.daaw.TrackCollection;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class KU0 extends DialogFragment {
    public static EventAction4 B = new EventAction4();

    public static KU0 a(Context context, TrackCollection trackCollection) {
        KU0 ku0C = c(context, trackCollection);
        StatusBarUtils.w(ku0C, "SongDetailsDialog");
        return ku0C;
    }

    public static String b(int i) {
        if (i <= 0) {
            return "";
        }
        return "" + i;
    }

    public static KU0 c(Context context, TrackCollection trackCollection) {
        KU0 ku0 = new KU0();
        ArrayList<String> arrayList = new ArrayList<>();
        TrackCollection.c cVarK = trackCollection.k(context);
        arrayList.add(b(cVarK.l));
        arrayList.add(b(cVarK.m));
        arrayList.add(cVarK.e);
        arrayList.add(cVarK.g);
        arrayList.add(cVarK.f);
        arrayList.add(cVarK.h);
        arrayList.add(b(cVarK.n));
        arrayList.add(cVarK.p);
        if (cVarK.o > 0) {
            arrayList.add("" + (cVarK.o / 1000) + "kbps");
        } else {
            arrayList.add("");
        }
        if (cVarK.j <= 0 || cVarK.k <= 0) {
            arrayList.add("");
        } else {
            arrayList.add("" + cVarK.j + "x" + cVarK.k);
        }
        String strD = cVarK.a.d();
        String strE = cVarK.a.e();
        Bundle bundle = new Bundle();
        bundle.putInt("arg1", cVarK.b ? 1 : 0);
        bundle.putString("argSrc", trackCollection.g());
        bundle.putString("argSrcFile", cVarK.a.b);
        bundle.putStringArrayList("arg2", arrayList);
        bundle.putString("arg3", strD);
        bundle.putString("arg4", strE);
        bundle.putString("arg5", cVarK.a.a.toString());
        bundle.putString("arg6", cVarK.a.b());
        ku0.setArguments(bundle);
        return ku0;
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        arguments.getInt("arg1");
        String string = arguments.getString("argSrc");
        String string2 = arguments.getString("argSrcFile");
        ArrayList<String> stringArrayList = arguments.getStringArrayList("arg2");
        String string3 = arguments.getString("arg3");
        arguments.getString("arg4");
        Uri uri = Uri.parse(arguments.getString("arg5"));
        String string4 = arguments.getString("arg6");
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = View.inflate(getActivity(), RLayout.dialog_song_details, null);
        builder.setView(viewInflate);
        ((TextView) viewInflate.findViewById(RId2.txt0)).setText(string);
        if (string2 == null || string2.length() <= 0) {
            viewInflate.findViewById(RId2.row01).setVisibility(8);
        } else {
            viewInflate.findViewById(RId2.row01).setVisibility(0);
            ((TextView) viewInflate.findViewById(RId2.txt01)).setText(string2);
        }
        TableRow[] tableRowArr = {(TableRow) viewInflate.findViewById(RId2.row1), (TableRow) viewInflate.findViewById(RId2.row2), (TableRow) viewInflate.findViewById(RId2.row3), (TableRow) viewInflate.findViewById(RId2.row4), (TableRow) viewInflate.findViewById(RId2.row5), (TableRow) viewInflate.findViewById(RId2.row6), (TableRow) viewInflate.findViewById(RId2.row7), (TableRow) viewInflate.findViewById(RId2.row8), (TableRow) viewInflate.findViewById(RId2.row9), (TableRow) viewInflate.findViewById(RId2.row10)};
        TextView[] textViewArr = {(TextView) viewInflate.findViewById(RId2.txt1), (TextView) viewInflate.findViewById(RId2.txt2), (TextView) viewInflate.findViewById(RId2.txt3), (TextView) viewInflate.findViewById(RId2.txt4), (TextView) viewInflate.findViewById(RId2.txt5), (TextView) viewInflate.findViewById(RId2.txt6), (TextView) viewInflate.findViewById(RId2.txt7), (TextView) viewInflate.findViewById(RId2.txt8), (TextView) viewInflate.findViewById(RId2.txt9), (TextView) viewInflate.findViewById(RId2.txt10)};
        if (stringArrayList != null) {
            for (int i = 0; i < stringArrayList.size(); i++) {
                if (stringArrayList.get(i) == null || stringArrayList.get(i).isEmpty()) {
                    tableRowArr[i].setVisibility(8);
                } else {
                    tableRowArr[i].setVisibility(0);
                    textViewArr[i].setText(stringArrayList.get(i));
                }
            }
        }
        B.invoke(new G3(uri, string3, string4), (ImageView) viewInflate.findViewById(RId2.imgArtwork), Boolean.FALSE, Boolean.TRUE);
        builder.setNegativeButton(RString2.dialog_close, new a());
        return builder.create();
    }

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }
}
