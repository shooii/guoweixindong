package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.be;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b {
    private static b a;
    private static Context b;
    private static String c;
    private static final String d = be.b().b(be.m);

    private SharedPreferences e() {
        Context context = b;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(d + c, 0);
    }

    public String[] a() {
        SharedPreferences sharedPreferencesE = e();
        if (sharedPreferencesE != null) {
            String string = sharedPreferencesE.getString("au_p", null);
            String string2 = sharedPreferencesE.getString("au_u", null);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                return new String[]{string, string2};
            }
        }
        return null;
    }

    public void b() {
        SharedPreferences sharedPreferencesE = e();
        if (sharedPreferencesE != null) {
            sharedPreferencesE.edit().remove("au_p").remove("au_u").commit();
        }
    }

    public String c() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    public int d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences$Editor sharedPreferences$EditorEdit = e().edit();
        sharedPreferences$EditorEdit.putString("au_p", str);
        sharedPreferences$EditorEdit.putString("au_u", str2);
        sharedPreferences$EditorEdit.commit();
    }

    public static synchronized b a(Context context) {
        try {
            Context applicationContext = b;
            if (applicationContext == null && context != null) {
                applicationContext = context.getApplicationContext();
                b = applicationContext;
            }
            if (applicationContext != null) {
                c = context.getPackageName();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b$a.a();
    }

    public void a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    public void a(int i) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i).commit();
        }
    }

    public static String a(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null) {
            return "";
        }
        return sharedPreferences.getString(str2, "");
    }

    public static void a(Context context, String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        SharedPreferences$Editor sharedPreferences$EditorEdit;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null || (sharedPreferences$EditorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        sharedPreferences$EditorEdit.putString(str2, str3);
        sharedPreferences$EditorEdit.commit();
    }

    public static void a(Context context, String str) {
        SharedPreferences$Editor sharedPreferences$EditorEdit = context.getApplicationContext().getSharedPreferences(str, 0).edit();
        sharedPreferences$EditorEdit.remove(AnalyticsConfig.DEBUG_KEY);
        sharedPreferences$EditorEdit.remove(AnalyticsConfig.RTD_PERIOD);
        sharedPreferences$EditorEdit.remove(AnalyticsConfig.RTD_START_TIME);
        sharedPreferences$EditorEdit.clear();
        sharedPreferences$EditorEdit.commit();
    }
}
