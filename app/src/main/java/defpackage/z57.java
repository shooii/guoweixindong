package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class z57 {
    public Long a;
    public v67 b;
    public Boolean c;
    public Boolean d;
    public Boolean e;

    public static /* bridge */ /* synthetic */ v67 g(z57 z57Var) {
        return z57Var.b;
    }

    public static /* bridge */ /* synthetic */ Boolean h(z57 z57Var) {
        return z57Var.d;
    }

    public static /* bridge */ /* synthetic */ Boolean i(z57 z57Var) {
        return z57Var.e;
    }

    public static /* bridge */ /* synthetic */ Boolean j(z57 z57Var) {
        return z57Var.c;
    }

    public static /* bridge */ /* synthetic */ Long k(z57 z57Var) {
        return z57Var.a;
    }

    public final z57 a(Boolean bool) {
        this.d = bool;
        return this;
    }

    public final z57 b(Boolean bool) {
        this.e = bool;
        return this;
    }

    public final z57 c(Long l) {
        this.a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final z57 d(v67 v67Var) {
        this.b = v67Var;
        return this;
    }

    public final z57 e(Boolean bool) {
        this.c = bool;
        return this;
    }

    public final b67 f() {
        return new b67(this, null);
    }
}
