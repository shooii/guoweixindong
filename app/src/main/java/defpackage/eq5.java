package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class eq5 {
    public static int a(Context context, String str, String str2, int i) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, i);
        } catch (Throwable th) {
            xp5.h(th, "SpUtil", "getPrefsInt");
            return i;
        }
    }

    public static long b(Context context, String str, String str2, long j) {
        try {
            return context.getSharedPreferences(str, 0).getLong(str2, j);
        } catch (Throwable th) {
            xp5.h(th, "SpUtil", "getPrefsLong");
            return j;
        }
    }

    public static SharedPreferences$Editor c(Context context, String str) {
        return context.getSharedPreferences(str, 0).edit();
    }

    public static String d(Context context) {
        return context == null ? "00:00:00:00:00:00" : e(context, "pref", "smac", "00:00:00:00:00:00");
    }

    public static String e(Context context, String str, String str2, String str3) {
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            xp5.h(th, "SpUtil", "getPrefsInt");
            return str3;
        }
    }

    public static void f(SharedPreferences$Editor sharedPreferences$Editor) {
        if (sharedPreferences$Editor == null) {
            return;
        }
        sharedPreferences$Editor.apply();
    }

    public static void g(SharedPreferences$Editor sharedPreferences$Editor, String str) {
        try {
            sharedPreferences$Editor.remove(str);
        } catch (Throwable th) {
            xp5.h(th, "SpUtil", "setPrefsLong");
        }
    }

    public static void h(SharedPreferences$Editor sharedPreferences$Editor, String str, int i) {
        try {
            sharedPreferences$Editor.putInt(str, i);
        } catch (Throwable th) {
            xp5.h(th, "SpUtil", "setPrefsInt");
        }
    }

    public static void i(SharedPreferences$Editor sharedPreferences$Editor, String str, long j) {
        try {
            sharedPreferences$Editor.putLong(str, j);
        } catch (Throwable th) {
            xp5.h(th, "SpUtil", "setPrefsLong");
        }
    }

    public static void j(SharedPreferences$Editor sharedPreferences$Editor, String str, String str2) {
        try {
            sharedPreferences$Editor.putString(str, str2);
        } catch (Throwable th) {
            xp5.h(th, "SpUtil", "setPrefsStr");
        }
    }

    public static void k(SharedPreferences$Editor sharedPreferences$Editor, String str, boolean z) {
        try {
            sharedPreferences$Editor.putBoolean(str, z);
        } catch (Throwable th) {
            xp5.h(th, "SpUtil", "updatePrefsBoolean");
        }
    }

    public static boolean l(Context context, String str, String str2, boolean z) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, z);
        } catch (Throwable th) {
            xp5.h(th, "SpUtil", "getPrefsBoolean");
            return z;
        }
    }
}
