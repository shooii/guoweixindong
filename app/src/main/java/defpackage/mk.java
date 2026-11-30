package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mk extends ct4$b {
    public final int a;
    public final ct4 b;

    public mk(int i, ct4 ct4Var) {
        this.a = i;
        if (ct4Var != null) {
            this.b = ct4Var;
        } else {
            lj5.a("Null surfaceOutput");
            throw null;
        }
    }

    @Override // defpackage.ct4$b
    public int a() {
        return this.a;
    }

    @Override // defpackage.ct4$b
    public ct4 b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ct4$b) {
            ct4$b ct4_b = (ct4$b) obj;
            if (this.a == ct4_b.a() && this.b.equals(ct4_b.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "Event{eventCode=" + this.a + ", surfaceOutput=" + this.b + "}";
    }
}
