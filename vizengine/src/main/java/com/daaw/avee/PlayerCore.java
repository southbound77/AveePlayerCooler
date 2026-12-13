package com.daaw.avee;

import android.content.Context;

/** Holds the application context for the visualizer engine. Call init() once from the app. */
public class PlayerCore {
    private static final PlayerCore INSTANCE = new PlayerCore();
    private Context appContext;

    public static PlayerCore s() {
        return INSTANCE;
    }

    public static void init(Context context) {
        INSTANCE.appContext = context.getApplicationContext();
    }

    public Context getAppContext() {
        return appContext;
    }
}
