package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qf0$b {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final /* synthetic */ qf0 j;

    public qf0$b(qf0 qf0Var, int i, int i2) {
        this.j = qf0Var;
        this.a = i;
        this.b = i2;
        c();
    }

    public final boolean a() {
        return e() > 1;
    }

    public final int b() {
        int iF = f();
        qf0 qf0Var = this.j;
        int[] iArr = qf0Var.a;
        int[] iArr2 = qf0Var.b;
        qf0.e(iArr, iF, this.a, this.b);
        Arrays.sort(iArr, this.a, this.b + 1);
        qf0.e(iArr, iF, this.a, this.b);
        int i = this.c / 2;
        int i2 = this.a;
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            if (i2 > i4) {
                return this.a;
            }
            i3 += iArr2[iArr[i2]];
            if (i3 >= i) {
                return Math.min(i4 - 1, i2);
            }
            i2++;
        }
    }

    public final void c() {
        qf0 qf0Var = this.j;
        int[] iArr = qf0Var.a;
        int[] iArr2 = qf0Var.b;
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MIN_VALUE;
        int i5 = 0;
        int i6 = Integer.MAX_VALUE;
        int i7 = Integer.MAX_VALUE;
        for (int i8 = this.a; i8 <= this.b; i8++) {
            int i9 = iArr[i8];
            i5 += iArr2[i9];
            int iK = qf0.k(i9);
            int iJ = qf0.j(i9);
            int i10 = qf0.i(i9);
            if (iK > i2) {
                i2 = iK;
            }
            if (iK < i) {
                i = iK;
            }
            if (iJ > i3) {
                i3 = iJ;
            }
            if (iJ < i6) {
                i6 = iJ;
            }
            if (i10 > i4) {
                i4 = i10;
            }
            if (i10 < i7) {
                i7 = i10;
            }
        }
        this.d = i;
        this.e = i2;
        this.f = i6;
        this.g = i3;
        this.h = i7;
        this.i = i4;
        this.c = i5;
    }

    public final hp3$e d() {
        qf0 qf0Var = this.j;
        int[] iArr = qf0Var.a;
        int[] iArr2 = qf0Var.b;
        int iK = 0;
        int i = 0;
        int iJ = 0;
        int i2 = 0;
        for (int i3 = this.a; i3 <= this.b; i3++) {
            int i4 = iArr[i3];
            int i5 = iArr2[i4];
            i += i5;
            iK += qf0.k(i4) * i5;
            iJ += qf0.j(i4) * i5;
            i2 += i5 * qf0.i(i4);
        }
        float f = i;
        return new hp3$e(qf0.b(Math.round(iK / f), Math.round(iJ / f), Math.round(i2 / f)), i);
    }

    public final int e() {
        return (this.b + 1) - this.a;
    }

    public final int f() {
        int i = this.e - this.d;
        int i2 = this.g - this.f;
        int i3 = this.i - this.h;
        if (i < i2 || i < i3) {
            return (i2 < i || i2 < i3) ? -1 : -2;
        }
        return -3;
    }

    public final int g() {
        return ((this.e - this.d) + 1) * ((this.g - this.f) + 1) * ((this.i - this.h) + 1);
    }

    public final qf0$b h() {
        if (!a()) {
            uk5.a("Can not split a box with only 1 color");
            return null;
        }
        int iB = b();
        qf0$b qf0_b = new qf0$b(this.j, iB + 1, this.b);
        this.b = iB;
        c();
        return qf0_b;
    }
}
