package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ej extends yb0 {
    public final yb0$b a;
    public final j9 b;

    public ej(yb0$b yb0_b, j9 j9Var) {
        this.a = yb0_b;
        this.b = j9Var;
    }

    @Override // defpackage.yb0
    public j9 b() {
        return this.b;
    }

    @Override // defpackage.yb0
    public yb0$b c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yb0) {
            yb0 yb0Var = (yb0) obj;
            yb0$b yb0_b = this.a;
            if (yb0_b != null ? yb0_b.equals(yb0Var.c()) : yb0Var.c() == null) {
                j9 j9Var = this.b;
                if (j9Var != null ? j9Var.equals(yb0Var.b()) : yb0Var.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        yb0$b yb0_b = this.a;
        int iHashCode = ((yb0_b == null ? 0 : yb0_b.hashCode()) ^ 1000003) * 1000003;
        j9 j9Var = this.b;
        return iHashCode ^ (j9Var != null ? j9Var.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }

    public /* synthetic */ ej(yb0$b yb0_b, j9 j9Var, ej$a ej_a) {
        this(yb0_b, j9Var);
    }
}
