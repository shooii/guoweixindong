package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cz1 extends vi0 {
    public float L0 = -1.0f;
    public int M0 = -1;
    public int N0 = -1;
    public boolean O0 = true;
    public ti0 P0 = this.P;
    public int Q0 = 0;
    public int R0 = 0;
    public boolean S0;

    public cz1() {
        this.X.clear();
        this.X.add(this.P0);
        int length = this.W.length;
        for (int i = 0; i < length; i++) {
            this.W[i] = this.P0;
        }
    }

    @Override // defpackage.vi0
    public void g(al2 al2Var, boolean z) {
        wi0 wi0Var = (wi0) I();
        if (wi0Var == null) {
            return;
        }
        ti0 ti0VarM = wi0Var.m(ti0$b.LEFT);
        ti0 ti0VarM2 = wi0Var.m(ti0$b.RIGHT);
        vi0 vi0Var = this.a0;
        boolean z2 = vi0Var != null && vi0Var.Z[0] == vi0$b.WRAP_CONTENT;
        if (this.Q0 == 0) {
            ti0VarM = wi0Var.m(ti0$b.TOP);
            ti0VarM2 = wi0Var.m(ti0$b.BOTTOM);
            vi0 vi0Var2 = this.a0;
            z2 = vi0Var2 != null && vi0Var2.Z[1] == vi0$b.WRAP_CONTENT;
        }
        if (this.S0 && this.P0.m()) {
            wj4 wj4VarQ = al2Var.q(this.P0);
            al2Var.f(wj4VarQ, this.P0.d());
            if (this.M0 != -1) {
                if (z2) {
                    al2Var.h(al2Var.q(ti0VarM2), wj4VarQ, 0, 5);
                }
            } else if (this.N0 != -1 && z2) {
                wj4 wj4VarQ2 = al2Var.q(ti0VarM2);
                al2Var.h(wj4VarQ, al2Var.q(ti0VarM), 0, 5);
                al2Var.h(wj4VarQ2, wj4VarQ, 0, 5);
            }
            this.S0 = false;
            return;
        }
        if (this.M0 != -1) {
            wj4 wj4VarQ3 = al2Var.q(this.P0);
            al2Var.e(wj4VarQ3, al2Var.q(ti0VarM), this.M0, 8);
            if (z2) {
                al2Var.h(al2Var.q(ti0VarM2), wj4VarQ3, 0, 5);
                return;
            }
            return;
        }
        if (this.N0 == -1) {
            if (this.L0 != -1.0f) {
                al2Var.d(al2.s(al2Var, al2Var.q(this.P0), al2Var.q(ti0VarM2), this.L0));
                return;
            }
            return;
        }
        wj4 wj4VarQ4 = al2Var.q(this.P0);
        wj4 wj4VarQ5 = al2Var.q(ti0VarM2);
        al2Var.e(wj4VarQ4, wj4VarQ5, -this.N0, 8);
        if (z2) {
            al2Var.h(wj4VarQ4, al2Var.q(ti0VarM), 0, 5);
            al2Var.h(wj4VarQ5, wj4VarQ4, 0, 5);
        }
    }

    @Override // defpackage.vi0
    public boolean h() {
        return true;
    }

    @Override // defpackage.vi0
    public boolean l0() {
        return this.S0;
    }

    @Override // defpackage.vi0
    public ti0 m(ti0$b ti0_b) {
        int i = cz1$a.a[ti0_b.ordinal()];
        if (i == 1 || i == 2) {
            if (this.Q0 == 1) {
                return this.P0;
            }
            return null;
        }
        if ((i == 3 || i == 4) && this.Q0 == 0) {
            return this.P0;
        }
        return null;
    }

    @Override // defpackage.vi0
    public boolean m0() {
        return this.S0;
    }

    @Override // defpackage.vi0
    public void m1(al2 al2Var, boolean z) {
        if (I() == null) {
            return;
        }
        int iX = al2Var.x(this.P0);
        if (this.Q0 == 1) {
            i1(iX);
            j1(0);
            I0(I().v());
            g1(0);
            return;
        }
        i1(0);
        j1(iX);
        g1(I().U());
        I0(0);
    }

    public ti0 n1() {
        return this.P0;
    }

    public int o1() {
        return this.Q0;
    }

    public int p1() {
        return this.M0;
    }

    public int q1() {
        return this.N0;
    }

    public float r1() {
        return this.L0;
    }

    public void s1(int i) {
        this.P0.s(i);
        this.S0 = true;
    }

    public void t1(int i) {
        if (i > -1) {
            this.L0 = -1.0f;
            this.M0 = i;
            this.N0 = -1;
        }
    }

    public void u1(int i) {
        if (i > -1) {
            this.L0 = -1.0f;
            this.M0 = -1;
            this.N0 = i;
        }
    }

    public void v1(float f) {
        if (f > -1.0f) {
            this.L0 = f;
            this.M0 = -1;
            this.N0 = -1;
        }
    }

    public void w1(int i) {
        ti0 ti0Var;
        if (this.Q0 == i) {
            return;
        }
        this.Q0 = i;
        this.X.clear();
        if (this.Q0 == 1) {
            ti0Var = this.O;
            this.P0 = ti0Var;
        } else {
            ti0Var = this.P;
            this.P0 = ti0Var;
        }
        this.X.add(ti0Var);
        int length = this.W.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.W[i2] = this.P0;
        }
    }
}
