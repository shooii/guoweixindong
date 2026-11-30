package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ij extends p41 {
    public final eo3 a;
    public final eo3 b;

    public ij(eo3 eo3Var, eo3 eo3Var2) {
        if (eo3Var == null) {
            lj5.a("Null primaryOutConfig");
            throw null;
        }
        this.a = eo3Var;
        if (eo3Var2 != null) {
            this.b = eo3Var2;
        } else {
            lj5.a("Null secondaryOutConfig");
            throw null;
        }
    }

    @Override // defpackage.p41
    public eo3 a() {
        return this.a;
    }

    @Override // defpackage.p41
    public eo3 b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p41) {
            p41 p41Var = (p41) obj;
            if (this.a.equals(p41Var.a()) && this.b.equals(p41Var.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.a + ", secondaryOutConfig=" + this.b + "}";
    }
}
