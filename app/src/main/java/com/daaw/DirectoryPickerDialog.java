package com.daaw;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.daaw.bC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DirectoryPickerDialog extends DialogFragment {
    public static EventAction2 F = new EventAction2();
    public ArrayList B = new ArrayList();
    public ArrayAdapter C;
    public EditText D;
    public File E;

    /* JADX INFO: renamed from: com.daaw.bC$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DirectoryPickerDialog.this.k(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
        }
    }

    /* JADX INFO: renamed from: com.daaw.bC$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DirectoryPickerDialog.this.k(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES));
        }
    }

    /* JADX INFO: renamed from: com.daaw.bC$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DirectoryPickerDialog.this.k(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC));
        }
    }

    /* JADX INFO: renamed from: com.daaw.bC$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DirectoryPickerDialog.this.k(new File(AppSettings.e().l()));
        }
    }

    /* JADX INFO: renamed from: com.daaw.bC$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DirectoryPickerDialog.this.k(new File(AppSettings.e().q()));
        }
    }

    /* JADX INFO: renamed from: com.daaw.bC$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String parent = DirectoryPickerDialog.this.E != null ? DirectoryPickerDialog.this.E.getParent() : null;
            if (parent != null) {
                DirectoryPickerDialog.this.l(parent);
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.bC$g */
    public class g implements AdapterView.OnItemClickListener {
        public g() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            if (i >= DirectoryPickerDialog.this.B.size() || !((File) DirectoryPickerDialog.this.B.get(i)).isDirectory()) {
                return;
            }
            DirectoryPickerDialog.this.l(((File) DirectoryPickerDialog.this.B.get(i)).getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: com.daaw.bC$h */
    public class h implements DialogInterface.OnClickListener {
        public final /* synthetic */ String B;

        public h(String str) {
            this.B = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DirectoryPickerDialog directoryPickerDialog = DirectoryPickerDialog.this;
            directoryPickerDialog.j(directoryPickerDialog.D.getText().toString(), this.B);
        }
    }

    /* JADX INFO: renamed from: com.daaw.bC$i */
    public class i implements DialogInterface.OnClickListener {
        public i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DirectoryPickerDialog.this.getDialog().cancel();
        }
    }

    public static DirectoryPickerDialog g(String str, int i2, String str2) {
        DirectoryPickerDialog directoryPickerDialog = new DirectoryPickerDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("arg1", i2);
        bundle.putString("arg2", str2);
        bundle.putString("arg3", str);
        directoryPickerDialog.setArguments(bundle);
        StatusBarUtils.w(directoryPickerDialog, "DirectoryPickerDialog");
        return directoryPickerDialog;
    }

    public static ArrayList h(File[] fileArr, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (fileArr == null) {
            return arrayList;
        }
        for (File file : fileArr) {
            if ((!z || file.isDirectory()) && (z2 || !file.isHidden())) {
                arrayList.add(file);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static String[] i(ArrayList arrayList) {
        String[] strArr = new String[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = ((File) it.next()).getName();
            i2++;
        }
        return strArr;
    }

    public final void j(String str, String str2) {
        F.invoke(str, str2);
    }

    public final void k(File file) {
        String canonicalPath;
        if (file == null) {
            this.E = Environment.getExternalStorageDirectory();
        } else if (!file.isDirectory()) {
            return;
        } else {
            this.E = file;
        }
        ArrayList arrayListH = h(this.E.listFiles(), true, false);
        this.B = arrayListH;
        String[] strArrI = i(arrayListH);
        if (strArrI.length < 1) {
            strArrI = new String[]{getResources().getString(RString2.dialog_dir_empty_placeholder)};
        }
        this.C.clear();
        this.C.addAll(strArrI);
        this.C.notifyDataSetChanged();
        try {
            canonicalPath = this.E.getCanonicalPath();
        } catch (IOException unused) {
            canonicalPath = "";
        }
        if (canonicalPath.length() == 0) {
            canonicalPath = "/";
        }
        this.D.setText(canonicalPath);
    }

    public final void l(String str) {
        k((str == null || str.isEmpty()) ? null : new File(str));
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        int i2 = arguments.getInt("arg1");
        String string = arguments.getString("arg2");
        String string2 = arguments.getString("arg3");
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(i2);
        View viewInflate = View.inflate(getActivity(), RLayout.bgreco_chooser_list, null);
        builder.setView(viewInflate);
        View[] viewArr = {viewInflate.findViewById(RId2.group1), viewInflate.findViewById(RId2.group2), viewInflate.findViewById(RId2.group5), viewInflate.findViewById(RId2.group3), viewInflate.findViewById(RId2.group4)};
        viewArr[4].setVisibility(AppSettings.e().v() ? 0 : 8);
        viewArr[0].setOnClickListener(new a());
        viewArr[1].setOnClickListener(new b());
        viewArr[2].setOnClickListener(new c());
        viewArr[3].setOnClickListener(new d());
        viewArr[4].setOnClickListener(new e());
        this.D = (EditText) viewInflate.findViewById(RId2.txtName);
        ((Button) viewInflate.findViewById(RId2.btnNavigateBack)).setOnClickListener(new f());
        ListView listView = (ListView) viewInflate.findViewById(RId2.list);
        listView.setTextFilterEnabled(true);
        ArrayAdapter arrayAdapter = new ArrayAdapter(getActivity(), RLayout.bgreco_list_item);
        this.C = arrayAdapter;
        listView.setAdapter((ListAdapter) arrayAdapter);
        l(string);
        listView.setOnItemClickListener(new g());
        builder.setPositiveButton(RString2.dialog_choose, new h(string2));
        builder.setNegativeButton(RString2.dialog_cancel, new i());
        return builder.create();
    }
}
