package cn.jiguang.v;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$c {
    private static volatile f$c a;
    private final AtomicLong b = new AtomicLong(0);
    private long c;

    private f$c(Context context) {
        if (context != null) {
            this.c = b(context);
        } else {
            xm5.a("context cannot be null");
            throw null;
        }
    }

    private long b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.helper.jpush_messenger", 0);
        long j = sharedPreferences.getLong("run_id", 0L) + 1;
        long j2 = j <= 2147483647L ? j : 0L;
        sharedPreferences.edit().putLong("run_id", j2).commit();
        return j2;
    }

    public synchronized long a() {
        long jIncrementAndGet;
        jIncrementAndGet = this.b.incrementAndGet();
        if (jIncrementAndGet >= 9223372036854774807L) {
            this.b.set(100L);
            jIncrementAndGet = this.b.incrementAndGet();
        }
        return jIncrementAndGet;
    }

    public Bundle a(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong("jpush_JMessenger_message_id", a());
        bundle.putLong("jpush_JMessenger_run_id", this.c);
        return bundle;
    }

    public static f$c a(Context context) {
        if (a == null) {
            synchronized (f$c.class) {
                try {
                    if (a == null) {
                        a = new f$c(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }
}
