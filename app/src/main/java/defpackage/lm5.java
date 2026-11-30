package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class lm5 {
    public ThreadPoolExecutor a;
    public ConcurrentHashMap b = new ConcurrentHashMap();
    public km5$a c = new lm5$a(this);

    public final synchronized void a(km5 km5Var) {
        try {
            this.b.remove(km5Var);
        } catch (Throwable th) {
            ak5.l(th, "TPool", "removeQueue");
            th.printStackTrace();
        }
    }

    public final synchronized void b(km5 km5Var, Future future) {
        try {
            this.b.put(km5Var, future);
        } catch (Throwable th) {
            ak5.l(th, "TPool", "addQueue");
            th.printStackTrace();
        }
    }

    public final Executor c() {
        return this.a;
    }

    public final void d(km5 km5Var) {
        ThreadPoolExecutor threadPoolExecutor;
        if (e(km5Var) || (threadPoolExecutor = this.a) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        km5Var.a = this.c;
        try {
            Future<?> futureSubmit = this.a.submit(km5Var);
            if (futureSubmit == null) {
                return;
            }
            b(km5Var, futureSubmit);
        } catch (RejectedExecutionException e) {
            ak5.l(e, "TPool", "addTask");
        }
    }

    public final synchronized boolean e(km5 km5Var) {
        boolean zContainsKey;
        try {
            zContainsKey = this.b.containsKey(km5Var);
        } catch (Throwable th) {
            ak5.l(th, "TPool", "contain");
            th.printStackTrace();
            zContainsKey = false;
        }
        return zContainsKey;
    }
}
