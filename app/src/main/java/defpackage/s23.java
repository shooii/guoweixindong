package defpackage;

import com.alibaba.fastjson.parser.JSONToken;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class s23 {
    public static int a(int i) throws rp3 {
        if (i == 0) {
            return 768;
        }
        if (i == 1) {
            return DataUtil.SIZE_1K;
        }
        if (i == 2 || i == 3) {
            return 2048;
        }
        if (i == 4) {
            return 4096;
        }
        throw rp3.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + i);
    }

    public static double b(int i) throws rp3 {
        switch (i) {
            case 14700:
            case 16000:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case 32000:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case 48000:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw rp3.createForUnsupportedContainerFeature("Unsupported sampling rate " + i);
        }
    }

    public static int c(int i) throws rp3 {
        switch (i) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return 48000;
            case 4:
                return 44100;
            case 5:
                return 32000;
            case 6:
                return 24000;
            case 7:
                return 22050;
            case 8:
                return 16000;
            case 9:
                return 12000;
            case 10:
                return 11025;
            case 11:
                return 8000;
            case 12:
                return 7350;
            case 13:
            case 14:
            default:
                throw rp3.createForUnsupportedContainerFeature("Unsupported sampling rate index " + i);
            case 15:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return 40000;
            case 18:
                return 38400;
            case 19:
                return 34150;
            case 20:
                return 28800;
            case JSONToken.SET /* 21 */:
                return 25600;
            case JSONToken.TREE_SET /* 22 */:
                return 20000;
            case JSONToken.UNDEFINED /* 23 */:
                return 19200;
            case JSONToken.SEMI /* 24 */:
                return 17075;
            case JSONToken.DOT /* 25 */:
                return 14400;
            case JSONToken.HEX /* 26 */:
                return 12800;
            case 27:
                return 9600;
        }
    }

    public static int d(int i) throws rp3 {
        if (i == 0 || i == 1) {
            return 0;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                if (i == 4) {
                    return 1;
                }
                throw rp3.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + i);
            }
        }
        return i2;
    }

    public static boolean e(int i) {
        return (i & 16777215) == 12583333;
    }

    public static int f(np3 np3Var) {
        if (!np3Var.g()) {
            return 0;
        }
        np3Var.r(2);
        return np3Var.h(13);
    }

    public static boolean g(np3 np3Var, s23$b s23_b) throws rp3 {
        np3Var.d();
        int iK = k(np3Var, 3, 8, 8);
        s23_b.a = iK;
        if (iK == -1) {
            return false;
        }
        long jL = l(np3Var, 2, 8, 32);
        s23_b.b = jL;
        if (jL == -1) {
            return false;
        }
        if (jL > 16) {
            throw rp3.createForUnsupportedContainerFeature("Contains sub-stream with an invalid packet label " + s23_b.b);
        }
        if (jL == 0) {
            int i = s23_b.a;
            if (i == 1) {
                throw rp3.createForMalformedContainer("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i == 2) {
                throw rp3.createForMalformedContainer("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i == 17) {
                throw rp3.createForMalformedContainer("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iK2 = k(np3Var, 11, 24, 24);
        s23_b.c = iK2;
        return iK2 != -1;
    }

    public static s23$c h(np3 np3Var) throws rp3 {
        int iH = np3Var.h(8);
        int iH2 = np3Var.h(5);
        int iH3 = iH2 == 31 ? np3Var.h(24) : c(iH2);
        int iH4 = np3Var.h(3);
        int iA = a(iH4);
        int iD = d(iH4);
        np3Var.r(2);
        p(np3Var);
        m(np3Var, j(np3Var), iD);
        byte[] bArr = null;
        if (np3Var.g()) {
            int iK = k(np3Var, 2, 4, 8) + 1;
            for (int i = 0; i < iK; i++) {
                int iK2 = k(np3Var, 4, 8, 16);
                int iK3 = k(np3Var, 4, 8, 16);
                if (iK2 == 7) {
                    int iH5 = np3Var.h(4) + 1;
                    np3Var.r(4);
                    byte[] bArr2 = new byte[iH5];
                    for (int i2 = 0; i2 < iH5; i2++) {
                        bArr2[i2] = (byte) np3Var.h(8);
                    }
                    bArr = bArr2;
                } else {
                    np3Var.r(iK3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double dB = b(iH3);
        return new s23$c(iH, (int) (((double) iH3) * dB), (int) (((double) iA) * dB), bArr3, null);
    }

    public static boolean i(np3 np3Var) {
        np3Var.r(3);
        boolean zG = np3Var.g();
        if (zG) {
            np3Var.r(13);
        }
        return zG;
    }

    public static int j(np3 np3Var) {
        int iH = np3Var.h(5);
        int iK = 0;
        for (int i = 0; i < iH + 1; i++) {
            int iH2 = np3Var.h(3);
            iK += k(np3Var, 5, 8, 16) + 1;
            if ((iH2 == 0 || iH2 == 2) && np3Var.g()) {
                p(np3Var);
            }
        }
        return iK;
    }

    public static int k(np3 np3Var, int i, int i2, int i3) {
        fw3.d(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        y92.a(y92.a(i4, i5), 1 << i3);
        if (np3Var.b() < i) {
            return -1;
        }
        int iH = np3Var.h(i);
        if (iH != i4) {
            return iH;
        }
        if (np3Var.b() < i2) {
            return -1;
        }
        int iH2 = np3Var.h(i2);
        int i6 = iH + iH2;
        if (iH2 != i5) {
            return i6;
        }
        if (np3Var.b() < i3) {
            return -1;
        }
        return i6 + np3Var.h(i3);
    }

    public static long l(np3 np3Var, int i, int i2, int i3) {
        fw3.d(Math.max(Math.max(i, i2), i3) <= 63);
        long j = (1 << i) - 1;
        long j2 = (1 << i2) - 1;
        cp2.a(cp2.a(j, j2), 1 << i3);
        if (np3Var.b() < i) {
            return -1L;
        }
        long j3 = np3Var.j(i);
        if (j3 != j) {
            return j3;
        }
        if (np3Var.b() < i2) {
            return -1L;
        }
        long j4 = np3Var.j(i2);
        long j5 = j3 + j4;
        if (j4 != j2) {
            return j5;
        }
        if (np3Var.b() < i3) {
            return -1L;
        }
        return j5 + np3Var.j(i3);
    }

    public static void m(np3 np3Var, int i, int i2) {
        int iH;
        int iK = k(np3Var, 4, 8, 16) + 1;
        np3Var.q();
        for (int i3 = 0; i3 < iK; i3++) {
            int iH2 = np3Var.h(2);
            if (iH2 == 0) {
                i(np3Var);
                if (i2 > 0) {
                    o(np3Var);
                }
            } else if (iH2 == 1) {
                if (i(np3Var)) {
                    np3Var.q();
                }
                if (i2 > 0) {
                    o(np3Var);
                    iH = np3Var.h(2);
                } else {
                    iH = 0;
                }
                if (iH > 0) {
                    np3Var.r(6);
                    int iH3 = np3Var.h(2);
                    np3Var.r(4);
                    if (np3Var.g()) {
                        np3Var.r(5);
                    }
                    if (iH == 2 || iH == 3) {
                        np3Var.r(6);
                    }
                    if (iH3 == 2) {
                        np3Var.q();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i - 1) / Math.log(2.0d))) + 1;
                int iH4 = np3Var.h(2);
                if (iH4 > 0 && np3Var.g()) {
                    np3Var.r(iFloor);
                }
                if (np3Var.g()) {
                    np3Var.r(iFloor);
                }
                if (i2 == 0 && iH4 == 0) {
                    np3Var.q();
                }
            } else if (iH2 == 3) {
                k(np3Var, 4, 8, 16);
                int iK2 = k(np3Var, 4, 8, 16);
                if (np3Var.g()) {
                    k(np3Var, 8, 16, 0);
                }
                np3Var.q();
                if (iK2 > 0) {
                    np3Var.r(iK2 * 8);
                }
            }
        }
    }

    public static void n(np3 np3Var, int i) {
        int iH;
        boolean zG = np3Var.g();
        int i2 = zG ? 1 : 5;
        int i3 = zG ? 7 : 5;
        int i4 = zG ? 8 : 6;
        int i5 = 0;
        while (i5 < i) {
            if (np3Var.g()) {
                np3Var.r(7);
                iH = 0;
            } else {
                if (np3Var.h(2) == 3 && np3Var.h(i3) * i2 != 0) {
                    np3Var.q();
                }
                iH = np3Var.h(i4) * i2;
                if (iH != 0 && iH != 180) {
                    np3Var.q();
                }
                np3Var.q();
            }
            if (iH != 0 && iH != 180 && np3Var.g()) {
                i5++;
            }
            i5++;
        }
    }

    public static void o(np3 np3Var) {
        np3Var.r(3);
        np3Var.r(8);
        boolean zG = np3Var.g();
        boolean zG2 = np3Var.g();
        if (zG) {
            np3Var.r(5);
        }
        if (zG2) {
            np3Var.r(6);
        }
    }

    public static void p(np3 np3Var) {
        int iH = np3Var.h(2);
        if (iH == 0) {
            np3Var.r(6);
            return;
        }
        int iK = k(np3Var, 5, 8, 16) + 1;
        if (iH == 1) {
            np3Var.r(iK * 7);
        } else if (iH == 2) {
            n(np3Var, iK);
        }
    }
}
