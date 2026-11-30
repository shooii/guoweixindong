package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class n01 implements fh1 {
    public final iz3 a;

    public n01(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static n01 a(iz3 iz3Var) {
        return new n01(iz3Var);
    }

    public static ii0 c(cq cqVar) {
        return (ii0) bw3.d(l01.b(cqVar));
    }

    public ii0 b() {
        return c((cq) this.a.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
