package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tf6 {
    public final v67 a;
    public final Boolean c;
    public final td7 e;
    public final v66 f;
    public final v66 g;
    public final Boolean b = null;
    public final v57 d = null;

    public /* synthetic */ tf6(nf6 nf6Var, qf6 qf6Var) {
        this.a = nf6.i(nf6Var);
        this.c = nf6.k(nf6Var);
        this.e = nf6.j(nf6Var);
        this.f = nf6.a(nf6Var);
        this.g = nf6.b(nf6Var);
    }

    public final v66 a() {
        return this.f;
    }

    public final v66 b() {
        return this.g;
    }

    public final v67 c() {
        return this.a;
    }

    public final td7 d() {
        return this.e;
    }

    public final Boolean e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tf6)) {
            return false;
        }
        tf6 tf6Var = (tf6) obj;
        return bi3.a(this.a, tf6Var.a) && bi3.a(null, null) && bi3.a(this.c, tf6Var.c) && bi3.a(null, null) && bi3.a(this.e, tf6Var.e) && bi3.a(this.f, tf6Var.f) && bi3.a(this.g, tf6Var.g);
    }

    public final int hashCode() {
        return bi3.b(this.a, null, this.c, null, this.e, this.f, this.g);
    }
}
