package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class kn extends s02 {
    public int N0 = 0;
    public boolean O0 = true;
    public int P0 = 0;
    public boolean Q0 = false;

    @Override // defpackage.vi0
    public void g(al2 al2Var, boolean z) {
        ti0[] ti0VarArr;
        boolean z2;
        int i;
        int i2;
        int i3;
        ti0[] ti0VarArr2 = this.W;
        ti0VarArr2[0] = this.O;
        ti0VarArr2[2] = this.P;
        ti0VarArr2[1] = this.Q;
        ti0VarArr2[3] = this.R;
        int i4 = 0;
        while (true) {
            ti0VarArr = this.W;
            if (i4 >= ti0VarArr.length) {
                break;
            }
            ti0 ti0Var = ti0VarArr[i4];
            ti0Var.i = al2Var.q(ti0Var);
            i4++;
        }
        int i5 = this.N0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        ti0 ti0Var2 = ti0VarArr[i5];
        if (!this.Q0) {
            p1();
        }
        if (this.Q0) {
            this.Q0 = false;
            int i6 = this.N0;
            if (i6 == 0 || i6 == 1) {
                al2Var.f(this.O.i, this.f0);
                al2Var.f(this.Q.i, this.f0);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    al2Var.f(this.P.i, this.g0);
                    al2Var.f(this.R.i, this.g0);
                    return;
                }
                return;
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 >= this.M0) {
                z2 = false;
                break;
            }
            vi0 vi0Var = this.L0[i7];
            if ((this.O0 || vi0Var.h()) && ((((i2 = this.N0) == 0 || i2 == 1) && vi0Var.y() == vi0$b.MATCH_CONSTRAINT && vi0Var.O.f != null && vi0Var.Q.f != null) || (((i3 = this.N0) == 2 || i3 == 3) && vi0Var.R() == vi0$b.MATCH_CONSTRAINT && vi0Var.P.f != null && vi0Var.R.f != null))) {
                z2 = true;
                break;
            }
            i7++;
        }
        boolean z3 = this.O.k() || this.Q.k();
        boolean z4 = this.P.k() || this.R.k();
        int i8 = !(!z2 && (((i = this.N0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        for (int i9 = 0; i9 < this.M0; i9++) {
            vi0 vi0Var2 = this.L0[i9];
            if (this.O0 || vi0Var2.h()) {
                wj4 wj4VarQ = al2Var.q(vi0Var2.W[this.N0]);
                ti0[] ti0VarArr3 = vi0Var2.W;
                int i10 = this.N0;
                ti0 ti0Var3 = ti0VarArr3[i10];
                ti0Var3.i = wj4VarQ;
                ti0 ti0Var4 = ti0Var3.f;
                int i11 = (ti0Var4 == null || ti0Var4.d != this) ? 0 : ti0Var3.g;
                if (i10 == 0 || i10 == 2) {
                    al2Var.i(ti0Var2.i, wj4VarQ, this.P0 - i11, z2);
                } else {
                    al2Var.g(ti0Var2.i, wj4VarQ, this.P0 + i11, z2);
                }
                al2Var.e(ti0Var2.i, wj4VarQ, this.P0 + i11, i8);
            }
        }
        int i12 = this.N0;
        if (i12 == 0) {
            al2Var.e(this.Q.i, this.O.i, 0, 8);
            al2Var.e(this.O.i, this.a0.Q.i, 0, 4);
            al2Var.e(this.O.i, this.a0.O.i, 0, 0);
            return;
        }
        if (i12 == 1) {
            al2Var.e(this.O.i, this.Q.i, 0, 8);
            al2Var.e(this.O.i, this.a0.O.i, 0, 4);
            al2Var.e(this.O.i, this.a0.Q.i, 0, 0);
        } else if (i12 == 2) {
            al2Var.e(this.R.i, this.P.i, 0, 8);
            al2Var.e(this.P.i, this.a0.R.i, 0, 4);
            al2Var.e(this.P.i, this.a0.P.i, 0, 0);
        } else if (i12 == 3) {
            al2Var.e(this.P.i, this.R.i, 0, 8);
            al2Var.e(this.P.i, this.a0.P.i, 0, 4);
            al2Var.e(this.P.i, this.a0.R.i, 0, 0);
        }
    }

    @Override // defpackage.vi0
    public boolean h() {
        return true;
    }

    @Override // defpackage.vi0
    public boolean l0() {
        return this.Q0;
    }

    @Override // defpackage.vi0
    public boolean m0() {
        return this.Q0;
    }

    public boolean p1() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.M0;
            if (i4 >= i) {
                break;
            }
            vi0 vi0Var = this.L0[i4];
            if ((this.O0 || vi0Var.h()) && ((((i2 = this.N0) == 0 || i2 == 1) && !vi0Var.l0()) || (((i3 = this.N0) == 2 || i3 == 3) && !vi0Var.m0()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.M0; i5++) {
            vi0 vi0Var2 = this.L0[i5];
            if (this.O0 || vi0Var2.h()) {
                if (!z2) {
                    int i6 = this.N0;
                    if (i6 == 0) {
                        iMax = vi0Var2.m(ti0$b.LEFT).d();
                    } else if (i6 == 1) {
                        iMax = vi0Var2.m(ti0$b.RIGHT).d();
                    } else if (i6 == 2) {
                        iMax = vi0Var2.m(ti0$b.TOP).d();
                    } else if (i6 == 3) {
                        iMax = vi0Var2.m(ti0$b.BOTTOM).d();
                    }
                    z2 = true;
                }
                int i7 = this.N0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, vi0Var2.m(ti0$b.LEFT).d());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, vi0Var2.m(ti0$b.RIGHT).d());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, vi0Var2.m(ti0$b.TOP).d());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, vi0Var2.m(ti0$b.BOTTOM).d());
                }
            }
        }
        int i8 = iMax + this.P0;
        int i9 = this.N0;
        if (i9 == 0 || i9 == 1) {
            C0(i8, i8);
        } else {
            F0(i8, i8);
        }
        this.Q0 = true;
        return true;
    }

    public boolean q1() {
        return this.O0;
    }

    public int r1() {
        return this.N0;
    }

    public int s1() {
        return this.P0;
    }

    public int t1() {
        int i = this.N0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.vi0
    public String toString() {
        String strConcat = "[Barrier] " + r() + " {";
        for (int i = 0; i < this.M0; i++) {
            vi0 vi0Var = this.L0[i];
            if (i > 0) {
                strConcat = strConcat.concat(", ");
            }
            strConcat = strConcat + vi0Var.r();
        }
        return strConcat.concat("}");
    }

    public void u1() {
        for (int i = 0; i < this.M0; i++) {
            vi0 vi0Var = this.L0[i];
            if (this.O0 || vi0Var.h()) {
                int i2 = this.N0;
                if (i2 == 0 || i2 == 1) {
                    vi0Var.P0(0, true);
                } else if (i2 == 2 || i2 == 3) {
                    vi0Var.P0(1, true);
                }
            }
        }
    }

    public void v1(boolean z) {
        this.O0 = z;
    }

    public void w1(int i) {
        this.N0 = i;
    }

    public void x1(int i) {
        this.P0 = i;
    }
}
