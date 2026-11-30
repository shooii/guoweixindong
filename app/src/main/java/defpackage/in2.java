package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class in2 implements fh1 {
    public final iz3 a;
    public final iz3 b;
    public final iz3 c;
    public final iz3 d;
    public final iz3 e;

    public in2(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3, iz3 iz3Var4, iz3 iz3Var5) {
        this.a = iz3Var;
        this.b = iz3Var2;
        this.c = iz3Var3;
        this.d = iz3Var4;
        this.e = iz3Var5;
    }

    public static in2 a(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3, iz3 iz3Var4, iz3 iz3Var5) {
        return new in2(iz3Var, iz3Var2, iz3Var3, iz3Var4, iz3Var5);
    }

    public static hn2 c(ha0 ha0Var, la0 la0Var, int i, int i2, boolean z) {
        return new hn2(ha0Var, la0Var, i, i2, z);
    }

    public hn2 b() {
        return c((ha0) this.a.get(), (la0) this.b.get(), ((Integer) this.c.get()).intValue(), ((Integer) this.d.get()).intValue(), ((Boolean) this.e.get()).booleanValue());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
