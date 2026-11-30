package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fe4 {
    public final List a;
    public final String b;
    public final g25[] c;
    public final n54 d = new n54(new ee4(this));

    public fe4(List list, String str) {
        this.a = list;
        this.b = str;
        this.c = new g25[list.size()];
    }

    public static /* synthetic */ void a(fe4 fe4Var, long j, op3 op3Var) {
        h90.a(j, op3Var, fe4Var.c);
    }

    public void b() {
        this.d.d();
    }

    public void c(long j, op3 op3Var) {
        this.d.a(j, op3Var);
    }

    public void d(pd1 pd1Var, i45$d i45_d) {
        for (int i = 0; i < this.c.length; i++) {
            i45_d.a();
            g25 g25VarQ = pd1Var.q(i45_d.c(), 3);
            zr1 zr1Var = (zr1) this.a.get(i);
            String str = zr1Var.o;
            fw3.j("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
            String strB = zr1Var.a;
            if (strB == null) {
                strB = i45_d.b();
            }
            g25VarQ.g(new zr1$b().j0(strB).W(this.b).y0(str).A0(zr1Var.e).n0(zr1Var.d).Q(zr1Var.L).k0(zr1Var.r).P());
            this.c[i] = g25VarQ;
        }
    }

    public void e() {
        this.d.d();
    }

    public void f(int i) {
        this.d.g(i);
    }
}
