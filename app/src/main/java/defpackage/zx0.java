package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class zx0 {
    public final mq a;
    public a84 b;

    public zx0(mq mqVar) {
        this.a = mqVar;
    }

    public static int c(z74 z74Var, z74 z74Var2, z74 z74Var3, float f) throws f53 {
        int iC = (ys2.c(z74.b(z74Var, z74Var2) / f) + ys2.c(z74.b(z74Var, z74Var3) / f)) / 2;
        int i = iC + 7;
        int i2 = i & 3;
        if (i2 == 0) {
            return iC + 8;
        }
        if (i2 == 2) {
            return iC + 6;
        }
        if (i2 != 3) {
            return i;
        }
        throw f53.getNotFoundInstance();
    }

    public static fs3 d(z74 z74Var, z74 z74Var2, z74 z74Var3, z74 z74Var4, int i) {
        float fC;
        float fD;
        float f;
        float f2 = i - 3.5f;
        if (z74Var4 != null) {
            fC = z74Var4.c();
            fD = z74Var4.d();
            f = f2 - 3.0f;
        } else {
            fC = (z74Var2.c() - z74Var.c()) + z74Var3.c();
            fD = (z74Var2.d() - z74Var.d()) + z74Var3.d();
            f = f2;
        }
        return fs3.b(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, z74Var.c(), z74Var.d(), z74Var2.c(), z74Var2.d(), fC, fD, z74Var3.c(), z74Var3.d());
    }

    public static mq h(mq mqVar, fs3 fs3Var, int i) {
        return uy1.b().d(mqVar, i, i, fs3Var);
    }

    public final float a(z74 z74Var, z74 z74Var2, z74 z74Var3) {
        return (b(z74Var, z74Var2) + b(z74Var, z74Var3)) / 2.0f;
    }

    public final float b(z74 z74Var, z74 z74Var2) {
        float fJ = j((int) z74Var.c(), (int) z74Var.d(), (int) z74Var2.c(), (int) z74Var2.d());
        float fJ2 = j((int) z74Var2.c(), (int) z74Var2.d(), (int) z74Var.c(), (int) z74Var.d());
        if (Float.isNaN(fJ)) {
            return fJ2 / 7.0f;
        }
        return Float.isNaN(fJ2) ? fJ / 7.0f : (fJ + fJ2) / 14.0f;
    }

    public final ay0 e(Map map) {
        this.b = map == null ? null : (a84) map.get(oo0.NEED_RESULT_POINT_CALLBACK);
        return g(new rp1(this.a, this.b).g(map));
    }

    public final x8 f(float f, int i, int i2, float f2) throws f53 {
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        int iMin = Math.min(this.a.j() - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw f53.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(this.a.g() - 1, i2 + i3) - iMax2;
        if (iMin2 >= f3) {
            return new y8(this.a, iMax, iMax2, iMin, iMin2, f, this.b).c();
        }
        throw f53.getNotFoundInstance();
    }

    public final ay0 g(sp1 sp1Var) throws f53, as1 {
        x8 x8VarF;
        pp1 pp1VarB = sp1Var.b();
        pp1 pp1VarC = sp1Var.c();
        pp1 pp1VarA = sp1Var.a();
        float fA = a(pp1VarB, pp1VarC, pp1VarA);
        if (fA < 1.0f) {
            throw f53.getNotFoundInstance();
        }
        int iC = c(pp1VarB, pp1VarC, pp1VarA, fA);
        v85 v85VarG = v85.g(iC);
        int iE = v85VarG.e() - 7;
        if (v85VarG.d().length <= 0) {
            x8VarF = null;
            break;
        }
        float fC = (pp1VarC.c() - pp1VarB.c()) + pp1VarA.c();
        float fD = (pp1VarC.d() - pp1VarB.d()) + pp1VarA.d();
        float f = 1.0f - (3.0f / iE);
        int iC2 = (int) (pp1VarB.c() + ((fC - pp1VarB.c()) * f));
        int iD = (int) (pp1VarB.d() + (f * (fD - pp1VarB.d())));
        int i = 4;
        while (true) {
            if (i > 16) {
                x8VarF = null;
                break;
            }
            try {
                x8VarF = f(fA, iC2, iD, i);
                break;
            } catch (f53 unused) {
                i <<= 1;
            }
        }
        return new ay0(h(this.a, d(pp1VarB, pp1VarC, pp1VarA, x8VarF, iC), iC), x8VarF == null ? new z74[]{pp1VarA, pp1VarB, pp1VarC} : new z74[]{pp1VarA, pp1VarB, pp1VarC, x8VarF});
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x0089 A[RETURN] */
    public final float i(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int iAbs = Math.abs(i7 - i5);
        int iAbs2 = Math.abs(i8 - i6);
        int i11 = 2;
        int i12 = (-iAbs) / 2;
        int i13 = i5 < i7 ? 1 : -1;
        int i14 = i6 < i8 ? 1 : -1;
        int i15 = i7 + i13;
        int i16 = i5;
        int i17 = i6;
        int i18 = 0;
        while (i16 != i15) {
            boolean z2 = z;
            if ((i18 == i10 ? i10 : 0) == this.a.d(z ? i17 : i16, z ? i16 : i17)) {
                if (i18 == 2) {
                    return ys2.b(i16, i17, i5, i6);
                }
                i18++;
            }
            i12 += iAbs2;
            if (i12 > 0) {
                if (i17 == i8) {
                    i9 = 2;
                    if (i18 == i9) {
                        return ys2.b(i15, i8, i5, i6);
                    }
                    return Float.NaN;
                }
                i17 += i14;
                i12 -= iAbs;
            }
            i16 += i13;
            iAbs = iAbs;
            z = z2;
            i10 = 1;
            i11 = 2;
        }
        i9 = i11;
        if (i18 == i9) {
            return ys2.b(i15, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float j(int i, int i2, int i3, int i4) {
        float fJ;
        float fG;
        float fI = i(i, i2, i3, i4);
        int iJ = i - (i3 - i);
        int iG = 0;
        if (iJ < 0) {
            fJ = i / (i - iJ);
            iJ = 0;
        } else if (iJ >= this.a.j()) {
            fJ = ((this.a.j() - 1) - i) / (iJ - i);
            iJ = this.a.j() - 1;
        } else {
            fJ = 1.0f;
        }
        float f = i2;
        int i5 = (int) (f - ((i4 - i2) * fJ));
        if (i5 < 0) {
            fG = f / (i2 - i5);
        } else if (i5 >= this.a.g()) {
            fG = ((this.a.g() - 1) - i2) / (i5 - i2);
            iG = this.a.g() - 1;
        } else {
            iG = i5;
            fG = 1.0f;
        }
        return (fI + i(i, i2, (int) (i + ((iJ - i) * fG)), iG)) - 1.0f;
    }
}
