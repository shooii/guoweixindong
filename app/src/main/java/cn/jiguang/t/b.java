package cn.jiguang.t;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static String a = "D";

    static {
        try {
            if (b.class.getCanonicalName().startsWith("cn.p.jiguang")) {
                a = "D-P";
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, String str2) {
        a.a(a, str, true, 2, str2, null);
    }

    public static void b(String str, String str2) {
        a.a(a, str, true, 3, str2, null);
    }

    public static void c(String str, String str2) {
        a.a(a, str, false, 3, str2, null);
    }

    public static void d(String str, String str2) {
        a.a(a, str, false, 4, str2, null);
    }

    public static void e(String str, String str2) {
        a.a(a, str, true, 5, str2, null);
    }

    public static void f(String str, String str2) {
        a.a(a, str, false, 5, str2, null);
    }

    public static void g(String str, String str2) {
        a.a(a, str, true, 6, str2, null);
    }

    public static void a(String str, String str2, Throwable th) {
        a.a(a, str, true, 5, str2, th);
    }
}
