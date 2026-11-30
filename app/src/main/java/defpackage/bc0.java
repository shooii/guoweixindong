package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bc0 implements fh1 {
    public final iz3 a;

    public bc0(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static bc0 a(iz3 iz3Var) {
        return new bc0(iz3Var);
    }

    public static ac0 c(zc4 zc4Var) {
        return new ac0(zc4Var);
    }

    public ac0 b() {
        return c((zc4) this.a.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
