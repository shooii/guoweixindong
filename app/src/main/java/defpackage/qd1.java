package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class qd1 {
    public static void a(boolean z, String str) throws rp3 {
        if (!z) {
            throw rp3.createForMalformedContainer(str, null);
        }
    }

    public static int b(int i) {
        if (i == 20) {
            return 63750;
        }
        if (i == 30) {
            return 2250000;
        }
        switch (i) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return wt3.ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED;
            default:
                switch (i) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static boolean c(od1 od1Var, byte[] bArr, int i, int i2, boolean z) throws EOFException {
        try {
            return od1Var.e(bArr, i, i2, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }

    public static int d(od1 od1Var, byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int iL = od1Var.l(bArr, i + i3, i2 - i3);
            if (iL == -1) {
                break;
            }
            i3 += iL;
        }
        return i3;
    }

    public static boolean e(od1 od1Var, byte[] bArr, int i, int i2) {
        try {
            od1Var.readFully(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean f(od1 od1Var, int i) {
        try {
            od1Var.m(i);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
