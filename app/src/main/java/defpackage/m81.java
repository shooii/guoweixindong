package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m81 implements po0$b, hh1$f {
    public static final m81$c z = new m81$c();
    public final m81$e a;
    public final pm4 b;
    public final q81$a c;
    public final rv3 d;
    public final m81$c e;
    public final n81 f;
    public final zx1 g;
    public final zx1 h;
    public final zx1 i;
    public final zx1 j;
    public final AtomicInteger k;
    public fi2 l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public u64 q;
    public qn0 r;
    public boolean s;
    public yx1 t;
    public boolean u;
    public q81 v;
    public po0 w;
    public volatile boolean x;
    public boolean y;

    public m81(zx1 zx1Var, zx1 zx1Var2, zx1 zx1Var3, zx1 zx1Var4, n81 n81Var, q81$a q81_a, rv3 rv3Var, m81$c m81_c) {
        this.a = new m81$e();
        this.b = pm4.a();
        this.k = new AtomicInteger();
        this.g = zx1Var;
        this.h = zx1Var2;
        this.i = zx1Var3;
        this.j = zx1Var4;
        this.f = n81Var;
        this.c = q81_a;
        this.d = rv3Var;
        this.e = m81_c;
    }

    private synchronized void q() {
        if (this.l == null) {
            throw new IllegalArgumentException();
        }
        this.a.clear();
        this.l = null;
        this.v = null;
        this.q = null;
        this.u = false;
        this.x = false;
        this.s = false;
        this.y = false;
        this.w.B(false);
        this.w = null;
        this.t = null;
        this.r = null;
        this.d.a(this);
    }

    public synchronized void a(y64 y64Var, Executor executor) {
        try {
            this.b.c();
            this.a.a(y64Var, executor);
            if (this.s) {
                k(1);
                executor.execute(new m81$b(this, y64Var));
            } else if (this.u) {
                k(1);
                executor.execute(new m81$a(this, y64Var));
            } else {
                cw3.a(!this.x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.po0$b
    public void b(yx1 yx1Var) {
        synchronized (this) {
            this.t = yx1Var;
        }
        n();
    }

    @Override // defpackage.po0$b
    public void c(u64 u64Var, qn0 qn0Var, boolean z2) {
        synchronized (this) {
            this.q = u64Var;
            this.r = qn0Var;
            this.y = z2;
        }
        o();
    }

    @Override // defpackage.hh1$f
    public pm4 d() {
        return this.b;
    }

    @Override // defpackage.po0$b
    public void e(po0 po0Var) {
        j().execute(po0Var);
    }

    public void f(y64 y64Var) {
        try {
            y64Var.b(this.t);
        } catch (Throwable th) {
            throw new hy(th);
        }
    }

    public void g(y64 y64Var) {
        try {
            y64Var.c(this.v, this.r, this.y);
        } catch (Throwable th) {
            throw new hy(th);
        }
    }

    public void h() {
        if (m()) {
            return;
        }
        this.x = true;
        this.w.b();
        this.f.c(this, this.l);
    }

    public void i() {
        q81 q81Var;
        synchronized (this) {
            try {
                this.b.c();
                cw3.a(m(), "Not yet complete!");
                int iDecrementAndGet = this.k.decrementAndGet();
                cw3.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    q81Var = this.v;
                    q();
                } else {
                    q81Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (q81Var != null) {
            q81Var.d();
        }
    }

    public final zx1 j() {
        if (this.n) {
            return this.i;
        }
        return this.o ? this.j : this.h;
    }

    public synchronized void k(int i) {
        q81 q81Var;
        cw3.a(m(), "Not yet complete!");
        if (this.k.getAndAdd(i) == 0 && (q81Var = this.v) != null) {
            q81Var.a();
        }
    }

    public synchronized m81 l(fi2 fi2Var, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.l = fi2Var;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
        return this;
    }

    public final boolean m() {
        return this.u || this.s || this.x;
    }

    public void n() {
        synchronized (this) {
            try {
                this.b.c();
                if (this.x) {
                    q();
                    return;
                }
                if (this.a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.u = true;
                fi2 fi2Var = this.l;
                m81$e<m81$d> m81_eD = this.a.d();
                k(m81_eD.size() + 1);
                this.f.a(this, fi2Var, null);
                for (m81$d m81_d : m81_eD) {
                    m81_d.b.execute(new m81$a(this, m81_d.a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o() {
        synchronized (this) {
            try {
                this.b.c();
                if (this.x) {
                    this.q.n();
                    q();
                    return;
                }
                if (this.a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.v = this.e.a(this.q, this.m, this.l, this.c);
                this.s = true;
                m81$e<m81$d> m81_eD = this.a.d();
                k(m81_eD.size() + 1);
                this.f.a(this, this.l, this.v);
                for (m81$d m81_d : m81_eD) {
                    m81_d.b.execute(new m81$b(this, m81_d.a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean p() {
        return this.p;
    }

    public synchronized void r(y64 y64Var) {
        try {
            this.b.c();
            this.a.g(y64Var);
            if (this.a.isEmpty()) {
                h();
                if (this.s || this.u) {
                    if (this.k.get() == 0) {
                        q();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(po0 po0Var) {
        try {
            this.w = po0Var;
            (po0Var.I() ? this.g : j()).execute(po0Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public m81(zx1 zx1Var, zx1 zx1Var2, zx1 zx1Var3, zx1 zx1Var4, n81 n81Var, q81$a q81_a, rv3 rv3Var) {
        this(zx1Var, zx1Var2, zx1Var3, zx1Var4, n81Var, q81_a, rv3Var, z);
    }
}
