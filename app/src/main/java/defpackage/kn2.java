package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class kn2 implements fh1 {
    public final iz3 a;
    public final iz3 b;
    public final iz3 c;
    public final iz3 d;

    public kn2(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3, iz3 iz3Var4) {
        this.a = iz3Var;
        this.b = iz3Var2;
        this.c = iz3Var3;
        this.d = iz3Var4;
    }

    public static kn2 a(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3, iz3 iz3Var4) {
        return new kn2(iz3Var, iz3Var2, iz3Var3, iz3Var4);
    }

    public static jn2 c(ha0 ha0Var, la0 la0Var, boolean z, boolean z2) {
        return new jn2(ha0Var, la0Var, z, z2);
    }

    public jn2 b() {
        return c((ha0) this.a.get(), (la0) this.b.get(), ((Boolean) this.c.get()).booleanValue(), ((Boolean) this.d.get()).booleanValue());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
