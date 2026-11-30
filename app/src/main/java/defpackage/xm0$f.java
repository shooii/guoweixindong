package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class xm0$f implements iz0 {
    public final String a;
    public final xm0$c b;
    public final xm0$f c;
    public iz3 d;
    public iz3 e;
    public iz3 f;
    public iz3 g;
    public iz3 h;
    public iz3 i;
    public iz3 j;
    public iz3 k;

    public xm0$f(xm0$c xm0_c, String str) {
        this.c = this;
        this.b = xm0_c;
        this.a = str;
        d(str);
    }

    public static /* synthetic */ xm0$c b(xm0$f xm0_f) {
        return xm0_f.b;
    }

    public static /* synthetic */ xm0$f c(xm0$f xm0_f) {
        return xm0_f.c;
    }

    @Override // defpackage.iz0
    public u94 a() {
        return (u94) this.i.get();
    }

    public final void d(String str) {
        fh1 fh1VarA = v92.a(str);
        this.d = fh1VarA;
        this.e = m01.a(fh1VarA, xm0$c.e(this.b));
        this.f = new xm0$f$a(this);
        this.g = pi0.a(xm0$c.b(this.b), this.f, xm0$c.f(this.b));
        iz3 iz3VarB = a31.b(o01.a());
        this.h = iz3VarB;
        this.i = a31.b(w94.a(this.e, this.g, iz3VarB, xm0$c.c(this.b)));
        this.j = a31.b(n01.a(this.h));
        this.k = p01.a(ib0.a());
    }

    public /* synthetic */ xm0$f(xm0$c xm0_c, String str, xm0$a xm0_a) {
        this(xm0_c, str);
    }
}
