package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$b0$a implements dr2$j {
    public static final dr2$b0$a a = new dr2$b0$a();

    public static dr2$b0$a h() {
        return a;
    }

    @Override // defpackage.dr2$j
    public dr2$o a() {
        return dr2$o.WEAK;
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ void b(dr2$m dr2_m, dr2$i dr2_i, Object obj) {
        k((dr2$c0) dr2_m, (dr2$b0) dr2_i, obj);
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ dr2$i c(dr2$m dr2_m, Object obj, int i, dr2$i dr2_i) {
        return i((dr2$c0) dr2_m, obj, i, (dr2$b0) dr2_i);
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
        return g((dr2$c0) dr2_m, (dr2$b0) dr2_i, (dr2$b0) dr2_i2);
    }

    public dr2$b0 g(dr2$c0 dr2_c0, dr2$b0 dr2_b0, dr2$b0 dr2_b1) {
        Object key = dr2_b0.getKey();
        if (key == null || dr2$m.isCollected(dr2_b0)) {
            return null;
        }
        dr2$b0 dr2_b0I = i(dr2_c0, key, dr2_b0.a, dr2_b1);
        dr2$b0.e(dr2_b0I, dr2$b0.d(dr2_b0).b(dr2$c0.access$1500(dr2_c0), dr2_b0I));
        return dr2_b0I;
    }

    public dr2$b0 i(dr2$c0 dr2_c0, Object obj, int i, dr2$b0 dr2_b0) {
        return dr2_b0 == null ? new dr2$b0(dr2$c0.access$1600(dr2_c0), obj, i) : new dr2$b0$b(dr2$c0.access$1600(dr2_c0), obj, i, dr2_b0);
    }

    public dr2$c0 j(dr2 dr2Var, int i) {
        return new dr2$c0(dr2Var, i);
    }

    public void k(dr2$c0 dr2_c0, dr2$b0 dr2_b0, Object obj) {
        dr2$e0 dr2_e0D = dr2$b0.d(dr2_b0);
        dr2$b0.e(dr2_b0, new dr2$f0(dr2$c0.access$1500(dr2_c0), obj, dr2_b0));
        dr2_e0D.clear();
    }
}
