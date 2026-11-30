package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.iflytek.sparkchain.utils.DataUtil;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class n41 {
    public static final int[] a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] c = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, DataUtil.SIZE_1K, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] d = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] e = {5, 8, 10, 12};
    public static final int[] f = {6, 9, 12, 15};
    public static final int[] g = {2, 4, 6, 8};
    public static final int[] h = {9, 11, 13, 16};
    public static final int[] i = {5, 8, 10, 12};

    public static void a(byte[] bArr, int i2) throws rp3 {
        int i3 = i2 - 2;
        if (((bArr[i2 - 1] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[i3] << 8) & 65535)) != f85.u(bArr, 0, i3, 65535)) {
            throw rp3.createForMalformedContainer("CRC check failed", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int b(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        int i4;
        byte b3;
        boolean z = false;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i4 = ((bArr[7] & 3) << 12) | ((bArr[6] & Command.INFO_MAX_PACKET_SIZE) << 4);
                b3 = bArr[9];
            } else if (b4 != 31) {
                i2 = ((bArr[5] & 3) << 12) | ((bArr[6] & Command.INFO_MAX_PACKET_SIZE) << 4);
                b2 = bArr[7];
            } else {
                i4 = ((bArr[6] & 3) << 12) | ((bArr[7] & Command.INFO_MAX_PACKET_SIZE) << 4);
                b3 = bArr[8];
            }
            i3 = (((b3 & Command.COMMAND_RECORD_STATE) >> 2) | i4) + 1;
            z = true;
            if (z) {
                return (i3 * 16) / 14;
            }
            return i3;
        }
        i2 = ((bArr[4] & 3) << 12) | ((bArr[7] & Command.INFO_MAX_PACKET_SIZE) << 4);
        b2 = bArr[6];
        i3 = (((b2 & 240) >> 4) | i2) + 1;
        if (z) {
            return (i3 * 16) / 14;
        }
        return i3;
    }

    public static int c(int i2) {
        if (i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368) {
            return 1;
        }
        if (i2 == 1683496997 || i2 == 622876772) {
            return 2;
        }
        if (i2 == 1078008818 || i2 == -233094848) {
            return 3;
        }
        return (i2 == 1908687592 || i2 == -398277519) ? 4 : 0;
    }

    public static np3 d(byte[] bArr) {
        byte b2 = bArr[0];
        if (b2 == 127 || b2 == 100 || b2 == 64 || b2 == 113) {
            return new np3(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (e(bArrCopyOf)) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b3 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b3;
            }
        }
        np3 np3Var = new np3(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            np3 np3Var2 = new np3(bArrCopyOf);
            while (np3Var2.b() >= 16) {
                np3Var2.r(2);
                np3Var.f(np3Var2.h(14), 14);
            }
        }
        np3Var.n(bArrCopyOf);
        return np3Var;
    }

    public static boolean e(byte[] bArr) {
        byte b2 = bArr[0];
        return b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24;
    }

    public static boolean f(od1 od1Var, int i2) {
        op3 op3Var = new op3(i2);
        if (!od1Var.e(op3Var.f(), 0, i2, true)) {
            return false;
        }
        od1Var.g();
        if (c(op3Var.p()) != 1 || op3Var.a() < 10) {
            return false;
        }
        byte[] bArr = new byte[10];
        op3Var.u(bArr, 0, 10);
        op3Var.f0(0);
        int iB = b(bArr);
        if (iB > 0 && op3Var.a() >= iB + 4) {
            op3Var.g0(iB);
            if (c(op3Var.z()) == 2) {
                return true;
            }
        }
        return false;
    }

    public static int g(ByteBuffer byteBuffer) {
        int i2;
        byte b2;
        int i3;
        byte b3;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return DataUtil.SIZE_1K;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b4 = byteBuffer.get(iPosition);
        if (b4 != -2) {
            if (b4 == -1) {
                i2 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b3 = byteBuffer.get(iPosition + 7);
            } else if (b4 != 31) {
                i2 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b2 = byteBuffer.get(iPosition + 5);
            } else {
                i2 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b3 = byteBuffer.get(iPosition + 6);
            }
            i3 = b3 & Command.COMMAND_RECORD_STATE;
            return (((i3 >> 2) | i2) + 1) * 32;
        }
        i2 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b2 = byteBuffer.get(iPosition + 4);
        i3 = b2 & 252;
        return (((i3 >> 2) | i2) + 1) * 32;
    }

    public static int h(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        byte b3;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i2 = (bArr[4] & 7) << 4;
                b3 = bArr[7];
            } else if (b4 != 31) {
                i2 = (bArr[4] & 1) << 6;
                b2 = bArr[5];
            } else {
                i2 = (bArr[5] & 7) << 4;
                b3 = bArr[6];
            }
            i3 = b3 & Command.COMMAND_RECORD_STATE;
            return (((i3 >> 2) | i2) + 1) * 32;
        }
        i2 = (bArr[5] & 1) << 6;
        b2 = bArr[4];
        i3 = b2 & 252;
        return (((i3 >> 2) | i2) + 1) * 32;
    }

    public static zr1 i(byte[] bArr, String str, String str2, int i2, String str3, w31 w31Var) {
        np3 np3VarD = d(bArr);
        np3VarD.r(60);
        int i3 = a[np3VarD.h(6)];
        int i4 = b[np3VarD.h(4)];
        int iH = np3VarD.h(5);
        int[] iArr = c;
        int i5 = iH >= iArr.length ? -1 : (iArr[iH] * 1000) / 2;
        np3VarD.r(10);
        return new zr1$b().j0(str).W(str3).y0("audio/vnd.dts").S(i5).T(i3 + (np3VarD.h(2) > 0 ? 1 : 0)).z0(i4).c0(w31Var).n0(str2).w0(i2).P();
    }

    public static n41$b j(byte[] bArr) throws rp3 {
        int i2;
        int i3;
        int iH;
        int i4;
        long jY0;
        int i5;
        np3 np3VarD = d(bArr);
        np3VarD.r(40);
        int iH2 = np3VarD.h(2);
        if (np3VarD.g()) {
            i2 = 20;
            i3 = 12;
        } else {
            i2 = 16;
            i3 = 8;
        }
        np3VarD.r(i3);
        int iH3 = np3VarD.h(i2) + 1;
        boolean zG = np3VarD.g();
        int iH4 = -1;
        int i6 = 0;
        if (zG) {
            iH = np3VarD.h(2);
            int iH5 = (np3VarD.h(3) + 1) * 512;
            if (np3VarD.g()) {
                np3VarD.r(36);
            }
            int iH6 = np3VarD.h(3) + 1;
            int iH7 = np3VarD.h(3) + 1;
            if (iH6 != 1 || iH7 != 1) {
                throw rp3.createForUnsupportedContainerFeature("Multiple audio presentations or assets not supported");
            }
            int i7 = iH2 + 1;
            int iH8 = np3VarD.h(i7);
            for (int i8 = 0; i8 < i7; i8++) {
                if (((iH8 >> i8) & 1) == 1) {
                    np3VarD.r(8);
                }
            }
            if (np3VarD.g()) {
                np3VarD.r(2);
                int iH9 = (np3VarD.h(2) + 1) << 2;
                int iH10 = np3VarD.h(2) + 1;
                while (i6 < iH10) {
                    np3VarD.r(iH9);
                    i6++;
                }
            }
            i6 = iH5;
        } else {
            iH = -1;
        }
        np3VarD.r(i2);
        np3VarD.r(12);
        if (zG) {
            if (np3VarD.g()) {
                np3VarD.r(4);
            }
            if (np3VarD.g()) {
                np3VarD.r(24);
            }
            if (np3VarD.g()) {
                np3VarD.s(np3VarD.h(10) + 1);
            }
            np3VarD.r(5);
            i4 = d[np3VarD.h(4)];
            iH4 = np3VarD.h(8) + 1;
        } else {
            i4 = -2147483647;
        }
        int i9 = i4;
        if (zG) {
            if (iH == 0) {
                i5 = 32000;
            } else if (iH == 1) {
                i5 = 44100;
            } else {
                if (iH != 2) {
                    throw rp3.createForMalformedContainer("Unsupported reference clock code in DTS HD header: " + iH, null);
                }
                i5 = 48000;
            }
            jY0 = f85.Y0(i6, 1000000L, i5);
        } else {
            jY0 = -9223372036854775807L;
        }
        return new n41$b("audio/vnd.dts.hd;profile=lbr", iH4, i9, iH3, jY0, 0, null);
    }

    public static int k(byte[] bArr) {
        np3 np3VarD = d(bArr);
        np3VarD.r(42);
        return np3VarD.h(np3VarD.g() ? 12 : 8) + 1;
    }

    public static n41$b l(byte[] bArr, AtomicInteger atomicInteger) throws rp3 {
        int iH;
        long jY0;
        AtomicInteger atomicInteger2;
        int i2;
        int i3;
        np3 np3VarD = d(bArr);
        int i4 = np3VarD.h(32) == 1078008818 ? 1 : 0;
        int iN = n(np3VarD, e, true) + 1;
        if (i4 == 0) {
            iH = -2147483647;
            jY0 = -9223372036854775807L;
        } else {
            if (!np3VarD.g()) {
                throw rp3.createForUnsupportedContainerFeature("Only supports full channel mask-based audio presentation");
            }
            a(bArr, iN);
            int iH2 = np3VarD.h(2);
            if (iH2 == 0) {
                i2 = 512;
            } else if (iH2 == 1) {
                i2 = 480;
            } else {
                if (iH2 != 2) {
                    throw rp3.createForMalformedContainer("Unsupported base duration index in DTS UHD header: " + iH2, null);
                }
                i2 = 384;
            }
            int iH3 = i2 * (np3VarD.h(3) + 1);
            int iH4 = np3VarD.h(2);
            if (iH4 == 0) {
                i3 = 32000;
            } else if (iH4 == 1) {
                i3 = 44100;
            } else {
                if (iH4 != 2) {
                    throw rp3.createForMalformedContainer("Unsupported clock rate index in DTS UHD header: " + iH4, null);
                }
                i3 = 48000;
            }
            if (np3VarD.g()) {
                np3VarD.r(36);
            }
            iH = (1 << np3VarD.h(2)) * i3;
            jY0 = f85.Y0(iH3, 1000000L, i3);
        }
        int i5 = iH;
        long j = jY0;
        int iN2 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            iN2 += n(np3VarD, f, true);
        }
        if (i4 != 0) {
            atomicInteger2 = atomicInteger;
            atomicInteger2.set(n(np3VarD, g, true));
        } else {
            atomicInteger2 = atomicInteger;
        }
        return new n41$b("audio/vnd.dts.uhd;profile=p2", 2, i5, iN + iN2 + (atomicInteger2.get() != 0 ? n(np3VarD, h, true) : 0), j, 0, null);
    }

    public static int m(byte[] bArr) {
        np3 np3VarD = d(bArr);
        np3VarD.r(32);
        return n(np3VarD, i, true) + 1;
    }

    public static int n(np3 np3Var, int[] iArr, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 3 && np3Var.g(); i4++) {
            i3++;
        }
        if (z) {
            int i5 = 0;
            while (i2 < i3) {
                i5 += 1 << iArr[i2];
                i2++;
            }
            i2 = i5;
        }
        return i2 + np3Var.h(iArr[i3]);
    }
}
