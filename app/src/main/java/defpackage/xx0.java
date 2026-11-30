package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class xx0 {
    public final mq a;
    public final pg5 b;

    public xx0(mq mqVar) {
        this.a = mqVar;
        this.b = new pg5(mqVar);
    }

    public static z74 f(z74 z74Var, float f, float f2) {
        float fC = z74Var.c();
        float fD = z74Var.d();
        return new z74(fC < f ? fC - 1.0f : fC + 1.0f, fD < f2 ? fD - 1.0f : fD + 1.0f);
    }

    public static mq g(mq mqVar, z74 z74Var, z74 z74Var2, z74 z74Var3, z74 z74Var4, int i, int i2) {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return uy1.b().c(mqVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, z74Var.c(), z74Var.d(), z74Var4.c(), z74Var4.d(), z74Var3.c(), z74Var3.d(), z74Var2.c(), z74Var2.d());
    }

    public static z74 h(z74 z74Var, z74 z74Var2, int i) {
        float f = i + 1;
        return new z74(z74Var.c() + ((z74Var2.c() - z74Var.c()) / f), z74Var.d() + ((z74Var2.d() - z74Var.d()) / f));
    }

    public final z74 a(z74[] z74VarArr) {
        z74 z74Var = z74VarArr[0];
        z74 z74Var2 = z74VarArr[1];
        z74 z74Var3 = z74VarArr[2];
        z74 z74Var4 = z74VarArr[3];
        int iJ = j(z74Var, z74Var4);
        z74 z74VarH = h(z74Var, z74Var2, (j(z74Var2, z74Var4) + 1) << 2);
        z74 z74VarH2 = h(z74Var3, z74Var2, (iJ + 1) << 2);
        int iJ2 = j(z74VarH, z74Var4);
        int iJ3 = j(z74VarH2, z74Var4);
        float f = iJ2 + 1;
        z74 z74Var5 = new z74(z74Var4.c() + ((z74Var3.c() - z74Var2.c()) / f), z74Var4.d() + ((z74Var3.d() - z74Var2.d()) / f));
        float f2 = iJ3 + 1;
        z74 z74Var6 = new z74(z74Var4.c() + ((z74Var.c() - z74Var2.c()) / f2), z74Var4.d() + ((z74Var.d() - z74Var2.d()) / f2));
        if (e(z74Var5)) {
            if (!e(z74Var6) || j(z74VarH, z74Var5) + j(z74VarH2, z74Var5) > j(z74VarH, z74Var6) + j(z74VarH2, z74Var6)) {
                return z74Var5;
            }
        } else if (!e(z74Var6)) {
            return null;
        }
        return z74Var6;
    }

    public ay0 b() throws f53 {
        int iMax;
        z74[] z74VarArrD = d(c(this.b.c()));
        z74 z74VarA = a(z74VarArrD);
        z74VarArrD[3] = z74VarA;
        if (z74VarA == null) {
            throw f53.getNotFoundInstance();
        }
        z74[] z74VarArrI = i(z74VarArrD);
        z74 z74Var = z74VarArrI[0];
        z74 z74Var2 = z74VarArrI[1];
        z74 z74Var3 = z74VarArrI[2];
        z74 z74Var4 = z74VarArrI[3];
        int iJ = j(z74Var, z74Var4);
        int i = iJ + 1;
        int iJ2 = j(z74Var3, z74Var4);
        int i2 = iJ2 + 1;
        if ((i & 1) == 1) {
            i = iJ + 2;
        }
        if ((i2 & 1) == 1) {
            i2 = iJ2 + 2;
        }
        if (i * 4 >= i2 * 7 || i2 * 4 >= i * 7) {
            iMax = i;
        } else {
            iMax = Math.max(i, i2);
            i2 = iMax;
        }
        return new ay0(g(this.a, z74Var, z74Var2, z74Var3, z74Var4, iMax, i2), new z74[]{z74Var, z74Var2, z74Var3, z74Var4});
    }

    public final z74[] c(z74[] z74VarArr) {
        z74 z74Var = z74VarArr[0];
        z74 z74Var2 = z74VarArr[1];
        z74 z74Var3 = z74VarArr[3];
        z74 z74Var4 = z74VarArr[2];
        int iJ = j(z74Var, z74Var2);
        int iJ2 = j(z74Var2, z74Var3);
        int iJ3 = j(z74Var3, z74Var4);
        int iJ4 = j(z74Var4, z74Var);
        z74[] z74VarArr2 = {z74Var4, z74Var, z74Var2, z74Var3};
        if (iJ > iJ2) {
            z74VarArr2[0] = z74Var;
            z74VarArr2[1] = z74Var2;
            z74VarArr2[2] = z74Var3;
            z74VarArr2[3] = z74Var4;
            iJ = iJ2;
        }
        if (iJ > iJ3) {
            z74VarArr2[0] = z74Var2;
            z74VarArr2[1] = z74Var3;
            z74VarArr2[2] = z74Var4;
            z74VarArr2[3] = z74Var;
        } else {
            iJ3 = iJ;
        }
        if (iJ3 > iJ4) {
            z74VarArr2[0] = z74Var3;
            z74VarArr2[1] = z74Var4;
            z74VarArr2[2] = z74Var;
            z74VarArr2[3] = z74Var2;
        }
        return z74VarArr2;
    }

    public final z74[] d(z74[] z74VarArr) {
        z74 z74Var = z74VarArr[0];
        z74 z74Var2 = z74VarArr[1];
        z74 z74Var3 = z74VarArr[2];
        z74 z74Var4 = z74VarArr[3];
        int iJ = (j(z74Var, z74Var4) + 1) << 2;
        if (j(h(z74Var2, z74Var3, iJ), z74Var) < j(h(z74Var3, z74Var2, iJ), z74Var4)) {
            z74VarArr[0] = z74Var;
            z74VarArr[1] = z74Var2;
            z74VarArr[2] = z74Var3;
            z74VarArr[3] = z74Var4;
            return z74VarArr;
        }
        z74VarArr[0] = z74Var2;
        z74VarArr[1] = z74Var3;
        z74VarArr[2] = z74Var4;
        z74VarArr[3] = z74Var;
        return z74VarArr;
    }

    public final boolean e(z74 z74Var) {
        return z74Var.c() >= 0.0f && z74Var.c() < ((float) this.a.j()) && z74Var.d() > 0.0f && z74Var.d() < ((float) this.a.g());
    }

    public final z74[] i(z74[] z74VarArr) {
        z74 z74Var = z74VarArr[0];
        z74 z74Var2 = z74VarArr[1];
        z74 z74Var3 = z74VarArr[2];
        z74 z74Var4 = z74VarArr[3];
        int iJ = j(z74Var, z74Var4) + 1;
        z74 z74VarH = h(z74Var, z74Var2, (j(z74Var3, z74Var4) + 1) << 2);
        z74 z74VarH2 = h(z74Var3, z74Var2, iJ << 2);
        int iJ2 = j(z74VarH, z74Var4);
        int i = iJ2 + 1;
        int iJ3 = j(z74VarH2, z74Var4);
        int i2 = iJ3 + 1;
        if ((i & 1) == 1) {
            i = iJ2 + 2;
        }
        if ((i2 & 1) == 1) {
            i2 = iJ3 + 2;
        }
        float fC = (((z74Var.c() + z74Var2.c()) + z74Var3.c()) + z74Var4.c()) / 4.0f;
        float fD = (((z74Var.d() + z74Var2.d()) + z74Var3.d()) + z74Var4.d()) / 4.0f;
        z74 z74VarF = f(z74Var, fC, fD);
        z74 z74VarF2 = f(z74Var2, fC, fD);
        z74 z74VarF3 = f(z74Var3, fC, fD);
        z74 z74VarF4 = f(z74Var4, fC, fD);
        int i3 = i2 << 2;
        int i4 = i << 2;
        return new z74[]{h(h(z74VarF, z74VarF2, i3), z74VarF4, i4), h(h(z74VarF2, z74VarF, i3), z74VarF3, i4), h(h(z74VarF3, z74VarF4, i3), z74VarF2, i4), h(h(z74VarF4, z74VarF3, i3), z74VarF, i4)};
    }

    public final int j(z74 z74Var, z74 z74Var2) {
        int iC = (int) z74Var.c();
        int iD = (int) z74Var.d();
        int iC2 = (int) z74Var2.c();
        int iD2 = (int) z74Var2.d();
        int i = 0;
        boolean z = Math.abs(iD2 - iD) > Math.abs(iC2 - iC);
        if (z) {
            iD = iC;
            iC = iD;
            iD2 = iC2;
            iC2 = iD2;
        }
        int iAbs = Math.abs(iC2 - iC);
        int iAbs2 = Math.abs(iD2 - iD);
        int i2 = (-iAbs) / 2;
        int i3 = iD < iD2 ? 1 : -1;
        int i4 = iC >= iC2 ? -1 : 1;
        boolean zD = this.a.d(z ? iD : iC, z ? iC : iD);
        while (iC != iC2) {
            boolean zD2 = this.a.d(z ? iD : iC, z ? iC : iD);
            if (zD2 != zD) {
                i++;
                zD = zD2;
            }
            i2 += iAbs2;
            if (i2 > 0) {
                if (iD == iD2) {
                    return i;
                }
                iD += i3;
                i2 -= iAbs;
            }
            iC += i4;
        }
        return i;
    }
}
