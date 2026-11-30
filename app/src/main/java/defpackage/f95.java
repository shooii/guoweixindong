package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f95 extends ug5 {
    public qx0 k;
    public w11 l;

    public f95(vi0 vi0Var) {
        super(vi0Var);
        qx0 qx0Var = new qx0(this);
        this.k = qx0Var;
        this.l = null;
        this.h.e = qx0$a.TOP;
        this.i.e = qx0$a.BOTTOM;
        qx0Var.e = qx0$a.BASELINE;
        this.f = 1;
    }

    @Override // defpackage.ug5, defpackage.mx0
    public void a(mx0 mx0Var) {
        float f;
        float fT;
        float fT2;
        int i;
        int i2 = f95$a.a[this.j.ordinal()];
        if (i2 == 1) {
            p(mx0Var);
        } else if (i2 == 2) {
            o(mx0Var);
        } else if (i2 == 3) {
            vi0 vi0Var = this.b;
            n(mx0Var, vi0Var.P, vi0Var.R, 1);
            return;
        }
        w11 w11Var = this.e;
        if (w11Var.c && !w11Var.j && this.d == vi0$b.MATCH_CONSTRAINT) {
            vi0 vi0Var2 = this.b;
            int i3 = vi0Var2.x;
            if (i3 == 2) {
                vi0 vi0VarI = vi0Var2.I();
                if (vi0VarI != null) {
                    w11 w11Var2 = vi0VarI.f.e;
                    if (w11Var2.j) {
                        this.e.d((int) ((w11Var2.g * this.b.E) + 0.5f));
                    }
                }
            } else if (i3 == 3 && vi0Var2.e.e.j) {
                int iU = vi0Var2.u();
                if (iU != -1) {
                    if (iU == 0) {
                        vi0 vi0Var3 = this.b;
                        fT2 = vi0Var3.e.e.g * vi0Var3.t();
                        i = (int) (fT2 + 0.5f);
                    } else if (iU != 1) {
                        i = 0;
                    } else {
                        vi0 vi0Var4 = this.b;
                        f = vi0Var4.e.e.g;
                        fT = vi0Var4.t();
                    }
                    this.e.d(i);
                } else {
                    vi0 vi0Var5 = this.b;
                    f = vi0Var5.e.e.g;
                    fT = vi0Var5.t();
                }
                fT2 = f / fT;
                i = (int) (fT2 + 0.5f);
                this.e.d(i);
            }
        }
        qx0 qx0Var = this.h;
        if (qx0Var.c) {
            qx0 qx0Var2 = this.i;
            if (qx0Var2.c) {
                if (qx0Var.j && qx0Var2.j && this.e.j) {
                    return;
                }
                if (!this.e.j && this.d == vi0$b.MATCH_CONSTRAINT) {
                    vi0 vi0Var6 = this.b;
                    if (vi0Var6.w == 0 && !vi0Var6.i0()) {
                        qx0 qx0Var3 = (qx0) this.h.l.get(0);
                        qx0 qx0Var4 = (qx0) this.i.l.get(0);
                        int i4 = qx0Var3.g;
                        qx0 qx0Var5 = this.h;
                        int i5 = i4 + qx0Var5.f;
                        int i6 = qx0Var4.g + this.i.f;
                        qx0Var5.d(i5);
                        this.i.d(i6);
                        this.e.d(i6 - i5);
                        return;
                    }
                }
                if (!this.e.j && this.d == vi0$b.MATCH_CONSTRAINT && this.a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    qx0 qx0Var6 = (qx0) this.h.l.get(0);
                    int i7 = (((qx0) this.i.l.get(0)).g + this.i.f) - (qx0Var6.g + this.h.f);
                    w11 w11Var3 = this.e;
                    int i8 = w11Var3.m;
                    if (i7 < i8) {
                        w11Var3.d(i7);
                    } else {
                        w11Var3.d(i8);
                    }
                }
                if (this.e.j && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    qx0 qx0Var7 = (qx0) this.h.l.get(0);
                    qx0 qx0Var8 = (qx0) this.i.l.get(0);
                    int i9 = qx0Var7.g + this.h.f;
                    int i10 = qx0Var8.g + this.i.f;
                    float fP = this.b.P();
                    if (qx0Var7 == qx0Var8) {
                        i9 = qx0Var7.g;
                        i10 = qx0Var8.g;
                        fP = 0.5f;
                    }
                    this.h.d((int) (i9 + 0.5f + (((i10 - i9) - this.e.g) * fP)));
                    this.i.d(this.h.g + this.e.g);
                }
            }
        }
    }

    @Override // defpackage.ug5
    public void d() {
        vi0 vi0VarI;
        vi0 vi0VarI2;
        vi0 vi0Var = this.b;
        if (vi0Var.a) {
            this.e.d(vi0Var.v());
        }
        if (!this.e.j) {
            this.d = this.b.R();
            if (this.b.X()) {
                this.l = new ko(this);
            }
            vi0$b vi0_b = this.d;
            if (vi0_b != vi0$b.MATCH_CONSTRAINT) {
                if (vi0_b == vi0$b.MATCH_PARENT && (vi0VarI2 = this.b.I()) != null && vi0VarI2.R() == vi0$b.FIXED) {
                    int iV = (vi0VarI2.v() - this.b.P.e()) - this.b.R.e();
                    b(this.h, vi0VarI2.f.h, this.b.P.e());
                    b(this.i, vi0VarI2.f.i, -this.b.R.e());
                    this.e.d(iV);
                    return;
                }
                if (this.d == vi0$b.FIXED) {
                    this.e.d(this.b.v());
                }
            }
        } else if (this.d == vi0$b.MATCH_PARENT && (vi0VarI = this.b.I()) != null && vi0VarI.R() == vi0$b.FIXED) {
            b(this.h, vi0VarI.f.h, this.b.P.e());
            b(this.i, vi0VarI.f.i, -this.b.R.e());
            return;
        }
        w11 w11Var = this.e;
        boolean z = w11Var.j;
        if (z) {
            vi0 vi0Var2 = this.b;
            if (vi0Var2.a) {
                ti0[] ti0VarArr = vi0Var2.W;
                ti0 ti0Var = ti0VarArr[2];
                ti0 ti0Var2 = ti0Var.f;
                if (ti0Var2 != null && ti0VarArr[3].f != null) {
                    if (vi0Var2.i0()) {
                        this.h.f = this.b.W[2].e();
                        this.i.f = -this.b.W[3].e();
                    } else {
                        qx0 qx0VarH = h(this.b.W[2]);
                        if (qx0VarH != null) {
                            b(this.h, qx0VarH, this.b.W[2].e());
                        }
                        qx0 qx0VarH2 = h(this.b.W[3]);
                        if (qx0VarH2 != null) {
                            b(this.i, qx0VarH2, -this.b.W[3].e());
                        }
                        this.h.b = true;
                        this.i.b = true;
                    }
                    if (this.b.X()) {
                        b(this.k, this.h, this.b.n());
                        return;
                    }
                    return;
                }
                if (ti0Var2 != null) {
                    qx0 qx0VarH3 = h(ti0Var);
                    if (qx0VarH3 != null) {
                        b(this.h, qx0VarH3, this.b.W[2].e());
                        b(this.i, this.h, this.e.g);
                        if (this.b.X()) {
                            b(this.k, this.h, this.b.n());
                            return;
                        }
                        return;
                    }
                    return;
                }
                ti0 ti0Var3 = ti0VarArr[3];
                if (ti0Var3.f != null) {
                    qx0 qx0VarH4 = h(ti0Var3);
                    if (qx0VarH4 != null) {
                        b(this.i, qx0VarH4, -this.b.W[3].e());
                        b(this.h, this.i, -this.e.g);
                    }
                    if (this.b.X()) {
                        b(this.k, this.h, this.b.n());
                        return;
                    }
                    return;
                }
                ti0 ti0Var4 = ti0VarArr[4];
                if (ti0Var4.f != null) {
                    qx0 qx0VarH5 = h(ti0Var4);
                    if (qx0VarH5 != null) {
                        b(this.k, qx0VarH5, 0);
                        b(this.h, this.k, -this.b.n());
                        b(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                }
                if ((vi0Var2 instanceof q02) || vi0Var2.I() == null || this.b.m(ti0$b.CENTER).f != null) {
                    return;
                }
                b(this.h, this.b.I().f.h, this.b.W());
                b(this.i, this.h, this.e.g);
                if (this.b.X()) {
                    b(this.k, this.h, this.b.n());
                    return;
                }
                return;
            }
        }
        if (z || this.d != vi0$b.MATCH_CONSTRAINT) {
            w11Var.b(this);
        } else {
            vi0 vi0Var3 = this.b;
            int i = vi0Var3.x;
            if (i == 2) {
                vi0 vi0VarI3 = vi0Var3.I();
                if (vi0VarI3 != null) {
                    w11 w11Var2 = vi0VarI3.f.e;
                    this.e.l.add(w11Var2);
                    w11Var2.k.add(this.e);
                    w11 w11Var3 = this.e;
                    w11Var3.b = true;
                    w11Var3.k.add(this.h);
                    this.e.k.add(this.i);
                }
            } else if (i == 3 && !vi0Var3.i0()) {
                vi0 vi0Var4 = this.b;
                if (vi0Var4.w != 3) {
                    w11 w11Var4 = vi0Var4.e.e;
                    this.e.l.add(w11Var4);
                    w11Var4.k.add(this.e);
                    w11 w11Var5 = this.e;
                    w11Var5.b = true;
                    w11Var5.k.add(this.h);
                    this.e.k.add(this.i);
                }
            }
        }
        vi0 vi0Var5 = this.b;
        ti0[] ti0VarArr2 = vi0Var5.W;
        ti0 ti0Var5 = ti0VarArr2[2];
        ti0 ti0Var6 = ti0Var5.f;
        if (ti0Var6 != null && ti0VarArr2[3].f != null) {
            if (vi0Var5.i0()) {
                this.h.f = this.b.W[2].e();
                this.i.f = -this.b.W[3].e();
            } else {
                qx0 qx0VarH6 = h(this.b.W[2]);
                qx0 qx0VarH7 = h(this.b.W[3]);
                if (qx0VarH6 != null) {
                    qx0VarH6.b(this);
                }
                if (qx0VarH7 != null) {
                    qx0VarH7.b(this);
                }
                this.j = ug5$b.CENTER;
            }
            if (this.b.X()) {
                c(this.k, this.h, 1, this.l);
            }
        } else if (ti0Var6 != null) {
            qx0 qx0VarH8 = h(ti0Var5);
            if (qx0VarH8 != null) {
                b(this.h, qx0VarH8, this.b.W[2].e());
                c(this.i, this.h, 1, this.e);
                if (this.b.X()) {
                    c(this.k, this.h, 1, this.l);
                }
                vi0$b vi0_b2 = this.d;
                vi0$b vi0_b3 = vi0$b.MATCH_CONSTRAINT;
                if (vi0_b2 == vi0_b3 && this.b.t() > BitmapDescriptorFactory.HUE_RED) {
                    x32 x32Var = this.b.e;
                    if (x32Var.d == vi0_b3) {
                        x32Var.e.k.add(this.e);
                        this.e.l.add(this.b.e.e);
                        this.e.a = this;
                    }
                }
            }
        } else {
            ti0 ti0Var7 = ti0VarArr2[3];
            if (ti0Var7.f != null) {
                qx0 qx0VarH9 = h(ti0Var7);
                if (qx0VarH9 != null) {
                    b(this.i, qx0VarH9, -this.b.W[3].e());
                    c(this.h, this.i, -1, this.e);
                    if (this.b.X()) {
                        c(this.k, this.h, 1, this.l);
                    }
                }
            } else {
                ti0 ti0Var8 = ti0VarArr2[4];
                if (ti0Var8.f != null) {
                    qx0 qx0VarH10 = h(ti0Var8);
                    if (qx0VarH10 != null) {
                        b(this.k, qx0VarH10, 0);
                        c(this.h, this.k, -1, this.l);
                        c(this.i, this.h, 1, this.e);
                    }
                } else if (!(vi0Var5 instanceof q02) && vi0Var5.I() != null) {
                    b(this.h, this.b.I().f.h, this.b.W());
                    c(this.i, this.h, 1, this.e);
                    if (this.b.X()) {
                        c(this.k, this.h, 1, this.l);
                    }
                    vi0$b vi0_b4 = this.d;
                    vi0$b vi0_b5 = vi0$b.MATCH_CONSTRAINT;
                    if (vi0_b4 == vi0_b5 && this.b.t() > BitmapDescriptorFactory.HUE_RED) {
                        x32 x32Var2 = this.b.e;
                        if (x32Var2.d == vi0_b5) {
                            x32Var2.e.k.add(this.e);
                            this.e.l.add(this.b.e.e);
                            this.e.a = this;
                        }
                    }
                }
            }
        }
        if (this.e.l.size() == 0) {
            this.e.c = true;
        }
    }

    @Override // defpackage.ug5
    public void e() {
        qx0 qx0Var = this.h;
        if (qx0Var.j) {
            this.b.j1(qx0Var.g);
        }
    }

    @Override // defpackage.ug5
    public void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.ug5
    public boolean m() {
        return this.d != vi0$b.MATCH_CONSTRAINT || this.b.x == 0;
    }

    public void q() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.k.c();
        this.k.j = false;
        this.e.j = false;
    }

    public String toString() {
        return "VerticalRun " + this.b.r();
    }
}
