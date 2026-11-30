package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s0$g extends s0$b {
    public s0$g() {
        super(null);
    }

    @Override // defpackage.s0$b
    public boolean a(s0 s0Var, s0$e s0_e, s0$e s0_e2) {
        synchronized (s0Var) {
            try {
                if (s0.f(s0Var) != s0_e) {
                    return false;
                }
                s0.g(s0Var, s0_e2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s0$b
    public boolean b(s0 s0Var, Object obj, Object obj2) {
        synchronized (s0Var) {
            try {
                if (s0.d(s0Var) != obj) {
                    return false;
                }
                s0.e(s0Var, obj2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s0$b
    public boolean c(s0 s0Var, s0$k s0_k, s0$k s0_k2) {
        synchronized (s0Var) {
            try {
                if (s0.h(s0Var) != s0_k) {
                    return false;
                }
                s0.i(s0Var, s0_k2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s0$b
    public s0$e d(s0 s0Var, s0$e s0_e) {
        s0$e s0_eF;
        synchronized (s0Var) {
            try {
                s0_eF = s0.f(s0Var);
                if (s0_eF != s0_e) {
                    s0.g(s0Var, s0_e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return s0_eF;
    }

    @Override // defpackage.s0$b
    public s0$k e(s0 s0Var, s0$k s0_k) {
        s0$k s0_kH;
        synchronized (s0Var) {
            try {
                s0_kH = s0.h(s0Var);
                if (s0_kH != s0_k) {
                    s0.i(s0Var, s0_k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return s0_kH;
    }

    @Override // defpackage.s0$b
    public void f(s0$k s0_k, s0$k s0_k2) {
        s0_k.b = s0_k2;
    }

    @Override // defpackage.s0$b
    public void g(s0$k s0_k, Thread thread) {
        s0_k.a = thread;
    }

    public /* synthetic */ s0$g(s0$a s0_a) {
        this();
    }
}
