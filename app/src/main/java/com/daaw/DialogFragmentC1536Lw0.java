package com.daaw;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TabHost;
import com.daaw.TrackCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.Lw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC1536Lw0 extends DialogFragment {
    public static EventAction5 J = new EventAction5();
    public static EventAction5 K = new EventAction5();
    public static EventFunc0 L = new EventFunc0();
    public static EventAction2 M = new EventAction2();
    public LinearLayout B;
    public LinearLayout C;
    public boolean D = false;
    public boolean E = false;
    public Action3 F = null;
    public ArrayList G = new ArrayList(0);
    public long[] H = new long[0];
    public ArrayList I = new ArrayList(0);

    /* JADX INFO: renamed from: com.daaw.Lw0$a */
    public class a implements AdapterView.OnItemClickListener {
        public final /* synthetic */ boolean B;
        public final /* synthetic */ CheckBox C;
        public final /* synthetic */ List D;

        public a(boolean z, CheckBox checkBox, List list) {
            this.B = z;
            this.C = checkBox;
            this.D = list;
        }

        public final /* synthetic */ void b(Activity activity, long j, boolean z, long[] jArr, ArrayList arrayList, ArrayList arrayList2) {
            StatusBarUtils.j(DialogFragmentC1536Lw0.this);
            DialogFragmentC1536Lw0.J.invoke(activity, Long.valueOf(j), jArr, arrayList, Boolean.valueOf(z));
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            final boolean z = this.B && this.C.isChecked();
            if (i < 0 || i >= this.D.size()) {
                return;
            }
            final long jLongValue = ((Long) this.D.get(i)).longValue();
            final Activity activity = DialogFragmentC1536Lw0.this.getActivity();
            DialogFragmentC1536Lw0.this.d(new Action3() { // from class: com.daaw.Kw0
                @Override // com.daaw.Action3
                public final void invoke(Object obj, Object obj2, Object obj3) {
                    this.a.b(activity, jLongValue, z, (long[]) obj, (ArrayList) obj2, (ArrayList) obj3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.daaw.Lw0$b */
    public class b implements AdapterView.OnItemClickListener {
        public final /* synthetic */ boolean B;
        public final /* synthetic */ CheckBox C;
        public final /* synthetic */ CheckBox D;
        public final /* synthetic */ C2138Rl0 E;

        public b(boolean z, CheckBox checkBox, CheckBox checkBox2, C2138Rl0 c2138Rl0) {
            this.B = z;
            this.C = checkBox;
            this.D = checkBox2;
            this.E = c2138Rl0;
        }

        public final /* synthetic */ void b(ObjectPair objectPair, boolean z, boolean z2, long[] jArr, ArrayList arrayList, ArrayList arrayList2) {
            StatusBarUtils.j(DialogFragmentC1536Lw0.this);
            DialogFragmentC1536Lw0.K.invoke((String) objectPair.first, (String) objectPair.second, arrayList2, Boolean.valueOf(z), Boolean.valueOf(z2));
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            final boolean z = this.B && this.C.isChecked();
            final boolean zIsChecked = this.D.isChecked();
            if (i < 0 || i >= this.E.size()) {
                return;
            }
            final ObjectPair objectPair = this.E.get(i);
            DialogFragmentC1536Lw0.this.d(new Action3() { // from class: com.daaw.Mw0
                @Override // com.daaw.Action3
                public final void invoke(Object obj, Object obj2, Object obj3) {
                    this.a.b(objectPair, z, zIsChecked, (long[]) obj, (ArrayList) obj2, (ArrayList) obj3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.daaw.Lw0$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DialogFragmentC1536Lw0 dialogFragmentC1536Lw0 = DialogFragmentC1536Lw0.this;
            if (dialogFragmentC1536Lw0.E) {
                dialogFragmentC1536Lw0.d(new Action3() { // from class: com.daaw.Nw0
                    @Override // com.daaw.Action3
                    public final void invoke(Object obj, Object obj2, Object obj3) {
                        DialogFragmentC1536Lw0.M.invoke((long[]) obj, (ArrayList) obj2);
                    }
                });
            } else {
                dialogFragmentC1536Lw0.D = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.daaw.Lw0$d */
    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DialogFragmentC1536Lw0.this.D = true;
        }
    }

    /* JADX INFO: renamed from: com.daaw.Lw0$e */
    public class e implements TrackCollection.d {
        public final /* synthetic */ int[] a;
        public final /* synthetic */ ArrayList b;

        public e(int[] iArr, ArrayList arrayList) {
            this.a = iArr;
            this.b = arrayList;
        }

        @Override // com.daaw.C2078Qw0.d
        public void a(TrackCollection.TrackInfo bVar, Object obj, Object obj2) {
            int[] iArr = this.a;
            int i = iArr[0] + 1;
            iArr[0] = i;
            if (i >= this.b.size()) {
                DialogFragmentC1536Lw0 dialogFragmentC1536Lw0 = DialogFragmentC1536Lw0.this;
                dialogFragmentC1536Lw0.f(dialogFragmentC1536Lw0.G);
            }
        }
    }

    public static DialogFragmentC1536Lw0 c(List list, Boolean bool) {
        DialogFragmentC1536Lw0 dialogFragmentC1536Lw0E = e(list, bool.booleanValue());
        StatusBarUtils.w(dialogFragmentC1536Lw0E, "PlaylistPickerDialog");
        return dialogFragmentC1536Lw0E;
    }

    public static DialogFragmentC1536Lw0 e(List list, boolean z) {
        DialogFragmentC1536Lw0 dialogFragmentC1536Lw0 = new DialogFragmentC1536Lw0();
        ArrayList<String> arrayList = new ArrayList<>(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TrackCollection) it.next()).g());
        }
        Bundle bundle = new Bundle();
        bundle.putInt("arg1", z ? 1 : 0);
        bundle.putStringArrayList("arg2", arrayList);
        dialogFragmentC1536Lw0.setArguments(bundle);
        return dialogFragmentC1536Lw0;
    }

    public final void d(Action3 action3) {
        if (this.E) {
            action3.invoke(this.H, this.I, this.G);
            return;
        }
        this.B.setVisibility(0);
        this.C.setVisibility(8);
        this.F = action3;
    }

    public final void f(ArrayList arrayList) {
        Action3 action3;
        this.H = new long[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            this.H[i] = ((TrackCollection) it.next()).l();
            i++;
        }
        this.B.setVisibility(8);
        this.C.setVisibility(0);
        this.E = true;
        if (this.D || (action3 = this.F) == null) {
            return;
        }
        action3.invoke(this.H, this.I, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(android.widget.ArrayAdapter r3, java.util.Collection r4) {
        /*
            r2 = this;
            if (r4 == 0) goto L9
            int r0 = r4.size()
            r1 = 1
            if (r0 >= r1) goto L1b
        L9:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            android.content.res.Resources r0 = r2.getResources()
            int r1 = com.daaw.JD0.u4
            java.lang.String r0 = r0.getString(r1)
            r4.add(r0)
        L1b:
            r3.clear()
            r3.addAll(r4)
            r3.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.daaw.DialogFragmentC1536Lw0.g(android.widget.ArrayAdapter, java.util.Collection):void");
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Handler handler = new Handler(Looper.getMainLooper());
        Bundle arguments = getArguments();
        boolean z = arguments.getInt("arg1") != 0;
        ArrayList<String> stringArrayList = arguments.getStringArrayList("arg2");
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(RString2.dialog_send_to_playlist_title);
        View viewInflate = View.inflate(getActivity(), RLayout.dialog_choose_playlist, null);
        builder.setView(viewInflate);
        this.B = (LinearLayout) viewInflate.findViewById(RId2.contentLoading);
        this.C = (LinearLayout) viewInflate.findViewById(RId2.content);
        TabHost tabHost = (TabHost) viewInflate.findViewById(RId2.tabHost);
        tabHost.setup();
        TabHost.TabSpec tabSpecNewTabSpec = tabHost.newTabSpec("Tab One");
        tabSpecNewTabSpec.setContent(RId2.tab1);
        tabSpecNewTabSpec.setIndicator(getResources().getString(RString2.section_playlist_system));
        tabHost.addTab(tabSpecNewTabSpec);
        TabHost.TabSpec tabSpecNewTabSpec2 = tabHost.newTabSpec("Tab Two");
        tabSpecNewTabSpec2.setContent(RId2.tab2);
        tabSpecNewTabSpec2.setIndicator(getResources().getString(RString2.section_playlist_standalone));
        tabHost.addTab(tabSpecNewTabSpec2);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(RId2.checkBoxOverwrite);
        CheckBox checkBox2 = (CheckBox) viewInflate.findViewById(RId2.checkBoxRelative);
        checkBox2.setChecked(true);
        if (z) {
            checkBox.setVisibility(0);
            checkBox.setChecked(true);
        } else {
            checkBox.setVisibility(8);
        }
        ListView listView = (ListView) viewInflate.findViewById(RId2.listViewPlaylist1);
        listView.setTextFilterEnabled(true);
        ArrayAdapter arrayAdapter = new ArrayAdapter(getActivity(), RLayout.bgreco_list_item);
        listView.setAdapter((ListAdapter) arrayAdapter);
        ListView listView2 = (ListView) viewInflate.findViewById(RId2.listViewPlaylist2);
        listView2.setTextFilterEnabled(true);
        ArrayAdapter arrayAdapter2 = new ArrayAdapter(getActivity(), RLayout.bgreco_list_item);
        listView2.setAdapter((ListAdapter) arrayAdapter2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        AbstractC1454Lb1.c(getActivity(), arrayList, arrayList2);
        g(arrayAdapter, arrayList2);
        C2138Rl0 c2138Rl0 = (C2138Rl0) L.invoke(new C2138Rl0());
        ArrayList arrayList3 = new ArrayList(c2138Rl0.size());
        Iterator it = c2138Rl0.iterator();
        while (it.hasNext()) {
            arrayList3.add(C1204Ir.Z((String) ((ObjectPair) it.next()).second));
        }
        g(arrayAdapter2, arrayList3);
        listView.setOnItemClickListener(new a(z, checkBox, arrayList));
        listView2.setOnItemClickListener(new b(z, checkBox, checkBox2, c2138Rl0));
        builder.setPositiveButton(RString2.dialog_send_to_playlist_add_to_new, new c());
        builder.setNegativeButton(RString2.dialog_cancel, new d());
        this.G = new ArrayList(stringArrayList.size());
        this.I = new ArrayList(this.G.size());
        int[] iArr = {0};
        Iterator<String> it2 = stringArrayList.iterator();
        while (it2.hasNext()) {
            TrackCollection trackCollection = new TrackCollection(it2.next());
            this.G.add(trackCollection);
            this.I.add(trackCollection.m());
            trackCollection.i(handler, new e(iArr, stringArrayList), null, null);
        }
        return builder.create();
    }
}
