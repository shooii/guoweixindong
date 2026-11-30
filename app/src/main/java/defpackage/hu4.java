package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hu4 {
    public final ya0 a;
    public String b;
    public int c;
    public gu4[] d = new gu4[256];
    public int e = 1;
    public final bv f = new bv(4096);
    public int g;
    public gu4[] h;

    public hu4(ya0 ya0Var) {
        this.a = ya0Var;
    }

    public gu4 a(int i) {
        int i2 = (i + 3) & Integer.MAX_VALUE;
        gu4[] gu4VarArr = this.d;
        for (gu4 gu4Var = gu4VarArr[i2 % gu4VarArr.length]; gu4Var != null; gu4Var = gu4Var.i) {
            if (gu4Var.b == 3 && gu4Var.h == i2 && gu4Var.f == i) {
                return gu4Var;
            }
        }
        this.f.f(3).h(i);
        int i3 = this.e;
        this.e = i3 + 1;
        return k(new gu4(i3, 3, null, null, null, i, i2));
    }

    public gu4 b(long j) {
        int i = (((int) j) + 5 + ((int) (j >>> 32))) & Integer.MAX_VALUE;
        gu4[] gu4VarArr = this.d;
        for (gu4 gu4Var = gu4VarArr[i % gu4VarArr.length]; gu4Var != null; gu4Var = gu4Var.i) {
            if (gu4Var.b == 5 && gu4Var.h == i && gu4Var.f == j) {
                return gu4Var;
            }
        }
        int i2 = this.e;
        this.f.f(5).i(j);
        this.e += 2;
        return k(new gu4(i2, 5, null, null, null, j, i));
    }

    public gu4 c(int i, String str, String str2, String str3) {
        int iHashCode = ((str.hashCode() * str2.hashCode() * str3.hashCode()) + i) & Integer.MAX_VALUE;
        gu4[] gu4VarArr = this.d;
        for (gu4 gu4Var = gu4VarArr[iHashCode % gu4VarArr.length]; gu4Var != null; gu4Var = gu4Var.i) {
            if (gu4Var.b == i && gu4Var.h == iHashCode && gu4Var.c.equals(str) && gu4Var.d.equals(str2) && gu4Var.e.equals(str3)) {
                return gu4Var;
            }
        }
        this.f.e(i, f(7, str).a, d(str2, str3));
        int i2 = this.e;
        this.e = i2 + 1;
        return k(new gu4(i2, i, str, str2, str3, 0L, iHashCode));
    }

    public int d(String str, String str2) {
        int iHashCode = ((str.hashCode() * str2.hashCode()) + 12) & Integer.MAX_VALUE;
        gu4[] gu4VarArr = this.d;
        for (gu4 gu4Var = gu4VarArr[iHashCode % gu4VarArr.length]; gu4Var != null; gu4Var = gu4Var.i) {
            if (gu4Var.b == 12 && gu4Var.h == iHashCode && gu4Var.d.equals(str) && gu4Var.e.equals(str2)) {
                return gu4Var.a;
            }
        }
        this.f.e(12, e(str), e(str2));
        int i = this.e;
        this.e = i + 1;
        return k(new gu4(i, 12, null, str, str2, 0L, iHashCode)).a;
    }

    public int e(String str) {
        int iHashCode = (str.hashCode() + 1) & Integer.MAX_VALUE;
        gu4[] gu4VarArr = this.d;
        for (gu4 gu4Var = gu4VarArr[iHashCode % gu4VarArr.length]; gu4Var != null; gu4Var = gu4Var.i) {
            if (gu4Var.b == 1 && gu4Var.h == iHashCode && gu4Var.e.equals(str)) {
                return gu4Var.a;
            }
        }
        this.f.f(1).k(str);
        int i = this.e;
        this.e = i + 1;
        return k(new gu4(i, 1, null, null, str, 0L, iHashCode)).a;
    }

    public gu4 f(int i, String str) {
        int iHashCode = (str.hashCode() + i) & Integer.MAX_VALUE;
        gu4[] gu4VarArr = this.d;
        for (gu4 gu4Var = gu4VarArr[iHashCode % gu4VarArr.length]; gu4Var != null; gu4Var = gu4Var.i) {
            if (gu4Var.b == i && gu4Var.h == iHashCode && gu4Var.e.equals(str)) {
                return gu4Var;
            }
        }
        this.f.d(i, e(str));
        int i2 = this.e;
        this.e = i2 + 1;
        return k(new gu4(i2, i, null, null, str, 0L, iHashCode));
    }

    public int g(int i, int i2) {
        long j;
        long j2;
        if (i < i2) {
            j = i;
            j2 = i2;
        } else {
            j = i2;
            j2 = i;
        }
        long j3 = j | (j2 << 32);
        int i3 = (i + 130 + i2) & Integer.MAX_VALUE;
        gu4[] gu4VarArr = this.d;
        for (gu4 gu4Var = gu4VarArr[i3 % gu4VarArr.length]; gu4Var != null; gu4Var = gu4Var.i) {
            if (gu4Var.b == 130 && gu4Var.h == i3 && gu4Var.f == j3) {
                return gu4Var.g;
            }
        }
        gu4[] gu4VarArr2 = this.h;
        int iH = h(this.a.a(gu4VarArr2[i].e, gu4VarArr2[i2].e));
        k(new gu4(this.g, 130, null, null, null, j3, i3)).g = iH;
        return iH;
    }

    public int h(String str) {
        int iHashCode = (str.hashCode() + 128) & Integer.MAX_VALUE;
        gu4[] gu4VarArr = this.d;
        for (gu4 gu4Var = gu4VarArr[iHashCode % gu4VarArr.length]; gu4Var != null; gu4Var = gu4Var.i) {
            if (gu4Var.b == 128 && gu4Var.h == iHashCode && gu4Var.e.equals(str)) {
                return gu4Var.a;
            }
        }
        return i(new gu4(this.g, 128, null, null, str, 0L, iHashCode));
    }

    public final int i(gu4 gu4Var) {
        gu4[] gu4VarArr = this.h;
        if (gu4VarArr == null) {
            gu4VarArr = new gu4[16];
            this.h = gu4VarArr;
        }
        if (this.g == gu4VarArr.length) {
            gu4[] gu4VarArr2 = new gu4[gu4VarArr.length * 2];
            System.arraycopy(gu4VarArr, 0, gu4VarArr2, 0, gu4VarArr.length);
            this.h = gu4VarArr2;
            gu4VarArr = gu4VarArr2;
        }
        int i = this.g;
        this.g = i + 1;
        gu4VarArr[i] = gu4Var;
        return k(gu4Var).a;
    }

    public int j(String str, int i) {
        int iHashCode = (str.hashCode() + 129 + i) & Integer.MAX_VALUE;
        gu4[] gu4VarArr = this.d;
        for (gu4 gu4Var = gu4VarArr[iHashCode % gu4VarArr.length]; gu4Var != null; gu4Var = gu4Var.i) {
            if (gu4Var.b == 129 && gu4Var.h == iHashCode && gu4Var.f == i && gu4Var.e.equals(str)) {
                return gu4Var.a;
            }
        }
        return i(new gu4(this.g, 129, null, null, str, i, iHashCode));
    }

    public final gu4 k(gu4 gu4Var) {
        int i = this.c;
        gu4[] gu4VarArr = this.d;
        if (i > (gu4VarArr.length * 3) / 4) {
            int length = gu4VarArr.length;
            int i2 = (length * 2) + 1;
            gu4[] gu4VarArr2 = new gu4[i2];
            for (int i3 = length - 1; i3 >= 0; i3--) {
                gu4 gu4Var2 = this.d[i3];
                while (gu4Var2 != null) {
                    int i4 = gu4Var2.h % i2;
                    gu4 gu4Var3 = gu4Var2.i;
                    gu4Var2.i = gu4VarArr2[i4];
                    gu4VarArr2[i4] = gu4Var2;
                    gu4Var2 = gu4Var3;
                }
            }
            this.d = gu4VarArr2;
            gu4VarArr = gu4VarArr2;
        }
        this.c++;
        int length2 = gu4Var.h % gu4VarArr.length;
        gu4Var.i = gu4VarArr[length2];
        gu4VarArr[length2] = gu4Var;
        return gu4Var;
    }

    public int l(int i, String str) {
        this.b = str;
        return f(7, str).a;
    }
}
