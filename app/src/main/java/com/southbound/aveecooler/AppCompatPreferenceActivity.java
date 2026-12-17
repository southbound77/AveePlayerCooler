package com.southbound.aveecooler;

import android.content.res.Configuration;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;

/** 1.2's com.daaw.AppCompatPreferenceActivity: Android's own settings screen with an AppCompat toolbar. */
@SuppressWarnings("deprecation")
public abstract class AppCompatPreferenceActivity extends PreferenceActivity {
    private AppCompatDelegate delegate;

    private AppCompatDelegate a() {
        if (delegate == null) delegate = AppCompatDelegate.create(this, null);
        return delegate;
    }

    public ActionBar getSupportActionBar() { return a().getSupportActionBar(); }

    public void setSupportActionBar(Toolbar toolbar) { a().setSupportActionBar(toolbar); }

    @Override public void addContentView(View view, ViewGroup.LayoutParams params) { a().addContentView(view, params); }

    @Override public MenuInflater getMenuInflater() { return a().getMenuInflater(); }

    @Override public void invalidateOptionsMenu() { a().invalidateOptionsMenu(); }

    @Override public void onConfigurationChanged(Configuration c) { super.onConfigurationChanged(c); a().onConfigurationChanged(c); }

    @Override protected void onCreate(Bundle state) {
        a().installViewFactory();
        a().onCreate(state);
        super.onCreate(state);
    }

    @Override protected void onDestroy() { super.onDestroy(); a().onDestroy(); }

    @Override protected void onPostCreate(Bundle state) { super.onPostCreate(state); a().onPostCreate(state); }

    @Override protected void onPostResume() { super.onPostResume(); a().onPostResume(); }

    @Override protected void onStop() { super.onStop(); a().onStop(); }

    @Override protected void onTitleChanged(CharSequence title, int color) { super.onTitleChanged(title, color); a().setTitle(title); }

    @Override public void setContentView(int layout) { a().setContentView(layout); }

    @Override public void setContentView(View view) { a().setContentView(view); }

    @Override public void setContentView(View view, ViewGroup.LayoutParams params) { a().setContentView(view, params); }
}
