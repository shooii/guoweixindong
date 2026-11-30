package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class y90 extends w90 {
    public static final y90$a e = new y90$a(null);
    public static final y90 f = new y90(1, 0);

    public y90(char c, char c2) {
        super(c, c2, 1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof y90)) {
            return false;
        }
        if (isEmpty() && ((y90) obj).isEmpty()) {
            return true;
        }
        y90 y90Var = (y90) obj;
        return a() == y90Var.a() && c() == y90Var.c();
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + c();
    }

    public boolean isEmpty() {
        return nc2.b(a(), c()) > 0;
    }

    public String toString() {
        return a() + ".." + c();
    }
}
