package cn.jiguang.al;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$b {
    private static long a = 0;
    private static long b = 0;
    private static boolean c = false;
    private static long d;

    public static /* synthetic */ void a(Context context) {
        d(context);
    }

    private static synchronized void b(Context context, Bundle bundle) {
        try {
            if (cn.jiguang.av.a.b(context)) {
                return;
            }
            d(context);
            long j = bundle.getLong("jg_time_start_id", 0L);
            if (j <= 0) {
                return;
            }
            long jLongValue = a;
            if (jLongValue == 0) {
                jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.J())).longValue();
                a = jLongValue;
            }
            if (jLongValue != j) {
                a = j;
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.J().a(Long.valueOf(j))});
                if (b != 0 && !c) {
                    c = true;
                    d(context, f(context) + 1);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized void c(Context context, int i) {
        f.c("ColdStartMonitorManager", "setSubProcessColdStartCount:" + i);
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.H().a(Integer.valueOf(i))});
    }

    private static synchronized void d(Context context) {
        if (cn.jiguang.av.a.b(context)) {
            return;
        }
        if (b == 0) {
            b = JCoreManager.getStartId(context);
            d = System.currentTimeMillis();
            c(context, e(context) + 1);
            c = false;
        }
    }

    private static synchronized int e(Context context) {
        return ((Integer) cn.jiguang.e.b.a(context, cn.jiguang.e.a.H())).intValue();
    }

    private static synchronized int f(Context context) {
        return ((Integer) cn.jiguang.e.b.a(context, cn.jiguang.e.a.I())).intValue();
    }

    public static long a() {
        return d;
    }

    public static /* synthetic */ void a(Context context, int i) {
        c(context, i);
    }

    public static /* synthetic */ void a(Context context, Bundle bundle) {
        b(context, bundle);
    }

    public static /* synthetic */ int c(Context context) {
        return f(context);
    }

    private static synchronized void d(Context context, int i) {
        f.c("ColdStartMonitorManager", "setSubProcessColdStartTotalDecrementCount:" + i);
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.I().a(Integer.valueOf(i))});
    }

    public static /* synthetic */ void b(Context context, int i) {
        d(context, i);
    }

    public static /* synthetic */ int b(Context context) {
        return e(context);
    }
}
