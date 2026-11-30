package cn.jiguang.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static SharedPreferences a;

    public static void a(Context context, int i) {
        f(context).edit().putInt("log_ref_count", i).apply();
    }

    public static void b(Context context, int i) {
        f(context).edit().putInt("server_upload_state", i).apply();
    }

    public static int c(Context context) {
        return f(context).getInt("log_ref_count", 0);
    }

    public static boolean d(Context context) {
        return f(context).getBoolean("local_upload_enable", false);
    }

    public static int e(Context context) {
        return f(context).getInt("server_upload_state", 2);
    }

    private static synchronized SharedPreferences f(Context context) {
        SharedPreferences sharedPreferences;
        String str;
        try {
            String strA = cn.jiguang.av.a.a(context);
            if (TextUtils.isEmpty(strA) || TextUtils.equals(strA, context.getPackageName())) {
                sharedPreferences = a;
                if (sharedPreferences == null) {
                    str = "cn.jiguang.sdk.log_config";
                    sharedPreferences = context.getSharedPreferences(str, 0);
                    a = sharedPreferences;
                }
            } else {
                String str2 = strA.split(":")[1];
                sharedPreferences = a;
                if (sharedPreferences == null) {
                    str = "cn.jiguang.sdk.log_config_" + str2;
                    sharedPreferences = context.getSharedPreferences(str, 0);
                    a = sharedPreferences;
                }
            }
        } catch (Throwable th) {
            f.i("SpConfig", "getSharedPreferences failed, e: " + th.getMessage());
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = context.getSharedPreferences("cn.jiguang.sdk.log_config", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static void a(Context context, long j) {
        f(context).edit().putLong("log_last_timestamp", j).apply();
    }

    public static long b(Context context) {
        return f(context).getLong("log_last_timestamp", 0L);
    }

    public static void a(Context context, boolean z) {
        f(context).edit().putBoolean("external_log_enabled", z).apply();
    }

    public static void b(Context context, boolean z) {
        f(context).edit().putBoolean("local_upload_enable", z).apply();
    }

    public static boolean a(Context context) {
        return f(context).getBoolean("external_log_enabled", false);
    }
}
