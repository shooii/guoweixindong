package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.os.Looper;
import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dm {
    public static final String a = "/a/";
    static final String b = "b";
    static final String c = "c";
    static final String d = "d";
    static final String e = "i";
    public static final String f = "g";
    public static final String g = "h";
    public static final String h = "e";
    public static final String i = "f";
    public static final String j = "j";

    public static boolean a(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                for (String str2 : str.split("\n")) {
                    String strTrim = str2.trim();
                    if (a(strTrim)) {
                        return false;
                    }
                    if (b(strArr, strTrim)) {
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
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static String c(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + a + str;
    }

    public static List<da> c(Context context) {
        List<da> listA = null;
        try {
            synchronized (Looper.getMainLooper()) {
                listA = new dy(context, false).a();
            }
            return listA;
        } catch (Throwable th) {
            th.printStackTrace();
            return listA;
        }
    }

    public static void a(Context context, String str, String str2) {
        SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        sharedPreferences$EditorEdit.putString(str, str2);
        sharedPreferences$EditorEdit.apply();
    }

    public static String a(Context context) {
        return c(context, e);
    }

    public static String a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.contains("uncaughtException");
    }

    public static void b(Context context) {
        try {
            ExecutorService executorServiceD = Cdo.d();
            if (executorServiceD != null && !executorServiceD.isShutdown()) {
                executorServiceD.submit(new dm$1(context));
            }
        } catch (Throwable th) {
            Cdo.c(th, "Lg", "proL");
        }
    }

    public static void b(Context context, String str) {
        SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        sharedPreferences$EditorEdit.remove(str);
        sharedPreferences$EditorEdit.apply();
    }
}
