package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ex1 {
    public final dx1 a;
    public final int[] b;

    public ex1(dx1 dx1Var, int[] iArr) {
        if (iArr.length == 0) {
            ce4.a();
            throw null;
        }
        this.a = dx1Var;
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

    public ex1 a(ex1 ex1Var) {
        if (!this.a.equals(ex1Var.a)) {
            xm5.a("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (e()) {
            return ex1Var;
        }
        if (ex1Var.e()) {
            return this;
        }
        int[] iArr = this.b;
        int[] iArr2 = ex1Var.b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = dx1.a(iArr2[i - length], iArr[i]);
        }
        return new ex1(this.a, iArr3);
    }

    public int b(int i) {
        if (i == 0) {
            return c(0);
        }
        int[] iArr = this.b;
        if (i == 1) {
            int iA = 0;
            for (int i2 : iArr) {
                iA = dx1.a(iA, i2);
            }
            return iA;
        }
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i3 = 1; i3 < length; i3++) {
            iA2 = dx1.a(this.a.j(i, iA2), this.b[i3]);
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

    public ex1 f(int i) {
        if (i == 0) {
            return this.a.g();
        }
        if (i == 1) {
            return this;
        }
        int length = this.b.length;
        int[] iArr = new int[length];
        int i2 = 0;
        while (true) {
            dx1 dx1Var = this.a;
            if (i2 >= length) {
                return new ex1(dx1Var, iArr);
            }
            iArr[i2] = dx1Var.j(this.b[i2], i);
            i2++;
        }
    }

    public ex1 g(ex1 ex1Var) {
        if (!this.a.equals(ex1Var.a)) {
            xm5.a("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (e() || ex1Var.e()) {
            return this.a.g();
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = ex1Var.b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = dx1.a(iArr3[i4], this.a.j(i2, iArr2[i3]));
            }
        }
        return new ex1(this.a, iArr3);
    }

    public ex1 h(int i, int i2) {
        if (i < 0) {
            ce4.a();
            return null;
        }
        if (i2 == 0) {
            return this.a.g();
        }
        int length = this.b.length;
        int[] iArr = new int[i + length];
        int i3 = 0;
        while (true) {
            dx1 dx1Var = this.a;
            if (i3 >= length) {
                return new ex1(dx1Var, iArr);
            }
            iArr[i3] = dx1Var.j(this.b[i3], i2);
            i3++;
        }
    }

    public String toString() {
        if (e()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(d() * 8);
        for (int iD = d(); iD >= 0; iD--) {
            int iC = c(iD);
            if (iC != 0) {
                if (iC < 0) {
                    if (iD == d()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    iC = -iC;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iD == 0 || iC != 1) {
                    int i = this.a.i(iC);
                    if (i == 0) {
                        sb.append('1');
                    } else if (i == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(i);
                    }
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
