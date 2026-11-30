package defpackage;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class o90 extends lw1 implements Runnable {
    public se c;
    public final BlockingQueue d = new LinkedBlockingQueue(1);
    public final CountDownLatch e = new CountDownLatch(1);
    public yl2 f;
    public volatile yl2 g;

    public o90(se seVar, yl2 yl2Var) {
        this.c = (se) hw3.g(seVar);
        this.f = (yl2) hw3.g(yl2Var);
    }

    @Override // defpackage.lw1
    public boolean cancel(boolean z) {
        if (!super.cancel(z)) {
            return false;
        }
        h(this.d, Boolean.valueOf(z));
        g(this.f, z);
        g(this.g, z);
        return true;
    }

    public final void g(Future future, boolean z) {
        if (future != null) {
            future.cancel(z);
        }
    }

    @Override // defpackage.lw1
    public Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j = timeUnit2.convert(j, timeUnit);
                timeUnit = timeUnit2;
            }
            yl2 yl2Var = this.f;
            if (yl2Var != null) {
                long jNanoTime = System.nanoTime();
                yl2Var.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (!this.e.await(j, timeUnit)) {
                throw new TimeoutException();
            }
            j -= Math.max(0L, System.nanoTime() - jNanoTime2);
            yl2 yl2Var2 = this.g;
            if (yl2Var2 != null) {
                yl2Var2.get(j, timeUnit);
            }
        }
        return super.get(j, timeUnit);
    }

    public final void h(BlockingQueue blockingQueue, Object obj) {
        boolean z = false;
        while (true) {
            try {
                blockingQueue.put(obj);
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
    }

    public final Object i(BlockingQueue blockingQueue) {
        Object objTake;
        boolean z = false;
        while (true) {
            try {
                objTake = blockingQueue.take();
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
        return objTake;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [lw1, o90] */
    /* JADX WARN: Type inference failed for: r4v1, types: [o90] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3, types: [lw1] */
    /* JADX WARN: Type inference failed for: r4v4, types: [o90] */
    /* JADX WARN: Type inference failed for: r4v6, types: [lw1] */
    /* JADX WARN: Type inference failed for: r4v7, types: [lw1] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r4;
        try {
            try {
                yl2 yl2VarApply = this.c.apply(vw1.m(this.f));
                this.g = yl2VarApply;
                if (isCancelled()) {
                    yl2VarApply.cancel(((Boolean) i(this.d)).booleanValue());
                    this.g = null;
                } else {
                    yl2VarApply.a(new o90$a(this, yl2VarApply), b70.a());
                }
            } catch (UndeclaredThrowableException e) {
                this.d(e.getCause());
                r4 = this;
            } catch (Exception e2) {
                this.d(e2);
                r4 = this;
            } catch (Error e3) {
                this.d(e3);
                r4 = this;
            } finally {
                this.c = null;
                this.f = null;
                this.e.countDown();
            }
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e4) {
            d(e4.getCause());
        }
    }

    @Override // defpackage.lw1
    public Object get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            yl2 yl2Var = this.f;
            if (yl2Var != null) {
                yl2Var.get();
            }
            this.e.await();
            yl2 yl2Var2 = this.g;
            if (yl2Var2 != null) {
                yl2Var2.get();
            }
        }
        return super.get();
    }
}
