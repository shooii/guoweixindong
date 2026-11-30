package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kv$c implements pn0$a {
    public hv a;
    public on0$a c;
    public boolean e;
    public pn0$a f;
    public int g;
    public int h;
    public pn0$a b = new dp1$a();
    public qv d = qv.a;

    @Override // defpackage.pn0$a
    public /* bridge */ /* synthetic */ pn0 a() {
        return b();
    }

    public kv b() {
        pn0$a pn0_a = this.f;
        return c(pn0_a != null ? pn0_a.a() : null, this.h, this.g);
    }

    public final kv c(pn0 pn0Var, int i, int i2) {
        on0 on0VarA;
        hv hvVar = (hv) fw3.n(this.a);
        if (this.e || pn0Var == null) {
            on0VarA = null;
        } else {
            on0$a on0_a = this.c;
            on0VarA = on0_a != null ? on0_a.a() : new jv$b().b(hvVar).a();
        }
        return new kv(hvVar, pn0Var, this.b.a(), on0VarA, this.d, i, null, i2, null, null);
    }

    public kv$c d(hv hvVar) {
        this.a = hvVar;
        return this;
    }

    public kv$c e(int i) {
        this.h = i;
        return this;
    }

    public kv$c f(pn0$a pn0_a) {
        this.f = pn0_a;
        return this;
    }
}
