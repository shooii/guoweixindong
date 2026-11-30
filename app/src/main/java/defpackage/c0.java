package defpackage;

import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c0 {
    public static final int[] a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static byte[] a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    public static int b(np3 np3Var) {
        int iH = np3Var.h(5);
        return iH == 31 ? np3Var.h(6) + 32 : iH;
    }

    public static int c(np3 np3Var) throws rp3 {
        int iH = np3Var.h(4);
        if (iH == 15) {
            if (np3Var.b() >= 24) {
                return np3Var.h(24);
            }
            throw rp3.createForMalformedContainer("AAC header insufficient data", null);
        }
        if (iH < 13) {
            return a[iH];
        }
        throw rp3.createForMalformedContainer("AAC header wrong Sampling Frequency Index", null);
    }

    public static c0$b d(np3 np3Var, boolean z) throws rp3 {
        int iB = b(np3Var);
        int iC = c(np3Var);
        int iH = np3Var.h(4);
        String str = "mp4a.40." + iB;
        if (iB == 5 || iB == 29) {
            iC = c(np3Var);
            iB = b(np3Var);
            if (iB == 22) {
                iH = np3Var.h(4);
            }
        }
        if (z) {
            if (iB != 1 && iB != 2 && iB != 3 && iB != 4 && iB != 6 && iB != 7 && iB != 17) {
                switch (iB) {
                    case 19:
                    case 20:
                    case JSONToken.SET /* 21 */:
                    case JSONToken.TREE_SET /* 22 */:
                    case JSONToken.UNDEFINED /* 23 */:
                        break;
                    default:
                        throw rp3.createForUnsupportedContainerFeature("Unsupported audio object type: " + iB);
                }
            }
            f(np3Var, iB, iH);
            switch (iB) {
                case 17:
                case 19:
                case 20:
                case JSONToken.SET /* 21 */:
                case JSONToken.TREE_SET /* 22 */:
                case JSONToken.UNDEFINED /* 23 */:
                    int iH2 = np3Var.h(2);
                    if (iH2 == 2 || iH2 == 3) {
                        throw rp3.createForUnsupportedContainerFeature("Unsupported epConfig: " + iH2);
                    }
                    break;
            }
        }
        int i = b[iH];
        if (i != -1) {
            return new c0$b(iC, i, str, null);
        }
        throw rp3.createForMalformedContainer(null, null);
    }

    public static c0$b e(byte[] bArr) {
        return d(new np3(bArr), false);
    }

    public static void f(np3 np3Var, int i, int i2) {
        if (np3Var.g()) {
            nn2.h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (np3Var.g()) {
            np3Var.r(14);
        }
        boolean zG = np3Var.g();
        if (i2 == 0) {
            p71.a();
            return;
        }
        if (i == 6 || i == 20) {
            np3Var.r(3);
        }
        if (zG) {
            if (i == 22) {
                np3Var.r(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                np3Var.r(3);
            }
            np3Var.r(1);
        }
    }
}
