package com.daaw;

import android.app.DialogFragment;
import android.app.FragmentManager;
import java.io.File;

/**
 * Vizee glue: the few places where 1.2.252's editor reached into 1.2's app (MainActivity,
 * VisualizerController, VisualizerViewCore, AppSettings) go through here instead.
 * The editor classes themselves are 1.2.252's.
 */
public final class EditorHost {
    /** What the editor needs from the visualizer page. Implemented by VisualizerPage. */
    public interface Page {
        /** 1.2: VisualizerViewCore.n(theme) then i(...) - apply the scene, then read back the live one (with every setting filled in). */
        void applyAndRead(ThemeData theme, Action1 onLive);
        /** 1.2: VisualizerViewCore.n(theme) - apply the edited scene to the running visualizer. */
        void apply(ThemeData theme);
        /** 1.2: AppSettings.W(id, theme, false) - save the edited scene. */
        void save(int visId, ThemeData theme);
        /** 1.2: CustomizeVisDialog.Q - reset the scene to the template it is based on. */
        void resetToTemplate(int visId, ThemeData theme);
        /** 1.2: VisualizerViewCore.p(3, index) - outline the selected element. */
        void highlight(int index);
        /** 1.2: E3.b / AppSettings.a(id) - folder that holds this visualizer's local images. */
        File workspaceDir();
        /** 1.2: MainActivity.getFragmentManager(). */
        FragmentManager fragmentManager();
        /** 1.2: X / Y - hide or show the player UI while the editor is open. */
        void onEditorShown(boolean shown);
    }

    public static Page page;

    private EditorHost() {}

    /** 1.2: com.daaw.avee.a.i() - the app context. */
    public static android.content.Context context() {
        CustomizeVisDialog d = CustomizeVisDialog.k();
        return d != null ? d.getActivity() : null;
    }

    public static File workspaceDir() {
        return page != null ? page.workspaceDir() : new File("/");
    }

    /** 1.2: StatusBarUtils.w(dialog, tag) */
    public static void show(DialogFragment dialogFragment, String tag) {
        if (page == null) return;
        FragmentManager fm = page.fragmentManager();
        if (fm == null) return;
        try {
            dialogFragment.show(fm, tag);
        } catch (Exception ignored) {
        }
    }
}
