package com.daaw;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.widget.RemoteViews;
import com.daaw.TrackCollection;
import com.daaw.avee.MainActivity;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;

/* JADX INFO: renamed from: com.daaw.Fi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class PlaybackNotificationHelper {
    public static EventAction5 a = new EventAction5();

    /* JADX INFO: renamed from: com.daaw.Fi0$a */
    public class a implements InterfaceC7381pY {
        public Object a;
        public final /* synthetic */ Action1 b;

        public a(Action1 action1) {
            this.b = action1;
        }

        @Override // com.daaw.InterfaceC7381pY
        public void a(Object obj) {
            this.a = obj;
        }

        @Override // com.daaw.InterfaceC7381pY
        public void b(BitmapRef bitmapRef, String str, String str2) {
            this.b.invoke(StatusBarUtils.h(BitmapRef.g(bitmapRef)));
            BitmapRef.c(bitmapRef);
        }
    }

    public static /* synthetic */ void a(Bitmap bitmap, RemoteViews remoteViews, Context context, String str, int i) {
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(RId2.imgArt, bitmap);
        } else {
            remoteViews.setImageViewResource(RId2.imgArt, RDrawable.placeholderart4);
        }
        ((NotificationManager) context.getSystemService("notification")).notify(i, g(context, str).setContent(remoteViews).build());
    }

    public static /* synthetic */ void b(Func0 kq, final RemoteViews remoteViews, final Context context, final String str, final int i, final Bitmap bitmap) {
        Handler handler = (Handler) kq.invoke();
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.daaw.Ei0
                @Override // java.lang.Runnable
                public final void run() {
                    PlaybackNotificationHelper.a(bitmap, remoteViews, context, str, i);
                }
            });
        }
    }

    public static void c(Context context, int i) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(i);
        }
    }

    public static String d(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        String string = context.getString(RString2.playback_service_notif_channel_name);
        NotificationChannel notificationChannelA = AbstractC10226zi0.a(string, "Playback Service", 2);
        notificationChannelA.setLockscreenVisibility(0);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannelA);
        }
        return string;
    }

    public static Notification e(final Context context, final int i, final String str, TrackCollection.TrackInfo bVar, boolean z, boolean z2, Class cls, int i2, final Func0 kq) {
        final RemoteViews remoteViews = new RemoteViews(context.getPackageName(), RLayout.notification_bar);
        i(context, remoteViews, bVar, z, z2, cls, i2, kq);
        Notification.Builder builderG = g(context, str);
        builderG.setContent(remoteViews);
        builderG.setOngoing(true);
        j(context, remoteViews, bVar, new Action1() { // from class: com.daaw.Di0
            @Override // com.daaw.Action1
            public final void invoke(Object obj) {
                PlaybackNotificationHelper.b(kq, remoteViews, context, str, i, (Bitmap) obj);
            }
        }, kq);
        return builderG.build();
    }

    public static Notification f(Context context, int i, String str, TrackCollection.TrackInfo bVar, boolean z, boolean z2, Class cls, int i2, Func0 kq) {
        return e(context, i, str, bVar, z, z2, cls, i2, kq);
    }

    public static Notification.Builder g(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(131072);
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 67108864);
        Notification.Builder builderA = Build.VERSION.SDK_INT >= 26 ? AbstractC0328Ai0.a(context, str) : new Notification.Builder(context);
        builderA.setSmallIcon(RDrawable.ic_launcher_mono_xs);
        builderA.setContentIntent(activity);
        return builderA;
    }

    public static void h(Context context, int i, String str, TrackCollection.TrackInfo bVar, boolean z, boolean z2, Class cls, int i2, Func0 kq) {
        ((NotificationManager) context.getSystemService("notification")).notify(i, f(context, i, str, bVar, z, z2, cls, i2, kq));
    }

    public static void i(Context context, RemoteViews remoteViews, TrackCollection.TrackInfo bVar, boolean z, boolean z2, Class cls, int i, Func0 kq) {
        remoteViews.setImageViewResource(RId2.imgArt, RDrawable.placeholderart4);
        String str = bVar.e;
        String string = bVar.h;
        String str2 = bVar.f;
        if (string == null || string.equals("<unknown>")) {
            string = context.getString(RString2.unknown_artist_name);
        }
        if (str2 == null || str2.equals("<unknown>")) {
            context.getString(RString2.unknown_album_name);
        }
        int i2 = Build.VERSION.SDK_INT;
        remoteViews.setImageViewResource(RId2.btnPlayPause, z2 ? RDrawable.ic_ctrl_pause_s : RDrawable.ic_ctrl_play_s);
        ComponentName componentName = new ComponentName(context, (Class<?>) cls);
        Intent intent = new Intent("PREVIOUS_ACTION");
        int i3 = i2 >= 23 ? 67108864 : 0;
        intent.setComponent(componentName);
        remoteViews.setOnClickPendingIntent(RId2.btnPrev, PendingIntent.getService(context, 0, intent, i3));
        Intent intent2 = new Intent("TOGGLE_PAUSE_ACTION");
        intent2.setComponent(componentName);
        remoteViews.setOnClickPendingIntent(RId2.btnPlayPause, PendingIntent.getService(context, 0, intent2, i3));
        Intent intent3 = new Intent("NEXT_ACTION");
        intent3.setComponent(componentName);
        remoteViews.setOnClickPendingIntent(RId2.btnNext, PendingIntent.getService(context, 0, intent3, i3));
        Intent intent4 = new Intent("ACTIVITY_AND_SERVICE_EXIT_ACTION");
        intent4.setComponent(componentName);
        remoteViews.setOnClickPendingIntent(RId2.btnClose, PendingIntent.getService(context, 0, intent4, i3));
        remoteViews.setTextViewText(RId2.txtSongTitle, str);
        remoteViews.setTextViewText(RId2.txtSongArtist, string);
    }

    public static void j(Context context, RemoteViews remoteViews, TrackCollection.TrackInfo bVar, Action1 action1, Func0 kq) {
        new E3();
        a.invoke(context, new G3(bVar.a, bVar.d(), bVar.b()), new a(action1), Integer.valueOf(RCHTTPStatusCodes.SUCCESS), Integer.valueOf(RCHTTPStatusCodes.SUCCESS));
    }
}
