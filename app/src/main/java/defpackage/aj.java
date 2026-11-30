package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class aj extends d60 {
    public final d60$c a;
    public final d60$b b;

    public aj(d60$c d60_c, d60$b d60_b) {
        if (d60_c == null) {
            lj5.a("Null type");
            throw null;
        }
        this.a = d60_c;
        this.b = d60_b;
    }

    @Override // defpackage.d60
    public d60$b c() {
        return this.b;
    }

    @Override // defpackage.d60
    public d60$c d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        d60$b d60_b;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d60) {
            d60 d60Var = (d60) obj;
            if (this.a.equals(d60Var.d()) && ((d60_b = this.b) != null ? d60_b.equals(d60Var.c()) : d60Var.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        d60$b d60_b = this.b;
        return (d60_b == null ? 0 : d60_b.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "CameraState{type=" + this.a + ", error=" + this.b + "}";
    }
}
