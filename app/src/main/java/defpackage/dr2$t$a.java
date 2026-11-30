package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$t$a implements dr2$j {
    public static final dr2$t$a a = new dr2$t$a();

    public static dr2$t$a h() {
        return a;
    }

    @Override // defpackage.dr2$j
    public dr2$o a() {
        return dr2$o.WEAK;
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ void b(dr2$m dr2_m, dr2$i dr2_i, Object obj) {
        k((dr2$u) dr2_m, (dr2$t) dr2_i, obj);
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ dr2$i c(dr2$m dr2_m, Object obj, int i, dr2$i dr2_i) {
        return i((dr2$u) dr2_m, obj, i, (dr2$t) dr2_i);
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
        return g((dr2$u) dr2_m, (dr2$t) dr2_i, (dr2$t) dr2_i2);
    }

    public dr2$t g(dr2$u dr2_u, dr2$t dr2_t, dr2$t dr2_t2) {
        if (dr2$m.isCollected(dr2_t)) {
            return null;
        }
        dr2$t dr2_tI = i(dr2_u, dr2_t.a, dr2_t.b, dr2_t2);
        dr2$t.e(dr2_tI, dr2$t.d(dr2_t).b(dr2$u.access$500(dr2_u), dr2_tI));
        return dr2_tI;
    }

    public dr2$t i(dr2$u dr2_u, Object obj, int i, dr2$t dr2_t) {
        return dr2_t == null ? new dr2$t(obj, i, null) : new dr2$t$b(obj, i, dr2_t);
    }

    public dr2$u j(dr2 dr2Var, int i) {
        return new dr2$u(dr2Var, i);
    }

    public void k(dr2$u dr2_u, dr2$t dr2_t, Object obj) {
        dr2$e0 dr2_e0D = dr2$t.d(dr2_t);
        dr2$t.e(dr2_t, new dr2$f0(dr2$u.access$500(dr2_u), obj, dr2_t));
        dr2_e0D.clear();
    }
}
