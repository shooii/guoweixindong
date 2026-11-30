package cn.jiguang.h;

import android.content.Context;
import android.content.SharedPreferences;
import cn.jiguang.av.v;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static List<Integer> a = new ArrayList();
    private static SharedPreferences b;
    private static HashMap<String, Long> c;

    public static boolean a(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jF = f(context, str);
        long jG = g(context, str);
        boolean z = jCurrentTimeMillis - jF > jG;
        f.f("JCommonConfig", "is " + str + " reportTime:" + z + ",curTime:" + jCurrentTimeMillis + ",lastReportTime:" + jF + ",reportInterval:" + jG);
        return z;
    }

    public static void b(Context context, String str, long j) {
        if (j < 0) {
            return;
        }
        String strA = a(str, "_ri");
        f.f("JCommonConfig", "update " + str + " reportInterval:" + j);
        h(context).edit().putLong(strA, j).apply();
    }

    public static boolean c(Context context) {
        return h(context).getBoolean(a("user_wake", "_aue"), true);
    }

    public static long d(Context context, String str) {
        return h(context).getLong(a(str, "_blt"), 0L);
    }

    public static void e(Context context, String str) {
        f.f("JCommonConfig", "update " + str + " lastReportTime");
        h(context).edit().putLong(a(str, "_rlt"), System.currentTimeMillis()).apply();
    }

    public static long f(Context context, String str) {
        return h(context).getLong(a(str, "_rlt"), 0L);
    }

    public static long g(Context context, String str) {
        return h(context).getLong(a(str, "_ri"), b(str, "_ri"));
    }

    public static void h(Context context, String str) {
        if (v.a(str)) {
            return;
        }
        String strI = i(context);
        if (strI != null && !strI.equals(str)) {
            h(context).edit().remove(strI).apply();
        }
        h(context).edit().putString("current_time_key", str).apply();
    }

    public static int i(Context context, String str) {
        if (v.a(str)) {
            return Integer.MAX_VALUE;
        }
        return h(context).getInt(str, 0);
    }

    public static void j(Context context, String str) {
        h(context).edit().putString("JWakeLocalState", str).apply();
    }

    public static String k(Context context, String str) {
        return h(context).getString(a("JType", str), "-1,-1");
    }

    public static int l(Context context, String str) {
        return h(context).getInt(a("JType", "ktsv_" + str), 0);
    }

    public static void m(Context context, String str) {
        h(context).edit().putString("JNotificationState", str).apply();
    }

    public static String d(Context context) {
        return h(context).getString("JWakeLocalState", "");
    }

    public static boolean f(Context context) {
        return h(context).getBoolean("key_first_w_reported", false);
    }

    public static int c(Context context, String str) {
        return h(context).getInt(a(str, "_blc"), 0);
    }

    private static void g(Context context) {
        b = context.getSharedPreferences("cn.jiguang.common", 0);
        a();
    }

    private static String i(Context context) {
        return h(context).getString("current_time_key", null);
    }

    public static String e(Context context) {
        return h(context).getString("JNotificationState", "");
    }

    private static SharedPreferences h(Context context) {
        if (b == null) {
            g(context);
        }
        return b;
    }

    public static void b(Context context) {
        String strI = i(context);
        h(context).edit().putInt(strI, h(context).getInt(strI, 0) + 1).apply();
    }

    public static void b(Context context, String str) {
        a(context, str, System.currentTimeMillis());
    }

    public static void b(Context context, String str, int i) {
        h(context).edit().putInt(a("JType", "ktsv_" + str), i).apply();
    }

    private static long b(String str, String str2) {
        try {
            return c.get(a(str, str2)).longValue();
        } catch (NullPointerException unused) {
            return 0L;
        }
    }

    public static void b(Context context, boolean z) {
        f.f("JCommonConfig", "setFirstWReported:" + z);
        h(context).edit().putBoolean("key_first_w_reported", z).apply();
    }

    private static void a() {
        HashMap<String, Long> map = new HashMap<>();
        c = map;
        map.put(a("JWakeReport", "_ri"), Long.valueOf(JConstants.HOUR));
    }

    public static void a(Context context) {
        h(context).edit().clear().apply();
    }

    public static void a(Context context, String str, int i) {
        h(context).edit().putInt(a(str, "_blc"), i).apply();
    }

    public static void a(Context context, String str, long j) {
        String strA = a(str, "_blt");
        f.f("JCommonConfig", "update " + str + " lastBusinessTime:" + j);
        h(context).edit().putLong(strA, j).apply();
    }

    public static void a(Context context, String str, String str2) {
        h(context).edit().putString(a("JType", str), str2).apply();
    }

    public static void a(Context context, boolean z) {
        h(context).edit().putBoolean(a("user_wake", "_aue"), z).apply();
    }

    private static String a(String str, String str2) {
        return str + str2;
    }
}
