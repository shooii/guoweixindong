package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class v15 {
    public static void a(String str) {
        w15.a(e(str));
    }

    public static void b() {
        w15.b();
    }

    public static boolean c() {
        return x15.a();
    }

    public static void d(String str, int i) {
        x15.b(e(str), i);
    }

    public static String e(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
