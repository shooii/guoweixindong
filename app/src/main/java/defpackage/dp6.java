package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dp6 {
    public Long a;
    public gp6 b;
    public oo6 c;
    public Integer d;
    public Integer e;
    public Integer f;
    public Integer g;

    public static /* bridge */ /* synthetic */ oo6 a(dp6 dp6Var) {
        return dp6Var.c;
    }

    public static /* bridge */ /* synthetic */ gp6 i(dp6 dp6Var) {
        return dp6Var.b;
    }

    public static /* bridge */ /* synthetic */ Integer k(dp6 dp6Var) {
        return dp6Var.d;
    }

    public static /* bridge */ /* synthetic */ Integer l(dp6 dp6Var) {
        return dp6Var.f;
    }

    public static /* bridge */ /* synthetic */ Integer m(dp6 dp6Var) {
        return dp6Var.e;
    }

    public static /* bridge */ /* synthetic */ Integer n(dp6 dp6Var) {
        return dp6Var.g;
    }

    public static /* bridge */ /* synthetic */ Long o(dp6 dp6Var) {
        return dp6Var.a;
    }

    public final dp6 b(Long l) {
        this.a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final dp6 c(Integer num) {
        this.d = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final dp6 d(oo6 oo6Var) {
        this.c = oo6Var;
        return this;
    }

    public final dp6 e(Integer num) {
        this.f = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final dp6 f(gp6 gp6Var) {
        this.b = gp6Var;
        return this;
    }

    public final dp6 g(Integer num) {
        this.e = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final dp6 h(Integer num) {
        this.g = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final mp6 j() {
        return new mp6(this, null);
    }
}
