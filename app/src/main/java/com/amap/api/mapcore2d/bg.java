package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bg {
    private static bg a;
    private static SharedPreferences b;

    private bg() {
    }

    public static void a(Context context) {
        a = new bg();
        b = context.getSharedPreferences("amap_preferences", 0);
    }

    public static void b(String str, boolean z) {
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(str, z).commit();
        }
    }

    public void b(String str, int i) {
        SharedPreferences$Editor sharedPreferences$EditorEdit = b.edit();
        sharedPreferences$EditorEdit.putInt(str, i);
        sharedPreferences$EditorEdit.commit();
    }

    public static bg a() {
        bg bgVar = a;
        if (bgVar != null) {
            return bgVar;
        }
        bg bgVar2 = new bg();
        a = bgVar2;
        return bgVar2;
    }

    public static String a(String str) {
        return b.getString(str, null);
    }

    public void b(String str, String str2) {
        SharedPreferences$Editor sharedPreferences$EditorEdit = b.edit();
        sharedPreferences$EditorEdit.putString(str, str2);
        sharedPreferences$EditorEdit.commit();
    }

    public static String a(String str, String str2) {
        return b.getString(str, str2);
    }

    public static boolean a(String str, boolean z) {
        return b.getBoolean(str, z);
    }

    public int a(String str, int i) {
        return b.getInt(str, i);
    }
}
