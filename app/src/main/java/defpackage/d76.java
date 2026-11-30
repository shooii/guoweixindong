package defpackage;

import com.umeng.analytics.pro.ek;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class d76 {
    public static volatile int a = 100;

    public static int a(byte[] bArr, int i, z66 z66Var) throws nc6 {
        int iJ = j(bArr, i, z66Var);
        int i2 = z66Var.a;
        if (i2 < 0) {
            c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iJ) {
            c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            z66Var.c = r86.zzb;
            return iJ;
        }
        z66Var.c = r86.zzr(bArr, iJ, i2);
        return iJ + i2;
    }

    public static int b(int i, byte[] bArr, int i2, int i3, mb6 mb6Var, qb6 qb6Var, xi6 xi6Var, z66 z66Var) throws nc6 {
        sa6 sa6Var = mb6Var.zzb;
        uk6 uk6Var = qb6Var.b.b;
        Object objValueOf = null;
        if (uk6Var == uk6.zzn) {
            j(bArr, i2, z66Var);
            throw null;
        }
        switch (uk6Var.ordinal()) {
            case 0:
                i2 += 8;
                objValueOf = Double.valueOf(Double.longBitsToDouble(q(bArr, i2)));
                break;
            case 1:
                i2 += 4;
                objValueOf = Float.valueOf(Float.intBitsToFloat(c(bArr, i2)));
                break;
            case 2:
            case 3:
                i2 = m(bArr, i2, z66Var);
                objValueOf = Long.valueOf(z66Var.b);
                break;
            case 4:
            case 12:
                i2 = j(bArr, i2, z66Var);
                objValueOf = Integer.valueOf(z66Var.a);
                break;
            case 5:
            case 15:
                i2 += 8;
                objValueOf = Long.valueOf(q(bArr, i2));
                break;
            case 6:
            case 14:
                i2 += 4;
                objValueOf = Integer.valueOf(c(bArr, i2));
                break;
            case 7:
                i2 = m(bArr, i2, z66Var);
                objValueOf = Boolean.valueOf(z66Var.b != 0);
                break;
            case 8:
                i2 = h(bArr, i2, z66Var);
                objValueOf = z66Var.c;
                break;
            case 9:
                int i4 = ((i >>> 3) << 3) | 4;
                ih6 ih6VarB = uf6.a().b(qb6Var.a.getClass());
                Object objE = sa6Var.e(qb6Var.b);
                if (objE == null) {
                    objE = ih6VarB.q();
                    sa6Var.i(qb6Var.b, objE);
                }
                return n(objE, ih6VarB, bArr, i2, i3, i4, z66Var);
            case 10:
                ih6 ih6VarB2 = uf6.a().b(qb6Var.a.getClass());
                Object objE2 = sa6Var.e(qb6Var.b);
                if (objE2 == null) {
                    objE2 = ih6VarB2.q();
                    sa6Var.i(qb6Var.b, objE2);
                }
                return o(objE2, ih6VarB2, bArr, i2, i3, z66Var);
            case 11:
                i2 = a(bArr, i2, z66Var);
                objValueOf = z66Var.c;
                break;
            case 13:
                uk5.a("Shouldn't reach here.");
                return 0;
            case 16:
                i2 = j(bArr, i2, z66Var);
                objValueOf = Integer.valueOf(d96.a(z66Var.a));
                break;
            case 17:
                i2 = m(bArr, i2, z66Var);
                objValueOf = Long.valueOf(d96.b(z66Var.b));
                break;
        }
        sa6Var.i(qb6Var.b, objValueOf);
        return i2;
    }

    public static int c(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int d(ih6 ih6Var, byte[] bArr, int i, int i2, int i3, z66 z66Var) throws nc6 {
        Object objQ = ih6Var.q();
        int iN = n(objQ, ih6Var, bArr, i, i2, i3, z66Var);
        ih6Var.a(objQ);
        z66Var.c = objQ;
        return iN;
    }

    public static int e(ih6 ih6Var, byte[] bArr, int i, int i2, z66 z66Var) throws nc6 {
        Object objQ = ih6Var.q();
        int iO = o(objQ, ih6Var, bArr, i, i2, z66Var);
        ih6Var.a(objQ);
        z66Var.c = objQ;
        return iO;
    }

    public static int f(ih6 ih6Var, int i, byte[] bArr, int i2, int i3, hc6 hc6Var, z66 z66Var) throws nc6 {
        int iE = e(ih6Var, bArr, i2, i3, z66Var);
        hc6Var.add(z66Var.c);
        while (iE < i3) {
            int iJ = j(bArr, iE, z66Var);
            if (i != z66Var.a) {
                break;
            }
            iE = e(ih6Var, bArr, iJ, i3, z66Var);
            hc6Var.add(z66Var.c);
        }
        return iE;
    }

    public static int g(byte[] bArr, int i, hc6 hc6Var, z66 z66Var) throws nc6 {
        vb6 vb6Var = (vb6) hc6Var;
        int iJ = j(bArr, i, z66Var);
        int i2 = z66Var.a + iJ;
        while (iJ < i2) {
            iJ = j(bArr, iJ, z66Var);
            vb6Var.f(z66Var.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int h(byte[] bArr, int i, z66 z66Var) throws nc6 {
        int iJ = j(bArr, i, z66Var);
        int i2 = z66Var.a;
        if (i2 < 0) {
            c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 == 0) {
            z66Var.c = "";
            return iJ;
        }
        z66Var.c = new String(bArr, iJ, i2, jc6.a);
        return iJ + i2;
    }

    public static int i(int i, byte[] bArr, int i2, int i3, aj6 aj6Var, z66 z66Var) throws nc6 {
        if ((i >>> 3) == 0) {
            c76.a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = m(bArr, i2, z66Var);
            aj6Var.j(i, Long.valueOf(z66Var.b));
            return iM;
        }
        if (i4 == 1) {
            aj6Var.j(i, Long.valueOf(q(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = j(bArr, i2, z66Var);
            int i5 = z66Var.a;
            if (i5 < 0) {
                c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i5 > bArr.length - iJ) {
                c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i5 == 0) {
                aj6Var.j(i, r86.zzb);
            } else {
                aj6Var.j(i, r86.zzr(bArr, iJ, i5));
            }
            return iJ + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                aj6Var.j(i, Integer.valueOf(c(bArr, i2)));
                return i2 + 4;
            }
            c76.a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        aj6 aj6VarF = aj6.f();
        int i7 = z66Var.e + 1;
        z66Var.e = i7;
        r(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iJ2 = j(bArr, i2, z66Var);
            int i9 = z66Var.a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iJ2;
                break;
            }
            i2 = i(i9, bArr, iJ2, i3, aj6VarF, z66Var);
            i8 = i9;
        }
        z66Var.e--;
        if (i2 > i3 || i8 != i6) {
            c76.a("Failed to parse the message.");
            return 0;
        }
        aj6Var.j(i, aj6VarF);
        return i2;
    }

    public static int j(byte[] bArr, int i, z66 z66Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return k(b, bArr, i2, z66Var);
        }
        z66Var.a = b;
        return i2;
    }

    public static int k(int i, byte[] bArr, int i2, z66 z66Var) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            z66Var.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            z66Var.a = i5 | (b2 << ek.l);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            z66Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            z66Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                z66Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int l(int i, byte[] bArr, int i2, int i3, hc6 hc6Var, z66 z66Var) {
        vb6 vb6Var = (vb6) hc6Var;
        int iJ = j(bArr, i2, z66Var);
        vb6Var.f(z66Var.a);
        while (iJ < i3) {
            int iJ2 = j(bArr, iJ, z66Var);
            if (i != z66Var.a) {
                break;
            }
            iJ = j(bArr, iJ2, z66Var);
            vb6Var.f(z66Var.a);
        }
        return iJ;
    }

    public static int m(byte[] bArr, int i, z66 z66Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            z66Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        z66Var.b = j2;
        return i3;
    }

    public static int n(Object obj, ih6 ih6Var, byte[] bArr, int i, int i2, int i3, z66 z66Var) throws nc6 {
        int i4 = z66Var.e + 1;
        z66Var.e = i4;
        r(i4);
        int iY = ((gf6) ih6Var).y(obj, bArr, i, i2, i3, z66Var);
        z66Var.e--;
        z66Var.c = obj;
        return iY;
    }

    public static int o(Object obj, ih6 ih6Var, byte[] bArr, int i, int i2, z66 z66Var) throws nc6 {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = k(i3, bArr, iK, z66Var);
            i3 = z66Var.a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i5 = z66Var.e + 1;
        z66Var.e = i5;
        r(i5);
        int i6 = i4 + i3;
        ih6Var.d(obj, bArr, i4, i6, z66Var);
        z66Var.e--;
        z66Var.c = obj;
        return i6;
    }

    public static int p(int i, byte[] bArr, int i2, int i3, z66 z66Var) throws nc6 {
        if ((i >>> 3) == 0) {
            c76.a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return m(bArr, i2, z66Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return j(bArr, i2, z66Var) + z66Var.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            c76.a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = j(bArr, i2, z66Var);
            i6 = z66Var.a;
            if (i6 == i5) {
                break;
            }
            i2 = p(i6, bArr, i2, i3, z66Var);
        }
        if (i2 <= i3 && i6 == i5) {
            return i2;
        }
        c76.a("Failed to parse the message.");
        return 0;
    }

    public static long q(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public static void r(int i) throws nc6 {
        if (i < a) {
            return;
        }
        c76.a("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
