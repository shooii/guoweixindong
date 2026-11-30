package defpackage;

import com.umeng.analytics.pro.ek;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bp0 {
    public final k44 a = new k44(dx1.o);

    public final void a(byte[] bArr, int i, int i2, int i3, int i4) throws na0 {
        int i5 = i2 + i3;
        int i6 = i4 == 0 ? 1 : 2;
        int[] iArr = new int[i5 / i6];
        for (int i7 = 0; i7 < i5; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i6] = bArr[i7 + i] & 255;
            }
        }
        try {
            this.a.a(iArr, i3 / i6);
            for (int i8 = 0; i8 < i2; i8++) {
                if (i4 == 0 || i8 % 2 == i4 - 1) {
                    bArr[i8 + i] = (byte) iArr[i8 / i6];
                }
            }
        } catch (l44 unused) {
            throw na0.getChecksumInstance();
        }
    }

    public kp0 b(mq mqVar, Map map) throws na0, as1 {
        byte[] bArr;
        byte[] bArrA = new nq(mqVar).a();
        a(bArrA, 0, 10, 10, 0);
        int i = bArrA[0] & ek.m;
        if (i == 2 || i == 3 || i == 4) {
            a(bArrA, 20, 84, 40, 1);
            a(bArrA, 20, 84, 40, 2);
            bArr = new byte[94];
        } else {
            if (i != 5) {
                throw as1.getFormatInstance();
            }
            a(bArrA, 20, 68, 56, 1);
            a(bArrA, 20, 68, 56, 2);
            bArr = new byte[78];
        }
        System.arraycopy(bArrA, 0, bArr, 0, 10);
        System.arraycopy(bArrA, 20, bArr, 10, bArr.length - 10);
        return so0.a(bArr, i);
    }
}
