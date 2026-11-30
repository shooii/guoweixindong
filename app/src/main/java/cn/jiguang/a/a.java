package cn.jiguang.a;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ad.g;
import cn.jiguang.aj.h;
import cn.jiguang.aj.i;
import cn.jiguang.av.c;
import cn.jiguang.av.e;
import cn.jiguang.av.k;
import cn.jiguang.av.q;
import cn.jiguang.dy.b;
import cn.jiguang.internal.JConstants;
import cn.jiguang.v.d;
import cn.jiguang.v.l$b;
import cn.jiguang.w.f;
import cn.jpush.android.service.DataShare;
import cn.jpush.android.service.JCommonService;
import cn.jpush.android.service.PushReceiver;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static String a = ".permission.JPUSH_MESSAGE";
    public static String b = "0542f426";
    public static String c = "5.3.0";
    public static int d = 530;
    public static String e = "";
    public static Boolean f = null;
    public static Integer g = null;
    public static boolean h = false;
    public static final Date i = e.c();
    public static final String j = k.b(new byte[]{85, 118, 97, 33, Command.COMMAND_RECORD_STATE, 84, 32, 0, 98, Command.COMMAND_LED_MODE, 73, 85, 85, 116, 18, Command.COMMAND_ANC_MODE});
    public static List<String> k;
    public static boolean l;
    private static boolean m;
    private static ServiceConnection n;

    static {
        ArrayList arrayList = new ArrayList();
        k = arrayList;
        arrayList.add("a7");
        k.add("a8");
        k.add("set_auth");
        k.add("set_wake_enable");
        k.add("a4");
        n = new a$1();
    }

    public static void a(Context context, String str, Bundle bundle) {
        try {
            Context contextA = c.a(context);
            String strC = d.c(contextA);
            f.c("JCoreGobal", "serviceName is " + strC);
            if (cn.jiguang.v.c.a().e() || cn.jiguang.v.c.a().d()) {
                if (TextUtils.isEmpty(strC)) {
                    f.n("JCoreGobal", "AndroidManifest.xml missing required service:" + JCommonService.class.getCanonicalName() + ",please custom one service and extends JCommonService. Otherwise no service");
                    return;
                }
            }
            String strA = cn.jiguang.av.a.a(contextA);
            f.c("JCoreGobal", "curProcessName is " + strA);
            if (!TextUtils.isEmpty(strC)) {
                String strA2 = d.a(contextA);
                f.c("JCoreGobal", "curProcessName is " + strA + ", remoteProcessName is " + strA2);
                if (!TextUtils.isEmpty(strC) && contextA.getPackageName().equals(strA)) {
                    cn.jiguang.au.d.a("MAIN_IPC_ACTION_TASK", new a$a(contextA, false, str, bundle));
                    return;
                } else if (TextUtils.isEmpty(strA) || !strA.equals(strA2)) {
                    return;
                }
            } else if (!contextA.getPackageName().equals(strA)) {
                return;
            }
            b(contextA, str, bundle);
        } catch (Throwable th) {
            f.i("JCoreGobal", "sendToServiceAction failed, " + th.getMessage());
        }
    }

    public static void b(Context context) {
        if (m) {
            return;
        }
        m = true;
        cn.jiguang.z.a.a(context);
        if (b()) {
            try {
                b.a().a(c.a(), 1, "", l$b.a());
            } catch (Throwable unused) {
                f.i("JCoreGobal", "u p call failed");
            }
        }
        i.a(context);
        h.a().b(context);
        cn.jiguang.b.a.a().e(context);
        if (!((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.ay())).booleanValue()) {
            cn.jiguang.w.b.b(context);
        }
        cn.jiguang.av.b.a(context);
        cn.jiguang.al.c.a().b();
        cn.jiguang.al.d.a().b();
        cn.jiguang.al.b.a().b();
    }

    public static void c(Context context) {
        String str;
        try {
            f.f("JCoreGobal", "unRegisterCommonService start");
            context.unbindService(n);
            String strC = d.c(context);
            if (TextUtils.isEmpty(strC)) {
                str = "not found commonServiceClass（JCommonService）";
            } else {
                Intent intent = new Intent(JConstants.USER_SERVICE_ACTION);
                intent.setClassName(context, strC);
                intent.setPackage(context.getPackageName());
                context.stopService(intent);
                str = "unRegisterCommonService end";
            }
            f.f("JCoreGobal", str);
        } catch (Throwable th) {
            f.i("JCoreGobal", "unregister service failed, " + th.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00a2 A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:6:0x0012, B:9:0x002a, B:11:0x0063, B:12:0x007d, B:15:0x0092, B:17:0x00a2, B:19:0x00b8, B:21:0x00d0, B:13:0x0081, B:14:0x0087), top: B:24:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00b8 A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:6:0x0012, B:9:0x002a, B:11:0x0063, B:12:0x007d, B:15:0x0092, B:17:0x00a2, B:19:0x00b8, B:21:0x00d0, B:13:0x0081, B:14:0x0087), top: B:24:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x00d0 A[Catch: all -> 0x00d5, TRY_LEAVE, TryCatch #0 {all -> 0x00d5, blocks: (B:6:0x0012, B:9:0x002a, B:11:0x0063, B:12:0x007d, B:15:0x0092, B:17:0x00a2, B:19:0x00b8, B:21:0x00d0, B:13:0x0081, B:14:0x0087), top: B:24:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public static void d(Context context) {
        Runnable a_3;
        if (context == null) {
            return;
        }
        f.c("JCoreGobal", "setInternalDebug");
        try {
            if (((Integer) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aL())).intValue() == 1) {
                f.l("JCoreGobal", "setInternalDebug currentTime: " + System.currentTimeMillis() + " expireTime: " + cn.jiguang.e.b.a(context, cn.jiguang.e.a.aN()));
                if (System.currentTimeMillis() > ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aN())).longValue()) {
                    cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aL().a(0)});
                    cn.jiguang.e.c.b(context, 2);
                    f.c("JCoreGobal", "setInternalDebug is expire!");
                    a_3 = new a$2();
                } else {
                    f.c("JCoreGobal", "setInternalDebug open");
                    h = true;
                }
                if (((Integer) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aM())).intValue() == 1) {
                    if (System.currentTimeMillis() > ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aN())).longValue()) {
                        f.c("JCoreGobal", "setInternalDebug open");
                        JConstants.CMD_TO_PRINT_ALL_LOG = true;
                    } else {
                        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aM().a(0)});
                        cn.jiguang.e.c.b(context, 2);
                        JConstants.CMD_TO_PRINT_ALL_LOG = false;
                        f.c("JCoreGobal", "setInternalDebug is expire!");
                    }
                }
            }
            f.c("JCoreGobal", "setInternalDebug close and delete log file");
            a_3 = new a$3();
            cn.jiguang.au.d.a("FUTURE_TASK", a_3);
            if (((Integer) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aM())).intValue() == 1) {
                if (System.currentTimeMillis() > ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aN())).longValue()) {
                    f.c("JCoreGobal", "setInternalDebug open");
                    JConstants.CMD_TO_PRINT_ALL_LOG = true;
                } else {
                    cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aM().a(0)});
                    cn.jiguang.e.c.b(context, 2);
                    JConstants.CMD_TO_PRINT_ALL_LOG = false;
                    f.c("JCoreGobal", "setInternalDebug is expire!");
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void e(Context context, Bundle bundle) {
        String str;
        String strC = d.c(context);
        if (TextUtils.isEmpty(strC)) {
            f.f("JCoreGobal", "not found commonServiceClass（JCommonService）");
            return;
        }
        if (DataShare.isBinding()) {
            f.c("JCoreGobal", "is binding service");
            return;
        }
        try {
            Intent intent = new Intent();
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            intent.setClass(context, Class.forName(strC));
            if (!context.bindService(intent, n, 1)) {
                f.a("JCoreGobal", "Remote Service bind failed");
            } else {
                f.a("JCoreGobal", "Remote Service on binding...");
                DataShare.setBinding();
            }
        } catch (SecurityException unused) {
            str = "Remote Service bind failed caused by SecurityException!";
            f.j("JCoreGobal", str);
        } catch (Throwable th) {
            str = "Remote Service bind failed :" + th;
            f.j("JCoreGobal", str);
        }
    }

    public static /* synthetic */ void c() {
        d();
    }

    private static void c(Context context, Bundle bundle) {
        String strC = d.c(context);
        if (TextUtils.isEmpty(strC)) {
            f.f("JCoreGobal", "not found commonServiceClass（JCommonService）");
            return;
        }
        try {
            Intent intent = new Intent(context.getApplicationContext(), Class.forName(strC));
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            context.startService(intent);
            f.c("JCoreGobal", "start common service");
        } catch (Throwable unused) {
        }
    }

    private static void e(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            q.a(context, new PushReceiver(), intentFilter, context.getPackageName() + a, null, false);
        } catch (Throwable th) {
            f.l("JCoreGobal", "registerPushReceiver fail:" + th);
        }
    }

    public static /* synthetic */ void b(Context context, Bundle bundle) {
        d(context, bundle);
    }

    public static void b(Context context, String str, Bundle bundle) {
        cn.jiguang.au.d.a("IPC_ACTION_TASK", new a$a(context, true, str, bundle));
    }

    public static boolean b() {
        try {
            int i2 = b.b;
        } catch (Throwable unused) {
        }
        return true;
    }

    private static void d() {
        l = true;
        cn.jiguang.d.a.a().sendCurrentState();
    }

    private static void d(Context context, Bundle bundle) {
        f.c("JCoreGobal", "setCountry...bundle=" + bundle);
        long jC = cn.jiguang.ab.c.c(context);
        String string = bundle.getString("sdk_type");
        if (TextUtils.isEmpty(string)) {
            string = JConstants.SDK_TYPE;
        }
        String str = string;
        String string2 = bundle.getString("set_country");
        if (TextUtils.isEmpty(string2)) {
            f.m("JCoreGobal", "setCountry is empty");
            return;
        }
        f.d("JCoreGobal", "setCountry - action:" + string2);
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.V().a(string2)});
        cn.jiguang.ai.b bVar = new cn.jiguang.ai.b(8192);
        bVar.a(string2);
        cn.jiguang.ad.i.a().a(context, jC, 41, 1, bVar.b(), str, 10000L);
    }

    public static synchronized int a(Context context) {
        Integer num = g;
        if (num != null) {
            return num.intValue();
        }
        if (context == null) {
            f.m("JCoreGobal", "init failed, context is null");
            return 1000;
        }
        d(context);
        if (cn.jiguang.av.a.b(context)) {
            d();
        }
        f.h("JCoreGobal", "service process init - jcore, SdkVersion:" + c + ", build id:238 build type:release");
        c.a(context);
        Context applicationContext = context.getApplicationContext();
        int iE = cn.jiguang.v.a.e(applicationContext);
        if (iE != 0) {
            return iE;
        }
        int iF = cn.jiguang.v.a.f(applicationContext);
        if (iF != 0) {
            g = -1;
            return iF;
        }
        cn.jiguang.v.c.a();
        e(applicationContext);
        g = 0;
        cn.jiguang.ae.a.a().a(applicationContext);
        return g.intValue();
    }

    public static void a(Context context, boolean z, long j2) {
        a(context, z, j2, 0L, 0, false);
    }

    public static void a(Context context, boolean z, long j2, long j3, int i2, boolean z2) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("force", z);
            bundle.putLong("delay_time", j2);
            if (z2) {
                if (j3 > g.d || j3 < 3000) {
                    f.c("JCoreGobal", "set  heartbeatTimeOut=" + j3 + " need force change to default value=" + g.d);
                    j3 = g.d;
                }
                if (i2 > g.c || i2 < 1) {
                    f.c("JCoreGobal", "set  heartbeatTimeOutCount=" + i2 + " need force change to default value=" + g.c);
                    i2 = g.c;
                }
                bundle.putInt("heartbeat_time_out_count", i2);
                bundle.putLong("heartbeat_time_out", j3);
            }
            f.d("JCoreGobal", " sendRtcToTcp  bundle=" + bundle);
            a(context, "tcp_a2", bundle);
        } catch (Throwable th) {
            f.j("JCoreGobal", "sendHeartBeat error:" + th);
        }
    }

    public static boolean a() {
        Boolean bool = f;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        Integer num = g;
        return num != null && num.intValue() == 0;
    }

    public static synchronized boolean a(Context context, Bundle bundle) {
        Boolean bool = f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            f.m("JCoreGobal", "init failed,context is null");
            return false;
        }
        d(context);
        c.a(context);
        f.h("JCoreGobal", "main process init - jcore, SdkVersion:" + c + ", build id:238 build type:release git hash:" + b);
        Context applicationContext = context.getApplicationContext();
        cn.jiguang.v.c.a();
        String strC = d.c(applicationContext);
        if ((cn.jiguang.v.c.a().e() || cn.jiguang.v.c.a().d()) && TextUtils.isEmpty(strC)) {
            f = Boolean.FALSE;
            f.n("JCoreGobal", "AndroidManifest.xml missing required service:" + JCommonService.class.getCanonicalName() + ",please custom one service and extends JCommonService. Otherwise no service");
            return false;
        }
        try {
            cn.jiguang.b.a.a().b();
        } catch (Throwable unused) {
        }
        i.a(applicationContext);
        c(applicationContext, bundle);
        e(applicationContext, bundle);
        Boolean bool2 = Boolean.TRUE;
        f = bool2;
        return bool2.booleanValue();
    }
}
