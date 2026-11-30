package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class rp1 {
    public static final rp1$b f = new rp1$b(null);
    public final mq a;
    public boolean c;
    public final a84 e;
    public final List b = new ArrayList();
    public final int[] d = new int[5];

    public rp1(mq mqVar, a84 a84Var) {
        this.a = mqVar;
        this.e = a84Var;
    }

    public static float a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static void e(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    public static void f(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    public static boolean i(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f2 = i / 7.0f;
        float f3 = f2 / 2.0f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    public static boolean j(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f2 = i / 7.0f;
        float f3 = f2 / 1.333f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    public static double o(pp1 pp1Var, pp1 pp1Var2) {
        double dC = pp1Var.c() - pp1Var2.c();
        double d = pp1Var.d() - pp1Var2.d();
        return (dC * dC) + (d * d);
    }

    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] iArrK = k();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.a.d(i2 - i6, i - i6)) {
            iArrK[2] = iArrK[2] + 1;
            i6++;
        }
        if (iArrK[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.a.d(i2 - i6, i - i6)) {
            iArrK[1] = iArrK[1] + 1;
            i6++;
        }
        if (iArrK[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.a.d(i2 - i6, i - i6)) {
            iArrK[0] = iArrK[0] + 1;
            i6++;
        }
        if (iArrK[0] == 0) {
            return false;
        }
        int iG = this.a.g();
        int iJ = this.a.j();
        int i7 = 1;
        while (true) {
            int i8 = i + i7;
            if (i8 >= iG || (i5 = i2 + i7) >= iJ || !this.a.d(i5, i8)) {
                break;
            }
            iArrK[2] = iArrK[2] + 1;
            i7++;
        }
        while (true) {
            int i9 = i + i7;
            if (i9 >= iG || (i4 = i2 + i7) >= iJ || this.a.d(i4, i9)) {
                break;
            }
            iArrK[3] = iArrK[3] + 1;
            i7++;
        }
        if (iArrK[3] == 0) {
            return false;
        }
        while (true) {
            int i10 = i + i7;
            if (i10 >= iG || (i3 = i2 + i7) >= iJ || !this.a.d(i3, i10)) {
                break;
            }
            iArrK[4] = iArrK[4] + 1;
            i7++;
        }
        if (iArrK[4] == 0) {
            return false;
        }
        return j(iArrK);
    }

    public final float c(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        mq mqVar = this.a;
        int iJ = mqVar.j();
        int[] iArrK = k();
        int i8 = i;
        while (i8 >= 0 && mqVar.d(i8, i2)) {
            iArrK[2] = iArrK[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !mqVar.d(i8, i2)) {
            int i9 = iArrK[1];
            if (i9 > i3) {
                break;
            }
            iArrK[1] = i9 + 1;
            i8--;
        }
        if (i8 >= 0 && iArrK[1] <= i3) {
            while (i8 >= 0 && mqVar.d(i8, i2) && (i7 = iArrK[0]) <= i3) {
                iArrK[0] = i7 + 1;
                i8--;
            }
            if (iArrK[0] > i3) {
                return Float.NaN;
            }
            int i10 = i + 1;
            while (i10 < iJ && mqVar.d(i10, i2)) {
                iArrK[2] = iArrK[2] + 1;
                i10++;
            }
            if (i10 == iJ) {
                return Float.NaN;
            }
            while (i10 < iJ && !mqVar.d(i10, i2) && (i6 = iArrK[3]) < i3) {
                iArrK[3] = i6 + 1;
                i10++;
            }
            if (i10 != iJ && iArrK[3] < i3) {
                while (i10 < iJ && mqVar.d(i10, i2) && (i5 = iArrK[4]) < i3) {
                    iArrK[4] = i5 + 1;
                    i10++;
                }
                int i11 = iArrK[4];
                if (i11 < i3 && Math.abs(((((iArrK[0] + iArrK[1]) + iArrK[2]) + iArrK[3]) + i11) - i4) * 5 < i4 && i(iArrK)) {
                    return a(iArrK, i10);
                }
            }
        }
        return Float.NaN;
    }

    public final float d(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        mq mqVar = this.a;
        int iG = mqVar.g();
        int[] iArrK = k();
        int i8 = i;
        while (i8 >= 0 && mqVar.d(i2, i8)) {
            iArrK[2] = iArrK[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !mqVar.d(i2, i8)) {
            int i9 = iArrK[1];
            if (i9 > i3) {
                break;
            }
            iArrK[1] = i9 + 1;
            i8--;
        }
        if (i8 >= 0 && iArrK[1] <= i3) {
            while (i8 >= 0 && mqVar.d(i2, i8) && (i7 = iArrK[0]) <= i3) {
                iArrK[0] = i7 + 1;
                i8--;
            }
            if (iArrK[0] > i3) {
                return Float.NaN;
            }
            int i10 = i + 1;
            while (i10 < iG && mqVar.d(i2, i10)) {
                iArrK[2] = iArrK[2] + 1;
                i10++;
            }
            if (i10 == iG) {
                return Float.NaN;
            }
            while (i10 < iG && !mqVar.d(i2, i10) && (i6 = iArrK[3]) < i3) {
                iArrK[3] = i6 + 1;
                i10++;
            }
            if (i10 != iG && iArrK[3] < i3) {
                while (i10 < iG && mqVar.d(i2, i10) && (i5 = iArrK[4]) < i3) {
                    iArrK[4] = i5 + 1;
                    i10++;
                }
                int i11 = iArrK[4];
                if (i11 < i3 && Math.abs(((((iArrK[0] + iArrK[1]) + iArrK[2]) + iArrK[3]) + i11) - i4) * 5 < i4 * 2 && i(iArrK)) {
                    return a(iArrK, i10);
                }
            }
        }
        return Float.NaN;
    }

    public final sp1 g(Map map) throws f53 {
        boolean z = map != null && map.containsKey(oo0.TRY_HARDER);
        int iG = this.a.g();
        int iJ = this.a.j();
        int i = (iG * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        boolean zM = false;
        while (i2 < iG && !zM) {
            e(iArr);
            int i3 = 0;
            int i4 = 0;
            while (i3 < iJ) {
                if (this.a.d(i3, i2)) {
                    if ((i4 & 1) == 1) {
                        i4++;
                    }
                    iArr[i4] = iArr[i4] + 1;
                } else if ((i4 & 1) != 0) {
                    iArr[i4] = iArr[i4] + 1;
                } else if (i4 != 4) {
                    i4++;
                    iArr[i4] = iArr[i4] + 1;
                } else if (i(iArr) && l(iArr, i2, i3)) {
                    if (this.c) {
                        zM = m();
                    } else {
                        int iH = h();
                        int i5 = iArr[2];
                        if (iH > i5) {
                            i2 += (iH - i5) - 2;
                            i3 = iJ - 1;
                        }
                    }
                    e(iArr);
                    i = 2;
                    i4 = 0;
                } else {
                    f(iArr);
                    i4 = 3;
                }
                i3++;
            }
            if (i(iArr) && l(iArr, i2, iJ)) {
                i = iArr[0];
                if (this.c) {
                    zM = m();
                }
            }
            i2 += i;
        }
        pp1[] pp1VarArrN = n();
        z74.e(pp1VarArrN);
        return new sp1(pp1VarArrN);
    }

    public final int h() {
        if (this.b.size() <= 1) {
            return 0;
        }
        pp1 pp1Var = null;
        for (pp1 pp1Var2 : this.b) {
            if (pp1Var2.h() >= 2) {
                if (pp1Var != null) {
                    this.c = true;
                    return ((int) (Math.abs(pp1Var.c() - pp1Var2.c()) - Math.abs(pp1Var.d() - pp1Var2.d()))) / 2;
                }
                pp1Var = pp1Var2;
            }
        }
        return 0;
    }

    public final int[] k() {
        e(this.d);
        return this.d;
    }

    public final boolean l(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i2);
        float fD = d(i, iA, iArr[2], i3);
        if (!Float.isNaN(fD)) {
            int i4 = (int) fD;
            float fC = c(iA, i4, iArr[2], i3);
            if (!Float.isNaN(fC) && b(i4, (int) fC)) {
                float f2 = i3 / 7.0f;
                for (int i5 = 0; i5 < this.b.size(); i5++) {
                    pp1 pp1Var = (pp1) this.b.get(i5);
                    if (pp1Var.f(f2, fD, fC)) {
                        this.b.set(i5, pp1Var.g(fD, fC, f2));
                        return true;
                    }
                }
                pp1 pp1Var2 = new pp1(fC, fD, f2);
                this.b.add(pp1Var2);
                a84 a84Var = this.e;
                if (a84Var != null) {
                    a84Var.a(pp1Var2);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean m() {
        int size = this.b.size();
        float fAbs = 0.0f;
        int i = 0;
        float fI = 0.0f;
        for (pp1 pp1Var : this.b) {
            if (pp1Var.h() >= 2) {
                i++;
                fI += pp1Var.i();
            }
        }
        if (i < 3) {
            return false;
        }
        float f2 = fI / size;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(((pp1) it.next()).i() - f2);
        }
        return fAbs <= fI * 0.05f;
    }

    public final pp1[] n() throws f53 {
        double d;
        if (this.b.size() < 3) {
            throw f53.getNotFoundInstance();
        }
        this.b.sort(f);
        pp1[] pp1VarArr = new pp1[3];
        int i = 0;
        double d2 = Double.MAX_VALUE;
        while (i < this.b.size() - 2) {
            pp1 pp1Var = (pp1) this.b.get(i);
            float fI = pp1Var.i();
            i++;
            int i2 = i;
            while (i2 < this.b.size() - 1) {
                pp1 pp1Var2 = (pp1) this.b.get(i2);
                double dO = o(pp1Var, pp1Var2);
                i2++;
                for (int i3 = i2; i3 < this.b.size(); i3++) {
                    pp1 pp1Var3 = (pp1) this.b.get(i3);
                    if (pp1Var3.i() <= 1.4f * fI) {
                        double dO2 = o(pp1Var2, pp1Var3);
                        double dO3 = o(pp1Var, pp1Var3);
                        if (dO < dO2) {
                            if (dO2 <= dO3) {
                                dO3 = dO2;
                                dO2 = dO3;
                            } else if (dO >= dO3) {
                                d = dO3;
                                dO3 = dO;
                            }
                            d = dO;
                        } else {
                            if (dO2 >= dO3) {
                                d = dO3;
                                dO3 = dO2;
                            } else if (dO < dO3) {
                                d = dO2;
                                dO2 = dO3;
                                dO3 = dO;
                            } else {
                                d = dO2;
                            }
                            dO2 = dO;
                        }
                        double dAbs = Math.abs(dO2 - (dO3 * 2.0d)) + Math.abs(dO2 - (d * 2.0d));
                        if (dAbs < d2) {
                            pp1VarArr[0] = pp1Var;
                            pp1VarArr[1] = pp1Var2;
                            pp1VarArr[2] = pp1Var3;
                            d2 = dAbs;
                        }
                    }
                }
            }
        }
        if (d2 != Double.MAX_VALUE) {
            return pp1VarArr;
        }
        throw f53.getNotFoundInstance();
    }
}
