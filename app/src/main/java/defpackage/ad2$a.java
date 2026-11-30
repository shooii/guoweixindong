package defpackage;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ad2$a implements Runnable {
    public final long a;
    public final ConcurrentLinkedQueue b;
    public final rh0 c;
    public final ScheduledExecutorService d;
    public final Future e;
    public final ThreadFactory f;

    public ad2$a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
        ad2$a ad2_a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
        this.a = nanos;
        this.b = new ConcurrentLinkedQueue();
        this.c = new rh0();
        this.f = threadFactory;
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, ad2.f);
            ad2_a = this;
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(ad2_a, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            ad2_a = this;
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        ad2_a.d = scheduledExecutorServiceNewScheduledThreadPool;
        ad2_a.e = scheduledFutureScheduleWithFixedDelay;
    }

    public static void a(ConcurrentLinkedQueue concurrentLinkedQueue, rh0 rh0Var) {
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long jB = b();
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            ad2$b ad2_b = (ad2$b) it.next();
            if (ad2_b.b() > jB) {
                return;
            }
            if (concurrentLinkedQueue.remove(ad2_b)) {
                rh0Var.d(ad2_b);
            }
        }
    }

    public static long b() {
        return System.nanoTime();
    }

    public void c() {
        this.c.a();
        Future future = this.e;
        if (future != null) {
            future.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = this.d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        a(this.b, this.c);
    }
}
