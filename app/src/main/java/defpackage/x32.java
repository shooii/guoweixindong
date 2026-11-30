package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x32 extends ug5 {
    public static int[] k = new int[2];

    public x32(vi0 vi0Var) {
        super(vi0Var);
        this.h.e = qx0$a.LEFT;
        this.i.e = qx0$a.RIGHT;
        this.f = 0;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // defpackage.ug5, defpackage.mx0
    public void a(mx0 mx0Var) {
        int iG;
        int i;
        int iG2;
        float f;
        float fT;
        float fT2;
        int i2;
        int i3 = x32$a.a[this.j.ordinal()];
        if (i3 == 1) {
            p(mx0Var);
        } else if (i3 == 2) {
            o(mx0Var);
        } else if (i3 == 3) {
            vi0 vi0Var = this.b;
            n(mx0Var, vi0Var.O, vi0Var.Q, 0);
            return;
        }
        if (!this.e.j && this.d == vi0$b.MATCH_CONSTRAINT) {
            vi0 vi0Var2 = this.b;
            int i4 = vi0Var2.w;
            if (i4 == 2) {
                vi0 vi0VarI = vi0Var2.I();
                if (vi0VarI != null) {
                    w11 w11Var = vi0VarI.e.e;
                    if (w11Var.j) {
                        this.e.d((int) ((w11Var.g * this.b.B) + 0.5f));
                    }
                }
            } else if (i4 == 3) {
                int i5 = vi0Var2.x;
                if (i5 == 0 || i5 == 3) {
                    f95 f95Var = vi0Var2.f;
                    qx0 qx0Var = f95Var.h;
                    qx0 qx0Var2 = f95Var.i;
                    boolean z = vi0Var2.O.f != null;
                    boolean z2 = vi0Var2.P.f != null;
                    boolean z3 = vi0Var2.Q.f != null;
                    boolean z4 = vi0Var2.R.f != null;
                    int iU = vi0Var2.u();
                    if (z && z2 && z3 && z4) {
                        float fT3 = this.b.t();
                        if (qx0Var.j && qx0Var2.j) {
                            qx0 qx0Var3 = this.h;
                            if (qx0Var3.c && this.i.c) {
                                q(k, this.h.f + ((qx0) qx0Var3.l.get(0)).g, ((qx0) this.i.l.get(0)).g - this.i.f, qx0Var.f + qx0Var.g, qx0Var2.g - qx0Var2.f, fT3, iU);
                                this.e.d(k[0]);
                                this.b.f.e.d(k[1]);
                                return;
                            }
                            return;
                        }
                        qx0 qx0Var4 = this.h;
                        if (qx0Var4.j) {
                            qx0 qx0Var5 = this.i;
                            if (qx0Var5.j) {
                                if (!qx0Var.c || !qx0Var2.c) {
                                    return;
                                }
                                q(k, qx0Var4.g + qx0Var4.f, qx0Var5.g - qx0Var5.f, qx0Var.f + ((qx0) qx0Var.l.get(0)).g, ((qx0) qx0Var2.l.get(0)).g - qx0Var2.f, fT3, iU);
                                this.e.d(k[0]);
                                this.b.f.e.d(k[1]);
                            }
                        }
                        qx0 qx0Var6 = this.h;
                        if (!qx0Var6.c || !this.i.c || !qx0Var.c || !qx0Var2.c) {
                            return;
                        }
                        q(k, this.h.f + ((qx0) qx0Var6.l.get(0)).g, ((qx0) this.i.l.get(0)).g - this.i.f, qx0Var.f + ((qx0) qx0Var.l.get(0)).g, ((qx0) qx0Var2.l.get(0)).g - qx0Var2.f, fT3, iU);
                        this.e.d(k[0]);
                        this.b.f.e.d(k[1]);
                    } else if (z && z3) {
                        if (!this.h.c || !this.i.c) {
                            return;
                        }
                        float fT4 = this.b.t();
                        int i6 = ((qx0) this.h.l.get(0)).g + this.h.f;
                        int i7 = ((qx0) this.i.l.get(0)).g - this.i.f;
                        if (iU == -1 || iU == 0) {
                            int iG3 = g(i7 - i6, 0);
                            int i8 = (int) ((iG3 * fT4) + 0.5f);
                            int iG4 = g(i8, 1);
                            if (i8 != iG4) {
                                iG3 = (int) ((iG4 / fT4) + 0.5f);
                            }
                            this.e.d(iG3);
                            this.b.f.e.d(iG4);
                        } else if (iU == 1) {
                            int iG5 = g(i7 - i6, 0);
                            int i9 = (int) ((iG5 / fT4) + 0.5f);
                            int iG6 = g(i9, 1);
                            if (i9 != iG6) {
                                iG5 = (int) ((iG6 * fT4) + 0.5f);
                            }
                            this.e.d(iG5);
                            this.b.f.e.d(iG6);
                        }
                    } else if (z2 && z4) {
                        if (!qx0Var.c || !qx0Var2.c) {
                            return;
                        }
                        float fT5 = this.b.t();
                        int i10 = ((qx0) qx0Var.l.get(0)).g + qx0Var.f;
                        int i11 = ((qx0) qx0Var2.l.get(0)).g - qx0Var2.f;
                        if (iU == -1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.e.d(iG2);
                            this.b.f.e.d(iG);
                        } else if (iU == 0) {
                            int iG7 = g(i11 - i10, 1);
                            int i12 = (int) ((iG7 * fT5) + 0.5f);
                            int iG8 = g(i12, 0);
                            if (i12 != iG8) {
                                iG7 = (int) ((iG8 / fT5) + 0.5f);
                            }
                            this.e.d(iG8);
                            this.b.f.e.d(iG7);
                        } else if (iU == 1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.e.d(iG2);
                            this.b.f.e.d(iG);
                        }
                    }
                } else {
                    int iU2 = vi0Var2.u();
                    if (iU2 != -1) {
                        if (iU2 == 0) {
                            vi0 vi0Var3 = this.b;
                            fT2 = vi0Var3.f.e.g / vi0Var3.t();
                            i2 = (int) (fT2 + 0.5f);
                        } else if (iU2 != 1) {
                            i2 = 0;
                        } else {
                            vi0 vi0Var4 = this.b;
                            f = vi0Var4.f.e.g;
                            fT = vi0Var4.t();
                        }
                        this.e.d(i2);
                    } else {
                        vi0 vi0Var5 = this.b;
                        f = vi0Var5.f.e.g;
                        fT = vi0Var5.t();
                    }
                    fT2 = f * fT;
                    i2 = (int) (fT2 + 0.5f);
                    this.e.d(i2);
                }
            }
        }
        qx0 qx0Var7 = this.h;
        if (qx0Var7.c) {
            qx0 qx0Var8 = this.i;
            if (qx0Var8.c) {
                if (qx0Var7.j && qx0Var8.j && this.e.j) {
                    return;
                }
                if (!this.e.j && this.d == vi0$b.MATCH_CONSTRAINT) {
                    vi0 vi0Var6 = this.b;
                    if (vi0Var6.w == 0 && !vi0Var6.g0()) {
                        qx0 qx0Var9 = (qx0) this.h.l.get(0);
                        qx0 qx0Var10 = (qx0) this.i.l.get(0);
                        int i13 = qx0Var9.g;
                        qx0 qx0Var11 = this.h;
                        int i14 = i13 + qx0Var11.f;
                        int i15 = qx0Var10.g + this.i.f;
                        qx0Var11.d(i14);
                        this.i.d(i15);
                        this.e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.e.j && this.d == vi0$b.MATCH_CONSTRAINT && this.a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    int iMin = Math.min((((qx0) this.i.l.get(0)).g + this.i.f) - (((qx0) this.h.l.get(0)).g + this.h.f), this.e.m);
                    vi0 vi0Var7 = this.b;
                    int i16 = vi0Var7.A;
                    int iMax = Math.max(vi0Var7.z, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    this.e.d(iMax);
                }
                if (this.e.j) {
                    qx0 qx0Var12 = (qx0) this.h.l.get(0);
                    qx0 qx0Var13 = (qx0) this.i.l.get(0);
                    int i17 = qx0Var12.g + this.h.f;
                    int i18 = qx0Var13.g + this.i.f;
                    float fW = this.b.w();
                    if (qx0Var12 == qx0Var13) {
                        i17 = qx0Var12.g;
                        i18 = qx0Var13.g;
                        fW = 0.5f;
                    }
                    this.h.d((int) (i17 + 0.5f + (((i18 - i17) - this.e.g) * fW)));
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
            this.e.d(vi0Var.U());
        }
        if (this.e.j) {
            vi0$b vi0_b = this.d;
            vi0$b vi0_b2 = vi0$b.MATCH_PARENT;
            if (vi0_b == vi0_b2 && (vi0VarI = this.b.I()) != null && (vi0VarI.y() == vi0$b.FIXED || vi0VarI.y() == vi0_b2)) {
                b(this.h, vi0VarI.e.h, this.b.O.e());
                b(this.i, vi0VarI.e.i, -this.b.Q.e());
                return;
            }
        } else {
            vi0$b vi0_bY = this.b.y();
            this.d = vi0_bY;
            if (vi0_bY != vi0$b.MATCH_CONSTRAINT) {
                vi0$b vi0_b3 = vi0$b.MATCH_PARENT;
                if (vi0_bY == vi0_b3 && (vi0VarI2 = this.b.I()) != null && (vi0VarI2.y() == vi0$b.FIXED || vi0VarI2.y() == vi0_b3)) {
                    int iU = (vi0VarI2.U() - this.b.O.e()) - this.b.Q.e();
                    b(this.h, vi0VarI2.e.h, this.b.O.e());
                    b(this.i, vi0VarI2.e.i, -this.b.Q.e());
                    this.e.d(iU);
                    return;
                }
                if (this.d == vi0$b.FIXED) {
                    this.e.d(this.b.U());
                }
            }
        }
        w11 w11Var = this.e;
        if (w11Var.j) {
            vi0 vi0Var2 = this.b;
            if (vi0Var2.a) {
                ti0[] ti0VarArr = vi0Var2.W;
                ti0 ti0Var = ti0VarArr[0];
                ti0 ti0Var2 = ti0Var.f;
                if (ti0Var2 != null && ti0VarArr[1].f != null) {
                    if (vi0Var2.g0()) {
                        this.h.f = this.b.W[0].e();
                        this.i.f = -this.b.W[1].e();
                        return;
                    }
                    qx0 qx0VarH = h(this.b.W[0]);
                    if (qx0VarH != null) {
                        b(this.h, qx0VarH, this.b.W[0].e());
                    }
                    qx0 qx0VarH2 = h(this.b.W[1]);
                    if (qx0VarH2 != null) {
                        b(this.i, qx0VarH2, -this.b.W[1].e());
                    }
                    this.h.b = true;
                    this.i.b = true;
                    return;
                }
                if (ti0Var2 != null) {
                    qx0 qx0VarH3 = h(ti0Var);
                    if (qx0VarH3 != null) {
                        b(this.h, qx0VarH3, this.b.W[0].e());
                        b(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                }
                ti0 ti0Var3 = ti0VarArr[1];
                if (ti0Var3.f != null) {
                    qx0 qx0VarH4 = h(ti0Var3);
                    if (qx0VarH4 != null) {
                        b(this.i, qx0VarH4, -this.b.W[1].e());
                        b(this.h, this.i, -this.e.g);
                        return;
                    }
                    return;
                }
                if ((vi0Var2 instanceof q02) || vi0Var2.I() == null || this.b.m(ti0$b.CENTER).f != null) {
                    return;
                }
                b(this.h, this.b.I().e.h, this.b.V());
                b(this.i, this.h, this.e.g);
                return;
            }
        }
        if (this.d == vi0$b.MATCH_CONSTRAINT) {
            vi0 vi0Var3 = this.b;
            int i = vi0Var3.w;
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
            } else if (i == 3) {
                if (vi0Var3.x == 3) {
                    this.h.a = this;
                    this.i.a = this;
                    f95 f95Var = vi0Var3.f;
                    f95Var.h.a = this;
                    f95Var.i.a = this;
                    w11Var.a = this;
                    if (vi0Var3.i0()) {
                        this.e.l.add(this.b.f.e);
                        this.b.f.e.k.add(this.e);
                        f95 f95Var2 = this.b.f;
                        f95Var2.e.a = this;
                        this.e.l.add(f95Var2.h);
                        this.e.l.add(this.b.f.i);
                        this.b.f.h.k.add(this.e);
                        this.b.f.i.k.add(this.e);
                    } else {
                        boolean zG0 = this.b.g0();
                        vi0 vi0Var4 = this.b;
                        if (zG0) {
                            vi0Var4.f.e.l.add(this.e);
                            this.e.k.add(this.b.f.e);
                        } else {
                            vi0Var4.f.e.l.add(this.e);
                        }
                    }
                } else {
                    w11 w11Var4 = vi0Var3.f.e;
                    w11Var.l.add(w11Var4);
                    w11Var4.k.add(this.e);
                    this.b.f.h.k.add(this.e);
                    this.b.f.i.k.add(this.e);
                    w11 w11Var5 = this.e;
                    w11Var5.b = true;
                    w11Var5.k.add(this.h);
                    this.e.k.add(this.i);
                    this.h.l.add(this.e);
                    this.i.l.add(this.e);
                }
            }
        }
        vi0 vi0Var5 = this.b;
        ti0[] ti0VarArr2 = vi0Var5.W;
        ti0 ti0Var4 = ti0VarArr2[0];
        ti0 ti0Var5 = ti0Var4.f;
        if (ti0Var5 != null && ti0VarArr2[1].f != null) {
            if (vi0Var5.g0()) {
                this.h.f = this.b.W[0].e();
                this.i.f = -this.b.W[1].e();
                return;
            }
            qx0 qx0VarH5 = h(this.b.W[0]);
            qx0 qx0VarH6 = h(this.b.W[1]);
            if (qx0VarH5 != null) {
                qx0VarH5.b(this);
            }
            if (qx0VarH6 != null) {
                qx0VarH6.b(this);
            }
            this.j = ug5$b.CENTER;
            return;
        }
        if (ti0Var5 != null) {
            qx0 qx0VarH7 = h(ti0Var4);
            if (qx0VarH7 != null) {
                b(this.h, qx0VarH7, this.b.W[0].e());
                c(this.i, this.h, 1, this.e);
                return;
            }
            return;
        }
        ti0 ti0Var6 = ti0VarArr2[1];
        if (ti0Var6.f != null) {
            qx0 qx0VarH8 = h(ti0Var6);
            if (qx0VarH8 != null) {
                b(this.i, qx0VarH8, -this.b.W[1].e());
                c(this.h, this.i, -1, this.e);
                return;
            }
            return;
        }
        if ((vi0Var5 instanceof q02) || vi0Var5.I() == null) {
            return;
        }
        b(this.h, this.b.I().e.h, this.b.V());
        c(this.i, this.h, 1, this.e);
    }

    @Override // defpackage.ug5
    public void e() {
        qx0 qx0Var = this.h;
        if (qx0Var.j) {
            this.b.i1(qx0Var.g);
        }
    }

    @Override // defpackage.ug5
    public void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.ug5
    public boolean m() {
        return this.d != vi0$b.MATCH_CONSTRAINT || this.b.w == 0;
    }

    public final void q(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    public void r() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.e.j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.b.r();
    }
}
