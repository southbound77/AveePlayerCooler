package com.southbound.aveecooler;

import android.content.Context;
import android.preference.ListPreference;
import android.util.AttributeSet;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

/** 1.2's com.daaw.avee.Common.ListPreferenceLanguage. */
@SuppressWarnings("deprecation")
public class ListPreferenceLanguage extends ListPreference {
    public ListPreferenceLanguage(Context context, AttributeSet attrs) { super(context, attrs); }

    public ListPreferenceLanguage(Context context) { super(context); }

    public static void a(String str) {
        if (str.equals("en") && AppCompatDelegate.getApplicationLocales().isEmpty()) return;
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(str));
    }

    @Override
    public void setValue(String str) {
        super.setValue(str);
        a(str);
    }
}
