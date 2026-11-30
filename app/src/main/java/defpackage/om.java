package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class om implements fh1 {
    public final iz3 a;
    public final iz3 b;
    public final iz3 c;
    public final iz3 d;

    public om(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3, iz3 iz3Var4) {
        this.a = iz3Var;
        this.b = iz3Var2;
        this.c = iz3Var3;
        this.d = iz3Var4;
    }

    public static om a(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3, iz3 iz3Var4) {
        return new om(iz3Var, iz3Var2, iz3Var3, iz3Var4);
    }

    public static nm c(o94 o94Var, v9 v9Var, ma2 ma2Var, oa2 oa2Var) {
        return new nm(o94Var, v9Var, ma2Var, oa2Var);
    }

    public nm b() {
        return c((o94) this.a.get(), (v9) this.b.get(), (ma2) this.c.get(), (oa2) this.d.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
