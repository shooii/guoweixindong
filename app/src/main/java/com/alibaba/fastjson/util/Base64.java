package com.alibaba.fastjson.util;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Base64 {
    public static final char[] CA;
    public static final int[] IA;

    static {
        char[] cArr = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        CA = cArr;
        int[] iArr = new int[256];
        IA = iArr;
        Arrays.fill(iArr, -1);
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            IA[CA[i]] = i;
        }
        IA[61] = 0;
    }

    public static byte[] decodeFast(String str) {
        int i;
        int i2;
        int length = str.length();
        int i3 = 0;
        if (length == 0) {
            return new byte[0];
        }
        int i4 = length - 1;
        int i5 = 0;
        while (i5 < i4 && IA[str.charAt(i5) & 255] < 0) {
            i5++;
        }
        while (i4 > 0 && IA[str.charAt(i4) & 255] < 0) {
            i4--;
        }
        if (str.charAt(i4) == '=') {
            i = str.charAt(i4 + (-1)) == '=' ? 2 : 1;
        } else {
            i = 0;
        }
        int i6 = (i4 - i5) + 1;
        if (length > 76) {
            i2 = (str.charAt(76) == '\r' ? i6 / 78 : 0) << 1;
        } else {
            i2 = 0;
        }
        int i7 = (((i6 - i2) * 6) >> 3) - i;
        byte[] bArr = new byte[i7];
        int i8 = (i7 / 3) * 3;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i8) {
            int[] iArr = IA;
            int i11 = iArr[str.charAt(i5 + 3)] | (iArr[str.charAt(i5)] << 18) | (iArr[str.charAt(i5 + 1)] << 12) | (iArr[str.charAt(i5 + 2)] << 6);
            int i12 = i5 + 4;
            bArr[i9] = (byte) (i11 >> 16);
            bArr[i9 + 1] = (byte) (i11 >> 8);
            bArr[i9 + 2] = (byte) i11;
            i9 += 3;
            if (i2 <= 0 || (i10 = i10 + 1) != 19) {
                i5 = i12;
            } else {
                i5 += 6;
                i10 = 0;
            }
        }
        if (i9 < i7) {
            int i13 = 0;
            while (i5 <= i4 - i) {
                i3 |= IA[str.charAt(i5)] << (18 - (i13 * 6));
                i13++;
                i5++;
            }
            int i14 = 16;
            while (i9 < i7) {
                bArr[i9] = (byte) (i3 >> i14);
                i14 -= 8;
                i9++;
            }
        }
        return bArr;
    }

    public static byte[] decodeFast(String str, int i, int i2) {
        int i3;
        int i4;
        int i5 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i6 = (i + i2) - 1;
        while (i < i6 && IA[str.charAt(i)] < 0) {
            i++;
        }
        while (i6 > 0 && IA[str.charAt(i6)] < 0) {
            i6--;
        }
        if (str.charAt(i6) == '=') {
            i3 = str.charAt(i6 + (-1)) == '=' ? 2 : 1;
        } else {
            i3 = 0;
        }
        int i7 = (i6 - i) + 1;
        if (i2 > 76) {
            i4 = (str.charAt(76) == '\r' ? i7 / 78 : 0) << 1;
        } else {
            i4 = 0;
        }
        int i8 = (((i7 - i4) * 6) >> 3) - i3;
        byte[] bArr = new byte[i8];
        int i9 = (i8 / 3) * 3;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int[] iArr = IA;
            int i12 = iArr[str.charAt(i + 3)] | (iArr[str.charAt(i)] << 18) | (iArr[str.charAt(i + 1)] << 12) | (iArr[str.charAt(i + 2)] << 6);
            int i13 = i + 4;
            bArr[i10] = (byte) (i12 >> 16);
            bArr[i10 + 1] = (byte) (i12 >> 8);
            bArr[i10 + 2] = (byte) i12;
            i10 += 3;
            if (i4 <= 0 || (i11 = i11 + 1) != 19) {
                i = i13;
            } else {
                i += 6;
                i11 = 0;
            }
        }
        if (i10 < i8) {
            int i14 = 0;
            while (i <= i6 - i3) {
                i5 |= IA[str.charAt(i)] << (18 - (i14 * 6));
                i14++;
                i++;
            }
            int i15 = 16;
            while (i10 < i8) {
                bArr[i10] = (byte) (i5 >> i15);
                i15 -= 8;
                i10++;
            }
        }
        return bArr;
    }

    public static byte[] decodeFast(char[] cArr, int i, int i2) {
        int i3;
        int i4;
        int i5 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i6 = (i + i2) - 1;
        while (i < i6 && IA[cArr[i]] < 0) {
            i++;
        }
        while (i6 > 0 && IA[cArr[i6]] < 0) {
            i6--;
        }
        if (cArr[i6] == '=') {
            i3 = cArr[i6 + (-1)] == '=' ? 2 : 1;
        } else {
            i3 = 0;
        }
        int i7 = (i6 - i) + 1;
        if (i2 > 76) {
            i4 = (cArr[76] == '\r' ? i7 / 78 : 0) << 1;
        } else {
            i4 = 0;
        }
        int i8 = (((i7 - i4) * 6) >> 3) - i3;
        byte[] bArr = new byte[i8];
        int i9 = (i8 / 3) * 3;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int[] iArr = IA;
            int i12 = iArr[cArr[i + 3]] | (iArr[cArr[i]] << 18) | (iArr[cArr[i + 1]] << 12) | (iArr[cArr[i + 2]] << 6);
            int i13 = i + 4;
            bArr[i10] = (byte) (i12 >> 16);
            bArr[i10 + 1] = (byte) (i12 >> 8);
            bArr[i10 + 2] = (byte) i12;
            i10 += 3;
            if (i4 <= 0 || (i11 = i11 + 1) != 19) {
                i = i13;
            } else {
                i += 6;
                i11 = 0;
            }
        }
        if (i10 < i8) {
            int i14 = 0;
            while (i <= i6 - i3) {
                i5 |= IA[cArr[i]] << (18 - (i14 * 6));
                i14++;
                i++;
            }
            int i15 = 16;
            while (i10 < i8) {
                bArr[i10] = (byte) (i5 >> i15);
                i15 -= 8;
                i10++;
            }
        }
        return bArr;
    }
}
