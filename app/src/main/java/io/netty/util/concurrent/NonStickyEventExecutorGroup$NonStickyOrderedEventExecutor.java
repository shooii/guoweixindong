package io.netty.util.concurrent;

import io.netty.util.internal.PlatformDependent;
import java.util.Queue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor extends AbstractEventExecutor implements Runnable, OrderedEventExecutor {
    private static final int NONE = 0;
    private static final int RUNNING = 2;
    private static final int SUBMITTED = 1;
    private final EventExecutor executor;
    private final int maxTaskExecutePerRun;
    private final AtomicInteger state;
    private final Queue<Runnable> tasks;

    public NonStickyEventExecutorGroup$NonStickyOrderedEventExecutor(EventExecutor eventExecutor, int i) {
        super(eventExecutor);
        this.tasks = PlatformDependent.newMpscQueue();
        this.state = new AtomicInteger();
        this.executor = eventExecutor;
        this.maxTaskExecutePerRun = i;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.executor.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!this.tasks.offer(runnable)) {
            throw new RejectedExecutionException();
        }
        if (this.state.compareAndSet(0, 1)) {
            this.executor.execute(this);
        }
    }

    @Override // io.netty.util.concurrent.AbstractEventExecutor, io.netty.util.concurrent.EventExecutor
    public boolean inEventLoop() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.executor.isShutdown();
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public boolean isShuttingDown() {
        return this.executor.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.executor.isTerminated();
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnablePoll;
        if (!this.state.compareAndSet(1, 2)) {
            return;
        }
        while (true) {
            int i = 0;
            while (i < this.maxTaskExecutePerRun && (runnablePoll = this.tasks.poll()) != null) {
                try {
                    AbstractEventExecutor.safeExecute(runnablePoll);
                    i++;
                } catch (Throwable th) {
                    int i2 = this.maxTaskExecutePerRun;
                    AtomicInteger atomicInteger = this.state;
                    if (i == i2) {
                        try {
                            atomicInteger.set(1);
                            this.executor.execute(this);
                            return;
                        } catch (Throwable unused) {
                            this.state.set(2);
                            throw th;
                        }
                    }
                    atomicInteger.set(0);
                    if (this.tasks.isEmpty() || !this.state.compareAndSet(0, 2)) {
                        return;
                    }
                    throw th;
                }
            }
            int i3 = this.maxTaskExecutePerRun;
            AtomicInteger atomicInteger2 = this.state;
            if (i == i3) {
                try {
                    atomicInteger2.set(1);
                    this.executor.execute(this);
                    return;
                } catch (Throwable unused2) {
                    this.state.set(2);
                }
            } else {
                atomicInteger2.set(0);
                if (this.tasks.isEmpty() || !this.state.compareAndSet(0, 2)) {
                    return;
                }
            }
        }
    }

    @Override // io.netty.util.concurrent.AbstractEventExecutor, java.util.concurrent.ExecutorService, io.netty.util.concurrent.EventExecutorGroup
    public void shutdown() {
        this.executor.shutdown();
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public Future<?> shutdownGracefully(long j, long j2, TimeUnit timeUnit) {
        return this.executor.shutdownGracefully(j, j2, timeUnit);
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public Future<?> terminationFuture() {
        return this.executor.terminationFuture();
    }

    @Override // io.netty.util.concurrent.EventExecutor
    public boolean inEventLoop(Thread thread) {
        return false;
    }
}
