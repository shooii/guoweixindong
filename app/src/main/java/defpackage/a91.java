package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a91 {
    public final t03 a = t03.f;

    public int a(int[] iArr, int i, int[] iArr2) throws na0 {
        u03 u03Var = new u03(this.a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int iB = u03Var.b(this.a.c(i2));
            iArr3[i - i2] = iB;
            if (iB != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        u03 u03VarD = this.a.d();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int iC = this.a.c((iArr.length - 1) - i3);
                t03 t03Var = this.a;
                u03VarD = u03VarD.g(new u03(t03Var, new int[]{t03Var.j(0, iC), 1}));
            }
        }
        u03[] u03VarArrD = d(this.a.b(i, 1), new u03(this.a, iArr3), i);
        u03 u03Var2 = u03VarArrD[0];
        u03 u03Var3 = u03VarArrD[1];
        int[] iArrB = b(u03Var2);
        int[] iArrC = c(u03Var3, u03Var2, iArrB);
        for (int i4 = 0; i4 < iArrB.length; i4++) {
            int length = (iArr.length - 1) - this.a.h(iArrB[i4]);
            if (length < 0) {
                throw na0.getChecksumInstance();
            }
            iArr[length] = this.a.j(iArr[length], iArrC[i4]);
        }
        return iArrB.length;
    }

    public final int[] b(u03 u03Var) throws na0 {
        int iD = u03Var.d();
        int[] iArr = new int[iD];
        int i = 0;
        for (int i2 = 1; i2 < this.a.e() && i < iD; i2++) {
            if (u03Var.b(i2) == 0) {
                iArr[i] = this.a.g(i2);
                i++;
            }
        }
        if (i == iD) {
            return iArr;
        }
        throw na0.getChecksumInstance();
    }

    public final int[] c(u03 u03Var, u03 u03Var2, int[] iArr) {
        t03 t03Var;
        int iD = u03Var2.d();
        int[] iArr2 = new int[iD];
        int i = 1;
        while (true) {
            t03Var = this.a;
            if (i > iD) {
                break;
            }
            iArr2[iD - i] = t03Var.i(i, u03Var2.c(i));
            i++;
        }
        u03 u03Var3 = new u03(t03Var, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int iG = this.a.g(iArr[i2]);
            iArr3[i2] = this.a.i(this.a.j(0, u03Var.b(iG)), this.a.g(u03Var3.b(iG)));
        }
        return iArr3;
    }

    public final u03[] d(u03 u03Var, u03 u03Var2, int i) throws na0 {
        if (u03Var.d() < u03Var2.d()) {
            u03Var2 = u03Var;
            u03Var = u03Var2;
        }
        u03 u03VarF = this.a.f();
        u03 u03VarD = this.a.d();
        while (true) {
            u03 u03Var3 = u03Var2;
            u03Var2 = u03Var;
            u03Var = u03Var3;
            u03 u03Var4 = u03VarD;
            u03 u03Var5 = u03VarF;
            u03VarF = u03Var4;
            if (u03Var.d() < i / 2) {
                int iC = u03VarF.c(0);
                if (iC == 0) {
                    throw na0.getChecksumInstance();
                }
                int iG = this.a.g(iC);
                return new u03[]{u03VarF.f(iG), u03Var.f(iG)};
            }
            if (u03Var.e()) {
                throw na0.getChecksumInstance();
            }
            u03 u03VarF2 = this.a.f();
            int iG2 = this.a.g(u03Var.c(u03Var.d()));
            while (u03Var2.d() >= u03Var.d() && !u03Var2.e()) {
                int iD = u03Var2.d() - u03Var.d();
                int i2 = this.a.i(u03Var2.c(u03Var2.d()), iG2);
                u03VarF2 = u03VarF2.a(this.a.b(iD, i2));
                u03Var2 = u03Var2.j(u03Var.h(iD, i2));
            }
            u03VarD = u03VarF2.g(u03VarF).j(u03Var5).i();
        }
    }
}
