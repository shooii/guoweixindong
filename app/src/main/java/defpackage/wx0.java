package defpackage;

import com.tencent.rtmp.TXLiveConstants;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class wx0 {
    public static final int[] g = {3808, 476, TXLiveConstants.PLAY_WARNING_VIDEO_DISCONTINUITY, 1799};
    public final mq a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;

    public wx0(mq mqVar) {
        this.a = mqVar;
    }

    public static float b(wx0$a wx0_a, wx0$a wx0_a2) {
        return ys2.b(wx0_a.a(), wx0_a.b(), wx0_a2.a(), wx0_a2.b());
    }

    public static float c(z74 z74Var, z74 z74Var2) {
        return ys2.a(z74Var.c(), z74Var.d(), z74Var2.c(), z74Var2.d());
    }

    public static z74[] d(z74[] z74VarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float fC = z74VarArr[0].c() - z74VarArr[2].c();
        float fD = z74VarArr[0].d() - z74VarArr[2].d();
        float fC2 = (z74VarArr[0].c() + z74VarArr[2].c()) / 2.0f;
        float fD2 = (z74VarArr[0].d() + z74VarArr[2].d()) / 2.0f;
        float f2 = fC * f;
        float f3 = fD * f;
        z74 z74Var = new z74(fC2 + f2, fD2 + f3);
        z74 z74Var2 = new z74(fC2 - f2, fD2 - f3);
        float fC3 = z74VarArr[1].c() - z74VarArr[3].c();
        float fD3 = z74VarArr[1].d() - z74VarArr[3].d();
        float fC4 = (z74VarArr[1].c() + z74VarArr[3].c()) / 2.0f;
        float fD4 = (z74VarArr[1].d() + z74VarArr[3].d()) / 2.0f;
        float f4 = fC3 * f;
        float f5 = f * fD3;
        return new z74[]{z74Var, new z74(fC4 + f4, fD4 + f5), z74Var2, new z74(fC4 - f4, fD4 - f5)};
    }

    public static int h(long j, boolean z) throws f53 {
        int i;
        int i2;
        if (z) {
            i = 7;
            i2 = 2;
        } else {
            i = 10;
            i2 = 4;
        }
        int i3 = i - i2;
        int[] iArr = new int[i];
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iArr[i4] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            new k44(dx1.k).a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (l44 unused) {
            throw f53.getNotFoundInstance();
        }
    }

    public static int m(int[] iArr, int i) throws f53 {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(g[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw f53.getNotFoundInstance();
    }

    public ul a(boolean z) throws f53 {
        z74[] z74VarArrF = f(k());
        if (z) {
            z74 z74Var = z74VarArrF[0];
            z74VarArrF[0] = z74VarArrF[2];
            z74VarArrF[2] = z74Var;
        }
        e(z74VarArrF);
        mq mqVar = this.a;
        int i = this.f;
        return new ul(q(mqVar, z74VarArrF[i % 4], z74VarArrF[(i + 1) % 4], z74VarArrF[(i + 2) % 4], z74VarArrF[(i + 3) % 4]), l(z74VarArrF), this.b, this.d, this.c);
    }

    public final void e(z74[] z74VarArr) throws f53 {
        long j;
        long j2;
        if (!o(z74VarArr[0]) || !o(z74VarArr[1]) || !o(z74VarArr[2]) || !o(z74VarArr[3])) {
            throw f53.getNotFoundInstance();
        }
        int i = this.e * 2;
        int[] iArr = {r(z74VarArr[0], z74VarArr[1], i), r(z74VarArr[1], z74VarArr[2], i), r(z74VarArr[2], z74VarArr[3], i), r(z74VarArr[3], z74VarArr[0], i)};
        this.f = m(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.f + i2) % 4];
            if (this.b) {
                j = j3 << 7;
                j2 = (i3 >> 1) & 127;
            } else {
                j = j3 << 10;
                j2 = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
            }
            j3 = j + j2;
        }
        int iH = h(j3, this.b);
        if (this.b) {
            this.c = (iH >> 6) + 1;
            this.d = (iH & 63) + 1;
        } else {
            this.c = (iH >> 11) + 1;
            this.d = (iH & 2047) + 1;
        }
    }

    public final z74[] f(wx0$a wx0_a) throws f53 {
        this.e = 1;
        wx0$a wx0_a2 = wx0_a;
        wx0$a wx0_a3 = wx0_a2;
        wx0$a wx0_a4 = wx0_a3;
        boolean z = true;
        while (this.e < 9) {
            wx0$a wx0_aJ = j(wx0_a, z, 1, -1);
            wx0$a wx0_aJ2 = j(wx0_a2, z, 1, 1);
            wx0$a wx0_aJ3 = j(wx0_a3, z, -1, 1);
            wx0$a wx0_aJ4 = j(wx0_a4, z, -1, -1);
            if (this.e > 2) {
                double dB = (b(wx0_aJ4, wx0_aJ) * this.e) / (b(wx0_a4, wx0_a) * (this.e + 2));
                if (dB < 0.75d || dB > 1.25d || !p(wx0_aJ, wx0_aJ2, wx0_aJ3, wx0_aJ4)) {
                    break;
                }
            }
            z = !z;
            this.e++;
            wx0_a4 = wx0_aJ4;
            wx0_a = wx0_aJ;
            wx0_a2 = wx0_aJ2;
            wx0_a3 = wx0_aJ3;
        }
        int i = this.e;
        if (i != 5 && i != 7) {
            throw f53.getNotFoundInstance();
        }
        this.b = i == 5;
        z74[] z74VarArr = {new z74(wx0_a.a() + 0.5f, wx0_a.b() - 0.5f), new z74(wx0_a2.a() + 0.5f, wx0_a2.b() + 0.5f), new z74(wx0_a3.a() - 0.5f, wx0_a3.b() + 0.5f), new z74(wx0_a4.a() - 0.5f, wx0_a4.b() - 0.5f)};
        int i2 = this.e;
        return d(z74VarArr, (i2 * 2) - 3, i2 * 2);
    }

    public final int g(wx0$a wx0_a, wx0$a wx0_a2) {
        float fB = b(wx0_a, wx0_a2);
        float fA = (wx0_a2.a() - wx0_a.a()) / fB;
        float fB2 = (wx0_a2.b() - wx0_a.b()) / fB;
        float fA2 = wx0_a.a();
        float fB3 = wx0_a.b();
        boolean zD = this.a.d(wx0_a.a(), wx0_a.b());
        int iCeil = (int) Math.ceil(fB);
        int i = 0;
        for (int i2 = 0; i2 < iCeil; i2++) {
            fA2 += fA;
            fB3 += fB2;
            if (this.a.d(ys2.c(fA2), ys2.c(fB3)) != zD) {
                i++;
            }
        }
        float f = i / fB;
        if (f <= 0.1f || f >= 0.9f) {
            return (f <= 0.1f) == zD ? 1 : -1;
        }
        return 0;
    }

    public final int i() {
        boolean z = this.b;
        int i = this.c;
        if (z) {
            return (i * 4) + 11;
        }
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    public final wx0$a j(wx0$a wx0_a, boolean z, int i, int i2) {
        int iA = wx0_a.a() + i;
        int iB = wx0_a.b();
        while (true) {
            iB += i2;
            if (!n(iA, iB) || this.a.d(iA, iB) != z) {
                break;
            }
            iA += i;
        }
        int i3 = iA - i;
        int i4 = iB - i2;
        while (n(i3, i4) && this.a.d(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (n(i5, i4) && this.a.d(i5, i4) == z) {
            i4 += i2;
        }
        return new wx0$a(i5, i4 - i2);
    }

    public final wx0$a k() {
        z74 z74VarC;
        z74 z74Var;
        z74 z74Var2;
        z74 z74Var3;
        z74 z74VarC2;
        z74 z74VarC3;
        z74 z74VarC4;
        z74 z74VarC5;
        try {
            z74[] z74VarArrC = new pg5(this.a).c();
            z74Var2 = z74VarArrC[0];
            z74Var3 = z74VarArrC[1];
            z74Var = z74VarArrC[2];
            z74VarC = z74VarArrC[3];
        } catch (f53 unused) {
            int iJ = this.a.j() / 2;
            int iG = this.a.g() / 2;
            int i = iJ + 7;
            int i2 = iG - 7;
            z74 z74VarC6 = j(new wx0$a(i, i2), false, 1, -1).c();
            int i3 = iG + 7;
            z74 z74VarC7 = j(new wx0$a(i, i3), false, 1, 1).c();
            int i4 = iJ - 7;
            z74 z74VarC8 = j(new wx0$a(i4, i3), false, -1, 1).c();
            z74VarC = j(new wx0$a(i4, i2), false, -1, -1).c();
            z74Var = z74VarC8;
            z74Var2 = z74VarC6;
            z74Var3 = z74VarC7;
        }
        int iC = ys2.c((((z74Var2.c() + z74VarC.c()) + z74Var3.c()) + z74Var.c()) / 4.0f);
        int iC2 = ys2.c((((z74Var2.d() + z74VarC.d()) + z74Var3.d()) + z74Var.d()) / 4.0f);
        try {
            z74[] z74VarArrC2 = new pg5(this.a, 15, iC, iC2).c();
            z74VarC2 = z74VarArrC2[0];
            z74VarC3 = z74VarArrC2[1];
            z74VarC4 = z74VarArrC2[2];
            z74VarC5 = z74VarArrC2[3];
        } catch (f53 unused2) {
            int i5 = iC + 7;
            int i6 = iC2 - 7;
            z74VarC2 = j(new wx0$a(i5, i6), false, 1, -1).c();
            int i7 = iC2 + 7;
            z74VarC3 = j(new wx0$a(i5, i7), false, 1, 1).c();
            int i8 = iC - 7;
            z74VarC4 = j(new wx0$a(i8, i7), false, -1, 1).c();
            z74VarC5 = j(new wx0$a(i8, i6), false, -1, -1).c();
        }
        return new wx0$a(ys2.c((((z74VarC2.c() + z74VarC5.c()) + z74VarC3.c()) + z74VarC4.c()) / 4.0f), ys2.c((((z74VarC2.d() + z74VarC5.d()) + z74VarC3.d()) + z74VarC4.d()) / 4.0f));
    }

    public final z74[] l(z74[] z74VarArr) {
        return d(z74VarArr, this.e * 2, i());
    }

    public final boolean n(int i, int i2) {
        return i >= 0 && i < this.a.j() && i2 > 0 && i2 < this.a.g();
    }

    public final boolean o(z74 z74Var) {
        return n(ys2.c(z74Var.c()), ys2.c(z74Var.d()));
    }

    public final boolean p(wx0$a wx0_a, wx0$a wx0_a2, wx0$a wx0_a3, wx0$a wx0_a4) {
        wx0$a wx0_a5 = new wx0$a(wx0_a.a() - 3, wx0_a.b() + 3);
        wx0$a wx0_a6 = new wx0$a(wx0_a2.a() - 3, wx0_a2.b() - 3);
        wx0$a wx0_a7 = new wx0$a(wx0_a3.a() + 3, wx0_a3.b() - 3);
        wx0$a wx0_a8 = new wx0$a(wx0_a4.a() + 3, wx0_a4.b() + 3);
        int iG = g(wx0_a8, wx0_a5);
        return iG != 0 && g(wx0_a5, wx0_a6) == iG && g(wx0_a6, wx0_a7) == iG && g(wx0_a7, wx0_a8) == iG;
    }

    public final mq q(mq mqVar, z74 z74Var, z74 z74Var2, z74 z74Var3, z74 z74Var4) {
        uy1 uy1VarB = uy1.b();
        int i = i();
        float f = i / 2.0f;
        int i2 = this.e;
        float f2 = f - i2;
        float f3 = f + i2;
        return uy1VarB.c(mqVar, i, i, f2, f2, f3, f2, f3, f3, f2, f3, z74Var.c(), z74Var.d(), z74Var2.c(), z74Var2.d(), z74Var3.c(), z74Var3.d(), z74Var4.c(), z74Var4.d());
    }

    public final int r(z74 z74Var, z74 z74Var2, int i) {
        float fC = c(z74Var, z74Var2);
        float f = fC / i;
        float fC2 = z74Var.c();
        float fD = z74Var.d();
        float fC3 = ((z74Var2.c() - z74Var.c()) * f) / fC;
        float fD2 = (f * (z74Var2.d() - z74Var.d())) / fC;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.a.d(ys2.c((f2 * fC3) + fC2), ys2.c((f2 * fD2) + fD))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }
}
