package androidx.media3.exoplayer;

import defpackage.c9;
import defpackage.cv2$b;
import defpackage.e25;
import defpackage.fc0;
import defpackage.iz4;
import defpackage.kb4;
import defpackage.m25;
import defpackage.n25;
import defpackage.nn2;
import defpackage.vu2;
import defpackage.vu2$a;
import defpackage.w71;
import defpackage.wu2;
import defpackage.xc1;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l {
    public final vu2 a;
    public final Object b;
    public final kb4[] c;
    public final long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public wu2 h;
    public boolean i;
    public final boolean[] j;
    public final q[] k;
    public final m25 l;
    public final n m;
    public l n;
    public e25 o;
    public n25 p;
    public long q;

    public l(q[] qVarArr, long j, m25 m25Var, c9 c9Var, n nVar, wu2 wu2Var, n25 n25Var, long j2) {
        this.k = qVarArr;
        this.q = j;
        this.l = m25Var;
        this.m = nVar;
        cv2$b cv2_b = wu2Var.a;
        this.b = cv2_b.a;
        this.h = wu2Var;
        this.d = j2;
        this.o = e25.d;
        this.p = n25Var;
        this.c = new kb4[qVarArr.length];
        this.j = new boolean[qVarArr.length];
        this.a = f(cv2_b, nVar, c9Var, wu2Var.b, wu2Var.d, wu2Var.f);
    }

    public static vu2 f(cv2$b cv2_b, n nVar, c9 c9Var, long j, long j2, boolean z) {
        vu2 vu2VarH = nVar.h(cv2_b, c9Var, j);
        return j2 != -9223372036854775807L ? new fc0(vu2VarH, !z, 0L, j2) : vu2VarH;
    }

    public static void y(n nVar, vu2 vu2Var) {
        try {
            if (vu2Var instanceof fc0) {
                nVar.y(((fc0) vu2Var).a);
            } else {
                nVar.y(vu2Var);
            }
        } catch (RuntimeException e) {
            nn2.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public void A(l lVar) {
        if (lVar == this.n) {
            return;
        }
        g();
        this.n = lVar;
        i();
    }

    public void B(long j) {
        this.q = j;
    }

    public long C(long j) {
        return j - m();
    }

    public long D(long j) {
        return j + m();
    }

    public void E() {
        vu2 vu2Var = this.a;
        if (vu2Var instanceof fc0) {
            long j = this.h.d;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            ((fc0) vu2Var).t(0L, j);
        }
    }

    public long a(n25 n25Var, long j, boolean z) {
        return b(n25Var, j, z, new boolean[this.k.length]);
    }

    public long b(n25 n25Var, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= n25Var.a) {
                break;
            }
            boolean[] zArr2 = this.j;
            if (z || !n25Var.b(this.p, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        h(this.c);
        g();
        this.p = n25Var;
        i();
        long jC = this.a.c(n25Var.c, this.j, this.c, zArr, j);
        c(this.c);
        this.g = false;
        int i2 = 0;
        while (true) {
            kb4[] kb4VarArr = this.c;
            if (i2 >= kb4VarArr.length) {
                return jC;
            }
            if (kb4VarArr[i2] != null) {
                fw3.s(n25Var.c(i2));
                if (this.k[i2].f() != -2) {
                    this.g = true;
                }
            } else {
                fw3.s(n25Var.c[i2] == null);
            }
            i2++;
        }
    }

    public final void c(kb4[] kb4VarArr) {
        int i = 0;
        while (true) {
            q[] qVarArr = this.k;
            if (i >= qVarArr.length) {
                return;
            }
            if (qVarArr[i].f() == -2 && this.p.c(i)) {
                kb4VarArr[i] = new w71();
            }
            i++;
        }
    }

    public boolean d(wu2 wu2Var) {
        if (!m.e(this.h.e, wu2Var.e)) {
            return false;
        }
        wu2 wu2Var2 = this.h;
        return wu2Var2.b == wu2Var.b && wu2Var2.a.equals(wu2Var.a);
    }

    public void e(k kVar) {
        fw3.s(u());
        this.a.b(kVar);
    }

    public final void g() {
        if (!u()) {
            return;
        }
        int i = 0;
        while (true) {
            n25 n25Var = this.p;
            if (i >= n25Var.a) {
                return;
            }
            boolean zC = n25Var.c(i);
            xc1 xc1Var = this.p.c[i];
            if (zC && xc1Var != null) {
                xc1Var.e();
            }
            i++;
        }
    }

    public final void h(kb4[] kb4VarArr) {
        int i = 0;
        while (true) {
            q[] qVarArr = this.k;
            if (i >= qVarArr.length) {
                return;
            }
            if (qVarArr[i].f() == -2) {
                kb4VarArr[i] = null;
            }
            i++;
        }
    }

    public final void i() {
        if (!u()) {
            return;
        }
        int i = 0;
        while (true) {
            n25 n25Var = this.p;
            if (i >= n25Var.a) {
                return;
            }
            boolean zC = n25Var.c(i);
            xc1 xc1Var = this.p.c[i];
            if (zC && xc1Var != null) {
                xc1Var.j();
            }
            i++;
        }
    }

    public long j() {
        if (!this.f) {
            return this.h.b;
        }
        long jR = this.g ? this.a.r() : Long.MIN_VALUE;
        return jR == Long.MIN_VALUE ? this.h.e : jR;
    }

    public l k() {
        return this.n;
    }

    public long l() {
        if (this.f) {
            return this.a.d();
        }
        return 0L;
    }

    public long m() {
        return this.q;
    }

    public long n() {
        return this.h.b + this.q;
    }

    public e25 o() {
        return this.o;
    }

    public n25 p() {
        return this.p;
    }

    public void q(float f, iz4 iz4Var, boolean z) {
        this.f = true;
        this.o = this.a.p();
        n25 n25VarZ = z(f, iz4Var, z);
        wu2 wu2Var = this.h;
        long jMax = wu2Var.b;
        long j = wu2Var.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = a(n25VarZ, jMax, false);
        long j2 = this.q;
        wu2 wu2Var2 = this.h;
        this.q = j2 + (wu2Var2.b - jA);
        this.h = wu2Var2.b(jA);
    }

    public boolean r() {
        try {
            if (this.f) {
                for (kb4 kb4Var : this.c) {
                    if (kb4Var != null) {
                        kb4Var.a();
                    }
                }
            } else {
                this.a.l();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    public boolean s() {
        if (this.f) {
            return !this.g || this.a.r() == Long.MIN_VALUE;
        }
        return false;
    }

    public boolean t() {
        if (this.f) {
            return s() || j() - this.h.b >= this.d;
        }
        return false;
    }

    public final boolean u() {
        return this.n == null;
    }

    public void v(vu2$a vu2_a, long j) {
        this.e = true;
        this.a.o(vu2_a, j);
    }

    public void w(long j) {
        fw3.s(u());
        if (this.f) {
            this.a.v(C(j));
        }
    }

    public void x() {
        g();
        y(this.m, this.a);
    }

    public n25 z(float f, iz4 iz4Var, boolean z) {
        n25 n25VarK = this.l.k(this.k, o(), this.h.a, iz4Var);
        for (int i = 0; i < n25VarK.a; i++) {
            boolean zC = n25VarK.c(i);
            xc1[] xc1VarArr = n25VarK.c;
            boolean z2 = true;
            if (zC) {
                if (xc1VarArr[i] == null && this.k[i].f() != -2) {
                    z2 = false;
                }
                fw3.s(z2);
            } else {
                fw3.s(xc1VarArr[i] == null);
            }
        }
        for (xc1 xc1Var : n25VarK.c) {
            if (xc1Var != null) {
                xc1Var.g(f);
                xc1Var.i(z);
            }
        }
        return n25VarK;
    }
}
