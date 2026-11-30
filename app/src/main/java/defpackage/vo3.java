package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class vo3 {
    public static final a91 a = new a91();

    public static rt a(vx0 vx0Var) {
        int[] iArrJ;
        if (vx0Var == null || (iArrJ = vx0Var.j()) == null) {
            return null;
        }
        int iP = p(iArrJ);
        int i = 0;
        int i2 = 0;
        for (int i3 : iArrJ) {
            i2 += iP - i3;
            if (i3 > 0) {
                break;
            }
        }
        ad0[] ad0VarArrD = vx0Var.d();
        for (int i4 = 0; i2 > 0 && ad0VarArrD[i4] == null; i4++) {
            i2--;
        }
        for (int length = iArrJ.length - 1; length >= 0; length--) {
            int i5 = iArrJ[length];
            i += iP - i5;
            if (i5 > 0) {
                break;
            }
        }
        for (int length2 = ad0VarArrD.length - 1; i > 0 && ad0VarArrD[length2] == null; length2--) {
            i--;
        }
        return vx0Var.a().a(i2, i, vx0Var.k());
    }

    public static void b(tx0 tx0Var, hn[][] hnVarArr) throws f53 {
        hn hnVar = hnVarArr[0][1];
        int[] iArrA = hnVar.a();
        int iJ = (tx0Var.j() * tx0Var.l()) - r(tx0Var.k());
        if (iArrA.length == 0) {
            if (iJ <= 0 || iJ > 928) {
                throw f53.getNotFoundInstance();
            }
            hnVar.b(iJ);
            return;
        }
        if (iArrA[0] == iJ || iJ <= 0 || iJ > 928) {
            return;
        }
        hnVar.b(iJ);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0011  */
    /* JADX WARN: Code duplicated, block: B:14:0x0017  */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[LOOP:1: B:8:0x000a->B:17:0x0020, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x001f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0022 A[EDGE_INSN: B:24:0x0022->B:18:0x0022 BREAK  A[LOOP:1: B:8:0x000a->B:17:0x0020], SYNTHETIC] */
    public static int c(mq mqVar, int i, int i2, boolean z, int i3, int i4) {
        int i5 = z ? -1 : 1;
        int i6 = i3;
        for (int i7 = 0; i7 < 2; i7++) {
            while (true) {
                if (!z) {
                    if (i6 >= i2) {
                        break;
                    }
                    if (z == mqVar.d(i6, i4)) {
                        break;
                        break;
                    }
                    if (Math.abs(i3 - i6) > 2) {
                        return i3;
                    }
                    i6 += i5;
                } else {
                    if (i6 < i) {
                        break;
                    }
                    if (z == mqVar.d(i6, i4)) {
                        break;
                    }
                    if (Math.abs(i3 - i6) > 2) {
                        return i3;
                    }
                    i6 += i5;
                }
            }
            i5 = -i5;
            z = !z;
        }
        return i6;
    }

    public static boolean d(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    public static int e(int[] iArr, int[] iArr2, int i) throws na0 {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return a.a(iArr, i, iArr2);
        }
        throw na0.getChecksumInstance();
    }

    public static hn[][] f(tx0 tx0Var) {
        int iC;
        hn[][] hnVarArr = (hn[][]) Array.newInstance((Class<?>) hn.class, tx0Var.l(), tx0Var.j() + 2);
        for (hn[] hnVarArr2 : hnVarArr) {
            int i = 0;
            while (true) {
                if (i < hnVarArr2.length) {
                    hnVarArr2[i] = new hn();
                    i++;
                }
            }
        }
        int i2 = 0;
        for (ux0 ux0Var : tx0Var.o()) {
            if (ux0Var != null) {
                for (ad0 ad0Var : ux0Var.d()) {
                    if (ad0Var != null && (iC = ad0Var.c()) >= 0 && iC < hnVarArr.length) {
                        hnVarArr[iC][i2].b(ad0Var.e());
                    }
                }
            }
            i2++;
        }
        return hnVarArr;
    }

    public static kp0 g(tx0 tx0Var) throws f53 {
        hn[][] hnVarArrF = f(tx0Var);
        b(tx0Var, hnVarArrF);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[tx0Var.l() * tx0Var.j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < tx0Var.l(); i++) {
            int i2 = 0;
            while (i2 < tx0Var.j()) {
                int i3 = i2 + 1;
                int[] iArrA = hnVarArrF[i][i3].a();
                int iJ = (tx0Var.j() * i) + i2;
                if (iArrA.length == 0) {
                    arrayList.add(Integer.valueOf(iJ));
                } else if (iArrA.length == 1) {
                    iArr[iJ] = iArrA[0];
                } else {
                    arrayList3.add(Integer.valueOf(iJ));
                    arrayList2.add(iArrA);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return h(tx0Var.k(), iArr, ro3.b(arrayList), ro3.b(arrayList3), iArr2);
    }

    public static kp0 h(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws na0 {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i2 = 100;
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                throw na0.getChecksumInstance();
            }
            for (int i4 = 0; i4 < length; i4++) {
                iArr[iArr3[i4]] = iArr4[i4][iArr5[i4]];
            }
            try {
                return j(iArr, i, iArr2);
            } catch (na0 unused) {
                if (length == 0) {
                    throw na0.getChecksumInstance();
                }
                for (int i5 = 0; i5 < length; i5++) {
                    int i6 = iArr5[i5];
                    if (i6 < iArr4[i5].length - 1) {
                        iArr5[i5] = i6 + 1;
                        break;
                    }
                    iArr5[i5] = 0;
                    if (i5 == length - 1) {
                        throw na0.getChecksumInstance();
                    }
                }
                i2 = i3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ef A[SYNTHETIC] */
    public static kp0 i(mq mqVar, z74 z74Var, z74 z74Var2, z74 z74Var3, z74 z74Var4, int i, int i2) {
        ux0 vx0Var;
        ux0 ux0Var;
        int i3;
        int i4;
        ad0 ad0VarK;
        vx0 vx0Var2 = null;
        boolean z = true;
        rt rtVar = new rt(mqVar, z74Var, z74Var2, z74Var3, z74Var4);
        vx0 vx0VarS = null;
        boolean z2 = true;
        while (true) {
            vx0 vx0VarS2 = z74Var != null ? s(mqVar, rtVar, z74Var, true, i, i2) : vx0Var2;
            if (z74Var3 != null) {
                vx0VarS = s(mqVar, rtVar, z74Var3, false, i, i2);
            }
            rt rtVar2 = rtVar;
            tx0 tx0VarV = v(vx0VarS2, vx0VarS);
            if (tx0VarV == null) {
                throw f53.getNotFoundInstance();
            }
            rtVar = tx0VarV.m();
            if (!z2 || rtVar == null || (rtVar.g() >= rtVar2.g() && rtVar.e() <= rtVar2.e())) {
                tx0VarV.p(rtVar2);
                int iJ = tx0VarV.j() + 1;
                tx0VarV.q(0, vx0VarS2);
                tx0VarV.q(iJ, vx0VarS);
                boolean z3 = vx0VarS2 != null;
                int i5 = i;
                int i6 = i2;
                int i7 = 1;
                while (i7 <= iJ) {
                    int i8 = z3 ? i7 : iJ - i7;
                    if (tx0VarV.n(i8) == null) {
                        if (i8 == 0 || i8 == iJ) {
                            vx0Var = new vx0(rtVar2, i8 == 0 ? z : false);
                        } else {
                            vx0Var = new ux0(rtVar2);
                        }
                        tx0VarV.q(i8, vx0Var);
                        int i9 = -1;
                        int iMin = i5;
                        int iMax = i6;
                        int iG = rtVar2.g();
                        int i10 = -1;
                        while (iG <= rtVar2.e()) {
                            int iT = t(tx0VarV, i8, iG, z3);
                            if (iT >= 0 && iT <= rtVar2.d()) {
                                ux0Var = vx0Var;
                                i3 = i9;
                                i4 = iT;
                                ad0VarK = k(mqVar, rtVar2.f(), rtVar2.d(), z3, i4, iG, iMin, iMax);
                                if (ad0VarK != null) {
                                    ux0Var.f(iG, ad0VarK);
                                    iMin = Math.min(iMin, ad0VarK.f());
                                    iMax = Math.max(iMax, ad0VarK.f());
                                    i10 = i4;
                                }
                            } else if (i10 != i9) {
                                iT = i10;
                                ux0Var = vx0Var;
                                i3 = i9;
                                i4 = iT;
                                ad0VarK = k(mqVar, rtVar2.f(), rtVar2.d(), z3, i4, iG, iMin, iMax);
                                if (ad0VarK != null) {
                                    ux0Var.f(iG, ad0VarK);
                                    iMin = Math.min(iMin, ad0VarK.f());
                                    iMax = Math.max(iMax, ad0VarK.f());
                                    i10 = i4;
                                }
                            } else {
                                ux0Var = vx0Var;
                                i3 = i9;
                            }
                            iG++;
                            vx0Var = ux0Var;
                            i9 = i3;
                        }
                        i5 = iMin;
                        i6 = iMax;
                    }
                    i7++;
                    z = true;
                }
                return g(tx0VarV);
            }
            vx0Var2 = vx0VarS2;
            z2 = false;
        }
    }

    public static kp0 j(int[] iArr, int i, int[] iArr2) throws na0, as1 {
        if (iArr.length == 0) {
            throw as1.getFormatInstance();
        }
        int i2 = 1 << (i + 1);
        int iE = e(iArr, iArr2, i2);
        w(iArr, i2);
        kp0 kp0VarB = to0.b(iArr, String.valueOf(i));
        kp0VarB.k(Integer.valueOf(iE));
        kp0VarB.j(Integer.valueOf(iArr2.length));
        return kp0VarB;
    }

    public static ad0 k(mq mqVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int iD;
        int iA;
        int iC = c(mqVar, i, i2, z, i3, i4);
        int[] iArrQ = q(mqVar, i, i2, z, iC, i4);
        if (iArrQ == null) {
            return null;
        }
        int iD2 = ys2.d(iArrQ);
        if (z) {
            i7 = iC + iD2;
        } else {
            for (int i8 = 0; i8 < iArrQ.length / 2; i8++) {
                int i9 = iArrQ[i8];
                iArrQ[i8] = iArrQ[(iArrQ.length - 1) - i8];
                iArrQ[(iArrQ.length - 1) - i8] = i9;
            }
            iC -= iD2;
            i7 = iC;
        }
        if (d(iD2, i5, i6) && (iA = ro3.a((iD = qo3.d(iArrQ)))) != -1) {
            return new ad0(iC, i7, n(iD), iA);
        }
        return null;
    }

    public static bn l(vx0 vx0Var, vx0 vx0Var2) {
        bn bnVarI;
        bn bnVarI2;
        if (vx0Var == null || (bnVarI = vx0Var.i()) == null) {
            if (vx0Var2 == null) {
                return null;
            }
            return vx0Var2.i();
        }
        if (vx0Var2 == null || (bnVarI2 = vx0Var2.i()) == null || bnVarI.a() == bnVarI2.a() || bnVarI.b() == bnVarI2.b() || bnVarI.c() == bnVarI2.c()) {
            return bnVarI;
        }
        return null;
    }

    public static int[] m(int i) {
        int[] iArr = new int[8];
        int i2 = 0;
        int i3 = 7;
        while (true) {
            int i4 = i & 1;
            if (i4 != i2) {
                i3--;
                if (i3 < 0) {
                    return iArr;
                }
                i2 = i4;
            }
            iArr[i3] = iArr[i3] + 1;
            i >>= 1;
        }
    }

    public static int n(int i) {
        return o(m(i));
    }

    public static int o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    public static int p(int[] iArr) {
        int iMax = -1;
        for (int i : iArr) {
            iMax = Math.max(iMax, i);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:28:0x0027 A[EDGE_INSN: B:28:0x0027->B:16:0x0027 BREAK  A[LOOP:0: B:7:0x000c->B:31:0x000c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x001b A[SYNTHETIC] */
    public static int[] q(mq mqVar, int i, int i2, boolean z, int i3, int i4) {
        int[] iArr = new int[8];
        int i5 = z ? 1 : -1;
        int i6 = 0;
        boolean z2 = z;
        while (true) {
            if (!z) {
                if (i3 < i) {
                    break;
                }
                if (i6 < 8) {
                    break;
                    break;
                }
                if (mqVar.d(i3, i4) == z2) {
                    iArr[i6] = iArr[i6] + 1;
                    i3 += i5;
                } else {
                    i6++;
                    z2 = !z2;
                }
            } else {
                if (i3 >= i2) {
                    break;
                }
                if (i6 < 8) {
                    break;
                }
                if (mqVar.d(i3, i4) == z2) {
                    iArr[i6] = iArr[i6] + 1;
                    i3 += i5;
                } else {
                    i6++;
                    z2 = !z2;
                }
            }
        }
        if (i6 != 8) {
            if (z) {
                i = i2;
            }
            if (i3 != i || i6 != 7) {
                return null;
            }
        }
        return iArr;
    }

    public static int r(int i) {
        return 2 << i;
    }

    public static vx0 s(mq mqVar, rt rtVar, z74 z74Var, boolean z, int i, int i2) {
        vx0 vx0Var = new vx0(rtVar, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int iC = (int) z74Var.c();
            for (int iD = (int) z74Var.d(); iD <= rtVar.e() && iD >= rtVar.g(); iD += i4) {
                ad0 ad0VarK = k(mqVar, 0, mqVar.j(), z, iC, iD, i, i2);
                if (ad0VarK != null) {
                    vx0Var.f(iD, ad0VarK);
                    iC = z ? ad0VarK.d() : ad0VarK.b();
                }
            }
            i3++;
        }
        return vx0Var;
    }

    public static int t(tx0 tx0Var, int i, int i2, boolean z) {
        int i3 = z ? 1 : -1;
        int i4 = i - i3;
        ad0 ad0VarB = u(tx0Var, i4) ? tx0Var.n(i4).b(i2) : null;
        if (ad0VarB != null) {
            return z ? ad0VarB.b() : ad0VarB.d();
        }
        ad0 ad0VarC = tx0Var.n(i).c(i2);
        if (ad0VarC != null) {
            return z ? ad0VarC.d() : ad0VarC.b();
        }
        if (u(tx0Var, i4)) {
            ad0VarC = tx0Var.n(i4).c(i2);
        }
        if (ad0VarC != null) {
            return z ? ad0VarC.b() : ad0VarC.d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!u(tx0Var, i)) {
                rt rtVarM = tx0Var.m();
                return z ? rtVarM.f() : rtVarM.d();
            }
            for (ad0 ad0Var : tx0Var.n(i).d()) {
                if (ad0Var != null) {
                    return (z ? ad0Var.b() : ad0Var.d()) + (i3 * i5 * (ad0Var.b() - ad0Var.d()));
                }
            }
            i5++;
        }
    }

    public static boolean u(tx0 tx0Var, int i) {
        return i >= 0 && i <= tx0Var.j() + 1;
    }

    public static tx0 v(vx0 vx0Var, vx0 vx0Var2) {
        bn bnVarL;
        if ((vx0Var == null && vx0Var2 == null) || (bnVarL = l(vx0Var, vx0Var2)) == null) {
            return null;
        }
        return new tx0(bnVarL, rt.j(a(vx0Var), a(vx0Var2)));
    }

    public static void w(int[] iArr, int i) throws as1 {
        if (iArr.length < 4) {
            throw as1.getFormatInstance();
        }
        int i2 = iArr[0];
        if (i2 > iArr.length) {
            throw as1.getFormatInstance();
        }
        if (i2 == 0) {
            if (i >= iArr.length) {
                throw as1.getFormatInstance();
            }
            iArr[0] = iArr.length - i;
        }
    }
}
