package com.southbound.aveecooler;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.preference.DialogPreference;
import android.preference.EditTextPreference;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.preference.PreferenceGroup;
import android.preference.PreferenceScreen;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.ListView;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NavUtils;

import com.daaw.ElementFactory;

import java.io.File;

/**
 * 1.2's com.daaw.avee.SettingsActivity (its preferences.xml, layouts and theme are the real ones). Left out: Disable Ads,
 * and the EULA and Privacy Policy, which are Avee's developer's own. "Vizee extras" at the bottom is ours.
 */
@SuppressWarnings("deprecation")
public class SettingsActivity extends AppCompatPreferenceActivity {

    public static class Page extends PreferenceFragment {

        @Override
        public void onCreate(Bundle state) {
            super.onCreate(state);
            getPreferenceManager().setSharedPreferencesName(Prefs.FILE);
            addPreferencesFromResource(R.xml.preferences);
            g();
        }

        private void g() {
            findPreference("pref_resetToDefault").setOnPreferenceClickListener(p -> {
                AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
                builder.setTitle(R.string.pref_reset_dialog_title);
                builder.setMessage(R.string.pref_reset_dialog_message);
                builder.setPositiveButton(R.string.dialog_ok, (d, i) -> k());
                builder.setNegativeButton(R.string.dialog_cancel, null);
                builder.create().show();
                return true;
            });

            // kept as a number, so not by the preference itself
            ListPreference theme = (ListPreference) findPreference("pref_appTheme");
            theme.setValue(String.valueOf(AveeTheme.Companion.current(getActivity()).getId()));
            theme.setOnPreferenceClickListener(p -> { boldNewThemes(p); return false; });
            theme.setOnPreferenceChangeListener((p, value) -> {
                Prefs.INSTANCE.setInt(getActivity(), "pref_appTheme", Integer.parseInt(value.toString()));
                MainActivity.restart();
                return true;
            });

            findPreference("pref_resetTips").setOnPreferenceClickListener(p -> {
                Prefs.INSTANCE.setBool(getActivity(), Prefs.TIP_REORDER, true);
                return true;
            });
            findPreference("pref_fontsLicenses").setOnPreferenceClickListener(p -> {
                LicensesFragment.e(getFragmentManager(), true, R.raw.licenses_fonts, R.string.pref_fontsLicenses, "");
                return true;
            });
            findPreference("pref_openSourceLicenses").setOnPreferenceClickListener(p -> {
                LicensesFragment.e(getFragmentManager(), true, R.raw.licenses, R.string.pref_openSourceLicenses, "");
                return true;
            });

            EditTextPreference path = (EditTextPreference) findPreference("pref_playlistDefaultPath");
            path.setSummary(path.getText());
            path.setOnPreferenceChangeListener((p, value) -> { p.setSummary(value.toString()); return true; });

            EditTextPreference offset = (EditTextPreference) findPreference(Prefs.VIS_AUDIO_OFFSET);
            offset.setText(String.valueOf(Prefs.INSTANCE.number(getActivity(), Prefs.VIS_AUDIO_OFFSET, 10)));
            offset.setSummary(offset.getText());
            offset.setOnPreferenceChangeListener((p, value) -> {
                p.setSummary(value.toString());
                int ms = 0;
                try { ms = Integer.parseInt(value.toString()); } catch (NumberFormatException ignored) { }
                Prefs.INSTANCE.setInt(getActivity(), Prefs.VIS_AUDIO_OFFSET, ms);
                return true;
            });

            findPreference("cooler_lagReport").setOnPreferenceClickListener(p -> {
                android.content.ClipboardManager cm = (android.content.ClipboardManager) getActivity().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
                cm.setPrimaryClip(android.content.ClipData.newPlainText("lag", LagWatch.INSTANCE.report()));
                android.widget.Toast.makeText(getActivity(), "Copied - paste it to Claude", android.widget.Toast.LENGTH_SHORT).show();
                return true;
            });
            findPreference("pref_clearCache").setOnPreferenceClickListener(p -> {
                Activity a = getActivity();
                LibraryDialogs.toast(a, a.getString(R.string.clearing_cache));
                File cache = a.getCacheDir();
                new Thread(() -> clear(cache)).start();
                return true;
            });

            // Vizee only
            findPreference(Prefs.EXTRAS).setOnPreferenceChangeListener((p, value) -> {
                ElementFactory.extras = (Boolean) value;
                return true;
            });
        }

        private static void clear(File dir) {
            File[] files = dir.listFiles();
            if (files == null) return;
            for (File f : files) {
                if (f.isDirectory()) clear(f);
                f.delete();
            }
        }

        /** C2980Zn0: the first two themes in bold. */
        private void boldNewThemes(Preference preference) {
            new Handler(Looper.getMainLooper()).post(() -> {
                Dialog dialog = ((DialogPreference) preference).getDialog();
                ListView list = dialog instanceof AlertDialog ? ((AlertDialog) dialog).getListView() : null;
                if (list == null || !isAdded()) return;
                String[] names = getResources().getStringArray(R.array.pref_appTheme_entries);
                for (int i = 0; i < list.getChildCount(); i++) {
                    View v = list.getChildAt(i);
                    if (!(v instanceof CheckedTextView)) continue;
                    CharSequence text = ((CheckedTextView) v).getText();
                    if (names[0].contentEquals(text) || names[1].contentEquals(text)) ((CheckedTextView) v).setTypeface(null, 1);
                }
            });
        }

        /** k(): everything on this screen back to how it came. (The queue and the rest of the app's state stay, as in 1.2.) */
        private void k() {
            SharedPreferences.Editor e = Prefs.INSTANCE.of(getActivity()).edit();
            forget(getPreferenceScreen(), e);
            e.commit();
            ElementFactory.extras = false;
            setPreferenceScreen(null);
            addPreferencesFromResource(R.xml.preferences);
            g();
            MainActivity.restart();
        }

        private static void forget(PreferenceGroup group, SharedPreferences.Editor e) {
            for (int i = 0; i < group.getPreferenceCount(); i++) {
                Preference p = group.getPreference(i);
                if (p instanceof PreferenceGroup) forget((PreferenceGroup) p, e);
                else if (p.getKey() != null) e.remove(p.getKey());
            }
        }

        private void l(PreferenceGroup group) {
            if (group == null) return;
            for (int i = 0; i < group.getPreferenceCount(); i++) {
                Preference preference = group.getPreference(i);
                preference.setSingleLineTitle(false);
                if (preference instanceof PreferenceGroup) l((PreferenceGroup) preference);
            }
        }

        @Override
        public void setPreferenceScreen(PreferenceScreen screen) {
            l(screen);
            super.setPreferenceScreen(screen);
        }
    }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.preference_toolbar);
        setSupportActionBar((Toolbar) findViewById(R.id.toolbar));
        ActionBar bar = getSupportActionBar();
        if (bar != null) {
            bar.setTitle(getString(R.string.app_settings_name));
            bar.setDisplayHomeAsUpEnabled(true);
        }
        getFragmentManager().beginTransaction().replace(R.id.content_frame, new Page()).commit();
    }

    @Override
    protected boolean isValidFragment(String name) { return Page.class.getName().equals(name); }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() != android.R.id.home) return super.onOptionsItemSelected(item);
        NavUtils.navigateUpFromSameTask(this);
        return true;
    }
}
