package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.os.Looper;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.util.List;
import java.util.Vector;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cq {
    public static final String a = "/a/";
    static final String b = "b";
    static final String c = "c";
    static final String d = "d";
    public static String e = "s";
    public static final String f = "g";
    public static final String g = "h";
    public static final String h = "e";
    public static final String i = "f";
    public static final String j = "j";
    public static final String k = "k";
    private static long l;
    private static Vector<cc> m = new Vector<>();

    public static boolean a(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                String[] strArrSplit = str.split("\n");
                for (String str2 : strArrSplit) {
                    String strTrim = str2.trim();
                    if (!TextUtils.isEmpty(strTrim) && strTrim.startsWith("at ") && strTrim.contains("uncaughtException")) {
                        return false;
                    }
                }
                for (String str3 : strArrSplit) {
                    if (b(strArr, str3.trim())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static boolean b(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                for (String str2 : strArr) {
                    str = str.trim();
                    if (str.startsWith("at ")) {
                        if (str.contains(str2 + ".") && str.endsWith(")") && !str.contains("uncaughtException")) {
                            return true;
                        }
                    }
                }
                return false;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static String c(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + a + str;
    }

    public static void a(Context context, String str, String str2) {
        SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        sharedPreferences$EditorEdit.putString(str, str2);
        sharedPreferences$EditorEdit.apply();
    }

    public static void b(Context context, String str) {
        SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        sharedPreferences$EditorEdit.remove(str);
        sharedPreferences$EditorEdit.apply();
    }

    public static void a(Context context) {
        try {
            if (System.currentTimeMillis() - l < JConstants.MIN) {
                return;
            }
            l = System.currentTimeMillis();
            ek.a().b(new cq$1(context));
        } catch (Throwable th) {
            cs.c(th, "Lg", "proL");
        }
    }

    public static void a(cc ccVar) {
        try {
            synchronized (Looper.getMainLooper()) {
                try {
                    if (ccVar == null) {
                        return;
                    }
                    if (m.contains(ccVar)) {
                        return;
                    }
                    m.add(ccVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static List<cc> a() {
        Vector<cc> vector;
        try {
            synchronized (Looper.getMainLooper()) {
                vector = m;
            }
            return vector;
        } catch (Throwable th) {
            th.printStackTrace();
            return m;
        }
    }

    public static String a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }
}
