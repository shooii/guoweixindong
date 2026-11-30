package net.bitdynamic.bitdynamicapp;

import defpackage.*;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MyMediaProjectionService extends Service {
    public final Notification a() {
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("bitdynamic_projection_channel", "Bitdynamic Projection Service", 2));
        return new h53.d(this, "bitdynamic_projection_channel").i(MyApplication.c.getString(R.string.l)).h(MyApplication.c.getString(R.string.m)).o(R.mipmap.c).b();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        try {
            if ("ACTION_START_MEDIA_PROJECTION".equals(intent.getAction())) {
                startForeground(1, a(), 32);
            } else if ("ACTION_STOP_MEDIA_PROJECTION".equals(intent.getAction())) {
                stopForeground(true);
            }
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return super.onStartCommand(intent, i, i2);
        }
    }
}
