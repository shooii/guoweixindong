package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ma0 implements fh1 {
    public final iz3 a;
    public final iz3 b;

    public ma0(iz3 iz3Var, iz3 iz3Var2) {
        this.a = iz3Var;
        this.b = iz3Var2;
    }

    public static ma0 a(iz3 iz3Var, iz3 iz3Var2) {
        return new ma0(iz3Var, iz3Var2);
    }

    public static la0 c(ja0 ja0Var, String[][] strArr) {
        return new la0(ja0Var, strArr);
    }

    public la0 b() {
        return c((ja0) this.a.get(), (String[][]) this.b.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
