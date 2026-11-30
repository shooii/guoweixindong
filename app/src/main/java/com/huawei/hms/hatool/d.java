package com.huawei.hms.hatool;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d {
    public static void a(Context context, String str, String... strArr) {
        if (context == null || TextUtils.isEmpty(str)) {
            v.f("hmsSdk", "clearData(): parameter error.context,spname");
            return;
        }
        if (strArr == null) {
            v.f("hmsSdk", "clearData(): No data need to be deleted,keys is null");
            return;
        }
        SharedPreferences sharedPreferencesB = b(context, str);
        if (sharedPreferencesB != null) {
            SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferencesB.edit();
            if (strArr.length == 0) {
                sharedPreferences$EditorEdit.clear();
                sharedPreferences$EditorEdit.commit();
                return;
            }
            for (String str2 : strArr) {
                if (sharedPreferencesB.contains(str2)) {
                    sharedPreferences$EditorEdit.remove(str2);
                    sharedPreferences$EditorEdit.commit();
                }
            }
        }
    }

    public static void b(Context context, String str, String str2, long j) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            v.f("hmsSdk", "context is null or spName empty or spkey is empty");
            return;
        }
        SharedPreferences sharedPreferencesB = b(context, str);
        if (sharedPreferencesB != null) {
            SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferencesB.edit();
            sharedPreferences$EditorEdit.putLong(str2, j);
            sharedPreferences$EditorEdit.commit();
        }
    }

    public static String c(Context context, String str) {
        String packageName = context.getPackageName();
        String strN = a1.n("_hms_config_tag", "oper");
        if (TextUtils.isEmpty(strN)) {
            return "hms_" + str + BundleUtil.UNDERLINE_TAG + packageName;
        }
        return "hms_" + str + BundleUtil.UNDERLINE_TAG + packageName + BundleUtil.UNDERLINE_TAG + strN;
    }

    private static SharedPreferences b(Context context, String str) {
        return context.getSharedPreferences(c(context, str), 0);
    }

    public static void b(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            v.e("hmsSdk", "context is null or spName empty or spkey is empty");
            return;
        }
        SharedPreferences sharedPreferencesB = b(context, str);
        if (sharedPreferencesB != null) {
            SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferencesB.edit();
            sharedPreferences$EditorEdit.putString(str2, str3);
            sharedPreferences$EditorEdit.commit();
        }
    }

    public static String a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            v.f("hmsSdk", "context is null or spName empty or spkey is empty");
            return str3;
        }
        SharedPreferences sharedPreferencesB = b(context, str);
        return sharedPreferencesB != null ? sharedPreferencesB.getString(str2, str3) : str3;
    }

    public static Map<String, ?> a(Context context, String str) {
        return b(context, str).getAll();
    }

    public static long a(Context context, String str, String str2, long j) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            v.f("hmsSdk", "context is null or spName empty or spkey is empty");
            return j;
        }
        SharedPreferences sharedPreferencesB = b(context, str);
        return sharedPreferencesB != null ? sharedPreferencesB.getLong(str2, j) : j;
    }
}
