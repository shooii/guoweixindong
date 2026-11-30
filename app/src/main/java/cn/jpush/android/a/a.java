package cn.jpush.android.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    private static SharedPreferences a;

    public static void a(String str, boolean z) {
        SharedPreferences sharedPreferences = a;
        if (sharedPreferences != null) {
            SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferences.edit();
            sharedPreferences$EditorEdit.putBoolean(str, false);
            sharedPreferences$EditorEdit.apply();
        }
    }

    public static Boolean b(String str, boolean z) {
        SharedPreferences sharedPreferences = a;
        return sharedPreferences != null ? Boolean.valueOf(sharedPreferences.getBoolean(str, true)) : Boolean.TRUE;
    }

    public static void a(String str, String str2) {
        SharedPreferences sharedPreferences = a;
        if (sharedPreferences != null) {
            SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferences.edit();
            sharedPreferences$EditorEdit.putString(str, str2);
            sharedPreferences$EditorEdit.apply();
        }
    }

    public static void a(Context context) {
        if (a == null) {
            a = context.getSharedPreferences("asus_push_sdk_preferences", 0);
        }
    }

    public static String b(String str, String str2) {
        SharedPreferences sharedPreferences = a;
        return sharedPreferences != null ? sharedPreferences.getString(str, str2) : str2;
    }
}
