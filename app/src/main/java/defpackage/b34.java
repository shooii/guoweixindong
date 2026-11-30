package defpackage;

import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b34 extends g1 {
    public static final int[] i = {1, 10, 34, 70, 126};
    public static final int[] j = {4, 20, 48, 81};
    public static final int[] k = {0, 161, 961, TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC, 2715};
    public static final int[] l = {0, 336, 1036, 1516};
    public static final int[] m = {8, 6, 4, 3, 1};
    public static final int[] n = {2, 4, 6, 8};
    public static final int[][] o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};
    public final List g = new ArrayList();
    public final List h = new ArrayList();

    public static void r(Collection collection, dp3 dp3Var) {
        if (dp3Var == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            dp3 dp3Var2 = (dp3) it.next();
            if (dp3Var2.b() == dp3Var.b()) {
                dp3Var2.e();
                return;
            }
        }
        collection.add(dp3Var);
    }

    public static boolean t(dp3 dp3Var, dp3 dp3Var2) {
        int iA = (dp3Var.a() + (dp3Var2.a() * 16)) % 79;
        int iC = (dp3Var.d().c() * 9) + dp3Var2.d().c();
        if (iC > 72) {
            iC--;
        }
        if (iC > 8) {
            iC--;
        }
        return iA == iC;
    }

    public static w74 u(dp3 dp3Var, dp3 dp3Var2) {
        String strValueOf = String.valueOf((((long) dp3Var.b()) * 4537077) + ((long) dp3Var2.b()));
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(strValueOf);
        int i2 = 0;
        for (int i3 = 0; i3 < 13; i3++) {
            int iCharAt = sb.charAt(i3) - '0';
            if ((i3 & 1) == 0) {
                iCharAt *= 3;
            }
            i2 += iCharAt;
        }
        int i4 = 10 - (i2 % 10);
        if (i4 == 10) {
            i4 = 0;
        }
        sb.append(i4);
        z74[] z74VarArrA = dp3Var.d().a();
        z74[] z74VarArrA2 = dp3Var2.d().a();
        return new w74(sb.toString(), null, new z74[]{z74VarArrA[0], z74VarArrA[1], z74VarArrA2[0], z74VarArrA2[1]}, an.RSS_14);
    }

    @Override // defpackage.qm3
    public w74 c(int i2, kq kqVar, Map map) throws f53 {
        r(this.g, w(kqVar, false, i2, map));
        kqVar.j();
        r(this.h, w(kqVar, true, i2, map));
        kqVar.j();
        for (dp3 dp3Var : this.g) {
            if (dp3Var.c() > 1) {
                for (dp3 dp3Var2 : this.h) {
                    if (dp3Var2.c() > 1 && t(dp3Var, dp3Var2)) {
                        return u(dp3Var, dp3Var2);
                    }
                }
            }
        }
        throw f53.getNotFoundInstance();
    }

    @Override // defpackage.qm3, defpackage.q34
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[PHI: r6 r7
  0x0025: PHI (r6v7 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:23:0x0041, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0025: PHI (r7v11 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:23:0x0041, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x002a A[PHI: r6 r7
  0x002a: PHI (r6v5 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002a: PHI (r7v5 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r6 r7
  0x002d: PHI (r6v4 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002d: PHI (r7v4 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    public final void s(boolean z, int i2) throws f53 {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int iD = ys2.d(m());
        int iD2 = ys2.d(k());
        boolean z6 = true;
        if (z) {
            if (iD > 12) {
                z3 = true;
                z2 = false;
            } else if (iD < 4) {
                z2 = true;
                z3 = false;
            } else {
                z2 = false;
                z3 = false;
            }
            if (iD2 > 12) {
                z5 = true;
                z4 = false;
            } else if (iD2 < 4) {
                z4 = true;
                z5 = false;
            } else {
                z4 = false;
                z5 = false;
            }
        } else {
            if (iD > 11) {
                z3 = true;
                z2 = false;
            } else if (iD < 5) {
                z2 = true;
                z3 = false;
            } else {
                z2 = false;
                z3 = false;
            }
            if (iD2 > 10) {
                z5 = true;
                z4 = false;
            } else if (iD2 < 4) {
                z4 = true;
                z5 = false;
            } else {
                z4 = false;
                z5 = false;
            }
        }
        int i3 = (iD + iD2) - i2;
        boolean z7 = (iD & 1) == z;
        boolean z8 = (iD2 & 1) == 1;
        if (i3 != -1) {
            if (i3 != 0) {
                if (i3 != 1) {
                    throw f53.getNotFoundInstance();
                }
                if (z7) {
                    if (z8) {
                        throw f53.getNotFoundInstance();
                    }
                    z3 = true;
                } else {
                    if (!z8) {
                        throw f53.getNotFoundInstance();
                    }
                    z5 = true;
                }
            } else if (z7) {
                if (!z8) {
                    throw f53.getNotFoundInstance();
                }
                if (iD < iD2) {
                    z5 = true;
                } else {
                    z4 = true;
                    z3 = true;
                }
            } else if (z8) {
                throw f53.getNotFoundInstance();
            }
            z6 = z2;
        } else if (z7) {
            if (z8) {
                throw f53.getNotFoundInstance();
            }
        } else {
            if (!z8) {
                throw f53.getNotFoundInstance();
            }
            z4 = true;
            z6 = z2;
        }
        if (z6) {
            if (z3) {
                throw f53.getNotFoundInstance();
            }
            g1.o(m(), n());
        }
        if (z3) {
            g1.h(m(), n());
        }
        if (z4) {
            if (z5) {
                throw f53.getNotFoundInstance();
            }
            g1.o(k(), n());
        }
        if (z5) {
            g1.h(k(), l());
        }
    }

    public final fn0 v(kq kqVar, qp1 qp1Var, boolean z) throws f53 {
        int[] iArrI = i();
        Arrays.fill(iArrI, 0);
        if (z) {
            qm3.g(kqVar, qp1Var.b()[0], iArrI);
        } else {
            qm3.f(kqVar, qp1Var.b()[1], iArrI);
            int i2 = 0;
            for (int length = iArrI.length - 1; i2 < length; length--) {
                int i3 = iArrI[i2];
                iArrI[i2] = iArrI[length];
                iArrI[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float fD = ys2.d(iArrI) / i4;
        int[] iArrM = m();
        int[] iArrK = k();
        float[] fArrN = n();
        float[] fArrL = l();
        for (int i5 = 0; i5 < iArrI.length; i5++) {
            float f = iArrI[i5] / fD;
            int i6 = (int) (0.5f + f);
            if (i6 <= 0) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                iArrM[i7] = i6;
                fArrN[i7] = f - i6;
            } else {
                iArrK[i7] = i6;
                fArrL[i7] = f - i6;
            }
        }
        s(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = iArrM.length - 1; length2 >= 0; length2--) {
            int i10 = iArrM[length2];
            i8 = (i8 * 9) + i10;
            i9 += i10;
        }
        int i11 = 0;
        int i12 = 0;
        for (int length3 = iArrK.length - 1; length3 >= 0; length3--) {
            int i13 = iArrK[length3];
            i11 = (i11 * 9) + i13;
            i12 += i13;
        }
        int i14 = i8 + (i11 * 3);
        if (!z) {
            if ((i12 & 1) != 0 || i12 > 10 || i12 < 4) {
                throw f53.getNotFoundInstance();
            }
            int i15 = (10 - i12) / 2;
            int i16 = n[i15];
            return new fn0((d34.b(iArrK, 9 - i16, false) * j[i15]) + d34.b(iArrM, i16, true) + l[i15], i14);
        }
        if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
            throw f53.getNotFoundInstance();
        }
        int i17 = (12 - i9) / 2;
        int i18 = m[i17];
        return new fn0((d34.b(iArrM, i18, false) * i[i17]) + d34.b(iArrK, 9 - i18, true) + k[i17], i14);
    }

    public final dp3 w(kq kqVar, boolean z, int i2, Map map) {
        try {
            qp1 qp1VarY = y(kqVar, i2, z, x(kqVar, z));
            a84 a84Var = map == null ? null : (a84) map.get(oo0.NEED_RESULT_POINT_CALLBACK);
            if (a84Var != null) {
                int[] iArrB = qp1VarY.b();
                float fG = ((iArrB[0] + iArrB[1]) - 1) / 2.0f;
                if (z) {
                    fG = (kqVar.g() - 1) - fG;
                }
                a84Var.a(new z74(fG, i2));
            }
            fn0 fn0VarV = v(kqVar, qp1VarY, true);
            fn0 fn0VarV2 = v(kqVar, qp1VarY, false);
            return new dp3((fn0VarV.b() * 1597) + fn0VarV2.b(), fn0VarV.a() + (fn0VarV2.a() * 4), qp1VarY);
        } catch (f53 unused) {
            return null;
        }
    }

    public final int[] x(kq kqVar, boolean z) throws f53 {
        int[] iArrJ = j();
        iArrJ[0] = 0;
        iArrJ[1] = 0;
        iArrJ[2] = 0;
        iArrJ[3] = 0;
        int iG = kqVar.g();
        int i2 = 0;
        boolean z2 = false;
        while (i2 < iG) {
            z2 = !kqVar.c(i2);
            if (z == z2) {
                break;
            }
            i2++;
        }
        int i3 = 0;
        int i4 = i2;
        while (i2 < iG) {
            if (kqVar.c(i2) != z2) {
                iArrJ[i3] = iArrJ[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else {
                    if (g1.p(iArrJ)) {
                        return new int[]{i4, i2};
                    }
                    i4 += iArrJ[0] + iArrJ[1];
                    iArrJ[0] = iArrJ[2];
                    iArrJ[1] = iArrJ[3];
                    iArrJ[2] = 0;
                    iArrJ[3] = 0;
                    i3--;
                }
                iArrJ[i3] = 1;
                z2 = !z2;
            }
            i2++;
        }
        throw f53.getNotFoundInstance();
    }

    public final qp1 y(kq kqVar, int i2, boolean z, int[] iArr) throws f53 {
        int i3;
        boolean zC = kqVar.c(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && zC != kqVar.c(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int i6 = iArr[0] - i5;
        int[] iArrJ = j();
        System.arraycopy(iArrJ, 0, iArrJ, 1, iArrJ.length - 1);
        iArrJ[0] = i6;
        int iQ = g1.q(iArrJ, o);
        int iG = iArr[1];
        if (z) {
            int iG2 = (kqVar.g() - 1) - i5;
            iG = (kqVar.g() - 1) - iG;
            i3 = iG2;
        } else {
            i3 = i5;
        }
        return new qp1(iQ, new int[]{i5, iArr[1]}, i3, iG, i2);
    }
}
