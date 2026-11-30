package com.amap.api.col.s;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dc {
    private static int a = 4;

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 0) {
            return bArr;
        }
        int length = bArr.length;
        int i = a;
        int i2 = i - (length % i);
        int i3 = ((length / i) + 1) * i;
        byte[] bArr3 = new byte[i3];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        while (length < i3) {
            bArr3[length] = (byte) i2;
            length++;
        }
        int[] iArrA = a(bArr3);
        int[] iArrA2 = a(bArr2);
        int length2 = iArrA.length;
        int i4 = length2 - 1;
        if (i4 > 0) {
            if (iArrA2.length < 4) {
                int[] iArr = new int[4];
                System.arraycopy(iArrA2, 0, iArr, 0, iArrA2.length);
                iArrA2 = iArr;
            }
            int i5 = iArrA[i4];
            int i6 = (52 / length2) + 6;
            int i7 = 0;
            while (true) {
                int i8 = i6 - 1;
                if (i6 <= 0) {
                    break;
                }
                i7 -= 1640531527;
                int i9 = (i7 >>> 2) & 3;
                int i10 = 0;
                while (i10 < i4) {
                    int i11 = i10 + 1;
                    int i12 = iArrA[i11];
                    i5 = ((((i5 >>> 5) ^ (i12 << 2)) + ((i12 >>> 3) ^ (i5 << 4))) ^ ((i12 ^ i7) + (i5 ^ iArrA2[(i10 & 3) ^ i9]))) + iArrA[i10];
                    iArrA[i10] = i5;
                    i10 = i11;
                }
                int i13 = iArrA[0];
                i5 = ((((i5 >>> 5) ^ (i13 << 2)) + ((i13 >>> 3) ^ (i5 << 4))) ^ ((i13 ^ i7) + (i5 ^ iArrA2[i9 ^ (i10 & 3)]))) + iArrA[i4];
                iArrA[i4] = i5;
                i6 = i8;
            }
        }
        int length3 = iArrA.length << 2;
        byte[] bArr4 = new byte[length3];
        for (int i14 = 0; i14 < length3; i14++) {
            bArr4[i14] = (byte) ((iArrA[i14 >>> 2] >>> ((i14 & 3) << 3)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        }
        return bArr4;
    }

    private static int[] a(byte[] bArr) {
        int[] iArr = new int[bArr.length >>> 2];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = i >>> 2;
            iArr[i2] = iArr[i2] | ((bArr[i] & Command.INFO_MAX_PACKET_SIZE) << ((i & 3) << 3));
        }
        return iArr;
    }
}
