package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class aj6 {
    public static final aj6 f = new aj6(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public aj6(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static aj6 c() {
        return f;
    }

    public static aj6 e(aj6 aj6Var, aj6 aj6Var2) {
        int i = aj6Var.a + aj6Var2.a;
        int[] iArrCopyOf = Arrays.copyOf(aj6Var.b, i);
        System.arraycopy(aj6Var2.b, 0, iArrCopyOf, aj6Var.a, aj6Var2.a);
        Object[] objArrCopyOf = Arrays.copyOf(aj6Var.c, i);
        System.arraycopy(aj6Var2.c, 0, objArrCopyOf, aj6Var.a, aj6Var2.a);
        return new aj6(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static aj6 f() {
        return new aj6(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iA;
        int iB;
        int iA2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.c[i3]).getClass();
                    iA2 = p96.a(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    r86 r86Var = (r86) this.c[i3];
                    int iA3 = p96.a(i7);
                    int iZzd = r86Var.zzd();
                    iA2 = iA3 + p96.a(iZzd) + iZzd;
                } else if (i6 == 3) {
                    int iA4 = p96.a(i5 << 3);
                    iA = iA4 + iA4;
                    iB = ((aj6) this.c[i3]).a();
                } else {
                    if (i6 != 5) {
                        d43.a(new lc6("Protocol message tag had invalid wire type."));
                        return 0;
                    }
                    ((Integer) this.c[i3]).getClass();
                    iA2 = p96.a(i5 << 3) + 4;
                }
                i2 += iA2;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.c[i3]).longValue();
                iA = p96.a(i8);
                iB = p96.b(jLongValue);
            }
            iA2 = iA + iB;
            i2 += iA2;
        }
        this.d = i2;
        return i2;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2] >>> 3;
            r86 r86Var = (r86) this.c[i2];
            int iA2 = p96.a(8);
            int iA3 = p96.a(16) + p96.a(i3);
            int iA4 = p96.a(24);
            int iZzd = r86Var.zzd();
            iA += iA2 + iA2 + iA3 + iA4 + p96.a(iZzd) + iZzd;
        }
        this.d = iA;
        return iA;
    }

    public final aj6 d(aj6 aj6Var) {
        if (aj6Var.equals(f)) {
            return this;
        }
        g();
        int i = this.a + aj6Var.a;
        m(i);
        System.arraycopy(aj6Var.b, 0, this.b, this.a, aj6Var.a);
        System.arraycopy(aj6Var.c, 0, this.c, this.a, aj6Var.a);
        this.a = i;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof aj6)) {
            return false;
        }
        aj6 aj6Var = (aj6) obj;
        int i = this.a;
        if (i == aj6Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = aj6Var.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = aj6Var.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void g() {
        if (this.e) {
            return;
        }
        p71.a();
    }

    public final void h() {
        if (this.e) {
            this.e = false;
        }
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void i(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            df6.b(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
        }
    }

    public final void j(int i, Object obj) {
        g();
        m(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void k(al6 al6Var) {
        for (int i = 0; i < this.a; i++) {
            al6Var.E(this.b[i] >>> 3, this.c[i]);
        }
    }

    public final void l(al6 al6Var) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    al6Var.e(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    al6Var.I(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    al6Var.D(i4, (r86) obj);
                } else if (i3 == 3) {
                    al6Var.r(i4);
                    ((aj6) obj).l(al6Var);
                    al6Var.q(i4);
                } else {
                    if (i3 != 5) {
                        t42.a(new lc6("Protocol message tag had invalid wire type."));
                        return;
                    }
                    al6Var.u(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void m(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }
}
