package cn.jiguang.commons.y;

import android.text.TextUtils;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.L.o;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    private static final SecureRandom a = new SecureRandom();
    private static final Map c;
    private static final Map d;
    private static final Map e;

    static {
        HashMap map = new HashMap();
        c = map;
        HashMap map2 = new HashMap();
        d = map2;
        e = new ConcurrentHashMap();
        map.put(0, 600000);
        map.put(1, 480000);
        map.put(2, 360000);
        map.put(3, 240000);
        map.put(4, 180000);
        map.put(5, 60000);
        map.put(6, 30000);
        map.put(7, 10000);
        map.put(8, 5000);
        map2.put(0, 300000);
        map2.put(1, 240000);
        map2.put(2, 180000);
        map2.put(3, 120000);
        map2.put(4, 60000);
        map2.put(5, 30000);
        map2.put(6, 20000);
        map2.put(7, 10000);
        map2.put(8, 5000);
    }

    public static boolean a(String str, long j, long j2, Runnable runnable) {
        if (runnable == null) {
            cn.jiguang.commons.w.a.a(str, "no callback runnable, return false");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j <= 0) {
            cn.jiguang.commons.w.a.a(str, "lt<=0 no need delay");
            c(str, 0);
            return false;
        }
        long jAbs = Math.abs(jCurrentTimeMillis - j);
        if (jAbs < 2 * j2) {
            cn.jiguang.commons.w.a.a(str, "not reach 2x, elapsed:" + (jAbs / 1000) + "s, limit:" + (j2 / 1000) + "s");
            c(str, 0);
            return false;
        }
        if (o.c().a(str)) {
            Long l = (Long) e.get(str);
            cn.jiguang.commons.w.a.a(str, "in delaying, after:" + ((l == null ? -1L : Math.max(0L, l.longValue() - jCurrentTimeMillis)) / 1000) + "s, to real execute");
            return true;
        }
        int iA = a(str);
        if (iA > 8) {
            iA = 8;
        }
        Integer numA = a(str, iA);
        if (numA == null || numA.intValue() <= 0) {
            numA = 5000;
        }
        long jNextInt = numA.intValue() > 1 ? a.nextInt(numA.intValue()) : 0L;
        e.put(str, Long.valueOf(jCurrentTimeMillis + jNextInt));
        o.c().a(str, new a$a(str, runnable), jNextInt);
        cn.jiguang.commons.w.a.a(str, "need delay,  delayTime:" + (jNextInt / 1000) + "s, currentRetryCount:" + iA);
        c(str, iA < 8 ? iA + 1 : 8);
        return true;
    }

    public static void c(String str, int i) {
        if (TextUtils.isEmpty(str) || i < 0) {
            return;
        }
        try {
            ac.a().c(str + "_blc", i);
        } catch (Exception unused) {
        }
    }

    public static void c(String str) {
        c(str, 0);
    }

    private static Integer a(String str, int i) {
        return (Integer) (TextUtils.equals(str, "ServerConfigManager") ? d : c).get(Integer.valueOf(i));
    }

    public static /* synthetic */ Map a() {
        return e;
    }

    public static boolean a(String str, long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j <= 0) {
            cn.jiguang.commons.w.a.a(str, "lt<=0 no need check");
            return true;
        }
        long jAbs = Math.abs(jCurrentTimeMillis - j);
        if (jAbs >= j2) {
            return true;
        }
        cn.jiguang.commons.w.a.a(str, "skip elapsed:" + (jAbs / 1000) + "s, limit:" + (j2 / 1000) + "s");
        return false;
    }

    public static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return ac.a().a(str + "_blc", 0);
        } catch (Exception unused) {
            return 0;
        }
    }
}
