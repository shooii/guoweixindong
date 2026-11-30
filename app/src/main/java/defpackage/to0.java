package defpackage;

import com.huawei.hms.adapter.internal.AvailableCode;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class to0 {
    public static final char[] a = {';', '<', '>', '@', '[', '\\', ']', '_', '`', '~', '!', '\r', '\t', ',', ':', '\n', '-', '.', '$', '/', '\"', '|', '*', '(', ')', '?', '{', '}', '\''};
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '&', '\r', '\t', ',', ':', '#', '-', '.', '$', '/', '+', '%', '*', '=', '^'};
    public static final BigInteger[] c;

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = c;
            if (i >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(bigIntegerValueOf);
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x0089. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x008c. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:31:0x0075 for B:36:0x0089 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:31:0x0075 for B:37:0x008c already processed. Defaulting to fallback option. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public static int a(int r19, int[] r20, java.nio.charset.Charset r21, int r22, java.lang.StringBuilder r23) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.to0.a(int, int[], java.nio.charset.Charset, int, java.lang.StringBuilder):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    public static kp0 b(int[] iArr, String str) throws as1 {
        int iG;
        StringBuilder sb = new StringBuilder(iArr.length << 1);
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i = iArr[1];
        uo3 uo3Var = new uo3();
        int i2 = 2;
        while (i2 < iArr[0]) {
            if (i != 913) {
                switch (i) {
                    case 900:
                        iG = g(iArr, i2, sb);
                        break;
                    case 901:
                        iG = a(i, iArr, charsetForName, i2, sb);
                        break;
                    case 902:
                        iG = f(iArr, i2, sb);
                        break;
                    default:
                        switch (i) {
                            case 922:
                            case 923:
                                throw as1.getFormatInstance();
                            case 924:
                                iG = a(i, iArr, charsetForName, i2, sb);
                                break;
                            case 925:
                                iG = i2 + 1;
                                break;
                            case 926:
                                iG = i2 + 2;
                                break;
                            case 927:
                                iG = i2 + 1;
                                charsetForName = Charset.forName(z90.getCharacterSetECIByValue(iArr[i2]).name());
                                break;
                            case 928:
                                iG = d(iArr, i2, uo3Var);
                                break;
                            default:
                                iG = g(iArr, i2 - 1, sb);
                                break;
                        }
                        break;
                }
            } else {
                iG = i2 + 1;
                sb.append((char) iArr[i2]);
            }
            if (iG >= iArr.length) {
                throw as1.getFormatInstance();
            }
            i2 = iG + 1;
            i = iArr[iG];
        }
        if (sb.length() == 0) {
            throw as1.getFormatInstance();
        }
        kp0 kp0Var = new kp0(null, sb.toString(), null, str);
        kp0Var.m(uo3Var);
        return kp0Var;
    }

    public static String c(int[] iArr, int i) throws as1 {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigIntegerAdd = bigIntegerAdd.add(c[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw as1.getFormatInstance();
    }

    public static int d(int[] iArr, int i, uo3 uo3Var) throws as1 {
        if (i + 2 > iArr[0]) {
            throw as1.getFormatInstance();
        }
        int[] iArr2 = new int[2];
        int i2 = 0;
        while (i2 < 2) {
            iArr2[i2] = iArr[i];
            i2++;
            i++;
        }
        uo3Var.j(Integer.parseInt(c(iArr2, 2)));
        StringBuilder sb = new StringBuilder();
        int iG = g(iArr, i, sb);
        uo3Var.d(sb.toString());
        int i3 = iArr[iG] == 923 ? iG + 1 : -1;
        while (iG < iArr[0]) {
            int i4 = iArr[iG];
            if (i4 == 922) {
                iG++;
                uo3Var.g(true);
            } else {
                if (i4 != 923) {
                    throw as1.getFormatInstance();
                }
                switch (iArr[iG + 1]) {
                    case 0:
                        StringBuilder sb2 = new StringBuilder();
                        iG = g(iArr, iG + 2, sb2);
                        uo3Var.e(sb2.toString());
                        break;
                    case 1:
                        StringBuilder sb3 = new StringBuilder();
                        iG = f(iArr, iG + 2, sb3);
                        uo3Var.i(Integer.parseInt(sb3.toString()));
                        break;
                    case 2:
                        StringBuilder sb4 = new StringBuilder();
                        iG = f(iArr, iG + 2, sb4);
                        uo3Var.l(Long.parseLong(sb4.toString()));
                        break;
                    case 3:
                        StringBuilder sb5 = new StringBuilder();
                        iG = g(iArr, iG + 2, sb5);
                        uo3Var.k(sb5.toString());
                        break;
                    case 4:
                        StringBuilder sb6 = new StringBuilder();
                        iG = g(iArr, iG + 2, sb6);
                        uo3Var.b(sb6.toString());
                        break;
                    case 5:
                        StringBuilder sb7 = new StringBuilder();
                        iG = f(iArr, iG + 2, sb7);
                        uo3Var.f(Long.parseLong(sb7.toString()));
                        break;
                    case 6:
                        StringBuilder sb8 = new StringBuilder();
                        iG = f(iArr, iG + 2, sb8);
                        uo3Var.c(Integer.parseInt(sb8.toString()));
                        break;
                    default:
                        throw as1.getFormatInstance();
                }
            }
        }
        if (i3 != -1) {
            int i5 = iG - i3;
            if (uo3Var.a()) {
                i5--;
            }
            uo3Var.h(Arrays.copyOfRange(iArr, i3, i5 + i3));
        }
        return iG;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    public static void e(int[] iArr, int[] iArr2, int i, StringBuilder sb) {
        to0$b to0_b;
        int i2;
        to0$b to0_b2 = to0$b.ALPHA;
        to0$b to0_b3 = to0_b2;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = iArr[i3];
            char c2 = ' ';
            switch (to0$a.a[to0_b2.ordinal()]) {
                case 1:
                    if (i4 < 26) {
                        i2 = i4 + 65;
                        c2 = (char) i2;
                    } else {
                        if (i4 == 900) {
                            to0_b2 = to0$b.ALPHA;
                        } else if (i4 != 913) {
                            switch (i4) {
                                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                                    to0_b2 = to0$b.LOWER;
                                    break;
                                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                                    to0_b2 = to0$b.MIXED;
                                    break;
                                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                                    to0_b = to0$b.PUNCT_SHIFT;
                                    to0$b to0_b4 = to0_b;
                                    to0_b3 = to0_b2;
                                    to0_b2 = to0_b4;
                                    break;
                            }
                        } else {
                            sb.append((char) iArr2[i3]);
                        }
                        c2 = 0;
                    }
                    break;
                case 2:
                    if (i4 < 26) {
                        i2 = i4 + 97;
                        c2 = (char) i2;
                    } else {
                        if (i4 == 900) {
                            to0_b2 = to0$b.ALPHA;
                        } else if (i4 != 913) {
                            switch (i4) {
                                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                                    to0_b = to0$b.ALPHA_SHIFT;
                                    to0$b to0_b5 = to0_b;
                                    to0_b3 = to0_b2;
                                    to0_b2 = to0_b5;
                                    break;
                                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                                    to0_b2 = to0$b.MIXED;
                                    break;
                                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                                    to0_b = to0$b.PUNCT_SHIFT;
                                    to0$b to0_b6 = to0_b;
                                    to0_b3 = to0_b2;
                                    to0_b2 = to0_b6;
                                    break;
                            }
                        } else {
                            sb.append((char) iArr2[i3]);
                        }
                        c2 = 0;
                    }
                    break;
                case 3:
                    if (i4 < 25) {
                        c2 = b[i4];
                    } else if (i4 == 900) {
                        to0_b2 = to0$b.ALPHA;
                        c2 = 0;
                    } else {
                        if (i4 != 913) {
                            switch (i4) {
                                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                                    to0_b2 = to0$b.PUNCT;
                                    break;
                                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                                    to0_b2 = to0$b.LOWER;
                                    break;
                                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                                    to0_b2 = to0$b.ALPHA;
                                    break;
                                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                                    to0_b = to0$b.PUNCT_SHIFT;
                                    to0$b to0_b7 = to0_b;
                                    to0_b3 = to0_b2;
                                    to0_b2 = to0_b7;
                                    break;
                            }
                        } else {
                            sb.append((char) iArr2[i3]);
                        }
                        c2 = 0;
                    }
                    break;
                case 4:
                    if (i4 < 29) {
                        c2 = a[i4];
                    } else {
                        if (i4 == 29 || i4 == 900) {
                            to0_b2 = to0$b.ALPHA;
                        } else if (i4 == 913) {
                            sb.append((char) iArr2[i3]);
                        }
                        c2 = 0;
                    }
                    break;
                case 5:
                    if (i4 < 26) {
                        c2 = (char) (i4 + 65);
                    } else if (i4 != 26) {
                        to0_b2 = i4 != 900 ? to0_b3 : to0$b.ALPHA;
                        c2 = 0;
                    }
                    to0_b2 = to0_b3;
                    break;
                case 6:
                    if (i4 < 29) {
                        c2 = a[i4];
                    } else if (i4 == 29 || i4 == 900) {
                        to0_b2 = to0$b.ALPHA;
                        c2 = 0;
                    } else {
                        if (i4 == 913) {
                            sb.append((char) iArr2[i3]);
                        }
                        c2 = 0;
                    }
                    to0_b2 = to0_b3;
                    break;
                default:
                    c2 = 0;
                    break;
            }
            if (c2 != 0) {
                sb.append(c2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0007 A[SYNTHETIC] */
    public static int f(int[] iArr, int i, StringBuilder sb) {
        int[] iArr2 = new int[15];
        boolean z = false;
        int i2 = 0;
        while (true) {
            int i3 = iArr[0];
            if (i < i3 && !z) {
                int i4 = i + 1;
                int i5 = iArr[i];
                if (i4 == i3) {
                    z = true;
                }
                if (i5 < 900) {
                    iArr2[i2] = i5;
                    i2++;
                } else {
                    if (i5 != 900 && i5 != 901 && i5 != 928) {
                        switch (i5) {
                            case 922:
                            case 923:
                            case 924:
                                z = true;
                                break;
                        }
                    } else {
                        z = true;
                    }
                    if (i2 % 15 != 0 || i5 == 902 || z) {
                        if (i2 > 0) {
                            sb.append(c(iArr2, i2));
                            i2 = 0;
                        }
                    }
                }
                i = i4;
                if (i2 % 15 != 0) {
                }
                if (i2 > 0) {
                    sb.append(c(iArr2, i2));
                    i2 = 0;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0033. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0036. Please report as an issue. */
    public static int g(int[] iArr, int i, StringBuilder sb) {
        int i2 = iArr[0];
        int[] iArr2 = new int[(i2 - i) << 1];
        int[] iArr3 = new int[(i2 - i) << 1];
        boolean z = false;
        int i3 = 0;
        while (i < iArr[0] && !z) {
            int i4 = i + 1;
            int i5 = iArr[i];
            if (i5 < 900) {
                iArr2[i3] = i5 / 30;
                iArr2[i3 + 1] = i5 % 30;
                i3 += 2;
            } else if (i5 != 913) {
                if (i5 != 928) {
                    switch (i5) {
                        case 900:
                            iArr2[i3] = 900;
                            i3++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i5) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    break;
                            }
                            break;
                    }
                }
                z = true;
            } else {
                iArr2[i3] = 913;
                i += 2;
                iArr3[i3] = iArr[i4];
                i3++;
            }
            i = i4;
        }
        e(iArr2, iArr3, i3, sb);
        return i;
    }
}
