package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p75 {
    public final List a;
    public final String b;
    public final g25[] c;
    public final n54 d;

    public p75(List list, String str) {
        this.a = list;
        this.b = str;
        this.c = new g25[list.size()];
        n54 n54Var = new n54(new o75(this));
        this.d = n54Var;
        n54Var.g(3);
    }

    public static /* synthetic */ void a(p75 p75Var, long j, op3 op3Var) {
        h90.b(j, op3Var, p75Var.c);
    }

    public void b(long j, op3 op3Var) {
        if (op3Var.a() < 9) {
            return;
        }
        int iZ = op3Var.z();
        int iZ2 = op3Var.z();
        int iQ = op3Var.Q();
        if (iZ == 434 && iZ2 == 1195456820 && iQ == 3) {
            this.d.a(j, op3Var);
        }
    }

    public void c(pd1 pd1Var, i45$d i45_d) {
        for (int i = 0; i < this.c.length; i++) {
            i45_d.a();
            g25 g25VarQ = pd1Var.q(i45_d.c(), 3);
            zr1 zr1Var = (zr1) this.a.get(i);
            String str = zr1Var.o;
            fw3.j("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
            g25VarQ.g(new zr1$b().j0(i45_d.b()).W(this.b).y0(str).A0(zr1Var.e).n0(zr1Var.d).Q(zr1Var.L).k0(zr1Var.r).P());
            this.c[i] = g25VarQ;
        }
    }
}
