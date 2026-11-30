package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pa2 implements fh1 {
    public final iz3 a;

    public pa2(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static pa2 a(iz3 iz3Var) {
        return new pa2(iz3Var);
    }

    public static oa2 c(x94 x94Var) {
        return new oa2(x94Var);
    }

    public oa2 b() {
        return c((x94) this.a.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
