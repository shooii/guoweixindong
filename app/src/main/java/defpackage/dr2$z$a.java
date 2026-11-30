package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$z$a implements dr2$j {
    public static final dr2$z$a a = new dr2$z$a();

    public static dr2$z$a h() {
        return a;
    }

    @Override // defpackage.dr2$j
    public dr2$o a() {
        return dr2$o.STRONG;
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ void b(dr2$m dr2_m, dr2$i dr2_i, Object obj) {
        k((dr2$a0) dr2_m, (dr2$z) dr2_i, obj);
    }

    @Override // defpackage.dr2$j
    public /* bridge */ /* synthetic */ dr2$i c(dr2$m dr2_m, Object obj, int i, dr2$i dr2_i) {
        return i((dr2$a0) dr2_m, obj, i, (dr2$z) dr2_i);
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
        return g((dr2$a0) dr2_m, (dr2$z) dr2_i, (dr2$z) dr2_i2);
    }

    public dr2$z g(dr2$a0 dr2_a0, dr2$z dr2_z, dr2$z dr2_z2) {
        Object key = dr2_z.getKey();
        if (key == null) {
            return null;
        }
        dr2$z dr2_zI = i(dr2_a0, key, dr2_z.a, dr2_z2);
        dr2$z.e(dr2_zI, dr2$z.d(dr2_z));
        return dr2_zI;
    }

    public dr2$z i(dr2$a0 dr2_a0, Object obj, int i, dr2$z dr2_z) {
        return dr2_z == null ? new dr2$z(dr2$a0.access$1200(dr2_a0), obj, i, null) : new dr2$z$b(dr2$a0.access$1200(dr2_a0), obj, i, dr2_z, null);
    }

    public dr2$a0 j(dr2 dr2Var, int i) {
        return new dr2$a0(dr2Var, i);
    }

    public void k(dr2$a0 dr2_a0, dr2$z dr2_z, Object obj) {
        dr2$z.e(dr2_z, obj);
    }
}
