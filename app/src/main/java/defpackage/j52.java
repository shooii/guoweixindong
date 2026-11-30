package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class j52 extends qm3 {
    public static final int[] b = {6, 8, 10, 12, 14};
    public static final int[] c = {1, 1, 1, 1};
    public static final int[][] d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    public static final int[][] e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};
    public int a = -1;

    public static int h(int[] iArr) throws f53 {
        int length = e.length;
        float f = 0.38f;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            float fE = qm3.e(iArr, e[i2], 0.5f);
            if (fE < f) {
                i = i2;
                f = fE;
            } else if (fE == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw f53.getNotFoundInstance();
    }

    public static void j(kq kqVar, int i, int i2, StringBuilder sb) throws f53 {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            qm3.f(kqVar, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (h(iArr2) + 48));
            sb.append((char) (h(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    public static int[] l(kq kqVar, int i, int[] iArr) throws f53 {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iG = kqVar.g();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < iG) {
            if (kqVar.c(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else {
                    if (qm3.e(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i2, i};
                    }
                    i2 += iArr2[0] + iArr2[1];
                    int i4 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i3] = 0;
                    i3--;
                }
                iArr2[i3] = 1;
                z = !z;
            }
            i++;
        }
        throw f53.getNotFoundInstance();
    }

    public static int m(kq kqVar) throws f53 {
        int iG = kqVar.g();
        int iE = kqVar.e(0);
        if (iE != iG) {
            return iE;
        }
        throw f53.getNotFoundInstance();
    }

    @Override // defpackage.qm3
    public w74 c(int i, kq kqVar, Map map) throws f53, as1 {
        boolean z;
        int[] iArrK = k(kqVar);
        int[] iArrI = i(kqVar);
        StringBuilder sb = new StringBuilder(20);
        j(kqVar, iArrK[1], iArrI[0], sb);
        String string = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(oo0.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = b;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length2) {
                z = false;
                break;
            }
            int i4 = iArr[i2];
            if (length == i4) {
                z = true;
                break;
            }
            if (i4 > i3) {
                i3 = i4;
            }
            i2++;
        }
        if (!z && length > i3) {
            z = true;
        }
        if (!z) {
            throw as1.getFormatInstance();
        }
        float f = i;
        return new w74(string, null, new z74[]{new z74(iArrK[1], f), new z74(iArrI[0], f)}, an.ITF);
    }

    public final int[] i(kq kqVar) {
        int[] iArrL;
        kqVar.j();
        try {
            int iM = m(kqVar);
            try {
                iArrL = l(kqVar, iM, d[0]);
            } catch (f53 unused) {
                iArrL = l(kqVar, iM, d[1]);
            }
            n(kqVar, iArrL[0]);
            int i = iArrL[0];
            iArrL[0] = kqVar.g() - iArrL[1];
            iArrL[1] = kqVar.g() - i;
            kqVar.j();
            return iArrL;
        } catch (Throwable th) {
            kqVar.j();
            throw th;
        }
    }

    public final int[] k(kq kqVar) throws f53 {
        int[] iArrL = l(kqVar, m(kqVar), c);
        int i = iArrL[1];
        int i2 = iArrL[0];
        this.a = (i - i2) / 4;
        n(kqVar, i2);
        return iArrL;
    }

    public final void n(kq kqVar, int i) throws f53 {
        int iMin = Math.min(this.a * 10, i);
        for (int i2 = i - 1; iMin > 0 && i2 >= 0 && !kqVar.c(i2); i2--) {
            iMin--;
        }
        if (iMin != 0) {
            throw f53.getNotFoundInstance();
        }
    }
}
