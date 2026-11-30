package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class is5 {
    public final za a;
    public final uh1 b;

    public /* synthetic */ is5(za zaVar, uh1 uh1Var, hs5 hs5Var) {
        this.a = zaVar;
        this.b = uh1Var;
    }

    public static /* bridge */ /* synthetic */ uh1 a(is5 is5Var) {
        return is5Var.b;
    }

    public static /* bridge */ /* synthetic */ za b(is5 is5Var) {
        return is5Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof is5)) {
            is5 is5Var = (is5) obj;
            if (bi3.a(this.a, is5Var.a) && bi3.a(this.b, is5Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return bi3.b(this.a, this.b);
    }

    public final String toString() {
        return bi3.c(this).a("key", this.a).a("feature", this.b).toString();
    }
}
