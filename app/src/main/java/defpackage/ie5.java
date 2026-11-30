package defpackage;

import android.util.Base64;
import com.bluetrum.utils.BluetoothUtils;
import com.google.common.collect.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ie5 {
    public static int[] a(int i) {
        if (i == 3) {
            return new int[]{0, 2, 1};
        }
        if (i == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    public static int b(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static long c(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    public static wx2 d(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String[] strArrI1 = f85.i1(str, "=");
            if (strArrI1.length != 2) {
                nn2.h("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrI1[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(it3.d(new op3(Base64.decode(strArrI1[1], 0))));
                } catch (RuntimeException e) {
                    nn2.i("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new fe5(strArrI1[0], strArrI1[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new wx2(arrayList);
    }

    public static p e(byte[] bArr) {
        op3 op3Var = new op3(bArr);
        op3Var.g0(1);
        int i = 0;
        while (op3Var.a() > 0 && op3Var.q() == 255) {
            i += BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
            op3Var.g0(1);
        }
        int iQ = i + op3Var.Q();
        int i2 = 0;
        while (op3Var.a() > 0 && op3Var.q() == 255) {
            i2 += BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
            op3Var.g0(1);
        }
        int iQ2 = i2 + op3Var.Q();
        byte[] bArr2 = new byte[iQ];
        int iG = op3Var.g();
        System.arraycopy(bArr, iG, bArr2, 0, iQ);
        int i3 = iG + iQ + iQ2;
        int length = bArr.length - i3;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i3, bArr3, 0, length);
        return p.of(bArr2, bArr3);
    }

    public static void f(ee5 ee5Var) throws rp3 {
        int iD = ee5Var.d(6) + 1;
        for (int i = 0; i < iD; i++) {
            int iD2 = ee5Var.d(16);
            if (iD2 == 0) {
                ee5Var.e(8);
                ee5Var.e(16);
                ee5Var.e(16);
                ee5Var.e(6);
                ee5Var.e(8);
                int iD3 = ee5Var.d(4) + 1;
                for (int i2 = 0; i2 < iD3; i2++) {
                    ee5Var.e(8);
                }
            } else {
                if (iD2 != 1) {
                    throw rp3.createForMalformedContainer("floor type greater than 1 not decodable: " + iD2, null);
                }
                int iD4 = ee5Var.d(5);
                int[] iArr = new int[iD4];
                int i3 = -1;
                for (int i4 = 0; i4 < iD4; i4++) {
                    int iD5 = ee5Var.d(4);
                    iArr[i4] = iD5;
                    if (iD5 > i3) {
                        i3 = iD5;
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = ee5Var.d(3) + 1;
                    int iD6 = ee5Var.d(2);
                    if (iD6 > 0) {
                        ee5Var.e(8);
                    }
                    for (int i7 = 0; i7 < (1 << iD6); i7++) {
                        ee5Var.e(8);
                    }
                }
                ee5Var.e(2);
                int iD7 = ee5Var.d(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < iD4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        ee5Var.e(iD7);
                        i9++;
                    }
                }
            }
        }
    }

    public static void g(int i, ee5 ee5Var) throws rp3 {
        int iD = ee5Var.d(6) + 1;
        for (int i2 = 0; i2 < iD; i2++) {
            int iD2 = ee5Var.d(16);
            if (iD2 != 0) {
                nn2.c("VorbisUtil", "mapping type other than 0 not supported: " + iD2);
            } else {
                int iD3 = ee5Var.c() ? ee5Var.d(4) + 1 : 1;
                if (ee5Var.c()) {
                    int iD4 = ee5Var.d(8) + 1;
                    for (int i3 = 0; i3 < iD4; i3++) {
                        int i4 = i - 1;
                        ee5Var.e(b(i4));
                        ee5Var.e(b(i4));
                    }
                }
                if (ee5Var.d(2) != 0) {
                    throw rp3.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iD3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        ee5Var.e(4);
                    }
                }
                for (int i6 = 0; i6 < iD3; i6++) {
                    ee5Var.e(8);
                    ee5Var.e(8);
                    ee5Var.e(8);
                }
            }
        }
    }

    public static ie5$b[] h(ee5 ee5Var) {
        int iD = ee5Var.d(6) + 1;
        ie5$b[] ie5_bArr = new ie5$b[iD];
        for (int i = 0; i < iD; i++) {
            ie5_bArr[i] = new ie5$b(ee5Var.c(), ee5Var.d(16), ee5Var.d(16), ee5Var.d(8));
        }
        return ie5_bArr;
    }

    public static void i(ee5 ee5Var) throws rp3 {
        int iD = ee5Var.d(6) + 1;
        for (int i = 0; i < iD; i++) {
            if (ee5Var.d(16) > 2) {
                throw rp3.createForMalformedContainer("residueType greater than 2 is not decodable", null);
            }
            ee5Var.e(24);
            ee5Var.e(24);
            ee5Var.e(24);
            int iD2 = ee5Var.d(6) + 1;
            ee5Var.e(8);
            int[] iArr = new int[iD2];
            for (int i2 = 0; i2 < iD2; i2++) {
                iArr[i2] = ((ee5Var.c() ? ee5Var.d(5) : 0) * 8) + ee5Var.d(3);
            }
            for (int i3 = 0; i3 < iD2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        ee5Var.e(8);
                    }
                }
            }
        }
    }

    public static ie5$a j(op3 op3Var) {
        return k(op3Var, true, true);
    }

    public static ie5$a k(op3 op3Var, boolean z, boolean z2) throws rp3 {
        if (z) {
            o(3, op3Var, false);
        }
        String strN = op3Var.N((int) op3Var.G());
        int length = strN.length();
        long jG = op3Var.G();
        String[] strArr = new String[(int) jG];
        int length2 = length + 15;
        for (int i = 0; i < jG; i++) {
            String strN2 = op3Var.N((int) op3Var.G());
            strArr[i] = strN2;
            length2 = length2 + 4 + strN2.length();
        }
        if (z2 && (op3Var.Q() & 1) == 0) {
            throw rp3.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new ie5$a(strN, strArr, length2 + 1);
    }

    public static ie5$c l(op3 op3Var) throws rp3 {
        o(1, op3Var, false);
        int iH = op3Var.H();
        int iQ = op3Var.Q();
        int iH2 = op3Var.H();
        int iD = op3Var.D();
        if (iD <= 0) {
            iD = -1;
        }
        int iD2 = op3Var.D();
        if (iD2 <= 0) {
            iD2 = -1;
        }
        int iD3 = op3Var.D();
        if (iD3 <= 0) {
            iD3 = -1;
        }
        int iQ2 = op3Var.Q();
        return new ie5$c(iH, iQ, iH2, iD, iD2, iD3, (int) Math.pow(2.0d, iQ2 & 15), (int) Math.pow(2.0d, (iQ2 & 240) >> 4), (op3Var.Q() & 1) > 0, Arrays.copyOf(op3Var.f(), op3Var.j()));
    }

    public static ie5$b[] m(op3 op3Var, int i) throws rp3 {
        o(5, op3Var, false);
        int iQ = op3Var.Q() + 1;
        ee5 ee5Var = new ee5(op3Var.f());
        ee5Var.e(op3Var.g() * 8);
        for (int i2 = 0; i2 < iQ; i2++) {
            n(ee5Var);
        }
        int iD = ee5Var.d(6) + 1;
        for (int i3 = 0; i3 < iD; i3++) {
            if (ee5Var.d(16) != 0) {
                throw rp3.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
            }
        }
        f(ee5Var);
        i(ee5Var);
        g(i, ee5Var);
        ie5$b[] ie5_bArrH = h(ee5Var);
        if (ee5Var.c()) {
            return ie5_bArrH;
        }
        throw rp3.createForMalformedContainer("framing bit after modes not set as expected", null);
    }

    public static void n(ee5 ee5Var) throws rp3 {
        long jC;
        if (ee5Var.d(24) != 5653314) {
            throw rp3.createForMalformedContainer("expected code book to start with [0x56, 0x43, 0x42] at " + ee5Var.b(), null);
        }
        int iD = ee5Var.d(16);
        int iD2 = ee5Var.d(24);
        int iD3 = 0;
        if (ee5Var.c()) {
            ee5Var.e(5);
            while (iD3 < iD2) {
                iD3 += ee5Var.d(b(iD2 - iD3));
            }
        } else {
            boolean zC = ee5Var.c();
            while (iD3 < iD2) {
                if (!zC) {
                    ee5Var.e(5);
                } else if (ee5Var.c()) {
                    ee5Var.e(5);
                }
                iD3++;
            }
        }
        int iD4 = ee5Var.d(4);
        if (iD4 > 2) {
            throw rp3.createForMalformedContainer("lookup type greater than 2 not decodable: " + iD4, null);
        }
        if (iD4 == 1 || iD4 == 2) {
            ee5Var.e(32);
            ee5Var.e(32);
            int iD5 = ee5Var.d(4) + 1;
            ee5Var.e(1);
            if (iD4 == 1) {
                jC = iD != 0 ? c(iD2, iD) : 0L;
            } else {
                jC = ((long) iD) * ((long) iD2);
            }
            ee5Var.e((int) (jC * ((long) iD5)));
        }
    }

    public static boolean o(int i, op3 op3Var, boolean z) throws rp3 {
        if (op3Var.a() < 7) {
            if (z) {
                return false;
            }
            throw rp3.createForMalformedContainer("too short header: " + op3Var.a(), null);
        }
        if (op3Var.Q() != i) {
            if (z) {
                return false;
            }
            throw rp3.createForMalformedContainer("expected header type " + Integer.toHexString(i), null);
        }
        if (op3Var.Q() == 118 && op3Var.Q() == 111 && op3Var.Q() == 114 && op3Var.Q() == 98 && op3Var.Q() == 105 && op3Var.Q() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw rp3.createForMalformedContainer("expected characters 'vorbis'", null);
    }
}
