package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rk extends sv4$a {
    public final int a;
    public final m62 b;

    public rk(int i, m62 m62Var) {
        this.a = i;
        if (m62Var != null) {
            this.b = m62Var;
        } else {
            lj5.a("Null imageCaptureException");
            throw null;
        }
    }

    @Override // defpackage.sv4$a
    public m62 a() {
        return this.b;
    }

    @Override // defpackage.sv4$a
    public int b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sv4$a) {
            sv4$a sv4_a = (sv4$a) obj;
            if (this.a == sv4_a.b() && this.b.equals(sv4_a.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "CaptureError{requestId=" + this.a + ", imageCaptureException=" + this.b + "}";
    }
}
