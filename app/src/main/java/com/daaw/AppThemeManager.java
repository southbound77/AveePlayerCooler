package com.daaw;

import android.app.Activity;
import com.daaw.EventAction1;
import com.daaw.avee.MainActivity;
import com.daaw.avee.SettingsActivity;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class AppThemeManager {
    public List a = new LinkedList();

    /* JADX INFO: renamed from: com.daaw.oa$a */
    public class a implements EventAction1.Listener {
        public a() {
        }

        @Override // com.daaw.C10217zg1.a
        public void invoke(Object obj) {
            MainActivity mainActivityE1 = MainActivity.e1();
            if (mainActivityE1 != null) {
                mainActivityE1.recreate();
            }
        }
    }

    public AppThemeManager() {
        SettingsActivity.C.subscribe(new a(), this.a);
    }

    public static int a(Activity activity) {
        switch (AbstractC0405Bb1.w(AppSettings.e().O(activity, "pref_appTheme", "0"))) {
            case 1:
                return RStyle.AppTheme1;
            case 2:
                return RStyle.AppTheme2;
            case 3:
                return RStyle.AppTheme3;
            case 4:
                return RStyle.AppTheme4;
            case 5:
                return RStyle.AppTheme5;
            case 6:
                return RStyle.AppTheme6;
            case 7:
                return RStyle.AppTheme7;
            case 8:
                return RStyle.AppTheme8Monochrome;
            case 9:
                return RStyle.AppTheme9;
            default:
                return RStyle.AppTheme;
        }
    }
}
