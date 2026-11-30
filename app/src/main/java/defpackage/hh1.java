package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class hh1 {
    public static final hh1$g a = new hh1$a();

    public static rv3 a(rv3 rv3Var, hh1$d hh1_d) {
        return b(rv3Var, hh1_d, c());
    }

    public static rv3 b(rv3 rv3Var, hh1$d hh1_d, hh1$g hh1_g) {
        return new hh1$e(rv3Var, hh1_d, hh1_g);
    }

    public static hh1$g c() {
        return a;
    }

    public static rv3 d(int i, hh1$d hh1_d) {
        return a(new vv3(i), hh1_d);
    }

    public static rv3 e() {
        return f(20);
    }

    public static rv3 f(int i) {
        return b(new vv3(i), new hh1$b(), new hh1$c());
    }
}
