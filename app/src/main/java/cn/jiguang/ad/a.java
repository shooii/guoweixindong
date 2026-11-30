package cn.jiguang.ad;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build$VERSION;
import cn.jpush.android.service.AlarmReceiver;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static void a(Context context) {
        Context contextA = cn.jiguang.av.c.a(context);
        if (Build$VERSION.SDK_INT >= 31) {
            cn.jiguang.w.f.c("AlarmHelper", "sdk is android 12, return");
            return;
        }
        try {
            ((AlarmManager) contextA.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(contextA, 0, new Intent(contextA, (Class<?>) AlarmReceiver.class), 67108864));
        } catch (Throwable unused) {
            cn.jiguang.w.f.i("AlarmHelper", "Cancel heartbeat alarm failed.");
        }
    }

    public static void b(Context context) {
        Context contextA = cn.jiguang.av.c.a(context);
        if (Build$VERSION.SDK_INT >= 31) {
            cn.jiguang.w.f.c("AlarmHelper", "sdk is android 12, return");
            return;
        }
        if (!cn.jiguang.av.b.b(contextA)) {
            cn.jiguang.w.f.c("AlarmHelper", "auto wakeup is closed");
            return;
        }
        g.a().e();
        long jH = g.a().h() * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() + jH;
        cn.jiguang.w.f.f("AlarmHelper", "Reset heartbeat alarm, wait " + jH + "ms.");
        try {
            ((AlarmManager) contextA.getSystemService("alarm")).setWindow(0, jCurrentTimeMillis, 0L, PendingIntent.getBroadcast(contextA, 0, new Intent(contextA, (Class<?>) AlarmReceiver.class), 67108864));
        } catch (Throwable th) {
            cn.jiguang.w.f.j("AlarmHelper", "can't trigger alarm cause by exception:" + th);
        }
    }
}
