package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class lf6 {
    public tf6 a;
    public Integer b;
    public o57 c;

    public static /* bridge */ /* synthetic */ tf6 d(lf6 lf6Var) {
        return lf6Var.a;
    }

    public static /* bridge */ /* synthetic */ o57 f(lf6 lf6Var) {
        return lf6Var.c;
    }

    public static /* bridge */ /* synthetic */ Integer g(lf6 lf6Var) {
        return lf6Var.b;
    }

    public final lf6 a(Integer num) {
        this.b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final lf6 b(o57 o57Var) {
        this.c = o57Var;
        return this;
    }

    public final lf6 c(tf6 tf6Var) {
        this.a = tf6Var;
        return this;
    }

    public final zf6 e() {
        return new zf6(this, null);
    }
}
