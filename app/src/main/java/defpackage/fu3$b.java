package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fu3$b {
    public static final fu3$b b = new fu3$b$a().e();
    public static final String c = f85.A0(0);
    public final nq1 a;

    public fu3$b(nq1 nq1Var) {
        this.a = nq1Var;
    }

    public static /* synthetic */ nq1 a(fu3$b fu3_b) {
        return fu3_b.a;
    }

    public boolean b(int i) {
        return this.a.a(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fu3$b) {
            return this.a.equals(((fu3$b) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public /* synthetic */ fu3$b(nq1 nq1Var, fu3$a fu3_a) {
        this(nq1Var);
    }
}
