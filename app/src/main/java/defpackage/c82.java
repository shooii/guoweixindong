package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c82 implements yl2 {
    public static yl2 b() {
        return c82$c.b;
    }

    public void a(Runnable runnable, Executor executor) {
        hw3.g(runnable);
        hw3.g(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            wn2.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e);
        }
    }

    public boolean cancel(boolean z) {
        return false;
    }

    public abstract Object get();

    public Object get(long j, TimeUnit timeUnit) {
        hw3.g(timeUnit);
        return get();
    }

    public boolean isCancelled() {
        return false;
    }

    public boolean isDone() {
        return true;
    }
}
