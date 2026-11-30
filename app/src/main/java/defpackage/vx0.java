package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vx0 extends ux0 {
    public final boolean c;

    public vx0(rt rtVar, boolean z) {
        super(rtVar);
        this.c = z;
    }

    public void g(bn bnVar) {
        ad0[] ad0VarArrD = d();
        m();
        l(ad0VarArrD, bnVar);
        rt rtVarA = a();
        z74 z74VarH = this.c ? rtVarA.h() : rtVarA.i();
        z74 z74VarB = this.c ? rtVarA.b() : rtVarA.c();
        int iE = e((int) z74VarH.d());
        int iE2 = e((int) z74VarB.d());
        int iC = -1;
        int i = 0;
        int iMax = 1;
        while (iE < iE2) {
            ad0 ad0Var = ad0VarArrD[iE];
            if (ad0Var != null) {
                int iC2 = ad0Var.c() - iC;
                if (iC2 == 0) {
                    i++;
                } else {
                    if (iC2 == 1) {
                        iMax = Math.max(iMax, i);
                        iC = ad0Var.c();
                    } else if (iC2 < 0 || ad0Var.c() >= bnVar.c() || iC2 > iE) {
                        ad0VarArrD[iE] = null;
                    } else {
                        if (iMax > 2) {
                            iC2 *= iMax - 2;
                        }
                        boolean z = iC2 >= iE;
                        for (int i2 = 1; i2 <= iC2 && !z; i2++) {
                            z = ad0VarArrD[iE - i2] != null;
                        }
                        if (z) {
                            ad0VarArrD[iE] = null;
                        } else {
                            iC = ad0Var.c();
                        }
                    }
                    i = 1;
                }
            }
            iE++;
        }
    }

    public final void h(bn bnVar) {
        rt rtVarA = a();
        z74 z74VarH = this.c ? rtVarA.h() : rtVarA.i();
        z74 z74VarB = this.c ? rtVarA.b() : rtVarA.c();
        int iE = e((int) z74VarB.d());
        ad0[] ad0VarArrD = d();
        int iC = -1;
        int i = 0;
        int iMax = 1;
        for (int iE2 = e((int) z74VarH.d()); iE2 < iE; iE2++) {
            ad0 ad0Var = ad0VarArrD[iE2];
            if (ad0Var != null) {
                ad0Var.j();
                int iC2 = ad0Var.c() - iC;
                if (iC2 == 0) {
                    i++;
                } else {
                    if (iC2 == 1) {
                        iMax = Math.max(iMax, i);
                        iC = ad0Var.c();
                    } else if (ad0Var.c() >= bnVar.c()) {
                        ad0VarArrD[iE2] = null;
                    } else {
                        iC = ad0Var.c();
                    }
                    i = 1;
                }
            }
        }
    }

    public bn i() {
        ad0[] ad0VarArrD = d();
        hn hnVar = new hn();
        hn hnVar2 = new hn();
        hn hnVar3 = new hn();
        hn hnVar4 = new hn();
        for (ad0 ad0Var : ad0VarArrD) {
            if (ad0Var != null) {
                ad0Var.j();
                int iE = ad0Var.e() % 30;
                int iC = ad0Var.c();
                if (!this.c) {
                    iC += 2;
                }
                int i = iC % 3;
                if (i == 0) {
                    hnVar2.b((iE * 3) + 1);
                } else if (i == 1) {
                    hnVar4.b(iE / 3);
                    hnVar3.b(iE % 3);
                } else if (i == 2) {
                    hnVar.b(iE + 1);
                }
            }
        }
        if (hnVar.a().length == 0 || hnVar2.a().length == 0 || hnVar3.a().length == 0 || hnVar4.a().length == 0 || hnVar.a()[0] <= 0 || hnVar2.a()[0] + hnVar3.a()[0] < 3 || hnVar2.a()[0] + hnVar3.a()[0] > 90) {
            return null;
        }
        bn bnVar = new bn(hnVar.a()[0], hnVar2.a()[0], hnVar3.a()[0], hnVar4.a()[0]);
        l(ad0VarArrD, bnVar);
        return bnVar;
    }

    public int[] j() {
        int iC;
        bn bnVarI = i();
        if (bnVarI == null) {
            return null;
        }
        h(bnVarI);
        int iC2 = bnVarI.c();
        int[] iArr = new int[iC2];
        for (ad0 ad0Var : d()) {
            if (ad0Var != null && (iC = ad0Var.c()) < iC2) {
                iArr[iC] = iArr[iC] + 1;
            }
        }
        return iArr;
    }

    public boolean k() {
        return this.c;
    }

    public final void l(ad0[] ad0VarArr, bn bnVar) {
        for (int i = 0; i < ad0VarArr.length; i++) {
            ad0 ad0Var = ad0VarArr[i];
            if (ad0Var != null) {
                int iE = ad0Var.e() % 30;
                int iC = ad0Var.c();
                if (iC > bnVar.c()) {
                    ad0VarArr[i] = null;
                } else {
                    if (!this.c) {
                        iC += 2;
                    }
                    int i2 = iC % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2 && iE + 1 != bnVar.a()) {
                                ad0VarArr[i] = null;
                            }
                        } else if (iE / 3 != bnVar.b() || iE % 3 != bnVar.d()) {
                            ad0VarArr[i] = null;
                        }
                    } else if ((iE * 3) + 1 != bnVar.e()) {
                        ad0VarArr[i] = null;
                    }
                }
            }
        }
    }

    public final void m() {
        for (ad0 ad0Var : d()) {
            if (ad0Var != null) {
                ad0Var.j();
            }
        }
    }

    @Override // defpackage.ux0
    public String toString() {
        return "IsLeft: " + this.c + '\n' + super.toString();
    }
}
