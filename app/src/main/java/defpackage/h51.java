package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h51 implements x61 {
    public final List a;
    public final String b;
    public final g25[] c;
    public boolean d;
    public int e;
    public int f;
    public long g = -9223372036854775807L;

    public h51(List list, String str) {
        this.a = list;
        this.b = str;
        this.c = new g25[list.size()];
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) {
        if (this.d) {
            if (this.e != 2 || b(op3Var, 32)) {
                if (this.e != 1 || b(op3Var, 0)) {
                    int iG = op3Var.g();
                    int iA = op3Var.a();
                    for (g25 g25Var : this.c) {
                        op3Var.f0(iG);
                        g25Var.a(op3Var, iA);
                    }
                    this.f += iA;
                }
            }
        }
    }

    public final boolean b(op3 op3Var, int i) {
        if (op3Var.a() == 0) {
            return false;
        }
        if (op3Var.Q() != i) {
            this.d = false;
        }
        this.e--;
        return this.d;
    }

    @Override // defpackage.x61
    public void c() {
        this.d = false;
        this.g = -9223372036854775807L;
    }

    @Override // defpackage.x61
    public void d(boolean z) {
        if (this.d) {
            fw3.s(this.g != -9223372036854775807L);
            for (g25 g25Var : this.c) {
                g25Var.b(this.g, 1, this.f, 0, null);
            }
            this.d = false;
        }
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        for (int i = 0; i < this.c.length; i++) {
            i45$a i45_a = (i45$a) this.a.get(i);
            i45_d.a();
            g25 g25VarQ = pd1Var.q(i45_d.c(), 3);
            g25VarQ.g(new zr1$b().j0(i45_d.b()).W(this.b).y0("application/dvbsubs").k0(Collections.singletonList(i45_a.c)).n0(i45_a.a).P());
            this.c[i] = g25VarQ;
        }
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.d = true;
        this.g = j;
        this.f = 0;
        this.e = 2;
    }
}
