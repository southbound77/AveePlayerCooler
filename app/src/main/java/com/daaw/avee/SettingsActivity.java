package com.daaw.avee;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.preference.CheckBoxPreference;
import android.preference.EditTextPreference;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.preference.PreferenceGroup;
import android.preference.PreferenceManager;
import android.preference.PreferenceScreen;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import com.daaw.AbstractC0405Bb1;
import com.daaw.RId2;
import com.daaw.AbstractC5339iE0;
import com.daaw.NavUtils;
import com.daaw.ActionBarCompat;
import com.daaw.RLayout;
import com.daaw.AppCompatPreferenceActivity;
import com.daaw.EventFunc0;
import com.daaw.EventAction1;
import com.daaw.C2980Zn0;
import com.daaw.EventAction0;
import com.daaw.LicensesFragment;
import com.daaw.RRaw;
import com.daaw.IL;
import com.daaw.RString2;
import com.daaw.AppSettings;
import com.daaw.PremiumManager;
import com.daaw.avee.SettingsActivity;

/* JADX INFO: loaded from: classes.dex */
public class SettingsActivity extends AppCompatPreferenceActivity {
    public static EventAction1 C = new EventAction1();
    public static EventAction1 D = new EventAction1();
    public static EventAction1 E = new EventAction1();
    public static EventAction0 F = new EventAction0();
    public static EventAction0 G = new EventAction0();

    public static class a extends PreferenceFragment {

        /* JADX INFO: renamed from: com.daaw.avee.SettingsActivity$a$a, reason: collision with other inner class name */
        public class C0149a implements Preference.OnPreferenceClickListener {

            /* JADX INFO: renamed from: com.daaw.avee.SettingsActivity$a$a$a, reason: collision with other inner class name */
            public class DialogInterfaceOnClickListenerC0150a implements DialogInterface.OnClickListener {
                public DialogInterfaceOnClickListenerC0150a() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    a aVar = a.this;
                    aVar.k(aVar.getActivity().getApplicationContext());
                }
            }

