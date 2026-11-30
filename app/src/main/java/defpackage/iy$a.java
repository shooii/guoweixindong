package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class iy$a {
    public Object a;
    public iy$d b;
    public s64 c = s64.r();
    public boolean d;

    public void a(Runnable runnable, Executor executor) {
        s64 s64Var = this.c;
        if (s64Var != null) {
            s64Var.a(runnable, executor);
        }
    }

    public void b() {
        this.a = null;
        this.b = null;
        this.c.o(null);
    }

    public boolean c(Object obj) {
        this.d = true;
        iy$d iy_d = this.b;
        boolean z = iy_d != null && iy_d.c(obj);
        if (z) {
            e();
        }
        return z;
    }

    public boolean d() {
        this.d = true;
        iy$d iy_d = this.b;
        boolean z = iy_d != null && iy_d.b(true);
        if (z) {
            e();
        }
        return z;
    }

    public final void e() {
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public boolean f(Throwable th) {
        this.d = true;
        iy$d iy_d = this.b;
        boolean z = iy_d != null && iy_d.d(th);
        if (z) {
            e();
        }
        return z;
    }

    public void finalize() {
        s64 s64Var;
        iy$d iy_d = this.b;
        if (iy_d != null && !iy_d.isDone()) {
            iy_d.d(new iy$b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
        }
        if (this.d || (s64Var = this.c) == null) {
            return;
        }
        s64Var.o(null);
    }
}
