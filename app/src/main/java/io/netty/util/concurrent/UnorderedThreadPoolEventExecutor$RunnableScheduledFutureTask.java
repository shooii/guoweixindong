package io.netty.util.concurrent;

import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask<V> extends PromiseTask<V> implements RunnableScheduledFuture<V>, ScheduledFuture<V> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final RunnableScheduledFuture<V> future;
    private final boolean wasCallable;

    public UnorderedThreadPoolEventExecutor$RunnableScheduledFutureTask(EventExecutor eventExecutor, RunnableScheduledFuture<V> runnableScheduledFuture, boolean z) {
        super(eventExecutor, runnableScheduledFuture);
        this.future = runnableScheduledFuture;
        this.wasCallable = z;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return compareTo2(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.future.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.RunnableScheduledFuture
    public boolean isPeriodic() {
        return this.future.isPeriodic();
    }

    @Override // io.netty.util.concurrent.PromiseTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        if (!isPeriodic()) {
            super.run();
            return;
        }
        if (isDone()) {
            return;
        }
        try {
            runTask();
        } catch (Throwable th) {
            if (tryFailureInternal(th)) {
                return;
            }
            UnorderedThreadPoolEventExecutor.access$000().warn("Failure during execution of task", th);
        }
    }

    @Override // io.netty.util.concurrent.PromiseTask
    public V runTask() throws Throwable {
        V v = (V) super.runTask();
        if (v != null || !this.wasCallable) {
            return v;
        }
        try {
            return this.future.get();
        } catch (ExecutionException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(Delayed delayed) {
        return this.future.compareTo(delayed);
    }
}
