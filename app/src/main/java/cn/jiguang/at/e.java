package cn.jiguang.at;

import android.content.Context;
import android.content.SharedPreferences;
import java.security.SecureRandom;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private static SharedPreferences a;

    private static long a(Context context, long j) {
        long j2 = c(context).getLong("next_rid", j);
        if (j2 == j) {
            return j2;
        }
        long jA = a(j2);
        c(context).edit().putLong("next_rid", jA).apply();
        return jA;
    }

    public static synchronized long b(Context context) {
        long jA;
        jA = a(context, -1L);
        if (jA == -1) {
            jA = a(Math.abs(new SecureRandom().nextInt(32767)));
            c(context).edit().putLong("next_rid", jA).apply();
        }
        return jA;
    }

    private static SharedPreferences c(Context context) {
        if (a == null) {
            a(context);
        }
        return a;
    }

    private static long a(long j) {
        return (j + (j % 2 == 0 ? 1L : 2L)) % 32767;
    }

    public static void a(Context context) {
        a = context.getSharedPreferences("cn.jpush.preferences.support.rid", 0);
    }
}
