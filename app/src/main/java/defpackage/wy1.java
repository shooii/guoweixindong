package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class wy1 {
    public static final wy1$a b = new wy1$a(null);
    public static final wy1 c;
    public static final wy1 d;
    public static final wy1 e;
    public static final wy1 f;
    public final lj2 a = rj2.a(new vy1(this));

    static {
        l51 l51Var = l51.f;
        l51Var.getClass();
        c = new n51(l51Var);
        d = new ss1(60, 60);
        e = new ia5(ia5$b.PREVIEW);
        f = new t62(1);
    }

    public static int a(wy1 wy1Var) {
        return wy1Var.d(wy1Var.b());
    }

    public abstract li1 b();

    public boolean c(w40 w40Var, lf4 lf4Var) {
        w40Var.getClass();
        lf4Var.getClass();
        return true;
    }

    public final int d(li1 li1Var) {
        int i = wy1$b.a[li1Var.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        throw new a53();
    }
}
