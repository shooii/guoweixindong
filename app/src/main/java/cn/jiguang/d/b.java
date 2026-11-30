package cn.jiguang.d;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static volatile Long a;
    private static volatile Long b;

    public static boolean a(Context context) {
        String str;
        if (((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.M())).longValue() <= 0) {
            str = "isValidRegistered uid <= 0";
        } else {
            if (!TextUtils.isEmpty((String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.N()))) {
                return true;
            }
            str = "isValidRegistered regId is empty";
        }
        f.a("SpHelper", str);
        return false;
    }

    public static void b(Context context, long j) {
        if (j > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            a = Long.valueOf(j);
            b = Long.valueOf(jCurrentTimeMillis);
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.T().a(Long.valueOf(j)), cn.jiguang.e.a.S().a(Long.valueOf(jCurrentTimeMillis))});
        }
    }

    public static long c(Context context) {
        if (a != null && b != null) {
            return a.longValue() - b.longValue();
        }
        Long l = (Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.S());
        long jLongValue = l.longValue();
        Long l2 = (Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.T());
        long jLongValue2 = l2.longValue();
        if (jLongValue == 0 || jLongValue2 == 0) {
            return 0L;
        }
        a = l2;
        b = l;
        return jLongValue2 - jLongValue;
    }

    public static long a(Context context, long j) {
        return (j + c(context)) / 1000;
    }

    public static long b(Context context) {
        return a(context, System.currentTimeMillis());
    }
}
