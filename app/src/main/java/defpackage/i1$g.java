package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i1$g extends i1$b {
    public i1$g() {
        super(null);
    }

    @Override // defpackage.i1$b
    public boolean a(i1 i1Var, i1$e i1_e, i1$e i1_e2) {
        synchronized (i1Var) {
            try {
                if (i1Var.b != i1_e) {
                    return false;
                }
                i1Var.b = i1_e2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.i1$b
    public boolean b(i1 i1Var, Object obj, Object obj2) {
        synchronized (i1Var) {
            try {
                if (i1Var.a != obj) {
                    return false;
                }
                i1Var.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.i1$b
    public boolean c(i1 i1Var, i1$h i1_h, i1$h i1_h2) {
        synchronized (i1Var) {
            try {
                if (i1Var.c != i1_h) {
                    return false;
                }
                i1Var.c = i1_h2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.i1$b
    public void d(i1$h i1_h, i1$h i1_h2) {
        i1_h.b = i1_h2;
    }

    @Override // defpackage.i1$b
    public void e(i1$h i1_h, Thread thread) {
        i1_h.a = thread;
    }
}
