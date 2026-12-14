package com.daaw.avee.comp.playback.view;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.daaw.PlaybackNotificationHelper;
import com.daaw.RDrawable;
import com.daaw.RId2;
import com.daaw.RLayout;
import com.daaw.TrackCollection;
import com.daaw.C2537Vg1;
import com.daaw.Action1;
import com.daaw.avee.MainActivity;
import com.daaw.avee.comp.playback.MediaPlaybackService;

/* JADX INFO: loaded from: classes.dex */
public class MediaAppWidgetProvider extends AppWidgetProvider {
    public static MediaAppWidgetProvider a;

    public class a implements Action1 {
        public final /* synthetic */ RemoteViews a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ int[] c;

        public a(RemoteViews remoteViews, Context context, int[] iArr) {
            this.a = remoteViews;
            this.b = context;
            this.c = iArr;
        }

        @Override // com.daaw.Action1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Bitmap bitmap) {
            if (bitmap != null) {
                this.a.setImageViewBitmap(RId2.imgArt, bitmap);
            } else {
                this.a.setImageViewResource(RId2.imgArt, RDrawable.placeholderart4);
            }
            MediaAppWidgetProvider.this.g(this.b, this.c, this.a);
        }
    }

    public class b implements Action1 {
        public final /* synthetic */ RemoteViews a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ int[] c;

        public b(RemoteViews remoteViews, Context context, int[] iArr) {
            this.a = remoteViews;
            this.b = context;
            this.c = iArr;
        }

        @Override // com.daaw.Action1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(Bitmap bitmap) {
            if (bitmap != null) {
                this.a.setImageViewBitmap(RId2.imgArt, bitmap);
            } else {
                this.a.setImageViewResource(RId2.imgArt, RDrawable.placeholderart4);
            }
            MediaAppWidgetProvider.this.g(this.b, this.c, this.a);
        }
    }

    public MediaAppWidgetProvider() {
        C2537Vg1.a();
    }

    public static synchronized MediaAppWidgetProvider c() {
        try {
            if (a == null) {
                a = new MediaAppWidgetProvider();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public final void b(Context context, int[] iArr, Class cls) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), RLayout.notification_bar_widget);
        TrackCollection.TrackInfo bVar = TrackCollection.h;
        h(context, remoteViews, bVar, false, false, cls, 0);
        PlaybackNotificationHelper.j(context, remoteViews, bVar, new a(remoteViews, context, iArr), null);
        g(context, iArr, remoteViews);
    }

    public final boolean d(Context context) {
        return AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, getClass())).length > 0;
    }

    public void e(Context context, TrackCollection.TrackInfo bVar, boolean z, boolean z2, Class cls) {
        if (d(context)) {
            f(context, null, bVar, z, z2, cls);
        }
    }

    public void f(Context context, int[] iArr, TrackCollection.TrackInfo bVar, boolean z, boolean z2, Class cls) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), RLayout.notification_bar_widget);
        h(context, remoteViews, bVar, z, z2, cls, 0);
        PlaybackNotificationHelper.j(context, remoteViews, bVar, new b(remoteViews, context, iArr), null);
        g(context, iArr, remoteViews);
    }

    public final void g(Context context, int[] iArr, RemoteViews remoteViews) {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (iArr != null) {
            appWidgetManager.updateAppWidget(iArr, remoteViews);
        } else {
            appWidgetManager.updateAppWidget(new ComponentName(context, getClass()), remoteViews);
        }
    }

    public void h(Context context, RemoteViews remoteViews, TrackCollection.TrackInfo bVar, boolean z, boolean z2, Class cls, int i) {
        PlaybackNotificationHelper.i(context, remoteViews, bVar, z, z2, cls, i, null);
        remoteViews.setViewVisibility(RId2.btnClose, 8);
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(131072);
        remoteViews.setOnClickPendingIntent(RId2.artGroup, PendingIntent.getActivity(context, 0, intent, 67108864));
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        b(context, iArr, MediaPlaybackService.class);
        Intent intent = new Intent("APP_WIDGET_UPDATE_ACTION");
        intent.putExtra("appWidgetIds", iArr);
        intent.addFlags(1073741824);
        context.sendBroadcast(intent);
    }
}
