package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class yd7 extends kw4 {
    public final Object a = new Object();
    public final p67 b = new p67();
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    @Override // defpackage.kw4
    public final kw4 a(Executor executor, ql3 ql3Var) {
        this.b.a(new yj6(executor, ql3Var));
        v();
        return this;
    }

    @Override // defpackage.kw4
    public final kw4 b(rl3 rl3Var) {
        this.b.a(new sq6(ow4.a, rl3Var));
        v();
        return this;
    }

    @Override // defpackage.kw4
    public final kw4 c(Executor executor, rl3 rl3Var) {
        this.b.a(new sq6(executor, rl3Var));
        v();
        return this;
    }

    @Override // defpackage.kw4
    public final kw4 d(xl3 xl3Var) {
        e(ow4.a, xl3Var);
        return this;
    }

    @Override // defpackage.kw4
    public final kw4 e(Executor executor, xl3 xl3Var) {
        this.b.a(new kw6(executor, xl3Var));
        v();
        return this;
    }

    @Override // defpackage.kw4
    public final kw4 f(km3 km3Var) {
        g(ow4.a, km3Var);
        return this;
    }

    @Override // defpackage.kw4
    public final kw4 g(Executor executor, km3 km3Var) {
        this.b.a(new d17(executor, km3Var));
        v();
        return this;
    }

    @Override // defpackage.kw4
    public final Exception h() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // defpackage.kw4
    public final Object i() {
        Object obj;
        synchronized (this.a) {
            try {
                s();
                t();
                Exception exc = this.f;
                if (exc != null) {
                    throw new l94(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // defpackage.kw4
    public final boolean j() {
        return this.d;
    }

    @Override // defpackage.kw4
    public final boolean k() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // defpackage.kw4
    public final boolean l() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.kw4
    public final kw4 m(jr4 jr4Var) {
        Executor executor = ow4.a;
        yd7 yd7Var = new yd7();
        this.b.a(new v37(executor, jr4Var, yd7Var));
        v();
        return yd7Var;
    }

    public final void n(Exception exc) {
        ew3.l(exc, "Exception must not be null");
        synchronized (this.a) {
            u();
            this.c = true;
            this.f = exc;
        }
        this.b.b(this);
    }

    public final void o(Object obj) {
        synchronized (this.a) {
            u();
            this.c = true;
            this.e = obj;
        }
        this.b.b(this);
    }

    public final boolean p() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.d = true;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean q(Exception exc) {
        ew3.l(exc, "Exception must not be null");
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.f = exc;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean r(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        ew3.n(this.c, "Task is not yet complete");
    }

    public final void t() {
        if (this.d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    public final void u() {
        if (this.c) {
            throw f51.of(this);
        }
    }

    public final void v() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
