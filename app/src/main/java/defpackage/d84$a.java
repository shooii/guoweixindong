package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d84$a {
    public final d84 a;
    public long b;

    public d84$a(d84 d84Var) {
        this.a = d84Var;
        this.b = d84Var.a();
    }

    public d84 a() {
        d84 d84Var = this.a;
        return d84Var instanceof e84 ? ((e84) d84Var).c(this.b) : new lz4(this.b, this.a);
    }
}
