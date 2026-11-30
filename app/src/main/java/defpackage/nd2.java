package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class nd2 {
    public void a(Context context) {
        JPushInterface.setBadgeNumber(context, 0);
    }

    public void b(Context context) {
        try {
            NotificationChannel notificationChannel = new NotificationChannel("default", "默认通知", 4);
            notificationChannel.setDescription("消息通知");
            ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(notificationChannel);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void c(Context context) {
        try {
            if (pw3.f()) {
                JPushInterface.setDebugMode(true);
                JPushInterface.init(context);
            }
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public void d(Context context) {
        String registrationID = JPushInterface.getRegistrationID(context);
        if (pw3.p() || TextUtils.isEmpty(registrationID)) {
            return;
        }
        new m42().H(registrationID);
    }

    public void e() {
        new m42().r("10", new nd2$a(this));
    }
}
