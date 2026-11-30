package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t02 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final float n;
    public final int o;
    public final String p;
    public final o33$k q;

    public t02(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f, int i13, String str, o33$k o33_k) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = i11;
        this.m = i12;
        this.n = f;
        this.o = i13;
        this.p = str;
        this.q = o33_k;
    }

    public static t02 a(op3 op3Var) {
        return b(op3Var, false, null);
    }

    public static t02 b(op3 op3Var, boolean z, o33$k o33_k) throws rp3 {
        boolean z2;
        int i;
        o33$g o33_gU;
        try {
            if (z) {
                op3Var.g0(4);
            } else {
                op3Var.g0(21);
            }
            int iQ = op3Var.Q() & 3;
            int iQ2 = op3Var.Q();
            int iG = op3Var.g();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                z2 = true;
                if (i3 >= iQ2) {
                    break;
                }
                op3Var.g0(1);
                int iY = op3Var.Y();
                for (int i5 = 0; i5 < iY; i5++) {
                    int iY2 = op3Var.Y();
                    i4 += iY2 + 4;
                    op3Var.g0(iY2);
                }
                i3++;
            }
            op3Var.f0(iG);
            byte[] bArr = new byte[i4];
            o33$k o33_k2 = o33_k;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f = 1.0f;
            String strI = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < iQ2) {
                int iQ3 = op3Var.Q() & 63;
                int iY3 = op3Var.Y();
                int i20 = i2;
                o33$k o33_kZ = o33_k2;
                while (i20 < iY3) {
                    int iY4 = op3Var.Y();
                    boolean z3 = z2;
                    byte[] bArr2 = o33.a;
                    int i21 = iQ;
                    System.arraycopy(bArr2, i2, bArr, i19, bArr2.length);
                    int length = i19 + bArr2.length;
                    System.arraycopy(op3Var.f(), op3Var.g(), bArr, length, iY4);
                    if (iQ3 == 32 && i20 == 0) {
                        o33_kZ = o33.z(bArr, length, length + iY4);
                        i = iQ2;
                    } else {
                        if (iQ3 == 33 && i20 == 0) {
                            o33$h o33_hV = o33.v(bArr, length, length + iY4, o33_kZ);
                            i6 = o33_hV.b + 1;
                            i7 = o33_hV.h;
                            int i22 = o33_hV.i;
                            int i23 = o33_hV.j;
                            i = iQ2;
                            int i24 = o33_hV.k;
                            i11 = o33_hV.e + 8;
                            i12 = o33_hV.f + 8;
                            int i25 = o33_hV.n;
                            int i26 = o33_hV.o;
                            int i27 = o33_hV.p;
                            float f2 = o33_hV.l;
                            int i28 = o33_hV.m;
                            o33$c o33_c = o33_hV.c;
                            if (o33_c != null) {
                                strI = zc0.i(o33_c.a, o33_c.b, o33_c.c, o33_c.d, o33_c.e, o33_c.f);
                            }
                            f = f2;
                            i17 = i28;
                            i14 = i26;
                            i15 = i27;
                            i10 = i24;
                            i13 = i25;
                            i9 = i23;
                            i8 = i22;
                        } else {
                            i = iQ2;
                            if (iQ3 == 39 && i20 == 0 && (o33_gU = o33.u(bArr, length, length + iY4)) != null && o33_kZ != null) {
                                i2 = 0;
                                i16 = o33_gU.d == ((o33$a) o33_kZ.b.get(0)).b ? 4 : 5;
                            }
                        }
                        i2 = 0;
                    }
                    i19 = length + iY4;
                    op3Var.g0(iY4);
                    i20++;
                    z2 = z3;
                    iQ = i21;
                    iQ2 = i;
                }
                i18++;
                o33_k2 = o33_kZ;
            }
            return new t02(i4 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iQ + 1, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, f, i17, strI, o33_k2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw rp3.createForMalformedContainer("Error parsing".concat(z ? "L-HEVC config" : "HEVC config"), e);
        }
    }

    public static t02 c(op3 op3Var, o33$k o33_k) {
        return b(op3Var, true, o33_k);
    }
}
