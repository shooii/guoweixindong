package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.os.Looper;
import android.text.TextUtils;
import java.util.List;
import java.util.Vector;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class yj5 {
    public static final String a = "/a/";
    public static final String b = "b";
    public static final String c = "c";
    public static final String d = "d";
    public static final String e = "e";
    public static final String f = "f";
    public static final String g = "k";
    public static long h;
    public static Vector i = new Vector();

    public static String a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }

    public static List b() {
        Vector vector;
        try {
            synchronized (Looper.getMainLooper()) {
                vector = i;
            }
            return vector;
        } catch (Throwable th) {
            th.printStackTrace();
            return i;
        }
    }

    public static void c(Context context) {
        try {
            if (System.currentTimeMillis() - h < 60000) {
                return;
            }
            h = System.currentTimeMillis();
            jm5.f().d(new yj5$a(context));
        } catch (Throwable th) {
            ak5.l(th, "Lg", "proL");
        }
    }

    public static void d(Context context, String str, String str2) {
        SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        sharedPreferences$EditorEdit.putString(str, str2);
        sharedPreferences$EditorEdit.apply();
    }

    public static void e(er5 er5Var) {
        try {
            synchronized (Looper.getMainLooper()) {
                if (er5Var != null) {
                    try {
                        if (!i.contains(er5Var)) {
                            i.add(er5Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean f(String[] strArr, String str) {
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
                    if (h(strArr, str3.trim())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static void g(Context context, String str) {
        SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        sharedPreferences$EditorEdit.remove(str);
        sharedPreferences$EditorEdit.apply();
    }

    public static boolean h(String[] strArr, String str) {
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

    public static String i(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + a + str;
    }
}
