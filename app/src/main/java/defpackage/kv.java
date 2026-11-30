package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kv implements pn0 {
    public final hv a;
    public final pn0 b;
    public final pn0 c;
    public final pn0 d;
    public final qv e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public Uri i;
    public un0 j;
    public un0 k;
    public pn0 l;
    public long m;
    public long n;
    public long o;
    public rv p;
    public boolean q;
    public boolean r;
    public long s;
    public long t;

    public kv(hv hvVar, pn0 pn0Var, pn0 pn0Var2, on0 on0Var, qv qvVar, int i, px3 px3Var, int i2, kv$b kv_b) {
        this.a = hvVar;
        this.b = pn0Var2;
        this.e = qvVar == null ? qv.a : qvVar;
        this.f = (i & 1) != 0;
        this.g = (i & 2) != 0;
        this.h = (i & 4) != 0;
        if (pn0Var != null) {
            this.d = pn0Var;
            this.c = on0Var != null ? new uw4(pn0Var, on0Var) : null;
        } else {
            this.d = nt3.a;
            this.c = null;
        }
    }

    public static Uri q(hv hvVar, String str, Uri uri) {
        Uri uriB = ik0.b(hvVar.b(str));
        return uriB != null ? uriB : uri;
    }

    public final int A(un0 un0Var) {
        if (this.g && this.q) {
            return 0;
        }
        return (this.h && un0Var.h == -1) ? 1 : -1;
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) {
        long jA;
        try {
            String strB = this.e.b(un0Var);
            un0 un0VarA = un0Var.a().f(strB).a();
            this.j = un0VarA;
            this.i = q(this.a, strB, un0VarA.a);
            this.n = un0Var.g;
            int iA = A(un0Var);
            boolean z = iA != -1;
            this.r = z;
            if (z) {
                x(iA);
            }
            if (this.r) {
                this.o = -1L;
                jA = -1;
            } else {
                jA = ik0.a(this.a.b(strB));
                this.o = jA;
                if (jA != -1) {
                    jA -= un0Var.g;
                    this.o = jA;
                    if (jA < 0) {
                        throw new rn0(2008);
                    }
                }
            }
            long j = un0Var.h;
            if (j != -1) {
                jA = jA == -1 ? j : Math.min(jA, j);
                this.o = jA;
            }
            if (jA > 0 || jA == -1) {
                y(un0VarA, false);
            }
            long j2 = un0Var.h;
            return j2 != -1 ? j2 : this.o;
        } catch (Throwable th) {
            r(th);
            throw th;
        }
    }

    @Override // defpackage.pn0
    public void close() {
        this.j = null;
        this.i = null;
        this.n = 0L;
        w();
        try {
            p();
        } catch (Throwable th) {
            r(th);
            throw th;
        }
    }

    @Override // defpackage.pn0
    public Map f() {
        return u() ? this.d.f() : Collections.EMPTY_MAP;
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        return this.i;
    }

    @Override // defpackage.pn0
    public void i(s25 s25Var) {
        fw3.n(s25Var);
        this.b.i(s25Var);
        this.d.i(s25Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        pn0 pn0Var = this.l;
        if (pn0Var == null) {
            return;
        }
        try {
            pn0Var.close();
        } finally {
            this.k = null;
            this.l = null;
            rv rvVar = this.p;
            if (rvVar != null) {
                this.a.c(rvVar);
                this.p = null;
            }
        }
    }

    public final void r(Throwable th) {
        if (t() || (th instanceof hv$a)) {
            this.q = true;
        }
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.o == 0) {
            return -1;
        }
        un0 un0Var = (un0) fw3.n(this.j);
        un0 un0Var2 = (un0) fw3.n(this.k);
        try {
            if (this.n >= this.t) {
                y(un0Var, true);
            }
            int i3 = ((pn0) fw3.n(this.l)).read(bArr, i, i2);
            if (i3 == -1) {
                if (u()) {
                    long j = un0Var2.h;
                    if (j == -1 || this.m < j) {
                        z((String) f85.h(un0Var.i));
                        return i3;
                    }
                }
                long j2 = this.o;
                if (j2 <= 0) {
                    if (j2 == -1) {
                    }
                }
                p();
                y(un0Var, false);
                return read(bArr, i, i2);
            }
            if (t()) {
                this.s += (long) i3;
            }
            long j3 = i3;
            this.n += j3;
            this.m += j3;
            long j4 = this.o;
            if (j4 != -1) {
                this.o = j4 - j3;
                return i3;
            }
            return i3;
        } catch (Throwable th) {
            r(th);
            throw th;
        }
    }

    public final boolean s() {
        return this.l == this.d;
    }

    public final boolean t() {
        return this.l == this.b;
    }

    public final boolean u() {
        return !t();
    }

    public final boolean v() {
        return this.l == this.c;
    }

    public final void y(un0 un0Var, boolean z) throws InterruptedIOException {
        rv rvVarF;
        long jMin;
        un0 un0VarA;
        pn0 pn0Var;
        String str = (String) f85.h(un0Var.i);
        if (this.r) {
            rvVarF = null;
        } else {
            boolean z2 = this.f;
            hv hvVar = this.a;
            if (z2) {
                try {
                    rvVarF = hvVar.f(str, this.n, this.o);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
            } else {
                rvVarF = hvVar.d(str, this.n, this.o);
            }
        }
        if (rvVarF == null) {
            pn0Var = this.d;
            un0VarA = un0Var.a().h(this.n).g(this.o).a();
        } else if (rvVarF.d) {
            Uri uriFromFile = Uri.fromFile((File) f85.h(rvVarF.e));
            long j = rvVarF.b;
            long j2 = this.n - j;
            long jMin2 = rvVarF.c - j2;
            long j3 = this.o;
            if (j3 != -1) {
                jMin2 = Math.min(jMin2, j3);
            }
            un0VarA = un0Var.a().i(uriFromFile).k(j).h(j2).g(jMin2).a();
            pn0Var = this.b;
        } else {
            if (rvVarF.c()) {
                jMin = this.o;
            } else {
                jMin = rvVarF.c;
                long j4 = this.o;
                if (j4 != -1) {
                    jMin = Math.min(jMin, j4);
                }
            }
            un0VarA = un0Var.a().h(this.n).g(jMin).a();
            pn0Var = this.c;
            if (pn0Var == null) {
                pn0Var = this.d;
                this.a.c(rvVarF);
                rvVarF = null;
            }
        }
        this.t = (this.r || pn0Var != this.d) ? Long.MAX_VALUE : this.n + 102400;
        if (z) {
            fw3.s(s());
            if (pn0Var == this.d) {
                return;
            }
            try {
                p();
            } catch (Throwable th) {
                if (((rv) f85.h(rvVarF)).b()) {
                    this.a.c(rvVarF);
                }
                throw th;
            }
        }
        if (rvVarF != null && rvVarF.b()) {
            this.p = rvVarF;
        }
        this.l = pn0Var;
        this.k = un0VarA;
        this.m = 0L;
        long jA = pn0Var.a(un0VarA);
        jk0 jk0Var = new jk0();
        if (un0VarA.h == -1 && jA != -1) {
            this.o = jA;
            jk0.g(jk0Var, this.n + jA);
        }
        if (u()) {
            Uri uri = pn0Var.getUri();
            this.i = uri;
            jk0.h(jk0Var, un0Var.a.equals(uri) ? null : this.i);
        }
        if (v()) {
            this.a.h(str, jk0Var);
        }
    }

    public final void z(String str) {
        this.o = 0L;
        if (v()) {
            jk0 jk0Var = new jk0();
            jk0.g(jk0Var, this.n);
            this.a.h(str, jk0Var);
        }
    }

    public final void w() {
    }

    public final void x(int i) {
    }

    public /* synthetic */ kv(hv hvVar, pn0 pn0Var, pn0 pn0Var2, on0 on0Var, qv qvVar, int i, px3 px3Var, int i2, kv$b kv_b, kv$a kv_a) {
        this(hvVar, pn0Var, pn0Var2, on0Var, qvVar, i, px3Var, i2, kv_b);
    }
}
