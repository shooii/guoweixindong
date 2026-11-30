package defpackage;

import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zo0 {
    public static final String[] b = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] c = {"CTRL_PS", " ", bv.av, "b", bv.aF, "d", "e", "f", "g", bv.aG, bv.aC, "j", "k", "l", "m", "n", "o", bv.ax, "q", "r", bv.aB, bv.aI, bv.aH, bv.aE, "w", "x", "y", bv.aD, "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", BundleUtil.UNDERLINE_TAG, "`", HiAnalyticsConstant.REPORT_VAL_SEPARATOR, "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};
    public static final String[] e = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", ContainerUtils.FIELD_DELIMITER, "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", ContainerUtils.KEY_VALUE_DELIMITER, ">", "?", "[", "]", "{", "}", "CTRL_UL"};
    public static final String[] f = {"CTRL_PS", " ", "0", SdkVersion.MINI_VERSION, "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};
    public ul a;

    public static byte[] a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = h(zArr, i << 3);
        }
        return bArr;
    }

    public static String e(zo0$b zo0_b, int i) {
        int i2 = zo0$a.a[zo0_b.ordinal()];
        if (i2 == 1) {
            return b[i];
        }
        if (i2 == 2) {
            return c[i];
        }
        if (i2 == 3) {
            return d[i];
        }
        if (i2 == 4) {
            return e[i];
        }
        if (i2 == 5) {
            return f[i];
        }
        uk5.a("Bad table");
        return null;
    }

    public static String f(boolean[] zArr) {
        int length = zArr.length;
        zo0$b zo0_b = zo0$b.UPPER;
        StringBuilder sb = new StringBuilder(20);
        zo0$b zo0_bG = zo0_b;
        int i = 0;
        while (i < length) {
            if (zo0_b != zo0$b.BINARY) {
                int i2 = zo0_b == zo0$b.DIGIT ? 4 : 5;
                if (length - i < i2) {
                    break;
                }
                int i3 = i(zArr, i, i2);
                i += i2;
                String strE = e(zo0_b, i3);
                if (strE.startsWith("CTRL_")) {
                    zo0_bG = g(strE.charAt(5));
                    if (strE.charAt(6) != 'L') {
                        zo0_bG = zo0_b;
                        zo0_b = zo0_bG;
                    }
                } else {
                    sb.append(strE);
                }
                zo0_b = zo0_bG;
            } else {
                if (length - i < 5) {
                    break;
                }
                int i4 = i(zArr, i, 5);
                int i5 = i + 5;
                if (i4 == 0) {
                    if (length - i5 < 11) {
                        break;
                    }
                    i4 = i(zArr, i5, 11) + 31;
                    i5 = i + 16;
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= i4) {
                        i = i5;
                        break;
                    }
                    if (length - i5 < 8) {
                        i = length;
                        break;
                    }
                    sb.append((char) i(zArr, i5, 8));
                    i5 += 8;
                    i6++;
                }
                zo0_b = zo0_bG;
            }
        }
        return sb.toString();
    }

    public static zo0$b g(char c2) {
        if (c2 == 'B') {
            return zo0$b.BINARY;
        }
        if (c2 == 'D') {
            return zo0$b.DIGIT;
        }
        if (c2 == 'P') {
            return zo0$b.PUNCT;
        }
        if (c2 != 'L') {
            return c2 != 'M' ? zo0$b.UPPER : zo0$b.MIXED;
        }
        return zo0$b.LOWER;
    }

    public static byte h(boolean[] zArr, int i) {
        int length = zArr.length - i;
        return (byte) (length >= 8 ? i(zArr, i, 8) : i(zArr, i, length) << (8 - length));
    }

    public static int i(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }

    public static int j(int i, boolean z) {
        return ((z ? 88 : 112) + (i << 4)) * i;
    }

    public final boolean[] b(boolean[] zArr) throws as1 {
        int i;
        dx1 dx1Var;
        if (this.a.d() <= 2) {
            dx1Var = dx1.j;
            i = 6;
        } else {
            i = 8;
            if (this.a.d() <= 8) {
                dx1Var = dx1.n;
            } else if (this.a.d() <= 22) {
                dx1Var = dx1.i;
                i = 10;
            } else {
                dx1Var = dx1.h;
                i = 12;
            }
        }
        int iC = this.a.c();
        int length = zArr.length / i;
        if (length < iC) {
            throw as1.getFormatInstance();
        }
        int length2 = zArr.length % i;
        int[] iArr = new int[length];
        int i2 = 0;
        while (i2 < length) {
            iArr[i2] = i(zArr, length2, i);
            i2++;
            length2 += i;
        }
        try {
            new k44(dx1Var).a(iArr, length - iC);
            int i3 = 1 << i;
            int i4 = i3 - 1;
            int i5 = 0;
            for (int i6 = 0; i6 < iC; i6++) {
                int i7 = iArr[i6];
                if (i7 == 0 || i7 == i4) {
                    throw as1.getFormatInstance();
                }
                if (i7 == 1 || i7 == i3 - 2) {
                    i5++;
                }
            }
            boolean[] zArr2 = new boolean[(iC * i) - i5];
            int i8 = 0;
            for (int i9 = 0; i9 < iC; i9++) {
                int i10 = iArr[i9];
                if (i10 == 1 || i10 == i3 - 2) {
                    Arrays.fill(zArr2, i8, (i8 + i) - 1, i10 > 1);
                    i8 += i - 1;
                } else {
                    int i11 = i - 1;
                    while (i11 >= 0) {
                        int i12 = i8 + 1;
                        zArr2[i8] = ((1 << i11) & i10) != 0;
                        i11--;
                        i8 = i12;
                    }
                }
            }
            return zArr2;
        } catch (l44 e2) {
            throw as1.getFormatInstance(e2);
        }
    }

    public kp0 c(ul ulVar) throws as1 {
        this.a = ulVar;
        boolean[] zArrB = b(d(ulVar.a()));
        kp0 kp0Var = new kp0(a(zArrB), f(zArrB), null, null);
        kp0Var.l(zArrB.length);
        return kp0Var;
    }

    public final boolean[] d(mq mqVar) {
        boolean zE = this.a.e();
        int iD = this.a.d();
        int i = (zE ? 11 : 14) + (iD << 2);
        int[] iArr = new int[i];
        boolean[] zArr = new boolean[j(iD, zE)];
        int i2 = 2;
        if (zE) {
            for (int i3 = 0; i3 < i; i3++) {
                iArr[i3] = i3;
            }
        } else {
            int i4 = i / 2;
            int i5 = ((i + 1) + (((i4 - 1) / 15) * 2)) / 2;
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = (i6 / 15) + i6;
                iArr[(i4 - i6) - 1] = (i5 - i7) - 1;
                iArr[i4 + i6] = i7 + i5 + 1;
            }
        }
        int i8 = 0;
        int i9 = 0;
        while (i8 < iD) {
            int i10 = ((iD - i8) << i2) + (zE ? 9 : 12);
            int i11 = i8 << 1;
            int i12 = (i - 1) - i11;
            int i13 = 0;
            while (i13 < i10) {
                int i14 = i13 << 1;
                int i15 = 0;
                while (i15 < i2) {
                    int i16 = i11 + i15;
                    int i17 = i11 + i13;
                    zArr[i9 + i14 + i15] = mqVar.d(iArr[i16], iArr[i17]);
                    int i18 = i12 - i15;
                    zArr[(i10 * 2) + i9 + i14 + i15] = mqVar.d(iArr[i17], iArr[i18]);
                    int i19 = i12 - i13;
                    zArr[(i10 * 4) + i9 + i14 + i15] = mqVar.d(iArr[i18], iArr[i19]);
                    zArr[(i10 * 6) + i9 + i14 + i15] = mqVar.d(iArr[i19], iArr[i16]);
                    i15++;
                    iD = iD;
                    i2 = 2;
                }
                i13++;
                i2 = 2;
            }
            i9 += i10 << 3;
            i8++;
            iD = iD;
            i2 = 2;
        }
        return zArr;
    }
}