            public C0149a() {
            }

            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference preference) {
                AlertDialog.Builder builder = new AlertDialog.Builder(a.this.getActivity());
                builder.setTitle(RString2.pref_reset_dialog_title);
                builder.setMessage(RString2.pref_reset_dialog_message);
                builder.setPositiveButton(RString2.dialog_ok, new DialogInterfaceOnClickListenerC0150a());
                builder.setNegativeButton(RString2.dialog_cancel, (DialogInterface.OnClickListener) null);
                builder.create().show();
                return true;
            }
        }

        public class b implements Preference.OnPreferenceChangeListener {
            public b() {
            }

            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                SettingsActivity.C.invoke(obj);
                return true;
            }
        }

        public class c implements Preference.OnPreferenceClickListener {
            public c() {
            }

            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference preference) {
                AppSettings.e().S();
                return true;
            }
        }

        public class d implements Preference.OnPreferenceClickListener {
            public d() {
            }

            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference preference) {
                LicensesFragment.e(a.this.getFragmentManager(), true, RRaw.licenses_fonts, RString2.pref_fontsLicenses, "");
                return true;
            }
        }

        public class e implements Preference.OnPreferenceClickListener {
            public e() {
            }

            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference preference) {
                LicensesFragment.e(a.this.getFragmentManager(), true, RRaw.licenses, RString2.pref_openSourceLicenses, "");
                return true;
            }
        }

        public class f implements Preference.OnPreferenceChangeListener {
            public f() {
            }

            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                preference.setSummary(obj.toString());
                return true;
            }
        }

        public class g implements Preference.OnPreferenceChangeListener {
            public g() {
            }

            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                preference.setSummary(obj.toString());
                SettingsActivity.E.invoke(Integer.valueOf(AbstractC0405Bb1.x(obj.toString(), 0)));
                return true;
            }
        }

        public static /* synthetic */ boolean c(Preference preference) {
            SettingsActivity.G.invoke();
            return true;
        }

        public static /* synthetic */ boolean e(Preference preference, Object obj) {
            SettingsActivity.D.invoke((Boolean) obj);
            return true;
        }

        public static /* synthetic */ boolean f(Preference preference) {
            SettingsActivity.F.invoke();
            return true;
        }

        public final void g() {
            findPreference("pref_resetToDefault").setOnPreferenceClickListener(new C0149a());
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) findPreference("pref_disableHeaderAds");
            EventFunc0 eventFunc0 = PremiumManager.m;
            Boolean bool = Boolean.FALSE;
            checkBoxPreference.setEnabled(((Boolean) eventFunc0.invoke(bool)).booleanValue());
            if (!((Boolean) PremiumManager.m.invoke(bool)).booleanValue()) {
                checkBoxPreference.setWidgetLayoutResource(RLayout.my_preference_widget_prcheckbox);
            }
            checkBoxPreference.setChecked(AppSettings.e().K(getActivity(), "pref_disableHeaderAds", false));
            checkBoxPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.daaw.EQ0
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return this.a.h(preference, obj);
                }
            });
            CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) findPreference("pref_alwaysHideAppLogo");
            checkBoxPreference2.setEnabled(((Boolean) PremiumManager.m.invoke(bool)).booleanValue());
            if (!((Boolean) PremiumManager.m.invoke(bool)).booleanValue()) {
                checkBoxPreference2.setWidgetLayoutResource(RLayout.my_preference_widget_prcheckbox);
            }
            checkBoxPreference2.setChecked(AppSettings.e().K(getActivity(), "pref_alwaysHideAppLogo", false));
            checkBoxPreference2.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.daaw.FQ0
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return this.a.i(preference, obj);
                }
            });
            Preference preferenceFindPreference = findPreference("pref_appTheme");
            preferenceFindPreference.setOnPreferenceClickListener(new C2980Zn0(getActivity()));
            preferenceFindPreference.setOnPreferenceChangeListener(new b());
            findPreference("pref_resetTips").setOnPreferenceClickListener(new c());
            findPreference("pref_fontsLicenses").setOnPreferenceClickListener(new d());
            findPreference("pref_openSourceLicenses").setOnPreferenceClickListener(new e());
            EditTextPreference editTextPreference = (EditTextPreference) findPreference("pref_playlistDefaultPath");
            editTextPreference.setSummary(editTextPreference.getText());
            editTextPreference.setOnPreferenceChangeListener(new f());
            EditTextPreference editTextPreference2 = (EditTextPreference) findPreference("pref_audioVisOffset");
            editTextPreference2.setSummary(editTextPreference2.getText());
            editTextPreference2.setOnPreferenceChangeListener(new g());
            ((CheckBoxPreference) findPreference("pref_highQualityBlur")).setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.daaw.GQ0
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return SettingsActivity.a.e(preference, obj);
                }
            });
            findPreference("pref_clearCache").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.daaw.HQ0
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return SettingsActivity.a.f(preference);
                }
            });
            findPreference("pref_eula").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.daaw.IQ0
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return SettingsActivity.a.c(preference);
                }
            });
            findPreference("pref_privacyPolicy").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.daaw.JQ0
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return this.a.j(preference);
                }
            });
        }

        public final /* synthetic */ boolean h(Preference preference, Object obj) {
            if (!(obj instanceof Boolean)) {
                return true;
            }
            AppSettings.e().Q(getActivity(), "pref_disableHeaderAds", ((Boolean) obj).booleanValue());
            return true;
        }

        public final /* synthetic */ boolean i(Preference preference, Object obj) {
            if (!(obj instanceof Boolean)) {
                return true;
            }
            AppSettings.e().Q(getActivity(), "pref_alwaysHideAppLogo", ((Boolean) obj).booleanValue());
            return true;
        }

        public final /* synthetic */ boolean j(Preference preference) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.aveeplayer.com/policy.html")));
            return true;
        }

        public void k(Context context) {
            PreferenceManager.getDefaultSharedPreferences(context).edit().clear().commit();
            PreferenceManager.setDefaultValues(context, AbstractC5339iE0.a, true);
            setPreferenceScreen(null);
            addPreferencesFromResource(AbstractC5339iE0.a);
            g();
        }

        public final void l(PreferenceGroup preferenceGroup) {
            if (preferenceGroup == null) {
                return;
            }
            for (int i = 0; i < preferenceGroup.getPreferenceCount(); i++) {
                Preference preference = preferenceGroup.getPreference(i);
                preference.setSingleLineTitle(false);
                if (preference instanceof PreferenceGroup) {
                    l((PreferenceGroup) preference);
                }
            }
        }

        @Override // android.preference.PreferenceFragment, android.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            AppSettings.e().T(getActivity());
            addPreferencesFromResource(AbstractC5339iE0.a);
            g();
        }

        @Override // android.preference.PreferenceFragment
        public void setPreferenceScreen(PreferenceScreen preferenceScreen) {
            if (Build.VERSION.SDK_INT >= 26) {
                l(preferenceScreen);
            }
            super.setPreferenceScreen(preferenceScreen);
        }
    }

    public void d() {
        ActionBarCompat actionBarCompatB = b();
        if (actionBarCompatB != null) {
            actionBarCompatB.x(getString(RString2.app_settings_name));
            actionBarCompatB.s(true);
        }
    }

    @Override // com.daaw.AppCompatPreferenceActivity, android.preference.PreferenceActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IL.a().c("SettingsActivity onCreate");
        setContentView(RLayout.preference_toolbar);
        c((Toolbar) findViewById(RId2.toolbar));
        d();
        getFragmentManager().beginTransaction().replace(RId2.content_frame, new a()).commit();
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        NavUtils.e(this);
        return true;
    }
}
