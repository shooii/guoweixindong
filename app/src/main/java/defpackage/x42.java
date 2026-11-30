package defpackage;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class x42 extends ey1 {
    public mq e;

    public x42(wp2 wp2Var) {
        super(wp2Var);
    }

    public static int[][] i(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = 8;
        int i6 = i4 - 8;
        int i7 = i3 - 8;
        char c = 2;
        boolean z = true;
        int i8 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i2, i);
        int i9 = 0;
        while (i9 < i2) {
            int i10 = i9 << 3;
            if (i10 > i6) {
                i10 = i6;
            }
            int i11 = i8;
            while (i11 < i) {
                int i12 = i11 << 3;
                if (i12 > i7) {
                    i12 = i7;
                }
                int i13 = (i10 * i3) + i12;
                char c2 = c;
                boolean z2 = z;
                int i14 = i8;
                int i15 = i14;
                int i16 = i15;
                int i17 = 255;
                while (i14 < i5) {
                    int i18 = i8;
                    int i19 = i16;
                    while (i18 < i5) {
                        int i20 = bArr[i13 + i18] & 255;
                        i15 += i20;
                        if (i20 < i17) {
                            i17 = i20;
                        }
                        if (i20 > i19) {
                            i19 = i20;
                        }
                        i18++;
                        i5 = 8;
                    }
                    if (i19 - i17 > 24) {
                        while (true) {
                            i14++;
                            i13 += i3;
                            if (i14 < 8) {
                                int i21 = 0;
                                for (int i22 = 8; i21 < i22; i22 = 8) {
                                    i15 += bArr[i13 + i21] & 255;
                                    i21++;
                                }
                            }
                        }
                    }
                    i14++;
                    i13 += i3;
                    i16 = i19;
                    i5 = 8;
                    i8 = 0;
                }
                int i23 = i15 >> 6;
                if (i16 - i17 <= 24) {
                    i23 = i17 / 2;
                    if (i9 > 0 && i11 > 0) {
                        int[] iArr2 = iArr[i9 - 1];
                        int i24 = i11 - 1;
                        int i25 = ((iArr2[i11] + (iArr[i9][i24] * 2)) + iArr2[i24]) / 4;
                        if (i17 < i25) {
                            i23 = i25;
                        }
                    }
                }
                iArr[i9][i11] = i23;
                i11++;
                c = c2;
                z = z2;
                i5 = 8;
                i8 = 0;
            }
            i9++;
            i5 = 8;
            i8 = 0;
        }
        return iArr;
    }

    public static void j(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, mq mqVar) {
        int i5 = i4 - 8;
        int i6 = i3 - 8;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 << 3;
            int i9 = i8 > i5 ? i5 : i8;
            int iK = k(i7, i2 - 3);
            for (int i10 = 0; i10 < i; i10++) {
                int i11 = i10 << 3;
                int i12 = i11 > i6 ? i6 : i11;
                int iK2 = k(i10, i - 3);
                int i13 = 0;
                for (int i14 = -2; i14 <= 2; i14++) {
                    int[] iArr2 = iArr[iK + i14];
                    i13 += iArr2[iK2 - 2] + iArr2[iK2 - 1] + iArr2[iK2] + iArr2[iK2 + 1] + iArr2[2 + iK2];
                }
                l(bArr, i12, i9, i13 / 25, i3, mqVar);
            }
        }
    }

    public static int k(int i, int i2) {
        if (i < 2) {
            return 2;
        }
        return Math.min(i, i2);
    }

    public static void l(byte[] bArr, int i, int i2, int i3, int i4, mq mqVar) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    mqVar.l(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    @Override // defpackage.gq
    public gq a(wp2 wp2Var) {
        return new x42(wp2Var);
    }

    @Override // defpackage.ey1, defpackage.gq
    public mq b() {
        mq mqVar = this.e;
        if (mqVar != null) {
            return mqVar;
        }
        wp2 wp2VarE = e();
        int iD = wp2VarE.d();
        int iA = wp2VarE.a();
        if (iD < 40 || iA < 40) {
            mq mqVarB = super.b();
            this.e = mqVarB;
            return mqVarB;
        }
        byte[] bArrB = wp2VarE.b();
        int i = iD >> 3;
        if ((iD & 7) != 0) {
            i++;
        }
        int i2 = i;
        int i3 = iA >> 3;
        if ((iA & 7) != 0) {
            i3++;
        }
        int i4 = i3;
        int[][] iArrI = i(bArrB, i2, i4, iD, iA);
        mq mqVar2 = new mq(iD, iA);
        j(bArrB, i2, i4, iD, iA, iArrI, mqVar2);
        this.e = mqVar2;
        return mqVar2;
    }
}
