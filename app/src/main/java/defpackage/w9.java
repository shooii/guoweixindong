package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class w9 implements fh1 {
    public final iz3 a;

    public w9(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static w9 a(iz3 iz3Var) {
        return new w9(iz3Var);
    }

    public static v9 c(int i) {
        return new v9(i);
    }

    public v9 b() {
        return c(((Integer) this.a.get()).intValue());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
