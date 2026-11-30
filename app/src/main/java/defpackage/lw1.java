package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lw1 implements yl2 {
    public final yl2 a;
    public iy$a b;

    public lw1() {
        this.a = iy.a(new lw1$a(this));
    }

    public static lw1 b(yl2 yl2Var) {
        return yl2Var instanceof lw1 ? (lw1) yl2Var : new lw1(yl2Var);
    }

    public void a(Runnable runnable, Executor executor) {
        this.a.a(runnable, executor);
    }

    public boolean c(Object obj) {
        iy$a iy_a = this.b;
        if (iy_a != null) {
            return iy_a.c(obj);
        }
        return false;
    }

    public boolean cancel(boolean z) {
        return this.a.cancel(z);
    }

    public boolean d(Throwable th) {
        iy$a iy_a = this.b;
        if (iy_a != null) {
            return iy_a.f(th);
        }
        return false;
    }

    public final lw1 e(dw1 dw1Var, Executor executor) {
        return (lw1) vw1.x(this, dw1Var, executor);
    }

    public final lw1 f(se seVar, Executor executor) {
        return (lw1) vw1.y(this, seVar, executor);
    }

    public Object get() {
        return this.a.get();
    }

    public boolean isCancelled() {
        return this.a.isCancelled();
    }

    public boolean isDone() {
        return this.a.isDone();
    }

    public Object get(long j, TimeUnit timeUnit) {
        return this.a.get(j, timeUnit);
    }

    public lw1(yl2 yl2Var) {
        this.a = (yl2) hw3.g(yl2Var);
    }
}
