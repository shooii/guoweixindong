package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tp0 implements c9 {
    public final boolean a;
    public final int b;
    public final byte[] c;
    public int d;
    public int e;
    public int f;
    public b9[] g;

    public tp0(boolean z, int i, int i2) {
        fw3.d(i > 0);
        fw3.d(i2 >= 0);
        this.a = z;
        this.b = i;
        this.f = i2;
        this.g = new b9[i2 + 100];
        if (i2 <= 0) {
            this.c = null;
            return;
        }
        this.c = new byte[i2 * i];
        for (int i3 = 0; i3 < i2; i3++) {
            this.g[i3] = new b9(this.c, i3 * i);
        }
    }

    @Override // defpackage.c9
    public synchronized void a(c9$a c9_a) {
        while (c9_a != null) {
            try {
                b9[] b9VarArr = this.g;
                int i = this.f;
                this.f = i + 1;
                b9VarArr[i] = c9_a.a();
                this.e--;
                c9_a = c9_a.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    @Override // defpackage.c9
    public synchronized b9 b() {
        b9 b9Var;
        try {
            this.e++;
            int i = this.f;
            if (i > 0) {
                b9[] b9VarArr = this.g;
                int i2 = i - 1;
                this.f = i2;
                b9Var = (b9) fw3.n(b9VarArr[i2]);
                this.g[this.f] = null;
            } else {
                b9Var = new b9(new byte[this.b], 0);
                int i3 = this.e;
                b9[] b9VarArr2 = this.g;
                if (i3 > b9VarArr2.length) {
                    this.g = (b9[]) Arrays.copyOf(b9VarArr2, b9VarArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return b9Var;
    }

    @Override // defpackage.c9
    public synchronized void c(b9 b9Var) {
        b9[] b9VarArr = this.g;
        int i = this.f;
        this.f = i + 1;
        b9VarArr[i] = b9Var;
        this.e--;
        notifyAll();
    }

    @Override // defpackage.c9
    public synchronized void d() {
        try {
            int i = 0;
            int iMax = Math.max(0, f85.j(this.d, this.b) - this.e);
            int i2 = this.f;
            if (iMax >= i2) {
                return;
            }
            if (this.c != null) {
                int i3 = i2 - 1;
                while (i <= i3) {
                    b9 b9Var = (b9) fw3.n(this.g[i]);
                    if (b9Var.a == this.c) {
                        i++;
                    } else {
                        b9 b9Var2 = (b9) fw3.n(this.g[i3]);
                        if (b9Var2.a != this.c) {
                            i3--;
                        } else {
                            b9[] b9VarArr = this.g;
                            b9VarArr[i] = b9Var2;
                            b9VarArr[i3] = b9Var;
                            i3--;
                            i++;
                        }
                    }
                }
                iMax = Math.max(iMax, i);
                i2 = this.f;
                if (iMax >= i2) {
                    return;
                }
            }
            Arrays.fill(this.g, iMax, i2, (Object) null);
            this.f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.c9
    public int e() {
        return this.b;
    }

    public synchronized void f() {
        if (this.a) {
            g(0);
        }
    }

    public synchronized void g(int i) {
        boolean z = i < this.d;
        this.d = i;
        if (z) {
            d();
        }
    }

    public tp0(boolean z, int i) {
        this(z, i, 0);
    }
}
