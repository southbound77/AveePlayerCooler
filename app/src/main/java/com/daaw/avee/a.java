package com.daaw.avee;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/**
 * Glue for 1.2.252's com.daaw.avee.a context getters used by the visualizer engine.
 * In 1.2.252: i() returns MainActivity's instance, k() returns the application context
 * (falling back to the activity). Here the host activity registers itself with {@link #set}.
 */
public final class a {
    private static WeakReference<Activity> act = new WeakReference<>(null);
    private static Context app;

    private a() {
    }

    public static void set(Activity activity) {
        act = new WeakReference<>(activity);
        if (activity != null) {
            app = activity.getApplicationContext();
        }
    }

    public static Context i() {
        return act.get();
    }

    public static Activity j() {
        return act.get();
    }

    public static Context k() {
        Activity activity = act.get();
        if (activity != null && activity.getApplicationContext() != null) {
            return activity.getApplicationContext();
        }
        return app;
    }
}
