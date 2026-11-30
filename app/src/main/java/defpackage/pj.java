package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pj extends z52$a {
    public final ap3 a;
    public final int b;

    public pj(ap3 ap3Var, int i) {
        if (ap3Var == null) {
            lj5.a("Null packet");
            throw null;
        }
        this.a = ap3Var;
        this.b = i;
    }

    @Override // defpackage.z52$a
    public int a() {
        return this.b;
    }

    @Override // defpackage.z52$a
    public ap3 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z52$a) {
            z52$a z52_a = (z52$a) obj;
            if (this.a.equals(z52_a.b()) && this.b == z52_a.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "In{packet=" + this.a + ", jpegQuality=" + this.b + "}";
    }
}
