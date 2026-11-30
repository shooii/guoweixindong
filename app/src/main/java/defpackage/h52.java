package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.io.Closeable;
import java.time.LocalTime;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class h52 {
    public static final byte[] a = {Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};
    public static final byte[] b = {Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, 50, 50, 50, 50, 50, 50, 50, 50, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_MULTIPOINT, Command.COMMAND_MULTIPOINT, Command.COMMAND_MULTIPOINT, Command.COMMAND_MULTIPOINT, Command.COMMAND_MULTIPOINT, Command.COMMAND_MULTIPOINT, Command.COMMAND_MULTIPOINT, Command.COMMAND_MULTIPOINT, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_ANC, Command.COMMAND_ANC, Command.COMMAND_ANC, Command.COMMAND_ANC, Command.COMMAND_ANC, Command.COMMAND_ANC, Command.COMMAND_ANC, Command.COMMAND_ANC, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_BASS_ENGINE, Command.COMMAND_BASS_ENGINE, Command.COMMAND_BASS_ENGINE, Command.COMMAND_BASS_ENGINE, Command.COMMAND_BASS_ENGINE, Command.COMMAND_BASS_ENGINE, Command.COMMAND_BASS_ENGINE, Command.COMMAND_BASS_ENGINE, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, 57, 57, 57, 57, 57, 57, 57, 57, 57};
    public static final byte[] c = {Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 50, Command.COMMAND_MULTIPOINT, Command.COMMAND_VOICE_RECOGNITION, Command.COMMAND_ANC, Command.COMMAND_BASS_ENGINE, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_LE_AUDIO_BIS_SELECT, 57};
    public static final int[] d = {9, 99, v84.MAX_BIND_PARAMETER_CNT, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
    public static final int[] e = new int[1000];
    public static final byte[] f = "-2147483648".getBytes();
    public static final char[] g = {'-', '2', '1', '4', '7', '4', '8', '3', '6', '4', '8'};
    public static final byte[] h = "-9223372036854775808".getBytes();

    static {
        int i;
        int i2 = 0;
        while (true) {
            int[] iArr = e;
            if (i2 >= iArr.length) {
                return;
            }
            if (i2 < 10) {
                i = 33554432;
            } else {
                i = i2 < 100 ? 16777216 : 0;
            }
            iArr[i2] = i + (((i2 / 100) + 48) << 16) + ((((i2 / 10) % 10) + 48) << 8) + (i2 % 10) + 48;
            i2++;
        }
    }

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception unused) {
        }
    }

    public static int b(byte[] bArr, int i, int i2, byte[] bArr2) {
        int i3;
        int i4 = i2 + i;
        int i5 = 0;
        while (i < i4) {
            int i6 = i + 1;
            byte b2 = bArr[i];
            if (b2 >= 0) {
                bArr2[i5] = b2;
                bArr2[i5 + 1] = 0;
                i5 += 2;
                i = i6;
            } else {
                if ((b2 >> 5) != -2 || (b2 & 30) == 0) {
                    if ((b2 >> 4) == -2) {
                        int i7 = i + 2;
                        if (i7 < i4) {
                            byte b3 = bArr[i6];
                            byte b4 = bArr[i7];
                            i += 3;
                            if ((b2 != -32 || (b3 & 224) != 128) && (b3 & 192) == 128 && (b4 & 192) == 128) {
                                char c2 = (char) (((b3 << 6) ^ (b2 << 12)) ^ ((-123008) ^ b4));
                                if (c2 >= 55296 && c2 < 57344) {
                                    return -1;
                                }
                                bArr2[i5] = (byte) c2;
                                bArr2[i5 + 1] = (byte) (c2 >> '\b');
                            }
                        }
                        return -1;
                    }
                    if ((b2 >> 3) == -2 && (i3 = i + 3) < i4) {
                        byte b5 = bArr[i6];
                        byte b6 = bArr[i + 2];
                        byte b7 = bArr[i3];
                        i += 4;
                        int i8 = (((b2 << 18) ^ (b5 << 12)) ^ (b6 << 6)) ^ (3678080 ^ b7);
                        if ((b5 & 192) == 128 && (b6 & 192) == 128 && (b7 & 192) == 128 && i8 >= 65536 && i8 < 1114112) {
                            char c3 = (char) ((i8 >>> 10) + 55232);
                            bArr2[i5] = (byte) c3;
                            bArr2[i5 + 1] = (byte) (c3 >> '\b');
                            char c4 = (char) ((i8 & 1023) + 56320);
                            bArr2[i5 + 2] = (byte) c4;
                            bArr2[i5 + 3] = (byte) (c4 >> '\b');
                            i5 += 4;
                        }
                    }
                    return -1;
                }
                if (i6 >= i4) {
                    bArr2[i5] = b2;
                    bArr2[i5 + 1] = 0;
                    return i5 + 2;
                }
                i += 2;
                byte b8 = bArr[i6];
                if ((b8 & 192) != 128) {
                    return -1;
                }
                char c5 = (char) ((b8 ^ (b2 << 6)) ^ 3968);
                bArr2[i5] = (byte) c5;
                bArr2[i5 + 1] = (byte) (c5 >> '\b');
                i5 += 2;
            }
        }
        return i5;
    }

    public static int c(byte[] bArr, int i, int i2, char[] cArr) {
        int i3;
        int i4 = i + i2;
        int iMin = Math.min(i2, cArr.length);
        int i5 = 0;
        while (i5 < iMin) {
            byte b2 = bArr[i];
            if (b2 < 0) {
                break;
            }
            i++;
            cArr[i5] = (char) b2;
            i5++;
        }
        while (i < i4) {
            int i6 = i + 1;
            byte b3 = bArr[i];
            if (b3 >= 0) {
                cArr[i5] = (char) b3;
                i5++;
                i = i6;
            } else {
                if ((b3 >> 5) != -2 || (b3 & 30) == 0) {
                    if ((b3 >> 4) == -2) {
                        int i7 = i + 2;
                        if (i7 < i4) {
                            byte b4 = bArr[i6];
                            byte b5 = bArr[i7];
                            i += 3;
                            if ((b3 != -32 || (b4 & 224) != 128) && (b4 & 192) == 128 && (b5 & 192) == 128) {
                                char c2 = (char) (((b4 << 6) ^ (b3 << 12)) ^ ((-123008) ^ b5));
                                if (c2 >= 55296 && c2 < 57344) {
                                    return -1;
                                }
                                cArr[i5] = c2;
                                i5++;
                            }
                        }
                        return -1;
                    }
                    if ((b3 >> 3) == -2 && (i3 = i + 3) < i4) {
                        byte b6 = bArr[i6];
                        byte b7 = bArr[i + 2];
                        byte b8 = bArr[i3];
                        i += 4;
                        int i8 = (((b3 << 18) ^ (b6 << 12)) ^ (b7 << 6)) ^ (3678080 ^ b8);
                        if ((b6 & 192) == 128 && (b7 & 192) == 128 && (b8 & 192) == 128 && i8 >= 65536 && i8 < 1114112) {
                            cArr[i5] = (char) ((i8 >>> 10) + 55232);
                            cArr[i5 + 1] = (char) ((i8 & 1023) + 56320);
                            i5 += 2;
                        }
                    }
                    return -1;
                }
                if (i6 >= i4) {
                    return -1;
                }
                i += 2;
                byte b9 = bArr[i6];
                if ((b9 & 192) != 128) {
                    return -1;
                }
                cArr[i5] = (char) ((b9 ^ (b3 << 6)) ^ 3968);
                i5++;
            }
        }
        return i5;
    }

    public static int d(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4;
        int i5 = i2 + i;
        while (i < i5) {
            byte b2 = bArr[i];
            byte b3 = bArr[i + 1];
            int i6 = i + 2;
            if (b3 != 0 || b2 < 0) {
                char c2 = (char) ((b2 & Command.INFO_MAX_PACKET_SIZE) | ((b3 & Command.INFO_MAX_PACKET_SIZE) << 8));
                if (c2 < 2048) {
                    bArr2[i3] = (byte) ((c2 >> 6) | 192);
                    bArr2[i3 + 1] = (byte) ((c2 & '?') | 128);
                    i3 += 2;
                } else {
                    if (c2 >= 55296 && c2 < 57344) {
                        int i7 = i + 1;
                        int i8 = -1;
                        if (c2 < 56320) {
                            if (i5 - i7 >= 2) {
                                char c3 = (char) ((bArr[i + 2] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[i + 3] & Command.INFO_MAX_PACKET_SIZE) << 8));
                                if (c3 >= 56320 && c3 < 57344) {
                                    i8 = ((c2 << '\n') + c3) - 56613888;
                                    i6 = i + 4;
                                }
                            }
                            if (i8 < 0) {
                                i4 = i3 + 1;
                                bArr2[i3] = Command.COMMAND_GESTURE_DISABLED;
                            } else {
                                bArr2[i3] = (byte) ((i8 >> 18) | 240);
                                bArr2[i3 + 1] = (byte) (((i8 >> 12) & 63) | 128);
                                bArr2[i3 + 2] = (byte) (((i8 >> 6) & 63) | 128);
                                bArr2[i3 + 3] = (byte) ((i8 & 63) | 128);
                                i4 = i3 + 4;
                            }
                        }
                        return -1;
                    }
                    bArr2[i3] = (byte) ((c2 >> '\f') | 224);
                    bArr2[i3 + 1] = (byte) (((c2 >> 6) & 63) | 128);
                    bArr2[i3 + 2] = (byte) ((c2 & '?') | 128);
                    i3 += 3;
                }
                i = i6;
            } else {
                i4 = i3 + 1;
                bArr2[i3] = b2;
            }
            i3 = i4;
            i = i6;
        }
        return i3;
    }

    public static int e(char[] cArr, int i, int i2, byte[] bArr, int i3) {
        int i4;
        int i5;
        char c2;
        int i6 = i + i2;
        int iMin = Math.min(i2, bArr.length) + i3;
        while (i3 < iMin && (c2 = cArr[i]) < 128) {
            i++;
            bArr[i3] = (byte) c2;
            i3++;
        }
        while (i < i6) {
            int i7 = i + 1;
            char c3 = cArr[i];
            if (c3 < 128) {
                i4 = i3 + 1;
                bArr[i3] = (byte) c3;
            } else {
                if (c3 < 2048) {
                    bArr[i3] = (byte) ((c3 >> 6) | 192);
                    bArr[i3 + 1] = (byte) ((c3 & '?') | 128);
                    i3 += 2;
                } else if (c3 < 55296 || c3 >= 57344) {
                    bArr[i3] = (byte) ((c3 >> '\f') | 224);
                    bArr[i3 + 1] = (byte) (((c3 >> 6) & 63) | 128);
                    bArr[i3 + 2] = (byte) ((c3 & '?') | 128);
                    i3 += 3;
                } else if (c3 < 56320) {
                    if (i6 - i < 2) {
                        i5 = -1;
                    } else {
                        char c4 = cArr[i + 1];
                        if (c4 < 56320 || c4 >= 57344) {
                            i4 = i3 + 1;
                            bArr[i3] = Command.COMMAND_GESTURE_DISABLED;
                        } else {
                            i5 = ((c3 << '\n') + c4) - 56613888;
                        }
                    }
                    if (i5 < 0) {
                        i4 = i3 + 1;
                        bArr[i3] = Command.COMMAND_GESTURE_DISABLED;
                    } else {
                        bArr[i3] = (byte) ((i5 >> 18) | 240);
                        bArr[i3 + 1] = (byte) (((i5 >> 12) & 63) | 128);
                        bArr[i3 + 2] = (byte) (((i5 >> 6) & 63) | 128);
                        bArr[i3 + 3] = (byte) ((i5 & 63) | 128);
                        i7 = i + 2;
                        i4 = i3 + 4;
                    }
                } else {
                    i4 = i3 + 1;
                    bArr[i3] = Command.COMMAND_GESTURE_DISABLED;
                }
                i = i7;
            }
            i3 = i4;
            i = i7;
        }
        return i3;
    }

    public static void f(int i, int i2, byte[] bArr) {
        byte b2;
        if (i < 0) {
            i = -i;
            b2 = Command.COMMAND_BLUETOOTH_NAME;
        } else {
            b2 = 0;
        }
        while (i >= 65536) {
            int i3 = i / 100;
            int i4 = i - (((i3 << 6) + (i3 << 5)) + (i3 << 2));
            bArr[i2 - 1] = c[i4];
            i2 -= 2;
            bArr[i2] = b[i4];
            i = i3;
        }
        while (true) {
            int i5 = (52429 * i) >>> 19;
            int i6 = i2 - 1;
            bArr[i6] = a[i - ((i5 << 3) + (i5 << 1))];
            if (i5 == 0) {
                break;
            }
            i = i5;
            i2 = i6;
        }
        if (b2 != 0) {
            bArr[i2 - 2] = b2;
        }
    }

    public static void g(int i, int i2, char[] cArr) {
        char c2;
        if (i < 0) {
            i = -i;
            c2 = '-';
        } else {
            c2 = 0;
        }
        while (i >= 65536) {
            int i3 = i / 100;
            int i4 = i - (((i3 << 6) + (i3 << 5)) + (i3 << 2));
            cArr[i2 - 1] = (char) c[i4];
            i2 -= 2;
            cArr[i2] = (char) b[i4];
            i = i3;
        }
        while (true) {
            int i5 = (52429 * i) >>> 19;
            int i6 = i2 - 1;
            cArr[i6] = (char) a[i - ((i5 << 3) + (i5 << 1))];
            if (i5 == 0) {
                break;
            }
            i = i5;
            i2 = i6;
        }
        if (c2 != 0) {
            cArr[i2 - 2] = c2;
        }
    }

    public static void h(long j, int i, char[] cArr) {
        char c2;
        if (j < 0) {
            j = -j;
            c2 = '-';
        } else {
            c2 = 0;
        }
        while (j > 2147483647L) {
            long j2 = j / 100;
            int i2 = (int) (j - (((j2 << 6) + (j2 << 5)) + (j2 << 2)));
            cArr[i - 1] = (char) c[i2];
            i -= 2;
            cArr[i] = (char) b[i2];
            j = j2;
        }
        int i3 = (int) j;
        while (i3 >= 65536) {
            int i4 = i3 / 100;
            int i5 = i3 - (((i4 << 6) + (i4 << 5)) + (i4 << 2));
            cArr[i - 1] = (char) c[i5];
            i -= 2;
            cArr[i] = (char) b[i5];
            i3 = i4;
        }
        while (true) {
            int i6 = (52429 * i3) >>> 19;
            int i7 = i - 1;
            cArr[i7] = (char) a[i3 - ((i6 << 3) + (i6 << 1))];
            if (i6 == 0) {
                break;
            }
            i3 = i6;
            i = i7;
        }
        if (c2 != 0) {
            cArr[i - 2] = c2;
        }
    }

    public static boolean i(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '+' || cCharAt == '-') {
                if (i != 0) {
                    return false;
                }
            } else if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
        }
        return true;
    }

    public static boolean j(byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            char c2 = (char) bArr[i];
            if (c2 == '+' || c2 == '-') {
                if (i != 0) {
                    return false;
                }
            } else if (c2 < '0' || c2 > '9') {
                return false;
            }
            i++;
        }
        return true;
    }

    public static boolean k(char[] cArr, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            char c2 = cArr[i];
            if (c2 == '+' || c2 == '-') {
                if (i != 0) {
                    return false;
                }
            } else if (c2 < '0' || c2 > '9') {
                return false;
            }
            i++;
        }
        return true;
    }

    public static int l(int i) {
        int i2 = 0;
        while (i > d[i2]) {
            i2++;
        }
        return i2 + 1;
    }

    public static int m(long j) {
        long j2 = 10;
        for (int i = 1; i < 19; i++) {
            if (j < j2) {
                return i;
            }
            j2 *= 10;
        }
        return 19;
    }

    public static int n(byte[] bArr, int i, long j, int i2) {
        if (j < 0) {
            bArr[i] = Command.COMMAND_BLUETOOTH_NAME;
            j = -j;
            i++;
        }
        if (i2 == 0) {
            return r(bArr, i, j);
        }
        int iM = m(j) - i2;
        if (iM == 0) {
            bArr[i] = Command.COMMAND_ANC_GAIN;
            bArr[i + 1] = Command.COMMAND_LED_MODE;
            i += 2;
        } else if (iM < 0) {
            bArr[i] = Command.COMMAND_ANC_GAIN;
            bArr[i + 1] = Command.COMMAND_LED_MODE;
            i += 2;
            int i3 = 0;
            while (i3 < (-iM)) {
                bArr[i] = Command.COMMAND_ANC_GAIN;
                i3++;
                i++;
            }
        }
        int iR = r(bArr, i, j);
        if (iM <= 0) {
            return iR;
        }
        int i4 = iR - i2;
        System.arraycopy(bArr, i4, bArr, i4 + 1, i2);
        bArr[i4] = Command.COMMAND_LED_MODE;
        return iR + 1;
    }

    public static int o(char[] cArr, int i, long j, int i2) {
        if (j < 0) {
            cArr[i] = '-';
            j = -j;
            i++;
        }
        if (i2 == 0) {
            return s(cArr, i, j);
        }
        int iM = m(j) - i2;
        if (iM == 0) {
            cArr[i] = '0';
            cArr[i + 1] = '.';
            i += 2;
        } else if (iM < 0) {
            cArr[i] = '0';
            cArr[i + 1] = '.';
            i += 2;
            int i3 = 0;
            while (i3 < (-iM)) {
                cArr[i] = '0';
                i3++;
                i++;
            }
        }
        int iS = s(cArr, i, j);
        if (iM <= 0) {
            return iS;
        }
        int i4 = iS - i2;
        System.arraycopy(cArr, i4, cArr, i4 + 1, i2);
        cArr[i4] = '.';
        return iS + 1;
    }

    public static int p(byte[] bArr, int i, int i2) {
        int i3;
        if (i2 < 0) {
            if (i2 == Integer.MIN_VALUE) {
                byte[] bArr2 = f;
                System.arraycopy(bArr2, 0, bArr, i, bArr2.length);
                return i + bArr2.length;
            }
            i2 = -i2;
            bArr[i] = Command.COMMAND_BLUETOOTH_NAME;
            i++;
        }
        if (i2 < 1000) {
            int i4 = e[i2];
            int i5 = i4 >> 24;
            if (i5 == 0) {
                bArr[i] = (byte) (i4 >> 16);
                bArr[i + 1] = (byte) (i4 >> 8);
                i += 2;
            } else if (i5 == 1) {
                bArr[i] = (byte) (i4 >> 8);
                i++;
            }
            bArr[i] = (byte) i4;
            return i + 1;
        }
        int i6 = i2 / 1000;
        int[] iArr = e;
        int i7 = iArr[i2 - (i6 * 1000)];
        if (i2 < 1000000) {
            int i8 = iArr[i6];
            int i9 = i8 >> 24;
            if (i9 == 0) {
                bArr[i] = (byte) (i8 >> 16);
                bArr[i + 1] = (byte) (i8 >> 8);
                i += 2;
            } else if (i9 == 1) {
                bArr[i] = (byte) (i8 >> 8);
                i++;
            }
            bArr[i] = (byte) i8;
            bArr[i + 1] = (byte) (i7 >> 16);
            bArr[i + 2] = (byte) (i7 >> 8);
            bArr[i + 3] = (byte) i7;
            return i + 4;
        }
        int i10 = i6 / 1000;
        int i11 = i10 / 1000;
        int i12 = iArr[i6 - (i10 * 1000)];
        if (i11 == 0) {
            int i13 = iArr[i10];
            int i14 = i13 >> 24;
            if (i14 == 0) {
                bArr[i] = (byte) (i13 >> 16);
                bArr[i + 1] = (byte) (i13 >> 8);
                i += 2;
            } else if (i14 == 1) {
                bArr[i] = (byte) (i13 >> 8);
                i++;
            }
            i3 = i + 1;
            bArr[i] = (byte) i13;
        } else {
            bArr[i] = (byte) (i11 + 48);
            int i15 = iArr[i10 - (i11 * 1000)];
            bArr[i + 1] = (byte) (i15 >> 16);
            bArr[i + 2] = (byte) (i15 >> 8);
            bArr[i + 3] = (byte) i15;
            i3 = i + 4;
        }
        bArr[i3] = (byte) (i12 >> 16);
        bArr[i3 + 1] = (byte) (i12 >> 8);
        bArr[i3 + 2] = (byte) i12;
        bArr[i3 + 3] = (byte) (i7 >> 16);
        bArr[i3 + 4] = (byte) (i7 >> 8);
        bArr[i3 + 5] = (byte) i7;
        return i3 + 6;
    }

    public static int q(char[] cArr, int i, int i2) {
        int i3;
        if (i2 < 0) {
            if (i2 == Integer.MIN_VALUE) {
                char[] cArr2 = g;
                System.arraycopy(cArr2, 0, cArr, i, cArr2.length);
                return i + cArr2.length;
            }
            i2 = -i2;
            cArr[i] = '-';
            i++;
        }
        if (i2 < 1000) {
            int i4 = e[i2];
            int i5 = i4 >> 24;
            if (i5 == 0) {
                cArr[i] = (char) ((byte) (i4 >> 16));
                cArr[i + 1] = (char) ((byte) (i4 >> 8));
                i += 2;
            } else if (i5 == 1) {
                cArr[i] = (char) ((byte) (i4 >> 8));
                i++;
            }
            cArr[i] = (char) ((byte) i4);
            return i + 1;
        }
        int i6 = i2 / 1000;
        int[] iArr = e;
        int i7 = iArr[i2 - (i6 * 1000)];
        if (i2 < 1000000) {
            int i8 = iArr[i6];
            int i9 = i8 >> 24;
            if (i9 == 0) {
                cArr[i] = (char) ((byte) (i8 >> 16));
                cArr[i + 1] = (char) ((byte) (i8 >> 8));
                i += 2;
            } else if (i9 == 1) {
                cArr[i] = (char) ((byte) (i8 >> 8));
                i++;
            }
            cArr[i] = (char) ((byte) i8);
            cArr[i + 1] = (char) ((byte) (i7 >> 16));
            cArr[i + 2] = (char) ((byte) (i7 >> 8));
            cArr[i + 3] = (char) ((byte) i7);
            return i + 4;
        }
        int i10 = i6 / 1000;
        int i11 = i10 / 1000;
        int i12 = iArr[i6 - (i10 * 1000)];
        if (i11 == 0) {
            int i13 = iArr[i10];
            int i14 = i13 >> 24;
            if (i14 == 0) {
                cArr[i] = (char) ((byte) (i13 >> 16));
                cArr[i + 1] = (char) ((byte) (i13 >> 8));
                i += 2;
            } else if (i14 == 1) {
                cArr[i] = (char) ((byte) (i13 >> 8));
                i++;
            }
            i3 = i + 1;
            cArr[i] = (char) ((byte) i13);
        } else {
            cArr[i] = (char) ((byte) (i11 + 48));
            int i15 = iArr[i10 - (i11 * 1000)];
            cArr[i + 1] = (char) ((byte) (i15 >> 16));
            cArr[i + 2] = (char) ((byte) (i15 >> 8));
            cArr[i + 3] = (char) ((byte) i15);
            i3 = i + 4;
        }
        cArr[i3] = (char) ((byte) (i12 >> 16));
        cArr[i3 + 1] = (char) ((byte) (i12 >> 8));
        cArr[i3 + 2] = (char) ((byte) i12);
        cArr[i3 + 3] = (char) ((byte) (i7 >> 16));
        cArr[i3 + 4] = (char) ((byte) (i7 >> 8));
        cArr[i3 + 5] = (char) ((byte) i7);
        return i3 + 6;
    }

    public static int r(byte[] bArr, int i, long j) {
        int i2;
        if (j < 0) {
            if (j == Long.MIN_VALUE) {
                byte[] bArr2 = h;
                System.arraycopy(bArr2, 0, bArr, i, bArr2.length);
                return i + bArr2.length;
            }
            j = -j;
            bArr[i] = Command.COMMAND_BLUETOOTH_NAME;
            i++;
        }
        if (j < 1000) {
            int i3 = e[(int) j];
            int i4 = i3 >> 24;
            if (i4 == 0) {
                bArr[i] = (byte) (i3 >> 16);
                bArr[i + 1] = (byte) (i3 >> 8);
                i += 2;
            } else if (i4 == 1) {
                bArr[i] = (byte) (i3 >> 8);
                i++;
            }
            int i5 = i + 1;
            bArr[i] = (byte) i3;
            return i5;
        }
        long j2 = j / 1000;
        int[] iArr = e;
        int i6 = iArr[(int) (j - (j2 * 1000))];
        if (j < 1000000) {
            int i7 = iArr[(int) j2];
            int i8 = i7 >> 24;
            if (i8 == 0) {
                bArr[i] = (byte) (i7 >> 16);
                bArr[i + 1] = (byte) (i7 >> 8);
                i += 2;
            } else if (i8 == 1) {
                bArr[i] = (byte) (i7 >> 8);
                i++;
            }
            bArr[i] = (byte) i7;
            bArr[i + 1] = (byte) (i6 >> 16);
            bArr[i + 2] = (byte) (i6 >> 8);
            bArr[i + 3] = (byte) i6;
            return i + 4;
        }
        long j3 = j2 / 1000;
        long j4 = j3 / 1000;
        int i9 = iArr[(int) (j2 - (j3 * 1000))];
        if (j4 == 0) {
            int i10 = iArr[(int) j3];
            int i11 = i10 >> 24;
            if (i11 == 0) {
                bArr[i] = (byte) (i10 >> 16);
                bArr[i + 1] = (byte) (i10 >> 8);
                i += 2;
            } else if (i11 == 1) {
                bArr[i] = (byte) (i10 >> 8);
                i++;
            }
            bArr[i] = (byte) i10;
            bArr[i + 1] = (byte) (i9 >> 16);
            bArr[i + 2] = (byte) (i9 >> 8);
            bArr[i + 3] = (byte) i9;
            bArr[i + 4] = (byte) (i6 >> 16);
            bArr[i + 5] = (byte) (i6 >> 8);
            bArr[i + 6] = (byte) i6;
            return i + 7;
        }
        int i12 = (int) (j4 / 1000);
        int i13 = iArr[(int) (j3 - (j4 * 1000))];
        if (i12 == 0) {
            int i14 = iArr[(int) j4];
            int i15 = i14 >> 24;
            if (i15 == 0) {
                bArr[i] = (byte) (i14 >> 16);
                bArr[i + 1] = (byte) (i14 >> 8);
                i += 2;
            } else if (i15 == 1) {
                bArr[i] = (byte) (i14 >> 8);
                i++;
            }
            bArr[i] = (byte) i14;
            bArr[i + 1] = (byte) (i13 >> 16);
            bArr[i + 2] = (byte) (i13 >> 8);
            bArr[i + 3] = (byte) i13;
            bArr[i + 4] = (byte) (i9 >> 16);
            bArr[i + 5] = (byte) (i9 >> 8);
            bArr[i + 6] = (byte) i9;
            bArr[i + 7] = (byte) (i6 >> 16);
            bArr[i + 8] = (byte) (i6 >> 8);
            bArr[i + 9] = (byte) i6;
            return i + 10;
        }
        int i16 = i12 / 1000;
        int i17 = iArr[(int) (j4 - ((long) (i12 * 1000)))];
        if (i16 == 0) {
            int i18 = iArr[i12];
            int i19 = i18 >> 24;
            if (i19 == 0) {
                bArr[i] = (byte) (i18 >> 16);
                bArr[i + 1] = (byte) (i18 >> 8);
                i += 2;
            } else if (i19 == 1) {
                bArr[i] = (byte) (i18 >> 8);
                i++;
            }
            bArr[i] = (byte) i18;
            bArr[i + 1] = (byte) (i17 >> 16);
            bArr[i + 2] = (byte) (i17 >> 8);
            bArr[i + 3] = (byte) i17;
            bArr[i + 4] = (byte) (i13 >> 16);
            bArr[i + 5] = (byte) (i13 >> 8);
            bArr[i + 6] = (byte) i13;
            bArr[i + 7] = (byte) (i9 >> 16);
            bArr[i + 8] = (byte) (i9 >> 8);
            bArr[i + 9] = (byte) i9;
            bArr[i + 10] = (byte) (i6 >> 16);
            bArr[i + 11] = (byte) (i6 >> 8);
            bArr[i + 12] = (byte) i6;
            return i + 13;
        }
        int i20 = i16 / 1000;
        int i21 = iArr[i12 - (i16 * 1000)];
        if (i20 == 0) {
            int i22 = iArr[i16];
            int i23 = i22 >> 24;
            if (i23 == 0) {
                bArr[i] = (byte) (i22 >> 16);
                bArr[i + 1] = (byte) (i22 >> 8);
                i += 2;
            } else if (i23 == 1) {
                bArr[i] = (byte) (i22 >> 8);
                i++;
            }
            i2 = i + 1;
            bArr[i] = (byte) i22;
        } else {
            bArr[i] = (byte) (i20 + 48);
            int i24 = iArr[i16 - (i20 * 1000)];
            bArr[i + 1] = (byte) (i24 >> 16);
            bArr[i + 2] = (byte) (i24 >> 8);
            bArr[i + 3] = (byte) i24;
            i2 = i + 4;
        }
        bArr[i2] = (byte) (i21 >> 16);
        bArr[i2 + 1] = (byte) (i21 >> 8);
        bArr[i2 + 2] = (byte) i21;
        bArr[i2 + 3] = (byte) (i17 >> 16);
        bArr[i2 + 4] = (byte) (i17 >> 8);
        bArr[i2 + 5] = (byte) i17;
        bArr[i2 + 6] = (byte) (i13 >> 16);
        bArr[i2 + 7] = (byte) (i13 >> 8);
        bArr[i2 + 8] = (byte) i13;
        bArr[i2 + 9] = (byte) (i9 >> 16);
        bArr[i2 + 10] = (byte) (i9 >> 8);
        bArr[i2 + 11] = (byte) i9;
        bArr[i2 + 12] = (byte) (i6 >> 16);
        bArr[i2 + 13] = (byte) (i6 >> 8);
        bArr[i2 + 14] = (byte) i6;
        return i2 + 15;
    }

    public static int s(char[] cArr, int i, long j) {
        int i2;
        if (j < 0) {
            if (j == Long.MIN_VALUE) {
                int i3 = 0;
                while (true) {
                    byte[] bArr = h;
                    if (i3 >= bArr.length) {
                        return i + bArr.length;
                    }
                    cArr[i + i3] = (char) bArr[i3];
                    i3++;
                }
            } else {
                j = -j;
                cArr[i] = '-';
                i++;
            }
        }
        if (j < 1000) {
            int i4 = e[(int) j];
            int i5 = i4 >> 24;
            if (i5 == 0) {
                cArr[i] = (char) ((byte) (i4 >> 16));
                cArr[i + 1] = (char) ((byte) (i4 >> 8));
                i += 2;
            } else if (i5 == 1) {
                cArr[i] = (char) ((byte) (i4 >> 8));
                i++;
            }
            int i6 = i + 1;
            cArr[i] = (char) ((byte) i4);
            return i6;
        }
        long j2 = j / 1000;
        int[] iArr = e;
        int i7 = iArr[(int) (j - (j2 * 1000))];
        if (j < 1000000) {
            int i8 = iArr[(int) j2];
            int i9 = i8 >> 24;
            if (i9 == 0) {
                cArr[i] = (char) ((byte) (i8 >> 16));
                cArr[i + 1] = (char) ((byte) (i8 >> 8));
                i += 2;
            } else if (i9 == 1) {
                cArr[i] = (char) ((byte) (i8 >> 8));
                i++;
            }
            cArr[i] = (char) ((byte) i8);
            cArr[i + 1] = (char) ((byte) (i7 >> 16));
            cArr[i + 2] = (char) ((byte) (i7 >> 8));
            cArr[i + 3] = (char) ((byte) i7);
            return i + 4;
        }
        long j3 = j2 / 1000;
        long j4 = j3 / 1000;
        int i10 = iArr[(int) (j2 - (j3 * 1000))];
        if (j4 == 0) {
            int i11 = iArr[(int) j3];
            int i12 = i11 >> 24;
            if (i12 == 0) {
                cArr[i] = (char) ((byte) (i11 >> 16));
                cArr[i + 1] = (char) ((byte) (i11 >> 8));
                i += 2;
            } else if (i12 == 1) {
                cArr[i] = (char) ((byte) (i11 >> 8));
                i++;
            }
            cArr[i] = (char) ((byte) i11);
            cArr[i + 1] = (char) ((byte) (i10 >> 16));
            cArr[i + 2] = (char) ((byte) (i10 >> 8));
            cArr[i + 3] = (char) ((byte) i10);
            cArr[i + 4] = (char) ((byte) (i7 >> 16));
            cArr[i + 5] = (char) ((byte) (i7 >> 8));
            cArr[i + 6] = (char) ((byte) i7);
            return i + 7;
        }
        int i13 = (int) (j4 / 1000);
        int i14 = iArr[(int) (j3 - (j4 * 1000))];
        if (i13 == 0) {
            int i15 = iArr[(int) j4];
            int i16 = i15 >> 24;
            if (i16 == 0) {
                cArr[i] = (char) ((byte) (i15 >> 16));
                cArr[i + 1] = (char) ((byte) (i15 >> 8));
                i += 2;
            } else if (i16 == 1) {
                cArr[i] = (char) ((byte) (i15 >> 8));
                i++;
            }
            cArr[i] = (char) ((byte) i15);
            cArr[i + 1] = (char) ((byte) (i14 >> 16));
            cArr[i + 2] = (char) ((byte) (i14 >> 8));
            cArr[i + 3] = (char) ((byte) i14);
            cArr[i + 4] = (char) ((byte) (i10 >> 16));
            cArr[i + 5] = (char) ((byte) (i10 >> 8));
            cArr[i + 6] = (char) ((byte) i10);
            cArr[i + 7] = (char) ((byte) (i7 >> 16));
            cArr[i + 8] = (char) ((byte) (i7 >> 8));
            cArr[i + 9] = (char) ((byte) i7);
            return i + 10;
        }
        int i17 = i13 / 1000;
        int i18 = iArr[(int) (j4 - ((long) (i13 * 1000)))];
        if (i17 == 0) {
            int i19 = iArr[i13];
            int i20 = i19 >> 24;
            if (i20 == 0) {
                cArr[i] = (char) ((byte) (i19 >> 16));
                cArr[i + 1] = (char) ((byte) (i19 >> 8));
                i += 2;
            } else if (i20 == 1) {
                cArr[i] = (char) ((byte) (i19 >> 8));
                i++;
            }
            cArr[i] = (char) ((byte) i19);
            cArr[i + 1] = (char) ((byte) (i18 >> 16));
            cArr[i + 2] = (char) ((byte) (i18 >> 8));
            cArr[i + 3] = (char) ((byte) i18);
            cArr[i + 4] = (char) ((byte) (i14 >> 16));
            cArr[i + 5] = (char) ((byte) (i14 >> 8));
            cArr[i + 6] = (char) ((byte) i14);
            cArr[i + 7] = (char) ((byte) (i10 >> 16));
            cArr[i + 8] = (char) ((byte) (i10 >> 8));
            cArr[i + 9] = (char) ((byte) i10);
            cArr[i + 10] = (char) ((byte) (i7 >> 16));
            cArr[i + 11] = (char) ((byte) (i7 >> 8));
            cArr[i + 12] = (char) ((byte) i7);
            return i + 13;
        }
        int i21 = i17 / 1000;
        int i22 = iArr[i13 - (i17 * 1000)];
        if (i21 == 0) {
            int i23 = iArr[i17];
            int i24 = i23 >> 24;
            if (i24 == 0) {
                cArr[i] = (char) ((byte) (i23 >> 16));
                cArr[i + 1] = (char) ((byte) (i23 >> 8));
                i += 2;
            } else if (i24 == 1) {
                cArr[i] = (char) ((byte) (i23 >> 8));
                i++;
            }
            i2 = i + 1;
            cArr[i] = (char) ((byte) i23);
        } else {
            cArr[i] = (char) ((byte) (i21 + 48));
            int i25 = iArr[i17 - (i21 * 1000)];
            cArr[i + 1] = (char) ((byte) (i25 >> 16));
            cArr[i + 2] = (char) ((byte) (i25 >> 8));
            cArr[i + 3] = (char) ((byte) i25);
            i2 = i + 4;
        }
        cArr[i2] = (char) ((byte) (i22 >> 16));
        cArr[i2 + 1] = (char) ((byte) (i22 >> 8));
        cArr[i2 + 2] = (char) ((byte) i22);
        cArr[i2 + 3] = (char) ((byte) (i18 >> 16));
        cArr[i2 + 4] = (char) ((byte) (i18 >> 8));
        cArr[i2 + 5] = (char) ((byte) i18);
        cArr[i2 + 6] = (char) ((byte) (i14 >> 16));
        cArr[i2 + 7] = (char) ((byte) (i14 >> 8));
        cArr[i2 + 8] = (char) ((byte) i14);
        cArr[i2 + 9] = (char) ((byte) (i10 >> 16));
        cArr[i2 + 10] = (char) ((byte) (i10 >> 8));
        cArr[i2 + 11] = (char) ((byte) i10);
        cArr[i2 + 12] = (char) ((byte) (i7 >> 16));
        cArr[i2 + 13] = (char) ((byte) (i7 >> 8));
        cArr[i2 + 14] = (char) ((byte) i7);
        return i2 + 15;
    }

    public static int t(byte[] bArr, int i, int i2, int i3, int i4) {
        int iP;
        int i5;
        byte b2;
        if (i2 < 1000 || i2 >= 10000) {
            if (i2 > 9999) {
                bArr[i] = Command.COMMAND_AUTO_ANSWER;
                i++;
            }
            iP = p(bArr, i, i2);
        } else {
            if (i2 >= 3000) {
                int i6 = i2 / 1000;
                i5 = i2 - (i6 * 1000);
                b2 = (byte) (i6 + 48);
            } else if (i2 < 2000) {
                i5 = i2 - 1000;
                b2 = Command.COMMAND_TRANSPARENCY_GAIN;
            } else {
                i5 = i2 - 2000;
                b2 = 50;
            }
            bArr[i] = b2;
            int i7 = e[i5];
            bArr[i + 1] = (byte) (i7 >> 16);
            bArr[i + 2] = (byte) (i7 >> 8);
            bArr[i + 3] = (byte) i7;
            iP = i + 4;
        }
        bArr[iP] = Command.COMMAND_BLUETOOTH_NAME;
        int[] iArr = e;
        int i8 = iArr[i3];
        bArr[iP + 1] = (byte) (i8 >> 8);
        bArr[iP + 2] = (byte) i8;
        bArr[iP + 3] = Command.COMMAND_BLUETOOTH_NAME;
        int i9 = iArr[i4];
        bArr[iP + 4] = (byte) (i9 >> 8);
        bArr[iP + 5] = (byte) i9;
        return iP + 6;
    }

    public static int u(char[] cArr, int i, int i2, int i3, int i4) {
        int iQ;
        int i5;
        char c2;
        if (i2 < 1000 || i2 >= 10000) {
            if (i2 > 9999) {
                cArr[i] = '+';
                i++;
            }
            iQ = q(cArr, i, i2);
        } else {
            if (i2 >= 3000) {
                int i6 = i2 / 1000;
                i5 = i2 - (i6 * 1000);
                c2 = (char) ((byte) (i6 + 48));
            } else if (i2 < 2000) {
                i5 = i2 - 1000;
                c2 = '1';
            } else {
                i5 = i2 - 2000;
                c2 = '2';
            }
            cArr[i] = c2;
            int i7 = e[i5];
            cArr[i + 1] = (char) ((byte) (i7 >> 16));
            cArr[i + 2] = (char) ((byte) (i7 >> 8));
            cArr[i + 3] = (char) ((byte) i7);
            iQ = i + 4;
        }
        cArr[iQ] = '-';
        int[] iArr = e;
        int i8 = iArr[i3];
        cArr[iQ + 1] = (char) ((byte) (i8 >> 8));
        cArr[iQ + 2] = (char) ((byte) i8);
        cArr[iQ + 3] = '-';
        int i9 = iArr[i4];
        cArr[iQ + 4] = (char) ((byte) (i9 >> 8));
        cArr[iQ + 5] = (char) ((byte) i9);
        return iQ + 6;
    }

    public static int v(byte[] bArr, int i, LocalTime localTime) {
        int i2;
        int[] iArr = e;
        int i3 = iArr[localTime.getHour()];
        bArr[i] = (byte) (i3 >> 8);
        bArr[i + 1] = (byte) i3;
        bArr[i + 2] = 58;
        int i4 = iArr[localTime.getMinute()];
        bArr[i + 3] = (byte) (i4 >> 8);
        bArr[i + 4] = (byte) i4;
        bArr[i + 5] = 58;
        int i5 = iArr[localTime.getSecond()];
        bArr[i + 6] = (byte) (i5 >> 8);
        bArr[i + 7] = (byte) i5;
        int i6 = i + 8;
        int nano = localTime.getNano();
        if (nano == 0) {
            return i6;
        }
        int i7 = nano / 1000;
        int i8 = i7 / 1000;
        int i9 = nano - (i7 * 1000);
        bArr[i6] = Command.COMMAND_LED_MODE;
        int i10 = iArr[i8];
        bArr[i + 9] = (byte) (i10 >> 16);
        bArr[i + 10] = (byte) (i10 >> 8);
        bArr[i + 11] = (byte) i10;
        int i11 = i + 12;
        if (i9 == 0) {
            int i12 = i7 - (i8 * 1000);
            if (i12 == 0) {
                return i11;
            }
            i2 = iArr[i12];
        } else {
            i2 = iArr[i7 - (i8 * 1000)];
        }
        bArr[i11] = (byte) (i2 >> 16);
        bArr[i + 13] = (byte) (i2 >> 8);
        bArr[i + 14] = (byte) i2;
        int i13 = i + 15;
        if (i9 == 0) {
            return i13;
        }
        int i14 = iArr[i9];
        bArr[i13] = (byte) (i14 >> 16);
        bArr[i + 16] = (byte) (i14 >> 8);
        bArr[i + 17] = (byte) i14;
        return i + 18;
    }

    public static int w(char[] cArr, int i, LocalTime localTime) {
        int i2;
        int[] iArr = e;
        int i3 = iArr[localTime.getHour()];
        cArr[i] = (char) ((byte) (i3 >> 8));
        cArr[i + 1] = (char) ((byte) i3);
        cArr[i + 2] = ':';
        int i4 = iArr[localTime.getMinute()];
        cArr[i + 3] = (char) ((byte) (i4 >> 8));
        cArr[i + 4] = (char) ((byte) i4);
        cArr[i + 5] = ':';
        int i5 = iArr[localTime.getSecond()];
        cArr[i + 6] = (char) ((byte) (i5 >> 8));
        cArr[i + 7] = (char) ((byte) i5);
        int i6 = i + 8;
        int nano = localTime.getNano();
        if (nano == 0) {
            return i6;
        }
        int i7 = nano / 1000;
        int i8 = i7 / 1000;
        int i9 = nano - (i7 * 1000);
        cArr[i6] = '.';
        int i10 = iArr[i8];
        cArr[i + 9] = (char) ((byte) (i10 >> 16));
        cArr[i + 10] = (char) ((byte) (i10 >> 8));
        cArr[i + 11] = (char) ((byte) i10);
        int i11 = i + 12;
        if (i9 == 0) {
            int i12 = i7 - (i8 * 1000);
            if (i12 == 0) {
                return i11;
            }
            i2 = iArr[i12];
        } else {
            i2 = iArr[i7 - (i8 * 1000)];
        }
        cArr[i11] = (char) ((byte) (i2 >> 16));
        cArr[i + 13] = (char) ((byte) (i2 >> 8));
        cArr[i + 14] = (char) ((byte) i2);
        int i13 = i + 15;
        if (i9 == 0) {
            return i13;
        }
        int i14 = iArr[i9];
        cArr[i13] = (char) ((byte) (i14 >> 16));
        cArr[i + 16] = (char) ((byte) (i14 >> 8));
        cArr[i + 17] = (char) ((byte) i14);
        return i + 18;
    }
}
