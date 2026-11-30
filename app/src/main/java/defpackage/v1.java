package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class v1 {
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    public static String a(int i, int i2, int i3) {
        return f85.F("ac-4.%02d.%02d.%02d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static void b(int i, op3 op3Var) {
        op3Var.b0(7);
        byte[] bArrF = op3Var.f();
        bArrF[0] = -84;
        bArrF[1] = Command.COMMAND_GESTURE_SPECIFIC_SCENE;
        bArrF[2] = -1;
        bArrF[3] = -1;
        bArrF[4] = (byte) ((i >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        bArrF[5] = (byte) ((i >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        bArrF[6] = (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
    }

    public static int c(int i, boolean z, int i2) {
        int iD = d(i);
        if (i != 11 && i != 12 && i != 13 && i != 14) {
            return iD;
        }
        if (!z) {
            iD -= 2;
        }
        if (i2 != 0) {
            return i2 != 1 ? iD : iD - 2;
        }
        return iD - 4;
    }

    public static int d(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 5;
            case 4:
                return 6;
            case 5:
            case 7:
            case 9:
                return 7;
            case 6:
            case 8:
            case 10:
                return 8;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 24;
            default:
                return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    public static zr1 e(op3 op3Var, String str, String str2, w31 w31Var) throws rp3 {
        int i;
        int i2;
        int iC;
        boolean zG;
        int iH;
        int iH2;
        int iH3;
        int i3;
        boolean z;
        boolean zG2;
        int i4;
        int iH4;
        np3 np3Var = new np3();
        np3Var.m(op3Var);
        int iB = np3Var.b();
        int iH5 = np3Var.h(3);
        if (iH5 > 1) {
            throw rp3.createForUnsupportedContainerFeature("Unsupported AC-4 DSI version: " + iH5);
        }
        int iH6 = np3Var.h(7);
        int i5 = np3Var.g() ? 48000 : 44100;
        np3Var.r(4);
        int iH7 = np3Var.h(9);
        if (iH6 > 1) {
            if (iH5 == 0) {
                throw rp3.createForUnsupportedContainerFeature("Invalid AC-4 DSI version: " + iH5);
            }
            if (np3Var.g()) {
                np3Var.r(16);
                if (np3Var.g()) {
                    np3Var.r(128);
                }
            }
        }
        if (iH5 == 1) {
            if (!l(np3Var)) {
                throw rp3.createForUnsupportedContainerFeature("Invalid AC-4 DSI bitrate.");
            }
            np3Var.c();
        }
        v1$b v1_b = new v1$b(null);
        int i6 = 0;
        while (true) {
            if (i6 < iH7) {
                if (iH5 == 0) {
                    zG = np3Var.g();
                    iH = np3Var.h(5);
                    iH2 = np3Var.h(5);
                    iH3 = 0;
                    i3 = 0;
                    z = false;
                } else {
                    int iH8 = np3Var.h(8);
                    iH3 = np3Var.h(8);
                    if (iH3 == 255) {
                        iH3 += np3Var.h(16);
                    }
                    if (iH8 > 2) {
                        np3Var.r(iH3 * 8);
                        i6++;
                    } else {
                        int iB2 = (iB - np3Var.b()) / 8;
                        int iH9 = np3Var.h(5);
                        iH2 = iH8;
                        iH = iH9;
                        z = iH9 == 31;
                        i3 = iB2;
                        zG = false;
                    }
                }
                v1_b.f = iH2;
                if (zG || z || iH != 6) {
                    v1_b.g = np3Var.h(3);
                    if (np3Var.g()) {
                        np3Var.r(5);
                    }
                    np3Var.r(2);
                    int i7 = 1;
                    if (iH5 == 1 && (iH2 == 1 || iH2 == 2)) {
                        np3Var.r(2);
                    }
                    np3Var.r(5);
                    np3Var.r(10);
                    if (iH5 == 1) {
                        if (iH2 > 0) {
                            v1_b.a = np3Var.g();
                        }
                        if (v1_b.a) {
                            if (iH2 != 1) {
                                i4 = 2;
                                if (iH2 == 2) {
                                    iH4 = np3Var.h(5);
                                    if (iH4 >= 0 && iH4 <= 15) {
                                        v1_b.b = iH4;
                                    }
                                    if (iH4 >= 11 || iH4 > 14) {
                                        i4 = 2;
                                    } else {
                                        v1_b.d = np3Var.g();
                                        i4 = 2;
                                        v1_b.e = np3Var.h(2);
                                    }
                                }
                            } else {
                                iH4 = np3Var.h(5);
                                if (iH4 >= 0) {
                                    v1_b.b = iH4;
                                }
                                if (iH4 >= 11) {
                                    i4 = 2;
                                } else {
                                    i4 = 2;
                                }
                            }
                            np3Var.r(24);
                            i7 = 1;
                        } else {
                            i4 = 2;
                        }
                        if (iH2 == i7 || iH2 == i4) {
                            if (np3Var.g() && np3Var.g()) {
                                np3Var.r(i4);
                            }
                            if (np3Var.g()) {
                                np3Var.q();
                                int i8 = 8;
                                int iH10 = np3Var.h(8);
                                int i9 = 0;
                                while (i9 < iH10) {
                                    np3Var.r(i8);
                                    i9++;
                                    i8 = 8;
                                }
                            }
                        }
                    }
                    if (!zG && !z) {
                        np3Var.q();
                        if (iH == 0 || iH == 1 || iH == 2) {
                            if (iH2 == 0) {
                                for (int i10 = 0; i10 < 2; i10++) {
                                    i(np3Var, v1_b);
                                }
                            } else {
                                for (int i11 = 0; i11 < 2; i11++) {
                                    j(np3Var, v1_b);
                                }
                            }
                        } else if (iH == 3 || iH == 4) {
                            if (iH2 == 0) {
                                for (int i12 = 0; i12 < 3; i12++) {
                                    i(np3Var, v1_b);
                                }
                            } else {
                                for (int i13 = 0; i13 < 3; i13++) {
                                    j(np3Var, v1_b);
                                }
                            }
                        } else if (iH != 5) {
                            int iH11 = np3Var.h(7);
                            for (int i14 = 0; i14 < iH11; i14++) {
                                np3Var.r(8);
                            }
                        } else if (iH2 == 0) {
                            i(np3Var, v1_b);
                        } else {
                            int iH12 = np3Var.h(3);
                            for (int i15 = 0; i15 < iH12 + 2; i15++) {
                                j(np3Var, v1_b);
                            }
                        }
                    } else if (iH2 == 0) {
                        i(np3Var, v1_b);
                    } else {
                        j(np3Var, v1_b);
                    }
                    np3Var.q();
                    zG2 = np3Var.g();
                } else {
                    zG2 = true;
                }
                if (zG2) {
                    int iH13 = np3Var.h(7);
                    for (int i16 = 0; i16 < iH13; i16++) {
                        np3Var.r(15);
                    }
                }
                if (iH2 > 0) {
                    if (np3Var.g() && !l(np3Var)) {
                        throw rp3.createForUnsupportedContainerFeature("Can't parse bitrate DSI.");
                    }
                    if (np3Var.g()) {
                        np3Var.c();
                        np3Var.s(np3Var.h(16));
                        int iH14 = np3Var.h(5);
                        for (int i17 = 0; i17 < iH14; i17++) {
                            np3Var.r(3);
                            np3Var.r(8);
                        }
                    }
                }
                i = 8;
                np3Var.c();
                if (iH5 == 1) {
                    int iB3 = ((iB - np3Var.b()) / 8) - i3;
                    if (iH3 < iB3) {
                        throw rp3.createForUnsupportedContainerFeature("pres_bytes is smaller than presentation bytes read.");
                    }
                    np3Var.s(iH3 - iB3);
                }
                if (v1_b.a && v1_b.b == -1) {
                    throw rp3.createForUnsupportedContainerFeature("Can't determine channel mode of presentation " + i6);
                }
            } else {
                i = 8;
            }
            if (v1_b.a) {
                iC = c(v1_b.b, v1_b.d, v1_b.e);
            } else {
                int i18 = v1_b.c;
                int i19 = v1_b.g;
                if (i18 > 0) {
                    int i20 = i18 + 1;
                    if (i19 == 4 && i20 == 17) {
                        i20 = 21;
                    }
                    iC = i20;
                } else {
                    if (i19 == 0) {
                        i2 = 2;
                    } else if (i19 != 1) {
                        i2 = 2;
                        if (i19 == 2) {
                            iC = i;
                        } else if (i19 == 3) {
                            iC = 10;
                        } else if (i19 != 4) {
                            nn2.h("Ac4Util", "AC-4 level " + v1_b.g + " has not been defined.");
                        } else {
                            iC = 12;
                        }
                    } else {
                        iC = 6;
                    }
                    iC = i2;
                }
            }
            if (iC > 0) {
                return new zr1$b().j0(str).y0("audio/ac4").T(iC).z0(i5).c0(w31Var).n0(str2).U(a(iH6, v1_b.f, v1_b.g)).P();
            }
            throw rp3.createForUnsupportedContainerFeature("Cannot determine channel count of presentation.");
        }
    }

    public static int f(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return g(new np3(bArr)).e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    public static v1$c g(np3 np3Var) {
        int i;
        int i2;
        int i3;
        int iH = np3Var.h(16);
        int iH2 = np3Var.h(16);
        if (iH2 == 65535) {
            iH2 = np3Var.h(24);
            i = 7;
        } else {
            i = 4;
        }
        int i4 = iH2 + i;
        if (iH == 44097) {
            i4 += 2;
        }
        int i5 = i4;
        int iH3 = np3Var.h(2);
        if (iH3 == 3) {
            iH3 += k(np3Var, 2);
        }
        int i6 = iH3;
        int iH4 = np3Var.h(10);
        if (np3Var.g() && np3Var.h(3) > 0) {
            np3Var.r(2);
        }
        int i7 = 48000;
        if (!np3Var.g()) {
            i7 = 44100;
        }
        int iH5 = np3Var.h(4);
        if (i7 != 44100 || iH5 != 13) {
            if (i7 == 48000) {
                int[] iArr = a;
                if (iH5 < iArr.length) {
                    int i8 = iArr[iH5];
                    int i9 = iH4 % 5;
                    if (i9 == 1) {
                        if (iH5 != 3 || iH5 == 8) {
                            i2 = i8 + 1;
                        } else {
                            i3 = i8;
                        }
                    } else if (i9 != 2) {
                        if (i9 == 3) {
                            if (iH5 != 3) {
                            }
                            i2 = i8 + 1;
                        } else if (i9 == 4 && (iH5 == 3 || iH5 == 8 || iH5 == 11)) {
                            i2 = i8 + 1;
                        } else {
                            i3 = i8;
                        }
                    } else if (iH5 == 8 || iH5 == 11) {
                        i2 = i8 + 1;
                    } else {
                        i3 = i8;
                    }
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            return new v1$c(i6, 2, i7, i5, i3, null);
        }
        i2 = a[iH5];
        i3 = i2;
        return new v1$c(i6, 2, i7, i5, i3, null);
    }

    public static int h(byte[] bArr, int i) {
        int i2 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i3 = ((bArr[2] & Command.INFO_MAX_PACKET_SIZE) << 8) | (bArr[3] & Command.INFO_MAX_PACKET_SIZE);
        if (i3 == 65535) {
            i3 = ((bArr[4] & Command.INFO_MAX_PACKET_SIZE) << 16) | ((bArr[5] & Command.INFO_MAX_PACKET_SIZE) << 8) | (bArr[6] & Command.INFO_MAX_PACKET_SIZE);
        } else {
            i2 = 4;
        }
        if (i == 44097) {
            i2 += 2;
        }
        return i3 + i2;
    }

    public static void i(np3 np3Var, v1$b v1_b) throws rp3 {
        int iH = np3Var.h(5);
        np3Var.r(2);
        if (np3Var.g()) {
            np3Var.r(5);
        }
        if (iH >= 7 && iH <= 10) {
            np3Var.q();
        }
        if (np3Var.g()) {
            int iH2 = np3Var.h(3);
            if (v1_b.b == -1 && iH >= 0 && iH <= 15 && (iH2 == 0 || iH2 == 1)) {
                v1_b.b = iH;
            }
            if (np3Var.g()) {
                m(np3Var);
            }
        }
    }

    public static void j(np3 np3Var, v1$b v1_b) throws rp3 {
        np3Var.r(2);
        boolean zG = np3Var.g();
        int iH = np3Var.h(8);
        for (int i = 0; i < iH; i++) {
            np3Var.r(2);
            if (np3Var.g()) {
                np3Var.r(5);
            }
            if (zG) {
                np3Var.r(24);
            } else {
                if (np3Var.g()) {
                    if (!np3Var.g()) {
                        np3Var.r(4);
                    }
                    v1_b.c = np3Var.h(6) + 1;
                }
                np3Var.r(4);
            }
        }
        if (np3Var.g()) {
            np3Var.r(3);
            if (np3Var.g()) {
                m(np3Var);
            }
        }
    }

    public static int k(np3 np3Var, int i) {
        int i2 = 0;
        while (true) {
            int iH = i2 + np3Var.h(i);
            if (!np3Var.g()) {
                return iH;
            }
            i2 = (iH + 1) << i;
        }
    }

    public static boolean l(np3 np3Var) {
        if (np3Var.b() < 66) {
            return false;
        }
        np3Var.r(66);
        return true;
    }

    public static void m(np3 np3Var) throws rp3 {
        int iH = np3Var.h(6);
        if (iH < 2 || iH > 42) {
            throw rp3.createForUnsupportedContainerFeature(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iH)));
        }
        np3Var.r(iH * 8);
    }
}
