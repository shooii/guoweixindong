package cn.jiguang.commons.L;

import android.app.AppOpsManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageEvents$Event;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager$NameNotFoundException;
import cn.jiguang.internal.JConstants;
import defpackage.v84;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ag {
    private static volatile long a;
    private static volatile long c;
    private static volatile long d;

    private static void a(List list, Map map) {
        for (int i = 0; i < list.size(); i++) {
            cn.jiguang.commons.p001c.d dVar = (cn.jiguang.commons.p001c.d) list.get(i);
            String str = dVar.a;
            if (a(str) && i > 0) {
                a(list, map, i);
            }
            if (i == list.size() - 1 && !a(str)) {
                a(map, str, dVar);
            }
        }
    }

    private static void c(List list, Map map) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UsageStats usageStats = (UsageStats) it.next();
            String packageName = usageStats.getPackageName();
            long lastTimeStamp = usageStats.getLastTimeStamp();
            if (!a(map, packageName, lastTimeStamp)) {
                a(a(map, packageName), usageStats, lastTimeStamp);
            }
        }
    }

    private static UsageStatsManager d() {
        Context contextA = h.a();
        if (contextA == null) {
            return null;
        }
        return (UsageStatsManager) contextA.getSystemService("usagestats");
    }

    public static Map e() {
        List<UsageStats> listQueryUsageStats;
        HashMap map = new HashMap();
        try {
            if (f()) {
                long jC = c();
                long jA = a();
                UsageStatsManager usageStatsManagerD = d();
                if (usageStatsManagerD != null && (listQueryUsageStats = usageStatsManagerD.queryUsageStats(0, jC, jA)) != null && !listQueryUsageStats.isEmpty()) {
                    a(usageStatsManagerD, map, jC, jA);
                    c(listQueryUsageStats, map);
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }

    private static boolean f() {
        try {
            ApplicationInfo applicationInfo = h.a().getPackageManager().getApplicationInfo(h.a().getPackageName(), 0);
            return ((AppOpsManager) h.a().getSystemService("appops")).checkOpNoThrow("android:get_usage_stats", applicationInfo.uid, applicationInfo.packageName) == 0;
        } catch (PackageManager$NameNotFoundException | Exception unused) {
            return false;
        }
    }

    private static void g() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        a = calendar.getTimeInMillis();
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, v84.MAX_BIND_PARAMETER_CNT);
        c = calendar.getTimeInMillis();
    }

    private static long c() {
        long jCurrentTimeMillis = System.currentTimeMillis() / JConstants.DAY;
        if (d != jCurrentTimeMillis) {
            synchronized (ag.class) {
                try {
                    if (d != jCurrentTimeMillis) {
                        g();
                        d = jCurrentTimeMillis;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private static cn.jiguang.commons.p001c.d a(Map map, String str) {
        cn.jiguang.commons.p001c.d dVar = (cn.jiguang.commons.p001c.d) map.get(str);
        if (dVar != null) {
            return dVar;
        }
        cn.jiguang.commons.p001c.d dVar2 = new cn.jiguang.commons.p001c.d();
        dVar2.a = str;
        map.put(str, dVar2);
        return dVar2;
    }

    private static void a(UsageEvents usageEvents, List list) {
        while (usageEvents.hasNextEvent()) {
            UsageEvents$Event usageEvents$Event = new UsageEvents$Event();
            usageEvents.getNextEvent(usageEvents$Event);
            if (usageEvents$Event.getEventType() == 1) {
                cn.jiguang.commons.p001c.d dVar = new cn.jiguang.commons.p001c.d();
                dVar.a = usageEvents$Event.getPackageName();
                list.add(dVar);
            }
        }
    }

    private static void a(UsageStatsManager usageStatsManager, Map map, long j, long j2) {
        ArrayList arrayList = new ArrayList();
        try {
            a(usageStatsManager.queryEvents(j, j2), arrayList);
            a(arrayList, map);
        } catch (Exception unused) {
        }
    }

    private static void a(cn.jiguang.commons.p001c.d dVar, UsageStats usageStats, long j) {
        dVar.c = usageStats.getTotalTimeInForeground() / 1000;
        dVar.f.add(Long.valueOf(j));
        dVar.e.add(1);
    }

    private static long a() {
        long jCurrentTimeMillis = System.currentTimeMillis() / JConstants.DAY;
        if (d != jCurrentTimeMillis) {
            synchronized (ag.class) {
                try {
                    if (d != jCurrentTimeMillis) {
                        g();
                        d = jCurrentTimeMillis;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    private static void a(List list, Map map, int i) {
        cn.jiguang.commons.p001c.d dVar = (cn.jiguang.commons.p001c.d) list.get(i - 1);
        String str = dVar.a;
        if (a(str)) {
            return;
        }
        a(map, str, dVar);
    }

    private static void a(Map map, String str, cn.jiguang.commons.p001c.d dVar) {
        cn.jiguang.commons.p001c.d dVar2 = (cn.jiguang.commons.p001c.d) map.get(str);
        dVar.d = dVar2 != null ? 1 + dVar2.d : 1;
        map.put(str, dVar);
    }

    private static boolean a(String str) {
        return str != null && str.contains("launcher");
    }

    private static boolean a(Map map, String str, long j) {
        cn.jiguang.commons.p001c.d dVar = (cn.jiguang.commons.p001c.d) map.get(str);
        return (dVar == null || dVar.f.isEmpty() || ((Long) dVar.f.get(0)).longValue() < j) ? false : true;
    }
}
