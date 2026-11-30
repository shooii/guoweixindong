package cn.jpush.android.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.jpush.android.ad.n;
import cn.jpush.android.ad.p;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static SharedPreferences a;

    public static void a(Context context, long j) {
        if (j < 0) {
            Logger.w("PushConfig", "freeze end time was incorrect!");
            return;
        }
        if (j > 1800) {
            Logger.i("PushConfig", "freeze end time was greate than half an hour");
            j = 1800;
        }
        u(context).edit().putLong("TAFreezeSetTime", System.currentTimeMillis()).putLong("TAFreezeEndTime", j * 1000).apply();
    }

    public static boolean b(Context context, int i) {
        String str;
        if (i != 0 && b(context) >= 1) {
            str = "The service is stopped, it will give up all the actions until you call resumePush method to resume the service. checkStoped";
        } else if (i != 1 && !c(context)) {
            str = "The service is stopped, it will give up all the actions until you call JPushUPSManager.trunOn method to resume the service.";
        } else {
            if (i == 2 || ((Boolean) Sp.get(context, Key.UPSRegister())).booleanValue()) {
                return false;
            }
            str = "The service is stopped, it will give up all the actions until you call JPushUPSManager.registerToken method to resume the service.";
        }
        Logger.ww("PushConfig", str);
        return true;
    }

    public static long c(Context context, long j) {
        long j2 = u(context).getLong("geofence_interval", -1L);
        if (j2 == -1) {
            j2 = context.getSharedPreferences("cn.jpush.android.user.profile", 0).getLong("geofence_interval", -1L);
            if (j2 != -1) {
                b(context, j2);
            }
        }
        return j2 == -1 ? j : j2;
    }

    public static String d(Context context, String str) {
        String string = u(context).getString("jpush_save_custom_builder" + str, "");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String string2 = context.getSharedPreferences("cn.jpush.android.user.profile", 0).getString("jpush_save_custom_builder" + str, "");
        a(context, str, string2);
        return string2;
    }

    public static boolean e(Context context, boolean z) {
        String str;
        boolean z2 = a(context, z) >= 1;
        boolean zD = d(context, z);
        if (z2 || zD) {
            str = "The service is stopped, it will give up all the actions until you call resumePush method to resume the service. serviceStopped:" + z2 + ",tcpState:" + zD;
        } else if (!c(context)) {
            str = "The service is stopped, it will give up all the actions until you call JPushUPSManager.trunOn method to resume the service.";
        } else {
            if (((Boolean) Sp.get(context, Key.UPSRegister())).booleanValue()) {
                return false;
            }
            str = "The service is stopped, it will give up all the actions until you call JPushUPSManager.registerToken method to resume the service.";
        }
        Logger.dd("PushConfig", str);
        return true;
    }

    public static void f(Context context, int i) {
        Sp.set(context, Key.registerType().set(Integer.valueOf(i)));
    }

    public static void g(Context context, boolean z) {
        u(context).edit().putBoolean("geofence_pull_enable", z).apply();
    }

    public static void h(Context context, boolean z) {
        u(context).edit().putBoolean("push_geofence_enable", z).apply();
    }

    public static void i(Context context, boolean z) {
        u(context).edit().putBoolean("push_link_enable", z).apply();
    }

    public static boolean j(Context context) {
        long j = u(context).getLong("TAFreezeEndTime", -1L);
        if (j > 1800) {
            j = 0;
        }
        long j2 = u(context).getLong("TAFreezeSetTime", -1L);
        if (j == -1 || j2 == -1) {
            return false;
        }
        if (System.currentTimeMillis() - j2 >= 0 && System.currentTimeMillis() - j2 <= j) {
            return false;
        }
        u(context).edit().putLong("TAFreezeSetTime", -1L).putLong("TAFreezeEndTime", -1L).apply();
        Logger.w("PushConfig", "incorrect timestamp");
        return true;
    }

    public static void k(Context context, boolean z) {
        u(context).edit().putBoolean("push_notification_callback_enable", z).apply();
    }

    public static void l(Context context, boolean z) {
        u(context).edit().putBoolean("push_smart_enable", z).apply();
    }

    private static synchronized SharedPreferences m(Context context, boolean z) {
        SharedPreferences sharedPreferencesReload;
        if (z) {
            try {
                sharedPreferencesReload = Sp.reload(context, "cn.jpush.config");
            } catch (Throwable th) {
                throw th;
            }
        } else {
            sharedPreferencesReload = null;
        }
        if (sharedPreferencesReload == null) {
            sharedPreferencesReload = u(context);
        }
        return sharedPreferencesReload;
    }

    public static boolean n(Context context) {
        return u(context).getBoolean("push_geofence_enable", true);
    }

    public static boolean o(Context context) {
        return u(context).getBoolean("push_link_enable", true);
    }

    public static boolean p(Context context) {
        return u(context).getBoolean("push_data_insights_enable", true);
    }

    public static boolean q(Context context) {
        return u(context).getBoolean("push_notification_callback_enable", false);
    }

    public static boolean r(Context context) {
        return u(context).getBoolean("push_smart_enable", true);
    }

    public static long s(Context context) {
        return u(context).getLong("p_last_time", 0L);
    }

    public static int t(Context context) {
        return ((Integer) Sp.get(context, Key.registerType())).intValue();
    }

    private static synchronized SharedPreferences u(Context context) {
        try {
            if (a == null) {
                a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static String g(Context context, String str) {
        return (String) Sp.get(context, Key.JAppKey(str));
    }

    public static String h(Context context, String str) {
        return (String) Sp.get(context, Key.MAppKey(str));
    }

    public static String i(Context context, String str) {
        return (String) Sp.get(context, Key.MAppId(str));
    }

    public static boolean k(Context context) {
        return u(context).getBoolean("geofence_pull_enable", false);
    }

    public static String l(Context context) {
        return u(context).getString("geofence_pull_limit", "");
    }

    public static String g(Context context) {
        return u(context).getString("setting_push_time", "");
    }

    public static String h(Context context) {
        return u(context).getString("setting_silence_push_time", "");
    }

    public static int i(Context context) {
        return u(context).getInt("notification_num", JPushInterface.DEFAULT_NOTIFICATION_NUM);
    }

    public static void f(Context context, String str) {
        u(context).edit().putString("geofence_last_pull_state", str).apply();
    }

    public static void f(Context context, boolean z) {
        u(context).edit().putBoolean("notification_enabled", z).apply();
    }

    public static boolean f(Context context) {
        return u(context).getBoolean("notification_enabled", true);
    }

    public static String m(Context context) {
        return u(context).getString("geofence_last_pull_state", "");
    }

    public static void c(Context context, int i) {
        u(context).edit().putInt("notification_num", i).apply();
    }

    public static void c(Context context, String str) {
        u(context).edit().putString("setting_silence_push_time", str).apply();
    }

    public static void c(Context context, String str, String str2) {
        Sp.set(context, Key.MAppKey(str).set(str2));
    }

    public static void c(Context context, boolean z) {
        u(context).edit().putBoolean("tcp_state", z).apply();
    }

    public static boolean c(Context context) {
        return u(context).getBoolean("ups_state", true);
    }

    public static void b(Context context, long j) {
        u(context).edit().putLong("geofence_interval", j).apply();
    }

    public static void b(Context context, String str) {
        u(context).edit().putString("setting_push_time", str).apply();
    }

    public static void b(Context context, String str, String str2) {
        Sp.set(context, Key.JAppKey(str).set(str2));
    }

    public static void b(Context context, boolean z) {
        u(context).edit().putBoolean("ups_state", z).apply();
    }

    public static int b(Context context) {
        return a(context, false);
    }

    public static void a(Context context) {
        a = context.getSharedPreferences("cn.jpush.config", 0);
    }

    public static void d(Context context, int i) {
        u(context).edit().putInt("geofence_max_num", i).apply();
    }

    public static void a(Context context, int i) {
        u(context).edit().putInt("service_stoped", i).commit();
    }

    public static void d(Context context, long j) {
        u(context).edit().putLong("p_last_time", j).apply();
    }

    public static int a(Context context, boolean z) {
        int i = m(context, z).getInt("service_stoped", -1);
        if (i >= 0) {
            return i;
        }
        int i2 = context.getSharedPreferences("cn.jpush.android.user.profile", 0).getInt("service_stoped", 0);
        a(context, i2);
        return i2;
    }

    public static void d(Context context, String str, String str2) {
        Sp.set(context, Key.MAppId(str).set(str2));
    }

    public static void a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            str = n.a(str, p.a);
        }
        u(context).edit().putString("mobile_number", str).apply();
    }

    public static boolean d(Context context) {
        return e(context, false);
    }

    public static void a(Context context, String str, String str2) {
        u(context).edit().putString("jpush_save_custom_builder" + str, str2).apply();
    }

    public static boolean d(Context context, boolean z) {
        return m(context, z).getBoolean("tcp_state", false);
    }

    public static String e(Context context) {
        String string = u(context).getString("mobile_number", null);
        return !TextUtils.isEmpty(string) ? n.b(string, p.a) : string;
    }

    public static void e(Context context, String str) {
        u(context).edit().putString("geofence_pull_limit", str).apply();
    }

    public static void e(Context context, String str, String str2) {
        Sp.set(context, Key.MAppSecret(str).set(str2));
    }

    public static int e(Context context, int i) {
        int i2 = u(context).getInt("geofence_max_num", -1);
        if (i2 == -1 && (i2 = context.getSharedPreferences("cn.jpush.android.user.profile", 0).getInt("geofence_max_num", -1)) != -1) {
            d(context, i2);
        }
        return i2 == -1 ? i : i2;
    }

    public static void j(Context context, boolean z) {
        u(context).edit().putBoolean("push_data_insights_enable", z).apply();
    }

    public static String j(Context context, String str) {
        return (String) Sp.get(context, Key.MAppSecret(str));
    }
}
