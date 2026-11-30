package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class vw1 {
    public static final dw1 a = new vw1$b();

    public static /* synthetic */ Object a(yl2 yl2Var, ScheduledExecutorService scheduledExecutorService, Object obj, boolean z, long j, iy$a iy_a) {
        t(yl2Var, iy_a);
        if (!yl2Var.isDone()) {
            yl2Var.a(new ow1(scheduledExecutorService.schedule(new nw1(iy_a, obj, z, yl2Var), j, TimeUnit.MILLISECONDS)), b70.a());
        }
        return "TimeoutFuture[" + yl2Var + "]";
    }

    public static /* synthetic */ void b(ScheduledFuture scheduledFuture) {
        scheduledFuture.cancel(true);
    }

    public static /* synthetic */ Object c(yl2 yl2Var, iy$a iy_a) {
        v(false, yl2Var, a, iy_a, b70.a());
        return "nonCancellationPropagating[" + yl2Var + "]";
    }

    public static /* synthetic */ Object d(yl2 yl2Var, ScheduledExecutorService scheduledExecutorService, long j, iy$a iy_a) {
        t(yl2Var, iy_a);
        if (!yl2Var.isDone()) {
            yl2Var.a(new uw1(scheduledExecutorService.schedule(new tw1(iy_a, yl2Var, j), j, TimeUnit.MILLISECONDS)), b70.a());
        }
        return "TimeoutFuture[" + yl2Var + "]";
    }

    public static /* synthetic */ Boolean e(iy$a iy_a, yl2 yl2Var, long j) {
        return Boolean.valueOf(iy_a.f(new TimeoutException("Future[" + yl2Var + "] is not done within " + j + " ms.")));
    }

    public static /* synthetic */ Object f(yl2 yl2Var, iy$a iy_a) {
        yl2Var.a(new rw1(iy_a), b70.a());
        return "transformVoidFuture [" + yl2Var + "]";
    }

    public static /* synthetic */ void g(iy$a iy_a) {
        iy_a.c(null);
    }

    public static /* synthetic */ void h(iy$a iy_a, Object obj, boolean z, yl2 yl2Var) {
        iy_a.c(obj);
        if (z) {
            yl2Var.cancel(true);
        }
    }

    public static /* synthetic */ void i(ScheduledFuture scheduledFuture) {
        scheduledFuture.cancel(true);
    }

    public static void j(yl2 yl2Var, kw1 kw1Var, Executor executor) {
        hw3.g(kw1Var);
        yl2Var.a(new vw1$e(yl2Var, kw1Var), executor);
    }

    public static yl2 k(Collection collection) {
        return new rl2(new ArrayList(collection), true, b70.a());
    }

    public static Object l(Future future) {
        hw3.j(future.isDone(), "Future was expected to be done, " + future);
        return m(future);
    }

    public static Object m(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static yl2 n(Throwable th) {
        return new c82$a(th);
    }

    public static ScheduledFuture o(Throwable th) {
        return new c82$b(th);
    }

    public static yl2 p(Object obj) {
        return obj == null ? c82.b() : new c82$c(obj);
    }

    public static yl2 q(long j, ScheduledExecutorService scheduledExecutorService, yl2 yl2Var) {
        return iy.a(new sw1(yl2Var, scheduledExecutorService, j));
    }

    public static yl2 r(long j, ScheduledExecutorService scheduledExecutorService, Object obj, boolean z, yl2 yl2Var) {
        return iy.a(new mw1(yl2Var, scheduledExecutorService, obj, z, j));
    }

    public static yl2 s(yl2 yl2Var) {
        hw3.g(yl2Var);
        return yl2Var.isDone() ? yl2Var : iy.a(new pw1(yl2Var));
    }

    public static void t(yl2 yl2Var, iy$a iy_a) {
        u(yl2Var, a, iy_a, b70.a());
    }

    public static void u(yl2 yl2Var, dw1 dw1Var, iy$a iy_a, Executor executor) {
        v(true, yl2Var, dw1Var, iy_a, executor);
    }

    public static void v(boolean z, yl2 yl2Var, dw1 dw1Var, iy$a iy_a, Executor executor) {
        hw3.g(yl2Var);
        hw3.g(dw1Var);
        hw3.g(iy_a);
        hw3.g(executor);
        j(yl2Var, new vw1$c(iy_a, dw1Var), executor);
        if (z) {
            iy_a.a(new vw1$d(yl2Var), b70.a());
        }
    }

    public static yl2 w(Collection collection) {
        return new rl2(new ArrayList(collection), false, b70.a());
    }

    public static yl2 x(yl2 yl2Var, dw1 dw1Var, Executor executor) {
        hw3.g(dw1Var);
        return y(yl2Var, new vw1$a(dw1Var), executor);
    }

    public static yl2 y(yl2 yl2Var, se seVar, Executor executor) {
        o90 o90Var = new o90(seVar, yl2Var);
        yl2Var.a(o90Var, executor);
        return o90Var;
    }

    public static yl2 z(yl2 yl2Var) {
        return iy.a(new qw1(yl2Var));
    }
}
