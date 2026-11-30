package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class yg2 {
    public static final long a = wq1.a("year");
    public static final long b = wq1.a("month");
    public static final long c = wq1.a("day");
    public static final long d = wq1.a("hour");
    public static final long e = wq1.a("minute");
    public static final long f = wq1.a("second");
    public static final long g = wq1.a("millis");
    public static final long h = wq1.a("chronology");

    public static w63 a(Class cls) {
        return new yg2$a(cls);
    }

    public static be3 b(Class cls) {
        return new yg2$d(cls);
    }

    public static be3 c(Class cls) {
        return new yg2$e(cls);
    }

    public static w63 d(Class cls) {
        return new yg2$f(cls);
    }

    public static w63 e(Class cls) {
        return new yg2$g(cls);
    }

    public static w63 f(Class cls) {
        return new yg2$h(cls);
    }

    public static be3 g(Class cls, String str) {
        return new yg2$i(cls, str);
    }

    public static be3 h(Class cls, String str) {
        return new yg2$j(cls, str);
    }
}
