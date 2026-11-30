package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wj extends e43 {
    public final e43$c a;
    public final e43$b b;

    public wj(e43$c e43_c, e43$b e43_b) {
        this.a = e43_c;
        this.b = e43_b;
    }

    @Override // defpackage.e43
    public e43$b b() {
        return this.b;
    }

    @Override // defpackage.e43
    public e43$c c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e43) {
            e43 e43Var = (e43) obj;
            e43$c e43_c = this.a;
            if (e43_c != null ? e43_c.equals(e43Var.c()) : e43Var.c() == null) {
                e43$b e43_b = this.b;
                if (e43_b != null ? e43_b.equals(e43Var.b()) : e43Var.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        e43$c e43_c = this.a;
        int iHashCode = ((e43_c == null ? 0 : e43_c.hashCode()) ^ 1000003) * 1000003;
        e43$b e43_b = this.b;
        return iHashCode ^ (e43_b != null ? e43_b.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }

    public /* synthetic */ wj(e43$c e43_c, e43$b e43_b, wj$a wj_a) {
        this(e43_c, e43_b);
    }
}
