package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xc5 implements f30 {
    public final f30 a;
    public final pv4 b;
    public final long c;

    public xc5(f30 f30Var, pv4 pv4Var, long j) {
        this.a = f30Var;
        this.b = pv4Var;
        this.c = j;
    }

    @Override // defpackage.f30
    public d30 b() {
        f30 f30Var = this.a;
        return f30Var != null ? f30Var.b() : d30.UNKNOWN;
    }

    @Override // defpackage.f30
    public pv4 c() {
        return this.b;
    }

    @Override // defpackage.f30
    public long d() {
        f30 f30Var = this.a;
        if (f30Var != null) {
            return f30Var.d();
        }
        long j = this.c;
        if (j != -1) {
            return j;
        }
        uk5.a("No timestamp is available.");
        return 0L;
    }

    @Override // defpackage.f30
    public b30 e() {
        f30 f30Var = this.a;
        return f30Var != null ? f30Var.e() : b30.UNKNOWN;
    }

    @Override // defpackage.f30
    public x20 g() {
        f30 f30Var = this.a;
        return f30Var != null ? f30Var.g() : x20.UNKNOWN;
    }

    @Override // defpackage.f30
    public a30 h() {
        f30 f30Var = this.a;
        return f30Var != null ? f30Var.h() : a30.UNKNOWN;
    }

    @Override // defpackage.f30
    public c30 i() {
        f30 f30Var = this.a;
        return f30Var != null ? f30Var.i() : c30.UNKNOWN;
    }

    @Override // defpackage.f30
    public z20 j() {
        f30 f30Var = this.a;
        return f30Var != null ? f30Var.j() : z20.UNKNOWN;
    }

    @Override // defpackage.f30
    public y20 k() {
        f30 f30Var = this.a;
        return f30Var != null ? f30Var.k() : y20.UNKNOWN;
    }

    public xc5(pv4 pv4Var, long j) {
        this(null, pv4Var, j);
    }

    public xc5(pv4 pv4Var, f30 f30Var) {
        this(f30Var, pv4Var, -1L);
    }
}
