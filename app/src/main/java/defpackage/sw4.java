package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class sw4 {
    public static Object a(kw4 kw4Var) throws InterruptedException {
        ew3.i();
        ew3.g();
        ew3.l(kw4Var, "Task must not be null");
        if (kw4Var.k()) {
            return e(kw4Var);
        }
        ax5 ax5Var = new ax5(null);
        f(kw4Var, ax5Var);
        ax5Var.a();
        return e(kw4Var);
    }

    public static kw4 b() {
        yd7 yd7Var = new yd7();
        yd7Var.p();
        return yd7Var;
    }

    public static kw4 c(Exception exc) {
        yd7 yd7Var = new yd7();
        yd7Var.n(exc);
        return yd7Var;
    }

    public static kw4 d(Object obj) {
        yd7 yd7Var = new yd7();
        yd7Var.o(obj);
        return yd7Var;
    }

    public static Object e(kw4 kw4Var) throws ExecutionException {
        if (kw4Var.l()) {
            return kw4Var.i();
        }
        if (kw4Var.j()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(kw4Var.h());
    }

    public static void f(kw4 kw4Var, gx5 gx5Var) {
        Executor executor = ow4.b;
        kw4Var.g(executor, gx5Var);
        kw4Var.e(executor, gx5Var);
        kw4Var.a(executor, gx5Var);
    }
}
