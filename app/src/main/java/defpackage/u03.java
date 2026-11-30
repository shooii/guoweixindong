package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class u03 {
    public final t03 a;
    public final int[] b;

    public u03(t03 t03Var, int[] iArr) {
        if (iArr.length == 0) {
            ce4.a();
            throw null;
        }
        this.a = t03Var;
        int length = iArr.length;
        int i = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.b = iArr;
            return;
        }
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i];
        this.b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
    }

    public u03 a(u03 u03Var) {
        if (!this.a.equals(u03Var.a)) {
            xm5.a("ModulusPolys do not have same ModulusGF field");
            return null;
        }
        if (e()) {
            return u03Var;
        }
        if (u03Var.e()) {
            return this;
        }
        int[] iArr = this.b;
        int[] iArr2 = u03Var.b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        int i = length;
        while (true) {
            int length2 = iArr.length;
            t03 t03Var = this.a;
            if (i >= length2) {
                return new u03(t03Var, iArr3);
            }
            iArr3[i] = t03Var.a(iArr2[i - length], iArr[i]);
            i++;
        }
    }

    public int b(int i) {
        if (i == 0) {
            return c(0);
        }
        int[] iArr = this.b;
        if (i == 1) {
            int iA = 0;
            for (int i2 : iArr) {
                iA = this.a.a(iA, i2);
            }
            return iA;
        }
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i3 = 1; i3 < length; i3++) {
            t03 t03Var = this.a;
            iA2 = t03Var.a(t03Var.i(i, iA2), this.b[i3]);
        }
        return iA2;
    }

    public int c(int i) {
        int[] iArr = this.b;
        return iArr[(iArr.length - 1) - i];
    }

    public int d() {
        return this.b.length - 1;
    }

    public boolean e() {
        return this.b[0] == 0;
    }

    public u03 f(int i) {
        if (i == 0) {
            return this.a.f();
        }
        if (i == 1) {
            return this;
        }
        int length = this.b.length;
        int[] iArr = new int[length];
        int i2 = 0;
        while (true) {
            t03 t03Var = this.a;
            if (i2 >= length) {
                return new u03(t03Var, iArr);
            }
            iArr[i2] = t03Var.i(this.b[i2], i);
            i2++;
        }
    }

    public u03 g(u03 u03Var) {
        if (!this.a.equals(u03Var.a)) {
            xm5.a("ModulusPolys do not have same ModulusGF field");
            return null;
        }
        if (e() || u03Var.e()) {
            return this.a.f();
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = u03Var.b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                t03 t03Var = this.a;
                iArr3[i4] = t03Var.a(iArr3[i4], t03Var.i(i2, iArr2[i3]));
            }
        }
        return new u03(this.a, iArr3);
    }

    public u03 h(int i, int i2) {
        if (i < 0) {
            ce4.a();
            return null;
        }
        if (i2 == 0) {
            return this.a.f();
        }
        int length = this.b.length;
        int[] iArr = new int[i + length];
        int i3 = 0;
        while (true) {
            t03 t03Var = this.a;
            if (i3 >= length) {
                return new u03(t03Var, iArr);
            }
            iArr[i3] = t03Var.i(this.b[i3], i2);
            i3++;
        }
    }

    public u03 i() {
        int length = this.b.length;
        int[] iArr = new int[length];
        int i = 0;
        while (true) {
            t03 t03Var = this.a;
            if (i >= length) {
                return new u03(t03Var, iArr);
            }
            iArr[i] = t03Var.j(0, this.b[i]);
            i++;
        }
    }

    public u03 j(u03 u03Var) {
        if (this.a.equals(u03Var.a)) {
            return u03Var.e() ? this : a(u03Var.i());
        }
        xm5.a("ModulusPolys do not have same ModulusGF field");
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(d() * 8);
        for (int iD = d(); iD >= 0; iD--) {
            int iC = c(iD);
            if (iC != 0) {
                if (iC < 0) {
                    sb.append(" - ");
                    iC = -iC;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iD == 0 || iC != 1) {
                    sb.append(iC);
                }
                if (iD != 0) {
                    if (iD == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iD);
                    }
                }
            }
        }
        return sb.toString();
    }
}
