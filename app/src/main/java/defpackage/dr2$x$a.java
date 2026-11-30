package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$x$a implements dr2$j {
    public static final dr2$x$a a = new dr2$x$a();

    public static dr2$x$a h() {
        return a;
    }

    @Override // defpackage.dr2$j
    public dr2$o a() {
        return dr2$o.STRONG;
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ void b(dr2$m dr2_m, dr2$i dr2_i, Object obj) {
        k((dr2$y) dr2_m, (dr2$x) dr2_i, (cr2$a) obj);
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ dr2$i c(dr2$m dr2_m, Object obj, int i, dr2$i dr2_i) {
        return i((dr2$y) dr2_m, obj, i, (dr2$x) dr2_i);
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ dr2$m d(dr2 dr2Var, int i) {
        return j(dr2Var, i);
    }

    @Override // defpackage.dr2$j
    public dr2$o e() {
        return dr2$o.WEAK;
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ dr2$i f(dr2$m dr2_m, dr2$i dr2_i, dr2$i dr2_i2) {
        return g((dr2$y) dr2_m, (dr2$x) dr2_i, (dr2$x) dr2_i2);
    }

    public dr2$x g(dr2$y dr2_y, dr2$x dr2_x, dr2$x dr2_x2) {
        Object key = dr2_x.getKey();
        if (key == null) {
            return null;
        }
        return i(dr2_y, key, dr2_x.a, dr2_x2);
    }

    public dr2$x i(dr2$y dr2_y, Object obj, int i, dr2$x dr2_x) {
        return dr2_x == null ? new dr2$x(dr2$y.access$800(dr2_y), obj, i, null) : new dr2$x$b(dr2$y.access$800(dr2_y), obj, i, dr2_x, null);
    }

    public dr2$y j(dr2 dr2Var, int i) {
        return new dr2$y(dr2Var, i);
    }

    public void k(dr2$y dr2_y, dr2$x dr2_x, cr2$a cr2_a) {
    }
}
