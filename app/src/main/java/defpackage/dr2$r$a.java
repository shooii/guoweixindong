package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$r$a implements dr2$j {
    public static final dr2$r$a a = new dr2$r$a();

    public static dr2$r$a h() {
        return a;
    }

    @Override // defpackage.dr2$j
    public dr2$o a() {
        return dr2$o.STRONG;
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ void b(dr2$m dr2_m, dr2$i dr2_i, Object obj) {
        k((dr2$s) dr2_m, (dr2$r) dr2_i, obj);
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ dr2$i c(dr2$m dr2_m, Object obj, int i, dr2$i dr2_i) {
        return i((dr2$s) dr2_m, obj, i, (dr2$r) dr2_i);
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ dr2$m d(dr2 dr2Var, int i) {
        return j(dr2Var, i);
    }

    @Override // defpackage.dr2$j
    public dr2$o e() {
        return dr2$o.STRONG;
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ dr2$i f(dr2$m dr2_m, dr2$i dr2_i, dr2$i dr2_i2) {
        return g((dr2$s) dr2_m, (dr2$r) dr2_i, (dr2$r) dr2_i2);
    }

    public dr2$r g(dr2$s dr2_s, dr2$r dr2_r, dr2$r dr2_r2) {
        dr2$r dr2_rI = i(dr2_s, dr2_r.a, dr2_r.b, dr2_r2);
        dr2$r.e(dr2_rI, dr2$r.d(dr2_r));
        return dr2_rI;
    }

    public dr2$r i(dr2$s dr2_s, Object obj, int i, dr2$r dr2_r) {
        return dr2_r == null ? new dr2$r(obj, i, null) : new dr2$r$b(obj, i, dr2_r);
    }

    public dr2$s j(dr2 dr2Var, int i) {
        return new dr2$s(dr2Var, i);
    }

    public void k(dr2$s dr2_s, dr2$r dr2_r, Object obj) {
        dr2$r.e(dr2_r, obj);
    }
}
