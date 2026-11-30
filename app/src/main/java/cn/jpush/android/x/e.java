package cn.jpush.android.x;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.SchedulerReceiver;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import org.json.JSONArray;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private static volatile e a;
    private LinkedList<e$a> b;
    private LinkedList<e$a> c;
    private final Comparator<e$a> d = new e$1(this);

    private e() {
    }

    private static void a(Context context, LinkedList<e$a> linkedList, long j, e$a e_a) {
        if (e_a == null) {
            return;
        }
        if (e$a.c(e_a) != null && TextUtils.equals(e$a.c(e_a).K, "ssp")) {
            Logger.d("NotificationScheduler", "ssp notification message");
            return;
        }
        if (e$a.a(e_a) > j) {
            linkedList.add(e_a);
            return;
        }
        if (!e$a.d(e_a)) {
            Logger.d("NotificationScheduler", "cancelNotification:" + e_a);
            b.d(context, e$a.e(e_a));
            return;
        }
        if (e$a.c(e_a) != null && d.a(context, e$a.c(e_a).d, e$a.c(e_a).h, e$a.c(e_a).a)) {
            Logger.d("NotificationScheduler", "item: " + e_a + " already cancel");
            return;
        }
        long jB = cn.jpush.android.ad.c.b(e$a.c(e_a).aw);
        int iA = b.a(e$a.c(e_a));
        if (jB <= 0) {
            Logger.d("NotificationScheduler", "handleNotification:" + e_a);
            b$a.a(context, e$a.c(e_a));
            return;
        }
        if (jB <= j) {
            Logger.d("NotificationScheduler", "cancelNotification:" + e_a);
            b.d(context, iA);
            return;
        }
        Logger.d("NotificationScheduler", "handleNotification:" + e_a);
        b$a.a(context, e$a.c(e_a));
        linkedList.add(new e$a(jB, iA));
    }

    private void b(Context context, e$a e_a) {
        try {
            Logger.d("NotificationScheduler", "schedule item=" + e_a);
            Intent intent = new Intent(context, (Class<?>) SchedulerReceiver.class);
            intent.setAction(SchedulerReceiver.DELAY_NOTIFY);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 1000, intent, 67108864);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (alarmManager != null) {
                alarmManager.setWindow(0, e$a.a(e_a), 300L, broadcast);
                Logger.d("NotificationScheduler", "setAlarm at=" + cn.jpush.android.ad.c.a("yyyy-MM-dd HH:mm:ss").format(new Date(e$a.a(e_a))));
            }
        } catch (Throwable th) {
            Logger.ww("NotificationScheduler", "can't trigger alarm cause by exception:" + th);
        }
    }

    public void b(Context context) {
        if (this.b != null) {
            JSONArray jSONArray = new JSONArray();
            for (e$a e_a : this.b) {
                if (e$a.b(e_a)) {
                    this.c.add(e_a);
                } else {
                    jSONArray.put(e_a.a());
                }
            }
            String string = jSONArray.toString();
            Collections.sort(this.b, this.d);
            Sp.set(context, Key.NotiSchedule().set(string));
        }
    }

    public void a(Context context) {
        this.b = new LinkedList<>();
        if (this.c == null) {
            this.c = new LinkedList<>();
        }
        String str = (String) Sp.get(context, Key.NotiSchedule());
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.b.add(new e$a(jSONArray.getJSONObject(i)));
                }
            } catch (Throwable unused) {
            }
        }
        if (this.c.size() > 0) {
            this.b.addAll(this.c);
            this.c.clear();
            Collections.sort(this.b, this.d);
        }
    }

    public synchronized void a(Context context, e$a e_a) {
        try {
            a(context);
            LinkedList<e$a> linkedList = new LinkedList<>();
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = e_a != null;
            for (e$a e_a2 : this.b) {
                if (z && e$a.a(e_a2) > e$a.a(e_a)) {
                    a(context, linkedList, jCurrentTimeMillis, e_a);
                    z = false;
                }
                a(context, linkedList, jCurrentTimeMillis, e_a2);
            }
            if (z) {
                a(context, linkedList, jCurrentTimeMillis, e_a);
            }
            this.b = linkedList;
            b(context);
            if (!linkedList.isEmpty()) {
                b(context, linkedList.getFirst());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static e a() {
        if (a == null) {
            synchronized (e.class) {
                try {
                    if (a == null) {
                        a = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }
}
