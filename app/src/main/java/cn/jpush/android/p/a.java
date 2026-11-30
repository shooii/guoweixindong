package cn.jpush.android.p;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static SharedPreferences a;

    public static void a(Context context, long j) {
        c(context).edit().putLong("key_in_app_last_show_time", j).apply();
    }

    public static String b(Context context) {
        return c(context).getString("top_banner_latest_state", "");
    }

    private static SharedPreferences c(Context context) {
        SharedPreferences sharedPreferences = a;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences("cn.jiguang.union.ads.core.common.prefs", 0);
        a = sharedPreferences2;
        return sharedPreferences2;
    }

    public static long a(Context context) {
        return c(context).getLong("key_in_app_last_show_time", -1L);
    }

    public static void a(Context context, String str) {
        c(context).edit().putString("notify_inapp_latest_state", str).apply();
    }
}
