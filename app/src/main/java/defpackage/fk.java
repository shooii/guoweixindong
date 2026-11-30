package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fk extends ge4 {
    public final q35 a;
    public final String b;
    public final j91 c;
    public final y25 d;
    public final i81 e;

    public fk(q35 q35Var, String str, j91 j91Var, y25 y25Var, i81 i81Var) {
        this.a = q35Var;
        this.b = str;
        this.c = j91Var;
        this.d = y25Var;
        this.e = i81Var;
    }

    @Override // defpackage.ge4
    public i81 b() {
        return this.e;
    }

    @Override // defpackage.ge4
    public j91 c() {
        return this.c;
    }

    @Override // defpackage.ge4
    public y25 e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ge4) {
            ge4 ge4Var = (ge4) obj;
            if (this.a.equals(ge4Var.f()) && this.b.equals(ge4Var.g()) && this.c.equals(ge4Var.c()) && this.d.equals(ge4Var.e()) && this.e.equals(ge4Var.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ge4
    public q35 f() {
        return this.a;
    }

    @Override // defpackage.ge4
    public String g() {
        return this.b;
    }

    public int hashCode() {
        return this.e.hashCode() ^ ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.a + ", transportName=" + this.b + ", event=" + this.c + ", transformer=" + this.d + ", encoding=" + this.e + "}";
    }

    public /* synthetic */ fk(q35 q35Var, String str, j91 j91Var, y25 y25Var, i81 i81Var, fk$a fk_a) {
        this(q35Var, str, j91Var, y25Var, i81Var);
    }
}
