package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class io implements xc1 {
    public final d25 a;
    public final int b;
    public final int[] c;
    public final int d;
    public final zr1[] e;
    public final long[] f;
    public int g;
    public boolean h;

    public io(d25 d25Var, int[] iArr, int i) {
        zr1[] zr1VarArr;
        fw3.s(iArr.length > 0);
        this.d = i;
        this.a = (d25) fw3.n(d25Var);
        int length = iArr.length;
        this.b = length;
        this.e = new zr1[length];
        int i2 = 0;
        while (true) {
            int length2 = iArr.length;
            zr1VarArr = this.e;
            if (i2 >= length2) {
                break;
            }
            zr1VarArr[i2] = d25Var.a(iArr[i2]);
            i2++;
        }
        Arrays.sort(zr1VarArr, new ho());
        this.c = new int[this.b];
        int i3 = 0;
        while (true) {
            int i4 = this.b;
            if (i3 >= i4) {
                this.f = new long[i4];
                this.h = false;
                return;
            } else {
                this.c[i3] = d25Var.b(this.e[i3]);
                i3++;
            }
        }
    }

    public static /* synthetic */ int m(zr1 zr1Var, zr1 zr1Var2) {
        return zr1Var2.j - zr1Var.j;
    }

    @Override // defpackage.i25
    public final zr1 a(int i) {
        return this.e[i];
    }

    @Override // defpackage.i25
    public final int b(int i) {
        return this.c[i];
    }

    @Override // defpackage.i25
    public final int c(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.i25
    public final d25 d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            io ioVar = (io) obj;
            if (this.a.equals(ioVar.a) && Arrays.equals(this.c, ioVar.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.g;
        if (i != 0) {
            return i;
        }
        int iIdentityHashCode = (System.identityHashCode(this.a) * 31) + Arrays.hashCode(this.c);
        this.g = iIdentityHashCode;
        return iIdentityHashCode;
    }

    @Override // defpackage.xc1
    public void i(boolean z) {
        this.h = z;
    }

    @Override // defpackage.xc1
    public final zr1 k() {
        return this.e[f()];
    }

    @Override // defpackage.i25
    public final int length() {
        return this.c.length;
    }

    @Override // defpackage.xc1
    public void e() {
    }

    @Override // defpackage.xc1
    public void j() {
    }

    @Override // defpackage.xc1
    public void g(float f) {
    }
}
