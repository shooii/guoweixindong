package defpackage;

import com.umeng.analytics.pro.cm;
import com.umeng.ccg.c;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sc0 extends qm3 {
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '-', '.', ' ', '$', '/', '+', '%', 'a', 'b', 'c', 'd', '*'};
    public static final int[] d;
    public static final int e;
    public final StringBuilder a = new StringBuilder(20);
    public final int[] b = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, c.C, 394, 360, 356, 354, 308, 282, 344, 332, 326, zz2.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 278, 436, 434, 428, 422, 406, 410, 364, 358, c.u, c.y, c.q, 468, 466, 458, 366, 374, 430, 294, 474, 470, cm.q, 350};
        d = iArr;
        e = iArr[47];
    }

    public static void h(CharSequence charSequence) throws na0 {
        int length = charSequence.length();
        i(charSequence, length - 2, 20);
        i(charSequence, length - 1, 15);
    }

    public static void i(CharSequence charSequence, int i, int i2) throws na0 {
        int iIndexOf = 0;
        int i3 = 1;
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i4)) * i3;
            i3++;
            if (i3 > i2) {
                i3 = 1;
            }
        }
        if (charSequence.charAt(i) != c[iIndexOf % 47]) {
            throw na0.getChecksumInstance();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    private static String j(CharSequence charSequence) throws as1 {
        int i;
        char c2;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt >= 'a' && cCharAt <= 'd') {
                if (i2 >= length - 1) {
                    throw as1.getFormatInstance();
                }
                i2++;
                char cCharAt2 = charSequence.charAt(i2);
                switch (cCharAt) {
                    case 'a':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw as1.getFormatInstance();
                        }
                        i = cCharAt2 - '@';
                        c2 = (char) i;
                        sb.append(c2);
                        break;
                    case 'b':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                            i = cCharAt2 - '&';
                        } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                            i = cCharAt2 - 11;
                        } else if (cCharAt2 < 'K' || cCharAt2 > 'O') {
                            if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                                i = cCharAt2 + '+';
                            } else if (cCharAt2 == 'U') {
                                c2 = 0;
                            } else if (cCharAt2 == 'V') {
                                c2 = '@';
                            } else if (cCharAt2 == 'W') {
                                c2 = '`';
                            } else {
                                if (cCharAt2 < 'X' || cCharAt2 > 'Z') {
                                    throw as1.getFormatInstance();
                                }
                                c2 = 127;
                            }
                            sb.append(c2);
                        } else {
                            i = cCharAt2 + 16;
                        }
                        c2 = (char) i;
                        sb.append(c2);
                        break;
                    case 'c':
                        if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                            i = cCharAt2 - ' ';
                            c2 = (char) i;
                        } else {
                            if (cCharAt2 != 'Z') {
                                throw as1.getFormatInstance();
                            }
                            c2 = ':';
                        }
                        sb.append(c2);
                        break;
                    case 'd':
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            throw as1.getFormatInstance();
                        }
                        i = cCharAt2 + ' ';
                        c2 = (char) i;
                        sb.append(c2);
                        break;
                    default:
                        c2 = 0;
                        sb.append(c2);
                        break;
                }
            } else {
                sb.append(cCharAt);
            }
            i2++;
        }
        return sb.toString();
    }

    private static char l(int i) throws f53 {
        int i2 = 0;
        while (true) {
            int[] iArr = d;
            if (i2 >= iArr.length) {
                throw f53.getNotFoundInstance();
            }
            if (iArr[i2] == i) {
                return c[i2];
            }
            i2++;
        }
    }

    public static int m(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int iRound = Math.round((iArr[i4] * 9.0f) / i);
            if (iRound <= 0 || iRound > 4) {
                return -1;
            }
            if ((i4 & 1) == 0) {
                for (int i5 = 0; i5 < iRound; i5++) {
                    i3 = (i3 << 1) | 1;
                }
            } else {
                i3 <<= iRound;
            }
        }
        return i3;
    }

    @Override // defpackage.qm3
    public w74 c(int i, kq kqVar, Map map) throws f53, na0 {
        int[] iArrK = k(kqVar);
        int iE = kqVar.e(iArrK[1]);
        int iG = kqVar.g();
        int[] iArr = this.b;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.a;
        sb.setLength(0);
        while (true) {
            qm3.f(kqVar, iE, iArr);
            int iM = m(iArr);
            if (iM < 0) {
                throw f53.getNotFoundInstance();
            }
            char cL = l(iM);
            sb.append(cL);
            int i2 = iE;
            for (int i3 : iArr) {
                i2 += i3;
            }
            int iE2 = kqVar.e(i2);
            if (cL == '*') {
                sb.deleteCharAt(sb.length() - 1);
                int i4 = 0;
                for (int i5 : iArr) {
                    i4 += i5;
                }
                if (iE2 == iG || !kqVar.c(iE2)) {
                    throw f53.getNotFoundInstance();
                }
                if (sb.length() < 2) {
                    throw f53.getNotFoundInstance();
                }
                h(sb);
                sb.setLength(sb.length() - 2);
                float f = i;
                return new w74(j(sb), null, new z74[]{new z74((iArrK[1] + iArrK[0]) / 2.0f, f), new z74(iE + (i4 / 2.0f), f)}, an.CODE_93);
            }
            iE = iE2;
        }
    }

    public final int[] k(kq kqVar) throws f53 {
        int iG = kqVar.g();
        int iE = kqVar.e(0);
        Arrays.fill(this.b, 0);
        int[] iArr = this.b;
        int length = iArr.length;
        boolean z = false;
        int i = 0;
        int i2 = iE;
        while (iE < iG) {
            if (kqVar.c(iE) != z) {
                iArr[i] = iArr[i] + 1;
            } else {
                if (i != length - 1) {
                    i++;
                } else {
                    if (m(iArr) == e) {
                        return new int[]{i2, iE};
                    }
                    i2 += iArr[0] + iArr[1];
                    int i3 = i - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i3);
                    iArr[i3] = 0;
                    iArr[i] = 0;
                    i--;
                }
                iArr[i] = 1;
                z = !z;
            }
            iE++;
        }
        throw f53.getNotFoundInstance();
    }
}
