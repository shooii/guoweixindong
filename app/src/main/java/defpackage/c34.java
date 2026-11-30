package defpackage;

import com.tencent.rtmp.TXLiveConstants;
import com.tencent.trtc.TRTCCloudDef;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class c34 extends g1 {
    public static final int[] k = {7, 5, 4, 3, 1};
    public static final int[] l = {4, 20, 52, 104, 204};
    public static final int[] m = {0, 348, 1388, 2948, 3988};
    public static final int[][] n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    public static final int[][] o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, TXLiveConstants.RENDER_ROTATION_180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, zz2.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, TRTCCloudDef.TRTC_VIDEO_RESOLUTION_640_360}, new int[]{UMErrorCode.E_UM_BE_RAW_OVERSIZE, bc.d, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, zz2.CODE_SCANNER_PIPELINE_INFERENCE_ERROR, 196, 166}, new int[]{76, 17, 51, 153, 37, UMErrorCode.E_UM_BE_CREATE_FAILED, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{UMErrorCode.E_UM_BE_NOT_MAINPROCESS, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, zz2.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};
    public static final int[][] p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    public final List g = new ArrayList(11);
    public final List h = new ArrayList();
    public final int[] i = new int[2];
    public boolean j;

    public static boolean A(qp1 qp1Var, boolean z, boolean z2) {
        return (qp1Var.c() == 0 && z && z2) ? false : true;
    }

    public static boolean B(Iterable iterable, Iterable iterable2) {
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            zc1 zc1Var = (zc1) it.next();
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                yc1 yc1Var = (yc1) it2.next();
                Iterator it3 = zc1Var.a().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (yc1Var.equals((yc1) it3.next())) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean C(List list) {
        for (int[] iArr : p) {
            if (list.size() <= iArr.length) {
                for (int i = 0; i < list.size(); i++) {
                    if (((yc1) list.get(i)).a().c() == iArr[i]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void E(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            zc1 zc1Var = (zc1) it.next();
            if (zc1Var.a().size() != collection.size()) {
                Iterator it2 = zc1Var.a().iterator();
                do {
                    if (!it2.hasNext()) {
                        it.remove();
                        break;
                    }
                } while (collection.contains((yc1) it2.next()));
            }
        }
    }

    public static void G(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    public static w74 v(List list) {
        String strD = r0.a(lq.a(list)).d();
        z74[] z74VarArrA = ((yc1) list.get(0)).a().a();
        z74[] z74VarArrA2 = ((yc1) list.get(list.size() - 1)).a().a();
        return new w74(strD, null, new z74[]{z74VarArrA[0], z74VarArrA[1], z74VarArrA2[0], z74VarArrA2[1]}, an.RSS_EXPANDED);
    }

    public static int z(kq kqVar, int i) {
        return kqVar.c(i) ? kqVar.e(kqVar.f(i)) : kqVar.f(kqVar.e(i));
    }

    public final qp1 D(kq kqVar, int i, boolean z) {
        int i2;
        int iF;
        int i3;
        int[] iArr = this.i;
        if (z) {
            int i4 = iArr[0] - 1;
            while (i4 >= 0 && !kqVar.c(i4)) {
                i4--;
            }
            i2 = i4 + 1;
            int[] iArr2 = this.i;
            i3 = iArr2[0] - i2;
            iF = iArr2[1];
        } else {
            i2 = iArr[0];
            iF = kqVar.f(iArr[1] + 1);
            i3 = iF - this.i[1];
        }
        int i5 = iF;
        int i6 = i2;
        int[] iArrJ = j();
        System.arraycopy(iArrJ, 0, iArrJ, 1, iArrJ.length - 1);
        iArrJ[0] = i3;
        try {
            return new qp1(g1.q(iArrJ, n), new int[]{i6, i5}, i6, i5, i);
        } catch (f53 unused) {
            return null;
        }
    }

    public yc1 F(kq kqVar, List list, int i) throws f53 {
        qp1 qp1VarD;
        fn0 fn0VarW;
        boolean z = list.size() % 2 == 0;
        if (this.j) {
            z = !z;
        }
        int iZ = -1;
        boolean z2 = true;
        do {
            y(kqVar, list, iZ);
            qp1VarD = D(kqVar, i, z);
            if (qp1VarD == null) {
                iZ = z(kqVar, this.i[0]);
            } else {
                z2 = false;
            }
        } while (z2);
        fn0 fn0VarW2 = w(kqVar, qp1VarD, z, true);
        if (!list.isEmpty() && ((yc1) list.get(list.size() - 1)).d()) {
            throw f53.getNotFoundInstance();
        }
        try {
            fn0VarW = w(kqVar, qp1VarD, z, false);
        } catch (f53 unused) {
            fn0VarW = null;
        }
        return new yc1(fn0VarW2, fn0VarW, qp1VarD);
    }

    public final void H(int i) {
        boolean zC;
        int i2 = 0;
        boolean zC2 = false;
        while (true) {
            if (i2 >= this.h.size()) {
                zC = false;
                break;
            }
            zc1 zc1Var = (zc1) this.h.get(i2);
            int iB = zc1Var.b();
            List list = this.g;
            if (iB > i) {
                zC = zc1Var.c(list);
                break;
            } else {
                zC2 = zc1Var.c(list);
                i2++;
            }
        }
        if (zC || zC2 || B(this.g, this.h)) {
            return;
        }
        this.h.add(i2, new zc1(this.g, i, false));
        E(this.g, this.h);
    }

    @Override // defpackage.qm3
    public w74 c(int i, kq kqVar, Map map) {
        this.g.clear();
        this.j = false;
        try {
            return v(x(i, kqVar));
        } catch (f53 unused) {
            this.g.clear();
            this.j = true;
            return v(x(i, kqVar));
        }
    }

    public final void r(int i) throws f53 {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iD = ys2.d(m());
        int iD2 = ys2.d(k());
        boolean z5 = true;
        if (iD > 13) {
            z2 = true;
            z = false;
        } else if (iD < 4) {
            z = true;
            z2 = false;
        } else {
            z = false;
            z2 = false;
        }
        if (iD2 > 13) {
            z4 = true;
            z3 = false;
        } else if (iD2 < 4) {
            z3 = true;
            z4 = false;
        } else {
            z3 = false;
            z4 = false;
        }
        int i2 = (iD + iD2) - i;
        boolean z6 = (iD & 1) == 1;
        boolean z7 = (iD2 & 1) == 0;
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw f53.getNotFoundInstance();
                }
                if (z6) {
                    if (z7) {
                        throw f53.getNotFoundInstance();
                    }
                    z2 = true;
                } else {
                    if (!z7) {
                        throw f53.getNotFoundInstance();
                    }
                    z4 = true;
                }
            } else if (z6) {
                if (!z7) {
                    throw f53.getNotFoundInstance();
                }
                if (iD < iD2) {
                    z4 = true;
                } else {
                    z3 = true;
                    z2 = true;
                }
            } else if (z7) {
                throw f53.getNotFoundInstance();
            }
            z5 = z;
        } else if (z6) {
            if (z7) {
                throw f53.getNotFoundInstance();
            }
        } else {
            if (!z7) {
                throw f53.getNotFoundInstance();
            }
            z3 = true;
            z5 = z;
        }
        if (z5) {
            if (z2) {
                throw f53.getNotFoundInstance();
            }
            g1.o(m(), n());
        }
        if (z2) {
            g1.h(m(), n());
        }
        if (z3) {
            if (z4) {
                throw f53.getNotFoundInstance();
            }
            g1.o(k(), n());
        }
        if (z4) {
            g1.h(k(), l());
        }
    }

    @Override // defpackage.qm3, defpackage.q34
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    public final boolean s() {
        yc1 yc1Var = (yc1) this.g.get(0);
        fn0 fn0VarB = yc1Var.b();
        fn0 fn0VarC = yc1Var.c();
        if (fn0VarC == null) {
            return false;
        }
        int iA = fn0VarC.a();
        int i = 2;
        for (int i2 = 1; i2 < this.g.size(); i2++) {
            yc1 yc1Var2 = (yc1) this.g.get(i2);
            iA += yc1Var2.b().a();
            int i3 = i + 1;
            fn0 fn0VarC2 = yc1Var2.c();
            if (fn0VarC2 != null) {
                iA += fn0VarC2.a();
                i += 2;
            } else {
                i = i3;
            }
        }
        return ((i + (-4)) * 211) + (iA % 211) == fn0VarB.b();
    }

    public final List t(List list, int i) throws f53 {
        while (i < this.h.size()) {
            zc1 zc1Var = (zc1) this.h.get(i);
            this.g.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.g.addAll(((zc1) it.next()).a());
            }
            this.g.addAll(zc1Var.a());
            if (C(this.g)) {
                if (this.s()) {
                    return this.g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(zc1Var);
                try {
                    return this.t(arrayList, i + 1);
                } catch (f53 unused) {
                    continue;
                }
            }
            i++;
        }
        throw f53.getNotFoundInstance();
    }

    public final List u(boolean z) {
        List listT = null;
        if (this.h.size() > 25) {
            this.h.clear();
            return null;
        }
        this.g.clear();
        if (z) {
            Collections.reverse(this.h);
        }
        try {
            listT = t(new ArrayList(), 0);
        } catch (f53 unused) {
        }
        if (z) {
            Collections.reverse(this.h);
        }
        return listT;
    }

    public fn0 w(kq kqVar, qp1 qp1Var, boolean z, boolean z2) throws f53 {
        int[] iArrI = i();
        Arrays.fill(iArrI, 0);
        if (z2) {
            qm3.g(kqVar, qp1Var.b()[0], iArrI);
        } else {
            qm3.f(kqVar, qp1Var.b()[1], iArrI);
            int i = 0;
            for (int length = iArrI.length - 1; i < length; length--) {
                int i2 = iArrI[i];
                iArrI[i] = iArrI[length];
                iArrI[length] = i2;
                i++;
            }
        }
        float fD = ys2.d(iArrI) / 17.0f;
        float f = (qp1Var.b()[1] - qp1Var.b()[0]) / 15.0f;
        if (Math.abs(fD - f) / f > 0.3f) {
            throw f53.getNotFoundInstance();
        }
        int[] iArrM = m();
        int[] iArrK = k();
        float[] fArrN = n();
        float[] fArrL = l();
        for (int i3 = 0; i3 < iArrI.length; i3++) {
            float f2 = (iArrI[i3] * 1.0f) / fD;
            int i4 = (int) (0.5f + f2);
            if (i4 <= 0) {
                if (f2 < 0.3f) {
                    throw f53.getNotFoundInstance();
                }
                i4 = 1;
            } else if (i4 > 8) {
                if (f2 > 8.7f) {
                    throw f53.getNotFoundInstance();
                }
                i4 = 8;
            }
            int i5 = i3 / 2;
            if ((i3 & 1) == 0) {
                iArrM[i5] = i4;
                fArrN[i5] = f2 - i4;
            } else {
                iArrK[i5] = i4;
                fArrL[i5] = f2 - i4;
            }
        }
        r(17);
        int iC = (((qp1Var.c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
        int i6 = 0;
        int i7 = 0;
        for (int length2 = iArrM.length - 1; length2 >= 0; length2--) {
            if (A(qp1Var, z, z2)) {
                i6 += iArrM[length2] * o[iC][length2 * 2];
            }
            i7 += iArrM[length2];
        }
        int i8 = 0;
        for (int length3 = iArrK.length - 1; length3 >= 0; length3--) {
            if (A(qp1Var, z, z2)) {
                i8 += iArrK[length3] * o[iC][(length3 * 2) + 1];
            }
        }
        int i9 = i6 + i8;
        if ((i7 & 1) != 0 || i7 > 13 || i7 < 4) {
            throw f53.getNotFoundInstance();
        }
        int i10 = (13 - i7) / 2;
        int i11 = k[i10];
        return new fn0((d34.b(iArrM, i11, true) * l[i10]) + d34.b(iArrK, 9 - i11, false) + m[i10], i9);
    }

    public List x(int i, kq kqVar) throws f53 {
        boolean z = false;
        while (!z) {
            try {
                List list = this.g;
                list.add(F(kqVar, list, i));
            } catch (f53 e) {
                if (this.g.isEmpty()) {
                    throw e;
                }
                z = true;
            }
        }
        if (s()) {
            return this.g;
        }
        boolean zIsEmpty = this.h.isEmpty();
        H(i);
        if (!zIsEmpty) {
            List listU = u(false);
            if (listU != null) {
                return listU;
            }
            List listU2 = u(true);
            if (listU2 != null) {
                return listU2;
            }
        }
        throw f53.getNotFoundInstance();
    }

    public final void y(kq kqVar, List list, int i) throws f53 {
        int[] iArrJ = j();
        iArrJ[0] = 0;
        iArrJ[1] = 0;
        iArrJ[2] = 0;
        iArrJ[3] = 0;
        int iG = kqVar.g();
        if (i < 0) {
            i = list.isEmpty() ? 0 : ((yc1) list.get(list.size() - 1)).a().b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.j) {
            z = !z;
        }
        boolean z2 = false;
        while (i < iG) {
            boolean zC = kqVar.c(i);
            boolean z3 = !zC;
            if (zC) {
                z2 = z3;
                break;
            } else {
                i++;
                z2 = z3;
            }
        }
        int i2 = 0;
        boolean z4 = z2;
        int i3 = i;
        while (i < iG) {
            if (kqVar.c(i) != z4) {
                iArrJ[i2] = iArrJ[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        G(iArrJ);
                    }
                    if (g1.p(iArrJ)) {
                        int[] iArr = this.i;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        G(iArrJ);
                    }
                    i3 += iArrJ[0] + iArrJ[1];
                    iArrJ[0] = iArrJ[2];
                    iArrJ[1] = iArrJ[3];
                    iArrJ[2] = 0;
                    iArrJ[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                iArrJ[i2] = 1;
                z4 = !z4;
            }
            i++;
        }
        throw f53.getNotFoundInstance();
    }
}
