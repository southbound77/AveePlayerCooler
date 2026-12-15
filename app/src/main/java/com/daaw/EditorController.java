package com.daaw;

import android.app.Fragment;
import android.content.Intent;
import android.net.Uri;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * The editor handlers of 1.2.252's VisualizerController (its listeners F, H, I, J, K, L, M, N and
 * the a0/d read-back), with VisualizerViewCore / AppSettings / MainActivity replaced by
 * {@link EditorHost.Page}. Plus 1.2's C1158If1 (element help, reset, composition rules).
 */
public final class EditorController {
    private static EditorController instance;

    private final List listenerRefs = new ArrayList();
    private final C1158If1 if1 = new C1158If1();
    private int highlighted = -1;
    private WeakReference pickTarget = new WeakReference(null);
    private List pickPath;
    private String pickKey;

    public static void install() {
        if (instance == null) instance = new EditorController();
    }

    /** 1.2: VisualizerController.i(...) -> CustomizeVisDialog.j(id, theme, ElementFactory.getTypeNames()). */
    public static void open(int visId, ThemeData themeData, String[] typeNames) {
        install();
        CustomizeVisDialog.j(Integer.valueOf(visId), themeData, typeNames);
    }

    private EditorController() {
        // X: editor shown (1.2: hide the player UI on the visualizer page)
        CustomizeVisDialog.X.subscribe(new EventAction0.Listener() {
            @Override
            public void invoke() {
                if (EditorHost.page != null) EditorHost.page.onEditorShown(true);
            }
        }, listenerRefs);
        // Y: editor closed (1.2: show the UI again, clear the highlight)
        CustomizeVisDialog.Y.subscribe(new EventAction0.Listener() {
            @Override
            public void invoke() {
                if (EditorHost.page != null) EditorHost.page.onEditorShown(false);
                highlight(-1, false);
            }
        }, listenerRefs);
        // U: element selected -> outline it
        CustomizeVisDialog.U.subscribe(new EventAction3.Listener() {
            @Override
            public void invoke(Object num, Object num2, Object bool) {
                highlight((Integer) num2, (Boolean) bool);
            }
        }, listenerRefs);
        // Q: reset to the template
        CustomizeVisDialog.Q.subscribe(new EventAction2.Listener() {
            @Override
            public void invoke(Object num, Object themeData) {
                if (EditorHost.page != null) EditorHost.page.resetToTemplate((Integer) num, (ThemeData) themeData);
            }
        }, listenerRefs);
        // S: a value changed -> apply to the running visualizer
        CustomizeVisDialog.S.subscribe(new EventAction4.Listener() {
            @Override
            public void b(Object num, Object themeData, Object num2, Object eventAction2) {
                if (EditorHost.page == null) return;
                if (eventAction2 != null) {
                    EditorHost.page.applyAndRead((ThemeData) themeData, new Action1() {
                        @Override
                        public void invoke(Object live) {
                            CustomizeVisDialog d = CustomizeVisDialog.k();
                            if (d != null && live instanceof ThemeData) d.x((ThemeData) live, false, -1);
                        }
                    });
                } else {
                    EditorHost.page.apply((ThemeData) themeData);
                }
            }
        }, listenerRefs);
        // T: save
        CustomizeVisDialog.T.subscribe(new EventAction3.Listener() {
            @Override
            public void invoke(Object num, Object themeData, Object num2) {
                if (EditorHost.page != null) EditorHost.page.save((Integer) num, (ThemeData) themeData);
            }
        }, listenerRefs);
        // V: pick an image for an image setting
        CustomizeVisDialog.V.subscribe(new EventAction5.Listener() {
            @Override
            public void e(Object fragment, Object textView, Object list, Object str, Object str2) {
                Fragment f = (Fragment) fragment;
                if (f.getActivity() == null || f.getActivity().isFinishing()) return;
                pickTarget = new WeakReference(textView);
                pickPath = (List) list;
                pickKey = (String) str;
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("image/*");
                intent.setFlags(1);
                f.startActivityForResult(intent, 44);
            }
        }, listenerRefs);
        // W: activity result for the image picker -> copy into the visualizer's folder as "local:<name>"
        CustomizeVisDialog.W.subscribe(new EventAction3.Listener() {
            @Override
            public void invoke(Object dialog, Object code, Object data) {
                onPicked((CustomizeVisDialog) dialog, (Integer) code, (Intent) data);
            }
        }, listenerRefs);
        // toasts (1.2: AbstractC5075hI.a)
        AbstractC5075hI.a.subscribe(new EventAction1.Listener() {
            @Override
            public void invoke(Object msg) {
                CustomizeVisDialog d = CustomizeVisDialog.k();
                if (d != null && d.getActivity() != null) Toast.makeText(d.getActivity(), String.valueOf(msg), Toast.LENGTH_SHORT).show();
            }
        }, listenerRefs);
    }

    /** 1.2: VisualizerController.Z */
    private void highlight(Integer num, boolean force) {
        int n = num == null ? -1 : num;
        if (force || highlighted != n) {
            highlighted = n;
            if (EditorHost.page != null) EditorHost.page.highlight(n);
        }
    }

    /** 1.2: VisualizerController listener N + K(...) */
    private void onPicked(CustomizeVisDialog dialog, int code, Intent data) {
        if (dialog == null || (code != 43 && code != 44) || data == null) return;
        Uri uri = data.getData();
        if (uri == null) return;
        String name = uri.getLastPathSegment();
        if (name == null) name = "image";
        int colon = name.lastIndexOf(':');
        if (colon >= 0) name = name.substring(colon + 1);
        name = name.replaceAll("[^A-Za-z0-9._-]", "_");
        File dir = EditorHost.workspaceDir();
        File out = new File(dir, name);
        try (InputStream in = dialog.getActivity().getContentResolver().openInputStream(uri);
             java.io.FileOutputStream os = new java.io.FileOutputStream(out)) {
            if (in == null) return;
            byte[] buf = new byte[65536];
            int r;
            while ((r = in.read(buf)) > 0) os.write(buf, 0, r);
        } catch (Exception e) {
            AbstractC0441Bk1.c("Copy to local folder failed");
            return;
        }
        TextView tv = (TextView) pickTarget.get();
        if (pickPath == null || pickKey == null) return;
        try {
            dialog.t(tv, pickPath, pickKey, "local:" + out.getName());
        } catch (Exception e) {
            AbstractC5075hI.a.invoke("Error OnImagePropertyValuePicked " + e.getMessage());
        }
    }
}
