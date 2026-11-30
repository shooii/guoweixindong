package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ak extends bs3 {
    public final long a;
    public final q35 b;
    public final q91 c;

    public ak(long j, q35 q35Var, q91 q91Var) {
        this.a = j;
        if (q35Var == null) {
            lj5.a("Null transportContext");
            throw null;
        }
        this.b = q35Var;
        if (q91Var != null) {
            this.c = q91Var;
        } else {
            lj5.a("Null event");
            throw null;
        }
    }

    @Override // defpackage.bs3
    public q91 b() {
        return this.c;
    }

    @Override // defpackage.bs3
    public long c() {
        return this.a;
    }

    @Override // defpackage.bs3
    public q35 d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bs3) {
            bs3 bs3Var = (bs3) obj;
            if (this.a == bs3Var.c() && this.b.equals(bs3Var.d()) && this.c.equals(bs3Var.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
