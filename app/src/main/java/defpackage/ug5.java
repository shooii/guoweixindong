package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ug5 implements mx0 {
    public int a;
    public vi0 b;
    public j94 c;
    public vi0$b d;
    public w11 e = new w11(this);
    public int f = 0;
    public boolean g = false;
    public qx0 h = new qx0(this);
    public qx0 i = new qx0(this);
    public ug5$b j = ug5$b.NONE;

    public ug5(vi0 vi0Var) {
        this.b = vi0Var;
    }

    @Override // defpackage.mx0
    public abstract void a(mx0 mx0Var);

    public final void b(qx0 qx0Var, qx0 qx0Var2, int i) {
        qx0Var.l.add(qx0Var2);
        qx0Var.f = i;
        qx0Var2.k.add(qx0Var);
    }

    public final void c(qx0 qx0Var, qx0 qx0Var2, int i, w11 w11Var) {
        qx0Var.l.add(qx0Var2);
        qx0Var.l.add(this.e);
        qx0Var.h = i;
        qx0Var.i = w11Var;
        qx0Var2.k.add(qx0Var);
        w11Var.k.add(qx0Var);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        vi0 vi0Var = this.b;
        if (i2 == 0) {
            int i3 = vi0Var.A;
            int iMax = Math.max(vi0Var.z, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            int i4 = vi0Var.D;
            int iMax2 = Math.max(vi0Var.C, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    public final qx0 h(ti0 ti0Var) {
        ti0 ti0Var2 = ti0Var.f;
        if (ti0Var2 == null) {
            return null;
        }
        vi0 vi0Var = ti0Var2.d;
        int i = ug5$a.a[ti0Var2.e.ordinal()];
        if (i == 1) {
            return vi0Var.e.h;
        }
        if (i == 2) {
            return vi0Var.e.i;
        }
        if (i == 3) {
            return vi0Var.f.h;
        }
        if (i == 4) {
            return vi0Var.f.k;
        }
        if (i != 5) {
            return null;
        }
        return vi0Var.f.i;
    }

    public final qx0 i(ti0 ti0Var, int i) {
        ti0 ti0Var2 = ti0Var.f;
        if (ti0Var2 == null) {
            return null;
        }
        vi0 vi0Var = ti0Var2.d;
        ug5 ug5Var = i == 0 ? vi0Var.e : vi0Var.f;
        int i2 = ug5$a.a[ti0Var2.e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return ug5Var.i;
        }
        return ug5Var.h;
    }

    public long j() {
        w11 w11Var = this.e;
        if (w11Var.j) {
            return w11Var.g;
        }
        return 0L;
    }

    public boolean k() {
        return this.g;
    }

    public final void l(int i, int i2) {
        int i3 = this.a;
        if (i3 == 0) {
            this.e.d(g(i2, i));
            return;
        }
        if (i3 == 1) {
            this.e.d(Math.min(g(this.e.m, i), i2));
            return;
        }
        if (i3 == 2) {
            vi0 vi0VarI = this.b.I();
            if (vi0VarI != null) {
                w11 w11Var = (i == 0 ? vi0VarI.e : vi0VarI.f).e;
                if (w11Var.j) {
                    vi0 vi0Var = this.b;
                    this.e.d(g((int) ((w11Var.g * (i == 0 ? vi0Var.B : vi0Var.E)) + 0.5f), i));
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 3) {
            return;
        }
        vi0 vi0Var2 = this.b;
        ug5 ug5Var = vi0Var2.e;
        vi0$b vi0_b = ug5Var.d;
        vi0$b vi0_b2 = vi0$b.MATCH_CONSTRAINT;
        if (vi0_b == vi0_b2 && ug5Var.a == 3) {
            f95 f95Var = vi0Var2.f;
            if (f95Var.d == vi0_b2 && f95Var.a == 3) {
                return;
            }
        }
        if (i == 0) {
            ug5Var = vi0Var2.f;
        }
        if (ug5Var.e.j) {
            float fT = vi0Var2.t();
            w11 w11Var2 = ug5Var.e;
            this.e.d(i == 1 ? (int) ((w11Var2.g / fT) + 0.5f) : (int) ((fT * w11Var2.g) + 0.5f));
        }
    }

    public abstract boolean m();

    public void n(mx0 mx0Var, ti0 ti0Var, ti0 ti0Var2, int i) {
        qx0 qx0VarH = h(ti0Var);
        qx0 qx0VarH2 = h(ti0Var2);
        if (qx0VarH.j && qx0VarH2.j) {
            int iE = qx0VarH.g + ti0Var.e();
            int iE2 = qx0VarH2.g - ti0Var2.e();
            int i2 = iE2 - iE;
            if (!this.e.j && this.d == vi0$b.MATCH_CONSTRAINT) {
                l(i, i2);
            }
            w11 w11Var = this.e;
            if (w11Var.j) {
                if (w11Var.g == i2) {
                    this.h.d(iE);
                    this.i.d(iE2);
                    return;
                }
                vi0 vi0Var = this.b;
                float fW = i == 0 ? vi0Var.w() : vi0Var.P();
                if (qx0VarH == qx0VarH2) {
                    iE = qx0VarH.g;
                    iE2 = qx0VarH2.g;
                    fW = 0.5f;
                }
                this.h.d((int) (iE + 0.5f + (((iE2 - iE) - this.e.g) * fW)));
                this.i.d(this.h.g + this.e.g);
            }
        }
    }

    public void o(mx0 mx0Var) {
    }

    public void p(mx0 mx0Var) {
    }
}
