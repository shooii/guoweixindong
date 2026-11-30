package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ec0 implements fh1 {
    public final iz3 a;
    public final iz3 b;
    public final iz3 c;
    public final iz3 d;
    public final iz3 e;

    public ec0(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3, iz3 iz3Var4, iz3 iz3Var5) {
        this.a = iz3Var;
        this.b = iz3Var2;
        this.c = iz3Var3;
        this.d = iz3Var4;
        this.e = iz3Var5;
    }

    public static ec0 a(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3, iz3 iz3Var4, iz3 iz3Var5) {
        return new ec0(iz3Var, iz3Var2, iz3Var3, iz3Var4, iz3Var5);
    }

    public static dc0 c(o94 o94Var, hi3 hi3Var, hi3 hi3Var2, en2 en2Var, zc4 zc4Var) {
        return new dc0(o94Var, hi3Var, hi3Var2, en2Var, zc4Var);
    }

    public dc0 b() {
        return c((o94) this.a.get(), (hi3) this.b.get(), (hi3) this.c.get(), (en2) this.d.get(), (zc4) this.e.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
