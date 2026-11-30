package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class wn2 {
    public static int a = 3;

    public static void a(String str, String str2) {
        g(k(str), 3);
    }

    public static void b(String str, String str2, Throwable th) {
        g(k(str), 3);
    }

    public static void c(String str, String str2) {
        String strK = k(str);
        if (g(strK, 6)) {
            Log.e(strK, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        String strK = k(str);
        if (g(strK, 6)) {
            Log.e(strK, str2, th);
        }
    }

    public static void e(String str, String str2) {
        g(k(str), 4);
    }

    public static boolean f(String str) {
        return g(k(str), 3);
    }

    public static boolean g(String str, int i) {
        return a <= i || Log.isLoggable(str, i);
    }

    public static boolean h(String str) {
        return g(k(str), 2);
    }

    public static void i() {
        a = 3;
    }

    public static void j(int i) {
        a = i;
    }

    public static void l(String str, String str2) {
        String strK = k(str);
        if (g(strK, 5)) {
            Log.w(strK, str2);
        }
    }

    public static void m(String str, String str2, Throwable th) {
        String strK = k(str);
        if (g(strK, 5)) {
            Log.w(strK, str2, th);
        }
    }

    public static String k(String str) {
        return str;
    }
}
