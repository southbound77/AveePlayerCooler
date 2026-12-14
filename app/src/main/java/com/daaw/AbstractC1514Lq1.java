package com.daaw;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: renamed from: com.daaw.Lq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1514Lq1 {
    public static final Object a = new Object();
    public static boolean b;
    public static String comGoogleAppId;
    public static int comGoogleAndroidGmsVersion;

    public static int a(Context context) {
        b(context);
        return comGoogleAndroidGmsVersion;
    }

    public static void b(Context context) {
        synchronized (a) {
            try {
                if (b) {
                    return;
                }
                b = true;
                try {
                    Bundle bundle = C6878nj1.a(context).c(context.getPackageName(), 128).metaData;
                    if (bundle == null) {
                        return;
                    }
                    comGoogleAppId = bundle.getString("com.google.app.id");
                    comGoogleAndroidGmsVersion = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
