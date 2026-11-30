package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jb4 implements g25 {
    public zr1 A;
    public zr1 B;
    public long C;
    public boolean E;
    public long F;
    public boolean G;
    public final hb4 a;
    public final f41 d;
    public final e41$a e;
    public jb4$d f;
    public zr1 g;
    public x31 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean w;
    public boolean z;
    public final jb4$b b = new jb4$b();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public g25$a[] o = new g25$a[1000];
    public final jk4 c = new jk4(new ib4());
    public long t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public boolean y = true;
    public boolean x = true;
    public boolean D = true;

    public jb4(c9 c9Var, f41 f41Var, e41$a e41_a) {
        this.d = f41Var;
        this.e = e41_a;
        this.a = new hb4(c9Var);
    }

    public static /* synthetic */ void h(jb4$c jb4_c) {
        jb4_c.b.release();
    }

    public static jb4 l(c9 c9Var, f41 f41Var, e41$a e41_a) {
        return new jb4(c9Var, (f41) fw3.n(f41Var), (e41$a) fw3.n(e41_a));
    }

    public final int A(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized int B(long j, boolean z) throws Throwable {
        Throwable th;
        try {
            try {
                int iA = A(this.s);
                if (!E() || j < this.n[iA]) {
                    return 0;
                }
                if (j <= this.v || !z) {
                    int iT = t(iA, this.p - this.s, j, true);
                    if (iT == -1) {
                        return 0;
                    }
                    return iT;
                }
                try {
                    return this.p - this.s;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    public final synchronized zr1 C() {
        return this.y ? null : this.B;
    }

    public final int D() {
        return this.q + this.p;
    }

    public final boolean E() {
        return this.s != this.p;
    }

    public final synchronized boolean F() {
        return this.w;
    }

    public synchronized boolean G(boolean z) {
        zr1 zr1Var;
        boolean z2 = true;
        if (E()) {
            if (((jb4$c) this.c.e(z())).a != this.g) {
                return true;
            }
            return H(A(this.s));
        }
        if (!z && !this.w && ((zr1Var = this.B) == null || zr1Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean H(int i) {
        x31 x31Var = this.h;
        if (x31Var == null || x31Var.getState() == 4) {
            return true;
        }
        return (this.m[i] & 1073741824) == 0 && this.h.b();
    }

    public void I() throws x31$a {
        x31 x31Var = this.h;
        if (x31Var != null && x31Var.getState() == 1) {
            throw ((x31$a) fw3.n(this.h.c()));
        }
    }

    public final void J(zr1 zr1Var, bs1 bs1Var) {
        zr1 zr1Var2 = this.g;
        boolean z = zr1Var2 == null;
        w31 w31Var = zr1Var2 == null ? null : zr1Var2.s;
        this.g = zr1Var;
        w31 w31Var2 = zr1Var.s;
        f41 f41Var = this.d;
        bs1Var.b = f41Var != null ? zr1Var.c(f41Var.c(zr1Var)) : zr1Var;
        bs1Var.a = this.h;
        if (this.d == null) {
            return;
        }
        if (z || !Objects.equals(w31Var, w31Var2)) {
            x31 x31Var = this.h;
            x31 x31VarA = this.d.a(this.e, zr1Var);
            this.h = x31VarA;
            bs1Var.a = x31VarA;
            if (x31Var != null) {
                x31Var.f(this.e);
            }
        }
    }

    public final synchronized int K(bs1 bs1Var, ip0 ip0Var, boolean z, boolean z2, jb4$b jb4_b) {
        try {
            ip0Var.e = false;
            if (!E()) {
                if (!z2 && !this.w) {
                    zr1 zr1Var = this.B;
                    if (zr1Var == null || (!z && zr1Var == this.g)) {
                        return -3;
                    }
                    J((zr1) fw3.n(zr1Var), bs1Var);
                    return -5;
                }
                ip0Var.n(4);
                ip0Var.f = Long.MIN_VALUE;
                return -4;
            }
            zr1 zr1Var2 = ((jb4$c) this.c.e(z())).a;
            if (!z && zr1Var2 == this.g) {
                int iA = A(this.s);
                if (!H(iA)) {
                    ip0Var.e = true;
                    return -3;
                }
                ip0Var.n(this.m[iA]);
                if (this.s == this.p - 1 && (z2 || this.w)) {
                    ip0Var.e(536870912);
                }
                ip0Var.f = this.n[iA];
                jb4_b.a = this.l[iA];
                jb4_b.b = this.k[iA];
                jb4_b.c = this.o[iA];
                return -4;
            }
            J(zr1Var2, bs1Var);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void L() {
        q();
        O();
    }

    public int M(bs1 bs1Var, ip0 ip0Var, int i, boolean z) {
        int iK = K(bs1Var, ip0Var, (i & 2) != 0, z, this.b);
        if (iK == -4 && !ip0Var.i()) {
            boolean z2 = (i & 1) != 0;
            if ((i & 4) == 0) {
                hb4 hb4Var = this.a;
                if (z2) {
                    hb4Var.e(ip0Var, this.b);
                } else {
                    hb4Var.l(ip0Var, this.b);
                }
            }
            if (!z2) {
                this.s++;
            }
        }
        return iK;
    }

    public void N() {
        Q(true);
        O();
    }

    public final void O() {
        x31 x31Var = this.h;
        if (x31Var != null) {
            x31Var.f(this.e);
            this.h = null;
            this.g = null;
        }
    }

    public final void P() {
        Q(false);
    }

    public void Q(boolean z) {
        this.a.m();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = false;
        this.c.b();
        if (z) {
            this.A = null;
            this.B = null;
            this.y = true;
            this.D = true;
        }
    }

    public final synchronized void R() {
        this.s = 0;
        this.a.n();
    }

    public final synchronized boolean S(int i) {
        R();
        int i2 = this.q;
        if (i >= i2 && i <= this.p + i2) {
            this.t = Long.MIN_VALUE;
            this.s = i - i2;
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[Catch: all -> 0x005b, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x005b, blocks: (B:31:0x0051, B:43:0x0065, B:26:0x0048), top: B:49:0x0001 }] */
    public final synchronized boolean T(long j, boolean z) throws Throwable {
        Throwable th;
        jb4 jb4Var;
        long j2;
        int iS;
        jb4 jb4Var2;
        try {
            try {
                R();
                int iA = A(this.s);
                if (E() && j >= this.n[iA] && (j <= this.v || z)) {
                    boolean z2 = this.D;
                    int i = this.p;
                    if (z2) {
                        try {
                            int i2 = i - this.s;
                            jb4Var = this;
                            j2 = j;
                            try {
                                iS = jb4Var.s(iA, i2, j2, z);
                                jb4Var2 = jb4Var;
                                if (iS == -1) {
                                    return false;
                                }
                                jb4Var2.t = j2;
                                jb4Var2.s += iS;
                                return true;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            jb4Var = this;
                        }
                    } else {
                        j2 = j;
                        try {
                            int i3 = i - this.s;
                            jb4Var2 = this;
                            iS = jb4Var2.t(iA, i3, j2, true);
                            if (iS == -1) {
                                return false;
                            }
                            jb4Var2.t = j2;
                            jb4Var2.s += iS;
                            return true;
                        } catch (Throwable th4) {
                            th = th4;
                            jb4Var = this;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                jb4Var = this;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        th = th;
        throw th;
        return false;
    }

    public final void U(long j) {
        this.t = j;
    }

    public final synchronized boolean V(zr1 zr1Var) {
        try {
            this.y = false;
            if (Objects.equals(zr1Var, this.B)) {
                return false;
            }
            if (this.c.g() || !((jb4$c) this.c.f()).a.equals(zr1Var)) {
                this.B = zr1Var;
            } else {
                zr1Var = ((jb4$c) this.c.f()).a;
                this.B = zr1Var;
            }
            this.D = vz2.a(zr1Var.o, zr1Var.k) & this.D;
            this.E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void W(jb4$d jb4_d) {
        this.f = jb4_d;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void X(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.s + i <= this.p) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z = false;
        }
        fw3.d(z);
        this.s += i;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    @Override // defpackage.g25
    public void b(long j, int i, int i2, int i3, g25$a g25_a) {
        int i4;
        if (this.z) {
            g((zr1) fw3.n(this.A));
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.x) {
            if (!z) {
                return;
            } else {
                this.x = false;
            }
        }
        long j2 = this.F + j;
        if (!this.D) {
            i4 = i;
        } else {
            if (j2 < this.t) {
                return;
            }
            if (i5 == 0) {
                if (!this.E) {
                    nn2.h("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.B);
                    this.E = true;
                }
                i4 = i | 1;
            } else {
                i4 = i;
            }
        }
        if (this.G) {
            if (!z || !i(j2)) {
                return;
            } else {
                this.G = false;
            }
        }
        j(j2, i4, (this.a.d() - ((long) i2)) - ((long) i3), i2, g25_a);
    }

    @Override // defpackage.g25
    public final void c(op3 op3Var, int i, int i2) {
        this.a.p(op3Var, i);
    }

    @Override // defpackage.g25
    public final int f(ln0 ln0Var, int i, boolean z, int i2) {
        return this.a.o(ln0Var, i, z);
    }

    @Override // defpackage.g25
    public final void g(zr1 zr1Var) {
        zr1 zr1VarU = u(zr1Var);
        this.z = false;
        this.A = zr1Var;
        boolean zV = V(zr1VarU);
        jb4$d jb4_d = this.f;
        if (jb4_d == null || !zV) {
            return;
        }
        jb4_d.u(zr1VarU);
    }

    public final synchronized boolean i(long j) {
        if (this.p == 0) {
            return j > this.u;
        }
        if (x() >= j) {
            return false;
        }
        r(this.q + k(j));
        return true;
    }

    public final synchronized void j(long j, int i, long j2, int i2, g25$a g25_a) {
        try {
            int i3 = this.p;
            if (i3 > 0) {
                int iA = A(i3 - 1);
                fw3.d(this.k[iA] + ((long) this.l[iA]) <= j2);
            }
            this.w = (536870912 & i) != 0;
            this.v = Math.max(this.v, j);
            int iA2 = A(this.p);
            this.n[iA2] = j;
            this.k[iA2] = j2;
            this.l[iA2] = i2;
            this.m[iA2] = i;
            this.o[iA2] = g25_a;
            this.j[iA2] = this.C;
            if (this.c.g() || !((jb4$c) this.c.f()).a.equals(this.B)) {
                zr1 zr1Var = (zr1) fw3.n(this.B);
                f41 f41Var = this.d;
                this.c.a(D(), new jb4$c(zr1Var, f41Var != null ? f41Var.d(this.e, zr1Var) : f41$b.a, null));
            }
            int i4 = this.p + 1;
            this.p = i4;
            int i5 = this.i;
            if (i4 == i5) {
                int i6 = i5 + 1000;
                long[] jArr = new long[i6];
                long[] jArr2 = new long[i6];
                long[] jArr3 = new long[i6];
                int[] iArr = new int[i6];
                int[] iArr2 = new int[i6];
                g25$a[] g25_aArr = new g25$a[i6];
                int i7 = this.r;
                int i8 = i5 - i7;
                System.arraycopy(this.k, i7, jArr2, 0, i8);
                System.arraycopy(this.n, this.r, jArr3, 0, i8);
                System.arraycopy(this.m, this.r, iArr, 0, i8);
                System.arraycopy(this.l, this.r, iArr2, 0, i8);
                System.arraycopy(this.o, this.r, g25_aArr, 0, i8);
                System.arraycopy(this.j, this.r, jArr, 0, i8);
                int i9 = this.r;
                System.arraycopy(this.k, 0, jArr2, i8, i9);
                System.arraycopy(this.n, 0, jArr3, i8, i9);
                System.arraycopy(this.m, 0, iArr, i8, i9);
                System.arraycopy(this.l, 0, iArr2, i8, i9);
                System.arraycopy(this.o, 0, g25_aArr, i8, i9);
                System.arraycopy(this.j, 0, jArr, i8, i9);
                this.k = jArr2;
                this.n = jArr3;
                this.m = iArr;
                this.l = iArr2;
                this.o = g25_aArr;
                this.j = jArr;
                this.r = 0;
                this.i = i6;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int k(long j) {
        int i = this.p;
        int iA = A(i - 1);
        while (i > this.s && this.n[iA] >= j) {
            i--;
            iA--;
            if (iA == -1) {
                iA = this.i - 1;
            }
        }
        return i;
    }

    public final synchronized long m(long j, boolean z, boolean z2) throws Throwable {
        Throwable th;
        try {
            try {
                int i = this.p;
                if (i != 0) {
                    long[] jArr = this.n;
                    int i2 = this.r;
                    if (j >= jArr[i2]) {
                        if (z2) {
                            try {
                                int i3 = this.s;
                                if (i3 != i) {
                                    i = i3 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int iT = t(i2, i, j, z);
                        if (iT == -1) {
                            return -1L;
                        }
                        return o(iT);
                    }
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public final synchronized long n() {
        int i = this.p;
        if (i == 0) {
            return -1L;
        }
        return o(i);
    }

    public final long o(int i) {
        this.u = Math.max(this.u, y(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        if (i5 < 0) {
            this.s = 0;
        }
        this.c.d(i2);
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i6 = this.r;
        if (i6 == 0) {
            i6 = this.i;
        }
        int i7 = i6 - 1;
        return this.k[i7] + ((long) this.l[i7]);
    }

    public final void p(long j, boolean z, boolean z2) {
        this.a.b(m(j, z, z2));
    }

    public final void q() {
        this.a.b(n());
    }

    public final long r(int i) {
        int iD = D() - i;
        boolean z = false;
        fw3.d(iD >= 0 && iD <= this.p - this.s);
        int i2 = this.p - iD;
        this.p = i2;
        this.v = Math.max(this.u, y(i2));
        if (iD == 0 && this.w) {
            z = true;
        }
        this.w = z;
        this.c.c(i);
        int i3 = this.p;
        if (i3 == 0) {
            return 0L;
        }
        int iA = A(i3 - 1);
        return this.k[iA] + ((long) this.l[iA]);
    }

    public final int s(int i, int i2, long j, boolean z) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.n[i] >= j) {
                return i3;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        if (z) {
            return i2;
        }
        return -1;
    }

    public final int t(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public zr1 u(zr1 zr1Var) {
        return (this.F == 0 || zr1Var.t == Long.MAX_VALUE) ? zr1Var : zr1Var.b().C0(zr1Var.t + this.F).P();
    }

    public final int v() {
        return this.q;
    }

    public final synchronized long w() {
        return this.v;
    }

    public final synchronized long x() {
        return Math.max(this.u, y(this.s));
    }

    public final long y(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iA = A(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.n[iA]);
            if ((this.m[iA] & 1) != 0) {
                return jMax;
            }
            iA--;
            if (iA == -1) {
                iA = this.i - 1;
            }
        }
        return jMax;
    }

    public final int z() {
        return this.q + this.s;
    }
}
