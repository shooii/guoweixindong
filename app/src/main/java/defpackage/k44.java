package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class k44 {
    public final dx1 a;

    public k44(dx1 dx1Var) {
        this.a = dx1Var;
    }

    public void a(int[] iArr, int i) throws l44 {
        ex1 ex1Var = new ex1(this.a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            dx1 dx1Var = this.a;
            int iB = ex1Var.b(dx1Var.c(dx1Var.d() + i2));
            iArr2[(i - 1) - i2] = iB;
            if (iB != 0) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        ex1[] ex1VarArrD = d(this.a.b(i, 1), new ex1(this.a, iArr2), i);
        ex1 ex1Var2 = ex1VarArrD[0];
        ex1 ex1Var3 = ex1VarArrD[1];
        int[] iArrB = b(ex1Var2);
        int[] iArrC = c(ex1Var3, iArrB);
        for (int i3 = 0; i3 < iArrB.length; i3++) {
            int length = (iArr.length - 1) - this.a.i(iArrB[i3]);
            if (length < 0) {
                throw new l44("Bad error location");
            }
            iArr[length] = dx1.a(iArr[length], iArrC[i3]);
        }
    }

    public final int[] b(ex1 ex1Var) throws l44 {
        int iD = ex1Var.d();
        if (iD == 1) {
            return new int[]{ex1Var.c(1)};
        }
        int[] iArr = new int[iD];
        int i = 0;
        for (int i2 = 1; i2 < this.a.f() && i < iD; i2++) {
            if (ex1Var.b(i2) == 0) {
                iArr[i] = this.a.h(i2);
                i++;
            }
        }
        if (i == iD) {
            return iArr;
        }
        throw new l44("Error locator degree does not match number of roots");
    }

    public final int[] c(ex1 ex1Var, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int iH = this.a.h(iArr[i]);
            int iJ = 1;
            for (int i2 = 0; i2 < length; i2++) {
                if (i != i2) {
                    int iJ2 = this.a.j(iArr[i2], iH);
                    iJ = this.a.j(iJ, (iJ2 & 1) == 0 ? iJ2 | 1 : iJ2 & (-2));
                }
            }
            iArr2[i] = this.a.j(ex1Var.b(iH), this.a.h(iJ));
            if (this.a.d() != 0) {
                iArr2[i] = this.a.j(iArr2[i], iH);
            }
        }
        return iArr2;
    }

    public final ex1[] d(ex1 ex1Var, ex1 ex1Var2, int i) throws l44 {
        if (ex1Var.d() < ex1Var2.d()) {
            ex1Var2 = ex1Var;
            ex1Var = ex1Var2;
        }
        ex1 ex1VarG = this.a.g();
        ex1 ex1VarE = this.a.e();
        do {
            ex1 ex1Var3 = ex1Var2;
            ex1Var2 = ex1Var;
            ex1Var = ex1Var3;
            ex1 ex1Var4 = ex1VarE;
            ex1 ex1Var5 = ex1VarG;
            ex1VarG = ex1Var4;
            if (ex1Var.d() < i / 2) {
                int iC = ex1VarG.c(0);
                if (iC == 0) {
                    throw new l44("sigmaTilde(0) was zero");
                }
                int iH = this.a.h(iC);
                return new ex1[]{ex1VarG.f(iH), ex1Var.f(iH)};
            }
            if (ex1Var.e()) {
                throw new l44("r_{i-1} was zero");
            }
            ex1 ex1VarG2 = this.a.g();
            int iH2 = this.a.h(ex1Var.c(ex1Var.d()));
            while (ex1Var2.d() >= ex1Var.d() && !ex1Var2.e()) {
                int iD = ex1Var2.d() - ex1Var.d();
                int iJ = this.a.j(ex1Var2.c(ex1Var2.d()), iH2);
                ex1VarG2 = ex1VarG2.a(this.a.b(iD, iJ));
                ex1Var2 = ex1Var2.a(ex1Var.h(iD, iJ));
            }
            ex1VarE = ex1VarG2.g(ex1VarG).a(ex1Var5);
        } while (ex1Var2.d() < ex1Var.d());
        uk5.a("Division algorithm failed to reduce polynomial?");
        return null;
    }
}
