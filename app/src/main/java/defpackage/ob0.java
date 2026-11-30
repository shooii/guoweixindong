package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ob0 implements fh1 {
    public final iz3 a;
    public final iz3 b;
    public final iz3 c;

    public ob0(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3) {
        this.a = iz3Var;
        this.b = iz3Var2;
        this.c = iz3Var3;
    }

    public static ob0 a(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3) {
        return new ob0(iz3Var, iz3Var2, iz3Var3);
    }

    public static cd2 c(int i, iz3 iz3Var, iz3 iz3Var2) {
        return (cd2) bw3.d(bb0$c.m(i, iz3Var, iz3Var2));
    }

    public cd2 b() {
        return c(((Integer) this.a.get()).intValue(), this.b, this.c);
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
