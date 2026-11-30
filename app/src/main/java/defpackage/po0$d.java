package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class po0$d {
    public fi2 a;
    public d74 b;
    public mn2 c;

    public void a() {
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public void b(po0$e po0_e, jn3 jn3Var) {
        cy1.a("DecodeJob.encode");
        try {
            po0_e.a().b(this.a, new en0(this.b, this.c, jn3Var));
        } finally {
            this.c.e();
            cy1.e();
        }
    }

    public boolean c() {
        return this.c != null;
    }

    public void d(fi2 fi2Var, d74 d74Var, mn2 mn2Var) {
        this.a = fi2Var;
        this.b = d74Var;
        this.c = mn2Var;
    }
}
