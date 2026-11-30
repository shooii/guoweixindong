package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class va0 {
    public final byte[] a;
    public final int[] b;
    public final String[] c;
    public final int d;
    public final int e;

    public va0(InputStream inputStream) throws IOException {
        int i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[DataUtil.SIZE_1K];
        while (true) {
            int i2 = inputStream.read(bArr);
            i = 0;
            if (i2 == -1) {
                break;
            } else if (i2 > 0) {
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        }
        inputStream.close();
        this.a = byteArrayOutputStream.toByteArray();
        int[] iArr = new int[f(8)];
        this.b = iArr;
        int length = iArr.length;
        this.c = new String[length];
        int i3 = 10;
        int i4 = 1;
        while (i4 < length) {
            int i5 = i3 + 1;
            this.b[i4] = i5;
            byte b = this.a[i3];
            int iF = 3;
            if (b == 1) {
                iF = 3 + f(i5);
                if (iF > i) {
                    i = iF;
                }
            } else if (b != 15) {
                iF = 5;
                if (b != 18 && b != 3 && b != 4) {
                    if (b != 5 && b != 6) {
                        switch (b) {
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                                break;
                            default:
                                continue;
                        }
                    } else {
                        i4++;
                        iF = 9;
                    }
                }
            } else {
                iF = 4;
            }
            i3 += iF;
            i4++;
        }
        this.d = i;
        this.e = i3;
    }

    public void a(x45 x45Var) {
        char[] cArr = new char[this.d];
        int i = this.e;
        int iF = f(i + 6);
        int i2 = i + 8;
        for (int i3 = 0; i3 < iF; i3++) {
            i2 += 2;
        }
        int iB = i2 + 2;
        int iB2 = iB;
        for (int iF2 = f(i2); iF2 > 0; iF2--) {
            iB2 += 8;
            for (int iF3 = f(iB2 + 6); iF3 > 0; iF3--) {
                iB2 += b(iB2 + 2) + 6;
            }
        }
        int iB3 = iB2 + 2;
        for (int iF4 = f(iB2); iF4 > 0; iF4--) {
            iB3 += 8;
            for (int iF5 = f(iB3 + 6); iF5 > 0; iF5--) {
                iB3 += b(iB3 + 2) + 6;
            }
        }
        int iB4 = iB3 + 2;
        for (int iF6 = f(iB3); iF6 > 0; iF6--) {
            iB4 += b(iB4 + 2) + 6;
        }
        for (int iF7 = f(i2); iF7 > 0; iF7--) {
            iB += 8;
            for (int iF8 = f(iB + 6); iF8 > 0; iF8--) {
                iB += b(iB + 2) + 6;
            }
        }
        int iC = iB + 2;
        for (int iF9 = f(iB); iF9 > 0; iF9--) {
            iC = c(x45Var, cArr, iC);
        }
    }

    public final int b(int i) {
        byte[] bArr = this.a;
        return (bArr[i + 3] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[i] & Command.INFO_MAX_PACKET_SIZE) << 24) | ((bArr[i + 1] & Command.INFO_MAX_PACKET_SIZE) << 16) | ((bArr[i + 2] & Command.INFO_MAX_PACKET_SIZE) << 8);
    }

    public final int c(x45 x45Var, char[] cArr, int i) {
        int iF = f(i);
        String strE = e(i + 2, cArr);
        String strE2 = e(i + 4, cArr);
        int i2 = i + 8;
        int i3 = 0;
        int i4 = 0;
        for (int iF2 = f(i + 6); iF2 > 0; iF2--) {
            String strE3 = e(i2, cArr);
            int iB = b(i2 + 2);
            int i5 = i2 + 6;
            if ("Code".equals(strE3)) {
                i4 = i5;
            }
            i2 = i5 + iB;
        }
        sy2 sy2VarC = x45Var.c(iF, strE, strE2);
        if (sy2VarC != null && i4 != 0) {
            int iB2 = i4 + 8 + b(i4 + 4);
            int i6 = iB2 + 2;
            for (int iF3 = f(iB2); iF3 > 0; iF3--) {
                i6 += 8;
            }
            int iB3 = i6 + 2;
            int i7 = 0;
            for (int iF4 = f(i6); iF4 > 0; iF4--) {
                String strE4 = e(iB3, cArr);
                if ("LocalVariableTable".equals(strE4)) {
                    i3 = iB3 + 6;
                } else if ("LocalVariableTypeTable".equals(strE4)) {
                    i7 = iB3 + 6;
                }
                iB3 += b(iB3 + 2) + 6;
            }
            if (i3 != 0) {
                if (i7 != 0) {
                    int iF5 = f(i7) * 3;
                    int i8 = i7 + 2;
                    int[] iArr = new int[iF5];
                    while (iF5 > 0) {
                        iArr[iF5 - 1] = i8 + 6;
                        iArr[iF5 - 2] = f(i8 + 8);
                        iF5 -= 3;
                        iArr[iF5] = f(i8);
                        i8 += 10;
                    }
                }
                int i9 = i3 + 2;
                for (int iF6 = f(i3); iF6 > 0; iF6--) {
                    sy2VarC.b(e(i9 + 4, cArr), f(i9 + 8));
                    i9 += 10;
                }
            }
        }
        return i2;
    }

    public final String d(int i, int i2, char[] cArr) {
        int i3;
        int i4 = i2 + i;
        byte[] bArr = this.a;
        int i5 = 0;
        char c = 0;
        char c2 = 0;
        while (i < i4) {
            int i6 = i + 1;
            byte b = bArr[i];
            if (c == 0) {
                int i7 = b & Command.INFO_MAX_PACKET_SIZE;
                if (i7 < 128) {
                    cArr[i5] = (char) i7;
                    i5++;
                } else if (i7 >= 224 || i7 <= 191) {
                    c2 = (char) (b & 15);
                    c = 2;
                } else {
                    i3 = b & Command.INFO_BASS_ENGINE_VALUE;
                    c2 = (char) i3;
                    c = 1;
                }
            } else if (c == 1) {
                cArr[i5] = (char) ((b & Command.COMMAND_GESTURE_DISABLED) | (c2 << 6));
                i5++;
                c = 0;
            } else if (c == 2) {
                i3 = (b & Command.COMMAND_GESTURE_DISABLED) | (c2 << 6);
                c2 = (char) i3;
                c = 1;
            }
            i = i6;
        }
        return new String(cArr, 0, i5);
    }

    public final String e(int i, char[] cArr) {
        int iF = f(i);
        String[] strArr = this.c;
        String str = strArr[iF];
        if (str != null) {
            return str;
        }
        int i2 = this.b[iF];
        String strD = d(i2 + 2, f(i2), cArr);
        strArr[iF] = strD;
        return strD;
    }

    public final int f(int i) {
        byte[] bArr = this.a;
        return (bArr[i + 1] & Command.INFO_MAX_PACKET_SIZE) | ((bArr[i] & Command.INFO_MAX_PACKET_SIZE) << 8);
    }
}
