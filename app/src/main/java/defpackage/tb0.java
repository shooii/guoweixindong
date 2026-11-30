package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tb0 implements fh1 {
    public final iz3 a;
    public final iz3 b;

    public tb0(iz3 iz3Var, iz3 iz3Var2) {
        this.a = iz3Var;
        this.b = iz3Var2;
    }

    public static tb0 a(iz3 iz3Var, iz3 iz3Var2) {
        return new tb0(iz3Var, iz3Var2);
    }

    public static String[][] c(int i, int i2) {
        return (String[][]) bw3.d(bb0$c.r(i, i2));
    }

    public String[][] b() {
        return c(((Integer) this.a.get()).intValue(), ((Integer) this.b.get()).intValue());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
