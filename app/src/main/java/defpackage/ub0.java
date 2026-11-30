package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ub0 implements fh1 {
    public final iz3 a;
    public final iz3 b;
    public final iz3 c;

    public ub0(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3) {
        this.a = iz3Var;
        this.b = iz3Var2;
        this.c = iz3Var3;
    }

    public static ub0 a(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3) {
        return new ub0(iz3Var, iz3Var2, iz3Var3);
    }

    public static String[][] c(int i, int i2, boolean z) {
        return (String[][]) bw3.d(bb0$c.s(i, i2, z));
    }

    public String[][] b() {
        return c(((Integer) this.a.get()).intValue(), ((Integer) this.b.get()).intValue(), ((Boolean) this.c.get()).booleanValue());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
