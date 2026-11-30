package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fq4 implements pd1 {
    public final pd1 a;
    public final eq4$a b;
    public final SparseArray c = new SparseArray();
    public boolean d;

    public fq4(pd1 pd1Var, eq4$a eq4_a) {
        this.a = pd1Var;
        this.b = eq4_a;
    }

    @Override // defpackage.pd1
    public void j(xd4 xd4Var) {
        this.a.j(xd4Var);
    }

    @Override // defpackage.pd1
    public void m() {
        this.a.m();
        if (this.d) {
            for (int i = 0; i < this.c.size(); i++) {
                ((hq4) this.c.valueAt(i)).k(true);
            }
        }
    }

    @Override // defpackage.pd1
    public g25 q(int i, int i2) {
        if (i2 != 3) {
            this.d = true;
            return this.a.q(i, i2);
        }
        hq4 hq4Var = (hq4) this.c.get(i);
        if (hq4Var != null) {
            return hq4Var;
        }
        hq4 hq4Var2 = new hq4(this.a.q(i, i2), this.b);
        this.c.put(i, hq4Var2);
        return hq4Var2;
    }
}
