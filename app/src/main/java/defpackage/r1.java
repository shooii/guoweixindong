package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class r1 {
    public static final int[] a = {1, 2, 3, 6};
    public static final int[] b = {48000, 44100, 32000};
    public static final int[] c = {24000, 22050, 16000};
    public static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    public static final int[] f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static int a(int i, int i2, int i3) {
        return (i * i2) / (i3 * 32);
    }

    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i = iPosition; i <= iLimit; i++) {
            if ((f85.O(byteBuffer, i + 4) & (-2)) == -126718022) {
                return i - iPosition;
            }
        }
        return -1;
    }

    public static int c(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = b;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = e[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    public static zr1 d(op3 op3Var, String str, String str2, w31 w31Var) {
        np3 np3Var = new np3();
        np3Var.m(op3Var);
        int i = b[np3Var.h(2)];
        np3Var.r(8);
        int i2 = d[np3Var.h(3)];
        if (np3Var.h(1) != 0) {
            i2++;
        }
        int i3 = e[np3Var.h(5)] * 1000;
        np3Var.c();
        op3Var.f0(np3Var.d());
        return new zr1$b().j0(str).y0("audio/ac3").T(i2).z0(i).c0(w31Var).n0(str2).S(i3).t0(i3).P();
    }

    public static int e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & Command.COMMAND_ANC_GAIN) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static r1$b f(np3 np3Var) {
        int iC;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iE = np3Var.e();
        np3Var.r(40);
        boolean z = np3Var.h(5) > 10;
        np3Var.p(iE);
        int i10 = -1;
        if (z) {
            np3Var.r(16);
            int iH = np3Var.h(2);
            if (iH == 0) {
                i10 = 0;
            } else if (iH == 1) {
                i10 = 1;
            } else if (iH == 2) {
                i10 = 2;
            }
            np3Var.r(3);
            iC = (np3Var.h(11) + 1) * 2;
            int iH2 = np3Var.h(2);
            if (iH2 == 3) {
                i = c[np3Var.h(2)];
                i5 = 3;
                i6 = 6;
            } else {
                int iH3 = np3Var.h(2);
                int i11 = a[iH3];
                i5 = iH3;
                i = b[iH2];
                i6 = i11;
            }
            i3 = i6 * 256;
            int iA = a(iC, i, i6);
            int iH4 = np3Var.h(3);
            boolean zG = np3Var.g();
            i2 = d[iH4] + (zG ? 1 : 0);
            np3Var.r(10);
            if (np3Var.g()) {
                np3Var.r(8);
            }
            if (iH4 == 0) {
                np3Var.r(5);
                if (np3Var.g()) {
                    np3Var.r(8);
                }
            }
            if (i10 == 1 && np3Var.g()) {
                np3Var.r(16);
            }
            if (np3Var.g()) {
                if (iH4 > 2) {
                    np3Var.r(2);
                }
                if ((iH4 & 1) == 0 || iH4 <= 2) {
                    i8 = 6;
                } else {
                    i8 = 6;
                    np3Var.r(6);
                }
                if ((iH4 & 4) != 0) {
                    np3Var.r(i8);
                }
                if (zG && np3Var.g()) {
                    np3Var.r(5);
                }
                if (i10 == 0) {
                    if (np3Var.g()) {
                        i9 = 6;
                        np3Var.r(6);
                    } else {
                        i9 = 6;
                    }
                    if (iH4 == 0 && np3Var.g()) {
                        np3Var.r(i9);
                    }
                    if (np3Var.g()) {
                        np3Var.r(i9);
                    }
                    int iH5 = np3Var.h(2);
                    if (iH5 == 1) {
                        np3Var.r(5);
                    } else if (iH5 == 2) {
                        np3Var.r(12);
                    } else if (iH5 == 3) {
                        int iH6 = np3Var.h(5);
                        if (np3Var.g()) {
                            np3Var.r(5);
                            if (np3Var.g()) {
                                np3Var.r(4);
                            }
                            if (np3Var.g()) {
                                np3Var.r(4);
                            }
                            if (np3Var.g()) {
                                np3Var.r(4);
                            }
                            if (np3Var.g()) {
                                np3Var.r(4);
                            }
                            if (np3Var.g()) {
                                np3Var.r(4);
                            }
                            if (np3Var.g()) {
                                np3Var.r(4);
                            }
                            if (np3Var.g()) {
                                np3Var.r(4);
                            }
                            if (np3Var.g()) {
                                if (np3Var.g()) {
                                    np3Var.r(4);
                                }
                                if (np3Var.g()) {
                                    np3Var.r(4);
                                }
                            }
                        }
                        if (np3Var.g()) {
                            np3Var.r(5);
                            if (np3Var.g()) {
                                np3Var.r(7);
                                if (np3Var.g()) {
                                    np3Var.r(8);
                                }
                            }
                        }
                        np3Var.r((iH6 + 2) * 8);
                        np3Var.c();
                    }
                    if (iH4 < 2) {
                        if (np3Var.g()) {
                            np3Var.r(14);
                        }
                        if (iH4 == 0 && np3Var.g()) {
                            np3Var.r(14);
                        }
                    }
                    if (np3Var.g()) {
                        if (i5 == 0) {
                            np3Var.r(5);
                        } else {
                            for (int i12 = 0; i12 < i6; i12++) {
                                if (np3Var.g()) {
                                    np3Var.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (np3Var.g()) {
                np3Var.r(5);
                if (iH4 == 2) {
                    np3Var.r(4);
                }
                if (iH4 >= 6) {
                    np3Var.r(2);
                }
                if (np3Var.g()) {
                    np3Var.r(8);
                }
                if (iH4 == 0 && np3Var.g()) {
                    np3Var.r(8);
                }
                if (iH2 < 3) {
                    np3Var.q();
                }
            }
            if (i10 == 0 && i5 != 3) {
                np3Var.q();
            }
            if (i10 == 2 && (i5 == 3 || np3Var.g())) {
                i7 = 6;
                np3Var.r(6);
            } else {
                i7 = 6;
            }
            str = (np3Var.g() && np3Var.h(i7) == 1 && np3Var.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i4 = iA;
        } else {
            np3Var.r(32);
            int iH7 = np3Var.h(2);
            String str2 = iH7 == 3 ? null : "audio/ac3";
            int iH8 = np3Var.h(6);
            int i13 = e[iH8 / 2] * 1000;
            iC = c(iH7, iH8);
            np3Var.r(8);
            int iH9 = np3Var.h(3);
            if ((iH9 & 1) != 0 && iH9 != 1) {
                np3Var.r(2);
            }
            if ((iH9 & 4) != 0) {
                np3Var.r(2);
            }
            if (iH9 == 2) {
                np3Var.r(2);
            }
            int[] iArr = b;
            i = iH7 < iArr.length ? iArr[iH7] : -1;
            i2 = d[iH9] + (np3Var.g() ? 1 : 0);
            i3 = 1536;
            str = str2;
            i4 = i13;
        }
        return new r1$b(str, i10, i2, i, iC, i3, i4, null);
    }

    public static int g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b2 = bArr[4];
        return c((b2 & 192) >> 6, b2 & Command.COMMAND_GESTURE_DISABLED);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static zr1 h(op3 op3Var, String str, String str2, w31 w31Var) {
        String str3;
        np3 np3Var = new np3();
        np3Var.m(op3Var);
        int iH = np3Var.h(13) * 1000;
        np3Var.r(3);
        int i = b[np3Var.h(2)];
        np3Var.r(10);
        int i2 = d[np3Var.h(3)];
        if (np3Var.h(1) != 0) {
            i2++;
        }
        np3Var.r(3);
        int iH2 = np3Var.h(4);
        np3Var.r(1);
        if (iH2 > 0) {
            np3Var.r(6);
            if (np3Var.h(1) != 0) {
                i2 += 2;
            }
            np3Var.r(1);
        }
        if (np3Var.b() > 7) {
            np3Var.r(7);
            if (np3Var.h(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        np3Var.c();
        op3Var.f0(np3Var.d());
        return new zr1$b().j0(str).y0(str3).T(i2).z0(i).c0(w31Var).n0(str2).t0(iH).P();
    }

    public static int i(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & Command.INFO_MAX_PACKET_SIZE) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & Command.INFO_DEVICE_CAPABILITIES) == 186) {
                return 40 << ((bArr[(b2 & Command.INFO_MAX_PACKET_SIZE) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
