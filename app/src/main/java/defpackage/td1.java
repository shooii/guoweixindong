package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class td1 {
    public static final int[] e = {1, 5, 25, 125, 625, 3125, 15625, 78125, 390625, 1953125, 9765625, 48828125, 244140625, 1220703125};
    public static final td1[] f = new td1[340];
    public int[] a;
    public int b;
    public int c;
    public boolean d;

    static {
        int i = 0;
        while (true) {
            int[] iArr = e;
            if (i >= iArr.length) {
                break;
            }
            td1 td1Var = new td1(new int[]{iArr[i]}, 0);
            td1Var.i();
            f[i] = td1Var;
            i++;
        }
        td1 td1VarJ = f[i - 1];
        while (i < 340) {
            td1[] td1VarArr = f;
            td1VarJ = td1VarJ.j(5);
            td1VarArr[i] = td1VarJ;
            td1VarJ.i();
            i++;
        }
    }

    public td1(long j, char[] cArr, int i, int i2) {
        int[] iArr = new int[Math.max((i2 + 8) / 9, 2)];
        this.a = iArr;
        int i3 = 0;
        iArr[0] = (int) j;
        iArr[1] = (int) (j >>> 32);
        this.b = 0;
        this.c = 2;
        int i4 = i2 - 5;
        while (i < i4) {
            int i5 = i + 5;
            int i6 = cArr[i] - '0';
            i++;
            while (i < i5) {
                i6 = ((i6 * 10) + cArr[i]) - 48;
                i++;
            }
            o(100000, i6);
        }
        int i7 = 1;
        while (i < i2) {
            i3 = ((i3 * 10) + cArr[i]) - 48;
            i7 *= 10;
            i++;
        }
        if (i7 != 1) {
            o(i7, i3);
        }
        s();
    }

    public static td1 a(int i) {
        return i < 340 ? f[i] : b(i);
    }

    public static td1 b(int i) {
        if (i < 340) {
            return f[i];
        }
        int i2 = i >> 1;
        int i3 = i - i2;
        td1 td1VarB = b(i2);
        int[] iArr = e;
        return i3 < iArr.length ? td1VarB.j(iArr[i3]) : td1VarB.k(b(i3));
    }

    public static int c(int[] iArr, int i) {
        while (i > 0) {
            i--;
            if (iArr[i] != 0) {
                return 1;
            }
        }
        return 0;
    }

    public static void h(int[] iArr, int i, int[] iArr2, int i2, int i3, int i4) {
        while (i > 0) {
            int i5 = iArr[i - 1];
            iArr2[i] = (i4 << i2) | (i5 >>> i3);
            i--;
            i4 = i5;
        }
        iArr2[0] = i4 << i2;
    }

    public static void l(int[] iArr, int i, int i2, int i3, int[] iArr2) {
        long j = ((long) i2) & 4294967295L;
        long j2 = 0;
        int i4 = 0;
        long j3 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            long j4 = ((((long) iArr[i5]) & 4294967295L) * j) + j3;
            iArr2[i5] = (int) j4;
            j3 = j4 >>> 32;
        }
        iArr2[i] = (int) j3;
        long j5 = ((long) i3) & 4294967295L;
        while (i4 < i) {
            int i6 = i4 + 1;
            long j6 = (((long) iArr2[i6]) & 4294967295L) + ((((long) iArr[i4]) & 4294967295L) * j5) + j2;
            iArr2[i6] = (int) j6;
            j2 = j6 >>> 32;
            i4 = i6;
        }
        iArr2[i + 1] = (int) j2;
    }

    public static void m(int[] iArr, int i, int i2, int[] iArr2) {
        long j = ((long) i2) & 4294967295L;
        long j2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            long j3 = ((((long) iArr[i3]) & 4294967295L) * j) + j2;
            iArr2[i3] = (int) j3;
            j2 = j3 >>> 32;
        }
        iArr2[i] = (int) j2;
    }

    public static void n(int[] iArr, int i, int[] iArr2, int i2, int[] iArr3) {
        for (int i3 = 0; i3 < i; i3++) {
            long j = ((long) iArr[i3]) & 4294967295L;
            long j2 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = i3 + i4;
                long j3 = j2 + (((long) iArr3[i5]) & 4294967295L) + ((((long) iArr2[i4]) & 4294967295L) * j);
                iArr3[i5] = (int) j3;
                j2 = j3 >>> 32;
            }
            iArr3[i3 + i2] = (int) j2;
        }
    }

    public static td1 t(long j, int i, int i2) {
        int[] iArr;
        int i3 = (int) j;
        int i4 = (int) (j >>> 32);
        int i5 = i2 >> 5;
        int i6 = i2 & 31;
        if (i == 0) {
            if (i2 == 0) {
                return new td1(new int[]{i3, i4}, 0);
            }
            if (i6 == 0) {
                return new td1(new int[]{i3, i4}, i5);
            }
            int i7 = 32 - i6;
            return new td1(new int[]{i3 << i6, (i3 >>> i7) | (i4 << i6), i4 >>> i7}, i5);
        }
        int[] iArr2 = e;
        if (i >= iArr2.length) {
            td1 td1VarA = a(i);
            if (i4 == 0) {
                int i8 = td1VarA.c;
                iArr = new int[i8 + 1 + (i2 != 0 ? 1 : 0)];
                m(td1VarA.a, i8, i3, iArr);
            } else {
                int i9 = td1VarA.c;
                iArr = new int[i9 + 2 + (i2 != 0 ? 1 : 0)];
                l(td1VarA.a, i9, i3, i4, iArr);
            }
            return new td1(iArr, td1VarA.b).g(i2);
        }
        long j2 = ((long) iArr2[i]) & 4294967295L;
        long j3 = (((long) i3) & 4294967295L) * j2;
        int i10 = (int) j3;
        long j4 = ((4294967295L & ((long) i4)) * j2) + (j3 >>> 32);
        int i11 = (int) j4;
        int i12 = (int) (j4 >>> 32);
        if (i6 == 0) {
            return new td1(new int[]{i10, i11, i12}, i5);
        }
        int i13 = 32 - i6;
        return new td1(new int[]{i10 << i6, (i10 >>> i13) | (i11 << i6), (i11 >>> i13) | (i12 << i6), i12 >>> i13}, i5);
    }

    public int d(td1 td1Var) {
        int i = this.c;
        int i2 = this.b + i;
        int i3 = td1Var.c;
        int i4 = td1Var.b + i3;
        if (i2 > i4) {
            return 1;
        }
        if (i2 < i4) {
            return -1;
        }
        while (i > 0 && i3 > 0) {
            i--;
            int i5 = this.a[i];
            i3--;
            int i6 = td1Var.a[i3];
            if (i5 != i6) {
                return (((long) i5) & 4294967295L) < (4294967295L & ((long) i6)) ? -1 : 1;
            }
        }
        if (i > 0) {
            return c(this.a, i);
        }
        if (i3 > 0) {
            return -c(td1Var.a, i3);
        }
        return 0;
    }

    public int e(int i, int i2) {
        if (i != 0) {
            return d(a(i).g(i2));
        }
        int i3 = i2 >> 5;
        int i4 = i2 & 31;
        int i5 = this.c;
        int i6 = this.b + i5;
        int i7 = i3 + 1;
        if (i6 > i7) {
            return 1;
        }
        if (i6 < i7) {
            return -1;
        }
        int[] iArr = this.a;
        int i8 = iArr[i5 - 1];
        int i9 = 1 << i4;
        if (i8 != i9) {
            return (((long) i8) & 4294967295L) < (4294967295L & ((long) i9)) ? -1 : 1;
        }
        return c(iArr, i5 - 1);
    }

    public td1 f(td1 td1Var) {
        td1 td1Var2 = this;
        if (td1Var2.d) {
            td1Var2 = new td1((int[]) td1Var2.a.clone(), td1Var2.b);
        }
        int i = td1Var.b - td1Var2.b;
        int[] iArr = td1Var.a;
        int[] iArr2 = td1Var2.a;
        int i2 = td1Var.c;
        int i3 = td1Var2.c;
        int i4 = 0;
        if (i < 0) {
            int i5 = i3 - i;
            if (i5 < iArr2.length) {
                int i6 = -i;
                System.arraycopy(iArr2, 0, iArr2, i6, i3);
                Arrays.fill(iArr2, 0, i6, 0);
            } else {
                int[] iArr3 = new int[i5];
                System.arraycopy(iArr2, 0, iArr3, -i, i3);
                td1Var2.a = iArr3;
                iArr2 = iArr3;
            }
            td1Var2.b = td1Var.b;
            td1Var2.c = i5;
            i = 0;
            i3 = i5;
        }
        long j = 0;
        while (i4 < i2 && i < i3) {
            long j2 = ((((long) iArr2[i]) & 4294967295L) - (((long) iArr[i4]) & 4294967295L)) + j;
            iArr2[i] = (int) j2;
            j = j2 >> 32;
            i4++;
            i++;
        }
        while (j != 0 && i < i3) {
            long j3 = (((long) iArr2[i]) & 4294967295L) + j;
            iArr2[i] = (int) j3;
            j = j3 >> 32;
            i++;
        }
        td1Var2.s();
        return td1Var2;
    }

    public td1 g(int i) {
        int i2;
        int[] iArr;
        int i3;
        int[] iArr2;
        int[] iArr3;
        if (i != 0 && (i2 = this.c) != 0) {
            int i4 = i >> 5;
            int i5 = i & 31;
            if (this.d) {
                int[] iArr4 = this.a;
                if (i5 == 0) {
                    return new td1(Arrays.copyOf(iArr4, i2), this.b + i4);
                }
                int i6 = 32 - i5;
                int i7 = i2 - 1;
                int i8 = iArr4[i7];
                int i9 = i8 >>> i6;
                if (i9 != 0) {
                    iArr3 = new int[i2 + 1];
                    iArr3[i2] = i9;
                } else {
                    iArr3 = new int[i2];
                }
                h(iArr4, i7, iArr3, i5, i6, i8);
                return new td1(iArr3, this.b + i4);
            }
            if (i5 != 0) {
                int i10 = 32 - i5;
                int[] iArr5 = this.a;
                int i11 = 0;
                int i12 = iArr5[0];
                if ((i12 << i5) == 0) {
                    while (true) {
                        i3 = this.c;
                        int i13 = i3 - 1;
                        iArr2 = this.a;
                        if (i11 >= i13) {
                            break;
                        }
                        int i14 = i12 >>> i10;
                        int i15 = i11 + 1;
                        i12 = iArr2[i15];
                        iArr2[i11] = i14 | (i12 << i5);
                        i11 = i15;
                    }
                    int i16 = i12 >>> i10;
                    iArr2[i11] = i16;
                    if (i16 == 0) {
                        this.c = i3 - 1;
                    }
                    this.b++;
                } else {
                    int i17 = i2 - 1;
                    int i18 = iArr5[i17];
                    int i19 = i18 >>> i10;
                    if (i19 != 0) {
                        if (i2 == iArr5.length) {
                            iArr = new int[i2 + 1];
                            this.a = iArr;
                        } else {
                            iArr = iArr5;
                        }
                        this.c = i2 + 1;
                        iArr[i2] = i19;
                    } else {
                        iArr = iArr5;
                    }
                    h(iArr5, i17, iArr, i5, i10, i18);
                }
            }
            this.b += i4;
        }
        return this;
    }

    public void i() {
        this.d = true;
    }

    public final td1 j(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        int[] iArr = new int[i2 + 1];
        m(this.a, i2, i, iArr);
        return new td1(iArr, this.b);
    }

    public final td1 k(td1 td1Var) {
        if (this.c == 0) {
            return this;
        }
        if (r() == 1) {
            return td1Var.j(this.a[0]);
        }
        if (td1Var.c == 0) {
            return td1Var;
        }
        if (td1Var.r() == 1) {
            return j(td1Var.a[0]);
        }
        int i = this.c;
        int i2 = td1Var.c;
        int[] iArr = new int[i + i2];
        n(this.a, i, td1Var.a, i2, iArr);
        return new td1(iArr, this.b + td1Var.b);
    }

    public final void o(int i, int i2) {
        int i3;
        long j = ((long) i) & 4294967295L;
        int[] iArr = this.a;
        long j2 = ((((long) iArr[0]) & 4294967295L) * j) + (((long) i2) & 4294967295L);
        iArr[0] = (int) j2;
        long j3 = j2 >>> 32;
        int i4 = 1;
        while (true) {
            i3 = this.c;
            if (i4 >= i3) {
                break;
            }
            int[] iArr2 = this.a;
            long j4 = j3 + ((((long) iArr2[i4]) & 4294967295L) * j);
            iArr2[i4] = (int) j4;
            j3 = j4 >>> 32;
            i4++;
        }
        if (j3 != 0) {
            int[] iArr3 = this.a;
            this.c = i3 + 1;
            iArr3[i3] = (int) j3;
        }
    }

    public td1 p(int i, int i2) {
        int i3 = this.c;
        if (i3 == 0) {
            return this;
        }
        if (i != 0) {
            int i4 = i2 != 0 ? 1 : 0;
            int[] iArr = e;
            if (i < iArr.length) {
                int[] iArr2 = new int[i3 + 1 + i4];
                m(this.a, i3, iArr[i], iArr2);
                this = new td1(iArr2, this.b);
            } else {
                td1 td1VarA = a(i);
                int[] iArr3 = new int[this.c + td1VarA.r() + i4];
                n(this.a, this.c, td1VarA.a, td1VarA.c, iArr3);
                this = new td1(iArr3, this.b + td1VarA.b);
            }
        }
        return this.g(i2);
    }

    public td1 q(td1 td1Var) {
        if (td1Var.d) {
            td1Var = new td1((int[]) td1Var.a.clone(), td1Var.b);
        }
        int i = this.b - td1Var.b;
        int[] iArrCopyOf = td1Var.a;
        int[] iArr = this.a;
        int i2 = td1Var.c;
        int i3 = this.c;
        if (i < 0) {
            if (i3 < iArrCopyOf.length) {
                int i4 = -i;
                System.arraycopy(iArrCopyOf, 0, iArrCopyOf, i4, i2);
                Arrays.fill(iArrCopyOf, 0, i4, 0);
            } else {
                int[] iArr2 = new int[i3];
                System.arraycopy(iArrCopyOf, 0, iArr2, -i, i2);
                td1Var.a = iArr2;
                iArrCopyOf = iArr2;
            }
            td1Var.b = this.b;
            i = 0;
        } else {
            int i5 = i3 + i;
            if (i5 >= iArrCopyOf.length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i5);
                td1Var.a = iArrCopyOf;
            }
        }
        long j = 0;
        int i6 = 0;
        while (i6 < i) {
            long j2 = (-(4294967295L & ((long) iArrCopyOf[i6]))) + j;
            iArrCopyOf[i6] = (int) j2;
            j = j2 >> 32;
            i6++;
        }
        for (int i7 = 0; i7 < i3; i7++) {
            long j3 = ((((long) iArr[i7]) & 4294967295L) - (((long) iArrCopyOf[i6]) & 4294967295L)) + j;
            iArrCopyOf[i6] = (int) j3;
            j = j3 >> 32;
            i6++;
        }
        td1Var.c = i6;
        td1Var.s();
        return td1Var;
    }

    public final int r() {
        return this.c + this.b;
    }

    public final void s() {
        int i = this.c;
        if (i > 0) {
            int i2 = i - 1;
            if (this.a[i2] == 0) {
                while (i2 > 0 && this.a[i2 - 1] == 0) {
                    i2--;
                }
                this.c = i2;
                if (i2 == 0) {
                    this.b = 0;
                }
            }
        }
    }

    public td1(int[] iArr, int i) {
        this.a = iArr;
        this.b = i;
        this.c = iArr.length;
        s();
    }
}
