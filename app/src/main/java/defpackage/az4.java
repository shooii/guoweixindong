package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class az4 implements s54, q54 {
    public final s54 a;
    public final Object b;
    public volatile q54 c;
    public volatile q54 d;
    public s54$a e;
    public s54$a f;
    public boolean g;

    public az4(Object obj, s54 s54Var) {
        s54$a s54_a = s54$a.CLEARED;
        this.e = s54_a;
        this.f = s54_a;
        this.b = obj;
        this.a = s54Var;
    }

    private boolean j() {
        s54 s54Var = this.a;
        return s54Var == null || s54Var.b(this);
    }

    private boolean k() {
        s54 s54Var = this.a;
        return s54Var == null || s54Var.f(this);
    }

    private boolean l() {
        s54 s54Var = this.a;
        return s54Var == null || s54Var.i(this);
    }

    @Override // defpackage.s54, defpackage.q54
    public boolean a() {
        boolean z;
        synchronized (this.b) {
            try {
                z = this.d.a() || this.c.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.s54
    public boolean b(q54 q54Var) {
        boolean z;
        synchronized (this.b) {
            try {
                z = j() && q54Var.equals(this.c) && this.e != s54$a.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.q54
    public void begin() {
        synchronized (this.b) {
            try {
                this.g = true;
                try {
                    if (this.e != s54$a.SUCCESS) {
                        s54$a s54_a = this.f;
                        s54$a s54_a2 = s54$a.RUNNING;
                        if (s54_a != s54_a2) {
                            this.f = s54_a2;
                            this.d.begin();
                        }
                    }
                    if (this.g) {
                        s54$a s54_a3 = this.e;
                        s54$a s54_a4 = s54$a.RUNNING;
                        if (s54_a3 != s54_a4) {
                            this.e = s54_a4;
                            this.c.begin();
                        }
                    }
                    this.g = false;
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.s54
    public void c(q54 q54Var) {
        synchronized (this.b) {
            try {
                if (!q54Var.equals(this.c)) {
                    this.f = s54$a.FAILED;
                    return;
                }
                this.e = s54$a.FAILED;
                s54 s54Var = this.a;
                if (s54Var != null) {
                    s54Var.c(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q54
    public void clear() {
        synchronized (this.b) {
            this.g = false;
            s54$a s54_a = s54$a.CLEARED;
            this.e = s54_a;
            this.f = s54_a;
            this.d.clear();
            this.c.clear();
        }
    }

    @Override // defpackage.s54
    public void d(q54 q54Var) {
        synchronized (this.b) {
            try {
                if (q54Var.equals(this.d)) {
                    this.f = s54$a.SUCCESS;
                    return;
                }
                this.e = s54$a.SUCCESS;
                s54 s54Var = this.a;
                if (s54Var != null) {
                    s54Var.d(this);
                }
                if (!this.f.isComplete()) {
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q54
    public boolean e() {
        boolean z;
        synchronized (this.b) {
            z = this.e == s54$a.CLEARED;
        }
        return z;
    }

    @Override // defpackage.s54
    public boolean f(q54 q54Var) {
        boolean z;
        synchronized (this.b) {
            try {
                z = k() && q54Var.equals(this.c) && !a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.q54
    public boolean g() {
        boolean z;
        synchronized (this.b) {
            z = this.e == s54$a.SUCCESS;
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
        synchronized (this.b) {
            try {
                s54 s54Var = this.a;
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
        if (q54Var instanceof az4) {
            az4 az4Var = (az4) q54Var;
            if (this.c != null ? this.c.h(az4Var.c) : az4Var.c == null) {
                if (this.d == null) {
                    if (az4Var.d == null) {
                        return true;
                    }
                } else if (this.d.h(az4Var.d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.s54
    public boolean i(q54 q54Var) {
        boolean z;
        synchronized (this.b) {
            try {
                z = l() && (q54Var.equals(this.c) || this.e != s54$a.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.q54
    public boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            z = this.e == s54$a.RUNNING;
        }
        return z;
    }

    public void m(q54 q54Var, q54 q54Var2) {
        this.c = q54Var;
        this.d = q54Var2;
    }

    @Override // defpackage.q54
    public void pause() {
        synchronized (this.b) {
            try {
                if (!this.f.isComplete()) {
                    this.f = s54$a.PAUSED;
                    this.d.pause();
                }
                if (!this.e.isComplete()) {
                    this.e = s54$a.PAUSED;
                    this.c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
