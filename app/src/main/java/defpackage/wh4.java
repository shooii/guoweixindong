package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class wh4 implements ep0 {
    public final Thread a;
    public final ip0[] e;
    public final jp0[] f;
    public int g;
    public int h;
    public ip0 i;
    public gp0 j;
    public boolean k;
    public boolean l;
    public int m;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public wh4(ip0[] ip0VarArr, jp0[] jp0VarArr) {
        this.e = ip0VarArr;
        this.g = ip0VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = i();
        }
        this.f = jp0VarArr;
        this.h = jp0VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = j();
        }
        wh4$a wh4_a = new wh4$a(this, "ExoPlayer:SimpleDecoder");
        this.a = wh4_a;
        wh4_a.start();
    }

    public static /* synthetic */ void g(wh4 wh4Var) {
        wh4Var.v();
    }

    @Override // defpackage.ep0
    public /* bridge */ /* synthetic */ Object a() {
        return o();
    }

    @Override // defpackage.ep0
    public /* bridge */ /* synthetic */ void c(Object obj) {
        f((ip0) obj);
    }

    @Override // defpackage.ep0
    public final void d(long j) {
        synchronized (this.b) {
            try {
                fw3.s(this.g == this.e.length || this.k);
                this.n = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ep0
    public /* bridge */ /* synthetic */ Object e() {
        return n();
    }

    public final void f(ip0 ip0Var) {
        synchronized (this.b) {
            r();
            fw3.d(ip0Var == this.i);
            this.c.addLast(ip0Var);
            q();
            this.i = null;
        }
    }

    @Override // defpackage.ep0
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                this.m = 0;
                ip0 ip0Var = this.i;
                if (ip0Var != null) {
                    s(ip0Var);
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    s((ip0) this.c.removeFirst());
                }
                while (!this.d.isEmpty()) {
                    ((jp0) this.d.removeFirst()).t();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean h() {
        return !this.c.isEmpty() && this.h > 0;
    }

    public abstract ip0 i();

    public abstract jp0 j();

    public abstract gp0 k(Throwable th);

    public abstract gp0 l(ip0 ip0Var, jp0 jp0Var, boolean z);

    public final boolean m() {
        gp0 gp0VarK;
        synchronized (this.b) {
            while (!this.l && !h()) {
                try {
                    this.b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.l) {
                return false;
            }
            ip0 ip0Var = (ip0) this.c.removeFirst();
            jp0[] jp0VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            jp0 jp0Var = jp0VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (ip0Var.i()) {
                jp0Var.e(4);
            } else {
                jp0Var.b = ip0Var.f;
                if (ip0Var.j()) {
                    jp0Var.e(134217728);
                }
                if (!p(ip0Var.f)) {
                    jp0Var.d = true;
                }
                try {
                    gp0VarK = l(ip0Var, jp0Var, z);
                } catch (OutOfMemoryError e) {
                    gp0VarK = k(e);
                } catch (RuntimeException e2) {
                    gp0VarK = k(e2);
                }
                if (gp0VarK != null) {
                    synchronized (this.b) {
                        this.j = gp0VarK;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k) {
                        jp0Var.t();
                    } else {
                        boolean z2 = jp0Var.d;
                        int i2 = this.m;
                        if (z2) {
                            this.m = i2 + 1;
                            jp0Var.t();
                        } else {
                            jp0Var.c = i2;
                            this.m = 0;
                            this.d.addLast(jp0Var);
                        }
                    }
                    s(ip0Var);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    public final ip0 n() {
        ip0 ip0Var;
        synchronized (this.b) {
            r();
            fw3.s(this.i == null);
            int i = this.g;
            if (i == 0) {
                ip0Var = null;
            } else {
                ip0[] ip0VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                ip0Var = ip0VarArr[i2];
            }
            this.i = ip0Var;
        }
        return ip0Var;
    }

    public final jp0 o() {
        synchronized (this.b) {
            try {
                r();
                if (this.d.isEmpty()) {
                    return null;
                }
                return (jp0) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean p(long j) {
        boolean z;
        synchronized (this.b) {
            long j2 = this.n;
            z = j2 == -9223372036854775807L || j >= j2;
        }
        return z;
    }

    public final void q() {
        if (h()) {
            this.b.notify();
        }
    }

    public final void r() throws gp0 {
        gp0 gp0Var = this.j;
        if (gp0Var != null) {
            throw gp0Var;
        }
    }

    @Override // defpackage.ep0
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public final void s(ip0 ip0Var) {
        ip0Var.f();
        ip0[] ip0VarArr = this.e;
        int i = this.g;
        this.g = i + 1;
        ip0VarArr[i] = ip0Var;
    }

    public void t(jp0 jp0Var) {
        synchronized (this.b) {
            u(jp0Var);
            q();
        }
    }

    public final void u(jp0 jp0Var) {
        jp0Var.f();
        jp0[] jp0VarArr = this.f;
        int i = this.h;
        this.h = i + 1;
        jp0VarArr[i] = jp0Var;
    }

    public final void v() {
        do {
            try {
            } catch (InterruptedException e) {
                d43.a(e);
                return;
            }
        } while (m());
    }

    public final void w(int i) {
        fw3.s(this.g == this.e.length);
        for (ip0 ip0Var : this.e) {
            ip0Var.u(i);
        }
    }
}
