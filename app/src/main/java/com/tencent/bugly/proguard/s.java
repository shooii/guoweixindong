package com.tencent.bugly.proguard;

import android.app.Application;
import android.app.Application$ActivityLifecycleCallbacks;
import android.content.Context;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class s {
    public static boolean a = false;
    public static r b = null;
    private static int c = 10;
    private static long d = 300000;
    private static long e = 30000;
    private static long f = 0;
    private static int g = 0;
    private static long h = 0;
    private static long i = 0;
    private static long j = 0;
    private static Application$ActivityLifecycleCallbacks k = null;
    private static Class<?> l = null;
    private static boolean m = true;

    public static void a(Context context, BuglyStrategy buglyStrategy) {
        long appReportDelay;
        if (a) {
            return;
        }
        m = aa.a(context).g;
        b = new r(context, m);
        a = true;
        if (buglyStrategy != null) {
            l = buglyStrategy.getUserInfoActivity();
            appReportDelay = buglyStrategy.getAppReportDelay();
        } else {
            appReportDelay = 0;
        }
        if (appReportDelay <= 0) {
            c(context, buglyStrategy);
        } else {
            ak.a().a(new s$1(context, buglyStrategy), appReportDelay);
        }
    }

    public static /* synthetic */ void b(Context context, BuglyStrategy buglyStrategy) {
        c(context, buglyStrategy);
    }

    private static void c(Context context, BuglyStrategy buglyStrategy) {
        boolean zIsEnableUserInfo;
        boolean zRecordUserInfoOnceADay;
        if (buglyStrategy != null) {
            zRecordUserInfoOnceADay = buglyStrategy.recordUserInfoOnceADay();
            zIsEnableUserInfo = buglyStrategy.isEnableUserInfo();
        } else {
            zIsEnableUserInfo = true;
            zRecordUserInfoOnceADay = false;
        }
        if (zRecordUserInfoOnceADay) {
            aa aaVarA = aa.a(context);
            List<UserInfoBean> listA = r.a(aaVarA.e);
            if (listA != null) {
                for (int i2 = 0; i2 < listA.size(); i2++) {
                    UserInfoBean userInfoBean = listA.get(i2);
                    if (userInfoBean.n.equals(aaVarA.p) && userInfoBean.b == 1) {
                        long jB = ap.b();
                        if (jB <= 0) {
                            break;
                        }
                        if (userInfoBean.e >= jB) {
                            if (userInfoBean.f <= 0) {
                                b.b();
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            zIsEnableUserInfo = false;
        }
        aa aaVarB = aa.b();
        if (aaVarB != null && z.a()) {
            aaVarB.a(0, true);
        }
        if (zIsEnableUserInfo) {
            Application application = context.getApplicationContext() instanceof Application ? (Application) context.getApplicationContext() : null;
            if (application != null) {
                try {
                    Application$ActivityLifecycleCallbacks s_a = k;
                    if (s_a == null) {
                        s_a = new s$a();
                        k = s_a;
                    }
                    application.registerActivityLifecycleCallbacks(s_a);
                } catch (Exception e2) {
                    if (!al.a(e2)) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        if (m) {
            i = System.currentTimeMillis();
            b.a(1, false);
            al.a("[session] launch app, new start", new Object[0]);
            b.a();
            b.a(21600000L);
        }
    }

    public static /* synthetic */ long d() {
        return h;
    }

    public static /* synthetic */ long e() {
        return f;
    }

    public static /* synthetic */ long f() {
        return e;
    }

    public static /* synthetic */ int g() {
        int i2 = g;
        g = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int h() {
        return g;
    }

    public static /* synthetic */ int i() {
        return c;
    }

    public static /* synthetic */ boolean j() {
        return m;
    }

    public static /* synthetic */ long k() {
        return j;
    }

    public static /* synthetic */ long l() {
        return d;
    }

    public static /* synthetic */ Class b() {
        return l;
    }

    public static /* synthetic */ long b(long j2) {
        j = j2;
        return j2;
    }

    public static void a(long j2) {
        if (j2 < 0) {
            j2 = ac.a().c().p;
        }
        f = j2;
    }

    public static void a(StrategyBean strategyBean, boolean z) {
        r rVar = b;
        if (rVar != null && !z) {
            rVar.b();
        }
        if (strategyBean == null) {
            return;
        }
        long j2 = strategyBean.p;
        if (j2 > 0) {
            e = j2;
        }
        int i2 = strategyBean.u;
        if (i2 > 0) {
            c = i2;
        }
        long j3 = strategyBean.v;
        if (j3 > 0) {
            d = j3;
        }
    }

    public static void a() {
        r rVar = b;
        if (rVar != null) {
            rVar.a(2, false);
        }
    }

    public static void a(Context context) {
        if (!a || context == null) {
            return;
        }
        Application application = context.getApplicationContext() instanceof Application ? (Application) context.getApplicationContext() : null;
        if (application != null) {
            try {
                Application$ActivityLifecycleCallbacks application$ActivityLifecycleCallbacks = k;
                if (application$ActivityLifecycleCallbacks != null) {
                    application.unregisterActivityLifecycleCallbacks(application$ActivityLifecycleCallbacks);
                }
            } catch (Exception e2) {
                if (!al.a(e2)) {
                    e2.printStackTrace();
                }
            }
        }
        a = false;
    }

    public static /* synthetic */ String a(String str, String str2) {
        return ap.a() + "  " + str + "  " + str2 + "\n";
    }

    public static /* synthetic */ long c(long j2) {
        h = j2;
        return j2;
    }

    public static /* synthetic */ long c() {
        return i;
    }
}
