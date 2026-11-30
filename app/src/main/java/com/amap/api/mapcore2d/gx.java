package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gx {
    private static void a(Context context, String str, String str2, String str3) {
        try {
            SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences(str, 0).edit();
            sharedPreferences$EditorEdit.putString(str2, str3);
            a(sharedPreferences$EditorEdit);
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "setPrefsStr");
        }
    }

    private static void b(SharedPreferences$Editor sharedPreferences$Editor) {
        try {
            new gx$1(sharedPreferences$Editor).execute(null, null, null);
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "commit1");
        }
    }

    private static String b(Context context, String str, String str2, String str3) {
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "getPrefsInt");
            return str3;
        }
    }

    public static boolean b(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, true);
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "getPrefsBoolean");
            return true;
        }
    }

    public static String a(Context context) {
        return context == null ? "00:00:00:00:00:00" : b(context, "pref", "smac", "00:00:00:00:00:00");
    }

    public static void a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        a(context, "pref", "smac", str);
    }

    public static int a(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, 200);
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "getPrefsInt");
            return 200;
        }
    }

    private static void a(SharedPreferences$Editor sharedPreferences$Editor) {
        if (sharedPreferences$Editor == null) {
            return;
        }
        sharedPreferences$Editor.apply();
    }
}
