package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$p$a implements dr2$j {
    public static final dr2$p$a a = new dr2$p$a();

    public static dr2$p$a h() {
        return a;
    }

    @Override // defpackage.dr2$j
    public dr2$o a() {
        return dr2$o.STRONG;
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ void b(dr2$m dr2_m, dr2$i dr2_i, Object obj) {
        k((dr2$q) dr2_m, (dr2$p) dr2_i, (cr2$a) obj);
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ dr2$i c(dr2$m dr2_m, Object obj, int i, dr2$i dr2_i) {
        return i((dr2$q) dr2_m, obj, i, (dr2$p) dr2_i);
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
        return g((dr2$q) dr2_m, (dr2$p) dr2_i, (dr2$p) dr2_i2);
    }

    public dr2$p g(dr2$q dr2_q, dr2$p dr2_p, dr2$p dr2_p2) {
        return i(dr2_q, dr2_p.a, dr2_p.b, dr2_p2);
    }

    public dr2$p i(dr2$q dr2_q, Object obj, int i, dr2$p dr2_p) {
        return dr2_p == null ? new dr2$p(obj, i, null) : new dr2$p$b(obj, i, dr2_p);
    }

    public dr2$q j(dr2 dr2Var, int i) {
        return new dr2$q(dr2Var, i);
    }

    public void k(dr2$q dr2_q, dr2$p dr2_p, cr2$a cr2_a) {
    }
}
