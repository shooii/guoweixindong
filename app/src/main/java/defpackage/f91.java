package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f91 implements s54, q54 {
    public final Object a;
    public final s54 b;
    public volatile q54 c;
    public volatile q54 d;
    public s54$a e;
    public s54$a f;

    public f91(Object obj, s54 s54Var) {
        s54$a s54_a = s54$a.CLEARED;
        this.e = s54_a;
        this.f = s54_a;
        this.a = obj;
        this.b = s54Var;
    }

    @Override // defpackage.s54, defpackage.q54
    public boolean a() {
        boolean z;
        synchronized (this.a) {
            try {
                z = this.c.a() || this.d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.s54
    public boolean b(q54 q54Var) {
        boolean z;
        synchronized (this.a) {
            try {
                z = k() && q54Var.equals(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.q54
    public void begin() {
        synchronized (this.a) {
            try {
                s54$a s54_a = this.e;
                s54$a s54_a2 = s54$a.RUNNING;
                if (s54_a != s54_a2) {
                    this.e = s54_a2;
                    this.c.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s54
    public void c(q54 q54Var) {
        synchronized (this.a) {
            try {
                if (q54Var.equals(this.d)) {
                    this.f = s54$a.FAILED;
                    s54 s54Var = this.b;
                    if (s54Var != null) {
                        s54Var.c(this);
                    }
                    return;
                }
                this.e = s54$a.FAILED;
                s54$a s54_a = this.f;
                s54$a s54_a2 = s54$a.RUNNING;
                if (s54_a != s54_a2) {
                    this.f = s54_a2;
                    this.d.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q54
    public void clear() {
        synchronized (this.a) {
            try {
                s54$a s54_a = s54$a.CLEARED;
                this.e = s54_a;
                this.c.clear();
                if (this.f != s54_a) {
                    this.f = s54_a;
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s54
    public void d(q54 q54Var) {
        synchronized (this.a) {
            try {
                if (q54Var.equals(this.c)) {
                    this.e = s54$a.SUCCESS;
                } else if (q54Var.equals(this.d)) {
                    this.f = s54$a.SUCCESS;
                }
                s54 s54Var = this.b;
                if (s54Var != null) {
                    s54Var.d(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q54
    public boolean e() {
        boolean z;
        synchronized (this.a) {
            try {
                s54$a s54_a = this.e;
                s54$a s54_a2 = s54$a.CLEARED;
                z = s54_a == s54_a2 && this.f == s54_a2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.s54
    public boolean f(q54 q54Var) {
        boolean z;
        synchronized (this.a) {
            try {
                z = l() && j(q54Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.q54
    public boolean g() {
        boolean z;
        synchronized (this.a) {
            try {
                s54$a s54_a = this.e;
                s54$a s54_a2 = s54$a.SUCCESS;
                z = s54_a == s54_a2 || this.f == s54_a2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [s54] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.s54
    public s54 getRoot() {
        ?? root;
        synchronized (this.a) {
            try {
                s54 s54Var = this.b;
                this = this;
                if (s54Var != null) {
                    root = s54Var.getRoot();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // defpackage.q54
    public boolean h(q54 q54Var) {
        if (q54Var instanceof f91) {
            f91 f91Var = (f91) q54Var;
            if (this.c.h(f91Var.c) && this.d.h(f91Var.d)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.s54
    public boolean i(q54 q54Var) {
        boolean zM;
        synchronized (this.a) {
            zM = m();
        }
        return zM;
    }

    @Override // defpackage.q54
    public boolean isRunning() {
        boolean z;
        synchronized (this.a) {
            try {
                s54$a s54_a = this.e;
                s54$a s54_a2 = s54$a.RUNNING;
                z = s54_a == s54_a2 || this.f == s54_a2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean j(q54 q54Var) {
        s54$a s54_a = this.e;
        s54$a s54_a2 = s54$a.FAILED;
        if (s54_a != s54_a2) {
            return q54Var.equals(this.c);
        }
        if (!q54Var.equals(this.d)) {
            return false;
        }
        s54$a s54_a3 = this.f;
        return s54_a3 == s54$a.SUCCESS || s54_a3 == s54_a2;
    }

    public final boolean k() {
        s54 s54Var = this.b;
        return s54Var == null || s54Var.b(this);
    }

    public final boolean l() {
        s54 s54Var = this.b;
        return s54Var == null || s54Var.f(this);
    }

    public final boolean m() {
        s54 s54Var = this.b;
        return s54Var == null || s54Var.i(this);
    }

    public void n(q54 q54Var, q54 q54Var2) {
        this.c = q54Var;
        this.d = q54Var2;
    }

    @Override // defpackage.q54
    public void pause() {
        synchronized (this.a) {
            try {
                s54$a s54_a = this.e;
                s54$a s54_a2 = s54$a.RUNNING;
                if (s54_a == s54_a2) {
                    this.e = s54$a.PAUSED;
                    this.c.pause();
                }
                if (this.f == s54_a2) {
                    this.f = s54$a.PAUSED;
                    this.d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
