package defpackage;

import java.util.Formatter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tx0 {
    public final bn a;
    public final ux0[] b;
    public rt c;
    public final int d;

    public tx0(bn bnVar, rt rtVar) {
        this.a = bnVar;
        int iA = bnVar.a();
        this.d = iA;
        this.c = rtVar;
        this.b = new ux0[iA + 2];
    }

    public static boolean b(ad0 ad0Var, ad0 ad0Var2) {
        if (ad0Var2 == null || !ad0Var2.g() || ad0Var2.a() != ad0Var.a()) {
            return false;
        }
        ad0Var.i(ad0Var2.c());
        return true;
    }

    public static int c(int i, int i2, ad0 ad0Var) {
        if (ad0Var == null || ad0Var.g()) {
            return i2;
        }
        if (!ad0Var.h(i)) {
            return i2 + 1;
        }
        ad0Var.i(i);
        return 0;
    }

    public final void a(ux0 ux0Var) {
        if (ux0Var != null) {
            ((vx0) ux0Var).g(this.a);
        }
    }

    public final int d() {
        int iF = f();
        if (iF == 0) {
            return 0;
        }
        for (int i = 1; i < this.d + 1; i++) {
            ad0[] ad0VarArrD = this.b[i].d();
            for (int i2 = 0; i2 < ad0VarArrD.length; i2++) {
                ad0 ad0Var = ad0VarArrD[i2];
                if (ad0Var != null && !ad0Var.g()) {
                    e(i, i2, ad0VarArrD);
                }
            }
        }
        return iF;
    }

    public final void e(int i, int i2, ad0[] ad0VarArr) {
        ad0 ad0Var = ad0VarArr[i2];
        ad0[] ad0VarArrD = this.b[i - 1].d();
        ux0 ux0Var = this.b[i + 1];
        ad0[] ad0VarArrD2 = ux0Var != null ? ux0Var.d() : ad0VarArrD;
        ad0[] ad0VarArr2 = new ad0[14];
        ad0VarArr2[2] = ad0VarArrD[i2];
        ad0VarArr2[3] = ad0VarArrD2[i2];
        if (i2 > 0) {
            int i3 = i2 - 1;
            ad0VarArr2[0] = ad0VarArr[i3];
            ad0VarArr2[4] = ad0VarArrD[i3];
            ad0VarArr2[5] = ad0VarArrD2[i3];
        }
        if (i2 > 1) {
            int i4 = i2 - 2;
            ad0VarArr2[8] = ad0VarArr[i4];
            ad0VarArr2[10] = ad0VarArrD[i4];
            ad0VarArr2[11] = ad0VarArrD2[i4];
        }
        if (i2 < ad0VarArr.length - 1) {
            int i5 = i2 + 1;
            ad0VarArr2[1] = ad0VarArr[i5];
            ad0VarArr2[6] = ad0VarArrD[i5];
            ad0VarArr2[7] = ad0VarArrD2[i5];
        }
        if (i2 < ad0VarArr.length - 2) {
            int i6 = i2 + 2;
            ad0VarArr2[9] = ad0VarArr[i6];
            ad0VarArr2[12] = ad0VarArrD[i6];
            ad0VarArr2[13] = ad0VarArrD2[i6];
        }
        for (int i7 = 0; i7 < 14 && !b(ad0Var, ad0VarArr2[i7]); i7++) {
        }
    }

    public final int f() {
        g();
        return h() + i();
    }

    public final void g() {
        ux0[] ux0VarArr = this.b;
        ux0 ux0Var = ux0VarArr[0];
        if (ux0Var == null || ux0VarArr[this.d + 1] == null) {
            return;
        }
        ad0[] ad0VarArrD = ux0Var.d();
        ad0[] ad0VarArrD2 = this.b[this.d + 1].d();
        for (int i = 0; i < ad0VarArrD.length; i++) {
            ad0 ad0Var = ad0VarArrD[i];
            if (ad0Var != null && ad0VarArrD2[i] != null && ad0Var.c() == ad0VarArrD2[i].c()) {
                for (int i2 = 1; i2 <= this.d; i2++) {
                    ad0 ad0Var2 = this.b[i2].d()[i];
                    if (ad0Var2 != null) {
                        ad0Var2.i(ad0VarArrD[i].c());
                        if (!ad0Var2.g()) {
                            this.b[i2].d()[i] = null;
                        }
                    }
                }
            }
        }
    }

    public final int h() {
        ux0 ux0Var = this.b[0];
        if (ux0Var == null) {
            return 0;
        }
        ad0[] ad0VarArrD = ux0Var.d();
        int i = 0;
        for (int i2 = 0; i2 < ad0VarArrD.length; i2++) {
            ad0 ad0Var = ad0VarArrD[i2];
            if (ad0Var != null) {
                int iC = ad0Var.c();
                int iC2 = 0;
                for (int i3 = 1; i3 < this.d + 1 && iC2 < 2; i3++) {
                    ad0 ad0Var2 = this.b[i3].d()[i2];
                    if (ad0Var2 != null) {
                        iC2 = c(iC, iC2, ad0Var2);
                        if (!ad0Var2.g()) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    public final int i() {
        ux0[] ux0VarArr = this.b;
        int i = this.d;
        if (ux0VarArr[i + 1] == null) {
            return 0;
        }
        ad0[] ad0VarArrD = ux0VarArr[i + 1].d();
        int i2 = 0;
        for (int i3 = 0; i3 < ad0VarArrD.length; i3++) {
            ad0 ad0Var = ad0VarArrD[i3];
            if (ad0Var != null) {
                int iC = ad0Var.c();
                int iC2 = 0;
                for (int i4 = this.d + 1; i4 > 0 && iC2 < 2; i4--) {
                    ad0 ad0Var2 = this.b[i4].d()[i3];
                    if (ad0Var2 != null) {
                        iC2 = c(iC, iC2, ad0Var2);
                        if (!ad0Var2.g()) {
                            i2++;
                        }
                    }
                }
            }
        }
        return i2;
    }

    public int j() {
        return this.d;
    }

    public int k() {
        return this.a.b();
    }

    public int l() {
        return this.a.c();
    }

    public rt m() {
        return this.c;
    }

    public ux0 n(int i) {
        return this.b[i];
    }

    public ux0[] o() {
        a(this.b[0]);
        a(this.b[this.d + 1]);
        int i = 928;
        while (true) {
            int iD = d();
            if (iD <= 0 || iD >= i) {
                break;
            }
            i = iD;
        }
        return this.b;
    }

    public void p(rt rtVar) {
        this.c = rtVar;
    }

    public void q(int i, ux0 ux0Var) {
        this.b[i] = ux0Var;
    }

    public String toString() {
        ux0[] ux0VarArr = this.b;
        ux0 ux0Var = ux0VarArr[0];
        if (ux0Var == null) {
            ux0Var = ux0VarArr[this.d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < ux0Var.d().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.d + 2; i2++) {
                    ux0 ux0Var2 = this.b[i2];
                    if (ux0Var2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        ad0 ad0Var = ux0Var2.d()[i];
                        if (ad0Var == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(ad0Var.c()), Integer.valueOf(ad0Var.e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        formatter.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }
}
