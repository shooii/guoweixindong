package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pi0 implements fh1 {
    public final iz3 a;
    public final iz3 b;
    public final iz3 c;

    public pi0(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3) {
        this.a = iz3Var;
        this.b = iz3Var2;
        this.c = iz3Var3;
    }

    public static pi0 a(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3) {
        return new pi0(iz3Var, iz3Var2, iz3Var3);
    }

    public static oi0 c(zb0 zb0Var, gi0 gi0Var, zc4 zc4Var) {
        return new oi0(zb0Var, gi0Var, zc4Var);
    }

    public oi0 b() {
        return c((zb0) this.a.get(), (gi0) this.b.get(), (zc4) this.c.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
