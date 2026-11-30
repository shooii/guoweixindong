package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gc4 implements fh1 {
    public final iz3 a;
    public final iz3 b;

    public gc4(iz3 iz3Var, iz3 iz3Var2) {
        this.a = iz3Var;
        this.b = iz3Var2;
    }

    public static gc4 a(iz3 iz3Var, iz3 iz3Var2) {
        return new gc4(iz3Var, iz3Var2);
    }

    public static fc4 c(o94 o94Var, en2 en2Var) {
        return new fc4(o94Var, en2Var);
    }

    public fc4 b() {
        return c((o94) this.a.get(), (en2) this.b.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
