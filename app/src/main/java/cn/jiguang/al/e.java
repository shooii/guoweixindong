package cn.jiguang.al;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.aq.g;
import cn.jiguang.av.l;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private static volatile long a;
    private static final Object b = new Object();
    private static final Object c = new Object();
    private static Boolean d;

    public static void a(Context context, Bundle bundle) {
        f.c("TCPTimeManager", "startInit");
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot start");
            return;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, skip startInit");
            return;
        }
        b(context);
        if (bundle == null) {
            f.c("TCPTimeManager", "bundle is null, cannot get start time");
            return;
        }
        long j = bundle.getLong("jg_init_start_time", 0L);
        if (j <= 0) {
            f.c("TCPTimeManager", "startTime is invalid: " + j);
        } else {
            if (((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aq())).booleanValue()) {
                f.c("TCPTimeManager", "tcp has close by active");
                return;
            }
            e(context);
            cn.jiguang.aq.b bVarA = e$a.a(context, 6);
            if (bVarA == null) {
                f.i("TCPTimeManager", "monitor is null for type: 6");
                return;
            }
            f.c("TCPTimeManager", "startInit startTime: " + j);
            bVarA.a(j);
        }
    }

    public static boolean b(Context context) {
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot check report condition");
            return false;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, skip check report condition");
            return false;
        }
        synchronized (c) {
            try {
                long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.F())).longValue();
                if (jLongValue <= 0) {
                    jLongValue = System.currentTimeMillis();
                    cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.F().a(Long.valueOf(jLongValue))});
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jLongValue <= 0 || jCurrentTimeMillis - jLongValue >= JConstants.DAY) {
                    long jE = e(context);
                    if (jE != 0) {
                        f.c("TCPTimeManager", "Report condition met, preparing report. bootTimestamp: " + jE);
                        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.E().a(Long.valueOf(jE))});
                        f.c("TCPTimeManager", "Saved bootTimestamp to report SP: " + jE);
                        e$a.a();
                        f.c("TCPTimeManager", "Cleared all monitor cache");
                        synchronized (b) {
                            a = 0L;
                            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.D().a(0L)});
                            f.c("TCPTimeManager", "Reset bootTimestamp, will generate new one on next call");
                        }
                        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.F().a(Long.valueOf(jCurrentTimeMillis))});
                        c(context);
                        return true;
                    }
                    f.i("TCPTimeManager", "bootTimestamp is 0, cannot prepare report");
                } else {
                    f.c("TCPTimeManager", "Not yet time to report, last report time: " + jLongValue + ", current time: " + jCurrentTimeMillis);
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(Context context) {
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot report data");
            return;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, not report data");
            return;
        }
        long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.E())).longValue();
        if (jLongValue == 0) {
            return;
        }
        l lVarA = l.a();
        String str = "tcp_time_report_task_" + jLongValue;
        if (lVarA.b(str)) {
            return;
        }
        lVarA.a(str, new e$1(jLongValue, context), 3000L);
        f.c("TCPTimeManager", "Scheduled report task (delay 3s) with key: ".concat(str));
    }

    public static /* synthetic */ long d(Context context) {
        return e(context);
    }

    private static long e(Context context) {
        String str;
        String str2;
        if (a == 0) {
            synchronized (b) {
                try {
                    if (a == 0) {
                        long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.D())).longValue();
                        if (jLongValue == 0) {
                            a = System.currentTimeMillis();
                            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.D().a(Long.valueOf(a))});
                            str = "TCPTimeManager";
                            str2 = "Generated and saved boot timestamp to SP: " + a;
                        } else {
                            a = jLongValue;
                            str = "TCPTimeManager";
                            str2 = "Loaded boot timestamp from SP: " + a;
                        }
                        f.c(str, str2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private static boolean f(Context context) {
        Boolean bool = (Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.n());
        if (d == null || !bool.equals(bool)) {
            d = bool;
            f.c("TCPTimeManager", "getUseReportTcpTimeSwitch useReportTcpTimeSwitch: " + bool);
        }
        return bool.booleanValue();
    }

    private static cn.jiguang.aq.b c(Context context, int i, long j) {
        switch (i) {
            case 1:
                return new cn.jiguang.aq.c(context, j);
            case 2:
                return new cn.jiguang.aq.f(context, j);
            case 3:
                return new cn.jiguang.aq.e(context, j);
            case 4:
                return new g(context, j);
            case 5:
                return new cn.jiguang.aq.a(context, j);
            case 6:
                return new cn.jiguang.aq.d(context, j);
            default:
                f.i("TCPTimeManager", "Unknown type: " + i);
                return null;
        }
    }

    public static void a(Context context) {
        if (f(context)) {
            a(context, 6, 1L);
        } else {
            f.c("TCPTimeManager", "TCP time report switch is off, skip endInit");
        }
    }

    public static void a(Context context, int i, long j) {
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot end");
            return;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, skip endSucc");
            return;
        }
        if (j <= 0) {
            f.i("TCPTimeManager", "id is invalid, cannot end");
            return;
        }
        cn.jiguang.aq.b bVarA = e$a.a(context, i);
        if (bVarA == null) {
            f.i("TCPTimeManager", "monitor is null for type: " + i);
            return;
        }
        long jB = bVarA.b(j);
        f.c("TCPTimeManager", "endSucc type: " + i + ", costTime: " + jB + "ms, id: " + j);
        if (i == 6 || jB <= 0) {
            return;
        }
        a(context, jB);
    }

    public static void a(Context context, int i, long j, int i2, String str) {
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot end");
            return;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, skip endFail");
            return;
        }
        if (j <= 0) {
            f.i("TCPTimeManager", "id is invalid, cannot end");
            return;
        }
        cn.jiguang.aq.b bVarA = e$a.a(context, i);
        if (bVarA == null) {
            f.i("TCPTimeManager", "monitor is null for type: " + i);
            return;
        }
        long jA = bVarA.a(j, i2, str);
        f.c("TCPTimeManager", "endFail type: " + i + ", costTime: " + jA + "ms, id: " + j + ", code: " + i2 + ", msg: " + str);
        if (i == 6 || jA <= 0) {
            return;
        }
        a(context, jA);
    }

    public static void a(Context context, int i, String str) {
        if (f(context)) {
            a(context, 6, 1L, i, str);
        } else {
            f.c("TCPTimeManager", "TCP time report switch is off, skip endInit");
        }
    }

    private static void a(Context context, long j) {
        cn.jiguang.aq.b bVarA;
        if (context == null || j <= 0 || (bVarA = e$a.a(context, 6)) == null || !(bVarA instanceof cn.jiguang.aq.d)) {
            return;
        }
        ((cn.jiguang.aq.d) bVarA).d(j);
    }

    public static long a(Context context, int i) {
        if (context == null) {
            f.i("TCPTimeManager", "context is null, cannot start");
            return 0L;
        }
        if (!f(context)) {
            f.c("TCPTimeManager", "TCP time report switch is off, skip start");
            return 0L;
        }
        e(context);
        cn.jiguang.aq.b bVarA = e$a.a(context, i);
        if (bVarA == null) {
            f.i("TCPTimeManager", "monitor is null for type: " + i);
            return 0L;
        }
        long jD = bVarA.d();
        f.c("TCPTimeManager", "start type: " + i + ", id: " + jD);
        return jD;
    }

    public static /* synthetic */ cn.jiguang.aq.b b(Context context, int i, long j) {
        return c(context, i, j);
    }
}
