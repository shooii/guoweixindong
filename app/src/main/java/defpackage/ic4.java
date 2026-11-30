package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ic4 implements fh1 {
    public final iz3 a;
    public final iz3 b;

    public ic4(iz3 iz3Var, iz3 iz3Var2) {
        this.a = iz3Var;
        this.b = iz3Var2;
    }

    public static ic4 a(iz3 iz3Var, iz3 iz3Var2) {
        return new ic4(iz3Var, iz3Var2);
    }

    public static hc4 c(fc4 fc4Var, zc4 zc4Var) {
        return new hc4(fc4Var, zc4Var);
    }

    public hc4 b() {
        return c((fc4) this.a.get(), (zc4) this.b.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
