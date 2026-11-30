package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fu3$c {
    public final nq1 a;

    public fu3$c(nq1 nq1Var) {
        this.a = nq1Var;
    }

    public boolean a(int... iArr) {
        return this.a.b(iArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fu3$c) {
            return this.a.equals(((fu3$c) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
