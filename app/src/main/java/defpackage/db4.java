package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class db4 {
    public final rp2 a = new rp2(1000);
    public final rv3 b = hh1.d(10, new db4$a(this));

    public final String a(fi2 fi2Var) {
        db4$b db4_b = (db4$b) cw3.d(this.b.acquire());
        try {
            fi2Var.b(db4_b.a);
            return b85.w(db4_b.a.digest());
        } finally {
            this.b.a(db4_b);
        }
    }

    public String b(fi2 fi2Var) {
        String strA;
        synchronized (this.a) {
            strA = (String) this.a.g(fi2Var);
        }
        if (strA == null) {
            strA = a(fi2Var);
        }
        synchronized (this.a) {
            this.a.k(fi2Var, strA);
        }
        return strA;
    }
}
