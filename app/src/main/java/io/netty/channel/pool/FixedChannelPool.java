package io.netty.channel.pool;

import com.umeng.ccg.a;
import defpackage.lj5;
import defpackage.nv3;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GlobalEventExecutor;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FixedChannelPool extends SimpleChannelPool {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final long acquireTimeoutNanos;
    private final AtomicInteger acquiredChannelCount;
    private boolean closed;
    private final EventExecutor executor;
    private final int maxConnections;
    private final int maxPendingAcquires;
    private int pendingAcquireCount;
    private final Queue<FixedChannelPool$AcquireTask> pendingAcquireQueue;
    private final Runnable timeoutTask;

    public FixedChannelPool(Bootstrap bootstrap, ChannelPoolHandler channelPoolHandler, ChannelHealthChecker channelHealthChecker, FixedChannelPool$AcquireTimeoutAction fixedChannelPool$AcquireTimeoutAction, long j, int i, int i2, boolean z, boolean z2) {
        super(bootstrap, channelPoolHandler, channelHealthChecker, z, z2);
        this.pendingAcquireQueue = new ArrayDeque();
        this.acquiredChannelCount = new AtomicInteger();
        ObjectUtil.checkPositive(i, "maxConnections");
        ObjectUtil.checkPositive(i2, "maxPendingAcquires");
        if (fixedChannelPool$AcquireTimeoutAction == null && j == -1) {
            this.timeoutTask = null;
            this.acquireTimeoutNanos = -1L;
        } else {
            if (fixedChannelPool$AcquireTimeoutAction == null && j != -1) {
                lj5.a(a.z);
                throw null;
            }
            if (fixedChannelPool$AcquireTimeoutAction != null && j < 0) {
                throw new IllegalArgumentException("acquireTimeoutMillis: " + j + " (expected: >= 0)");
            }
            this.acquireTimeoutNanos = TimeUnit.MILLISECONDS.toNanos(j);
            int i3 = FixedChannelPool$7.$SwitchMap$io$netty$channel$pool$FixedChannelPool$AcquireTimeoutAction[fixedChannelPool$AcquireTimeoutAction.ordinal()];
            if (i3 == 1) {
                this.timeoutTask = new FixedChannelPool$1(this);
            } else {
                if (i3 != 2) {
                    nv3.a();
                    throw null;
                }
                this.timeoutTask = new FixedChannelPool$2(this);
            }
        }
        this.executor = bootstrap.config().group().next();
        this.maxConnections = i;
        this.maxPendingAcquires = i2;
    }

    public static /* synthetic */ void access$1000(FixedChannelPool fixedChannelPool) {
        fixedChannelPool.runTaskQueue();
    }

    public static /* synthetic */ AtomicInteger access$1100(FixedChannelPool fixedChannelPool) {
        return fixedChannelPool.acquiredChannelCount;
    }

    public static /* synthetic */ Future access$1200(FixedChannelPool fixedChannelPool) {
        return fixedChannelPool.close0();
    }

    public static /* synthetic */ void access$1301(FixedChannelPool fixedChannelPool) {
        super.close();
    }

    public static /* synthetic */ Future access$201(FixedChannelPool fixedChannelPool, Promise promise) {
        return super.acquire(promise);
    }

    public static /* synthetic */ void access$300(FixedChannelPool fixedChannelPool, Promise promise) {
        fixedChannelPool.acquire0(promise);
    }

    public static /* synthetic */ EventExecutor access$400(FixedChannelPool fixedChannelPool) {
        return fixedChannelPool.executor;
    }

    public static /* synthetic */ boolean access$500(FixedChannelPool fixedChannelPool) {
        return fixedChannelPool.closed;
    }

    public static /* synthetic */ void access$600(FixedChannelPool fixedChannelPool) {
        fixedChannelPool.decrementAndRunTaskQueue();
    }

    public static /* synthetic */ long access$700(FixedChannelPool fixedChannelPool) {
        return fixedChannelPool.acquireTimeoutNanos;
    }

    public static /* synthetic */ Queue access$800(FixedChannelPool fixedChannelPool) {
        return fixedChannelPool.pendingAcquireQueue;
    }

    public static /* synthetic */ int access$906(FixedChannelPool fixedChannelPool) {
        int i = fixedChannelPool.pendingAcquireCount - 1;
        fixedChannelPool.pendingAcquireCount = i;
        return i;
    }

    private void acquire0(Promise<Channel> promise) {
        try {
            if (this.closed) {
                promise.setFailure(new IllegalStateException("FixedChannelPool was closed"));
                return;
            }
            if (this.acquiredChannelCount.get() < this.maxConnections) {
                Promise<Channel> promiseNewPromise = this.executor.newPromise();
                FixedChannelPool$AcquireListener fixedChannelPool$AcquireListener = new FixedChannelPool$AcquireListener(this, promise);
                fixedChannelPool$AcquireListener.acquired();
                promiseNewPromise.addListener(fixedChannelPool$AcquireListener);
                super.acquire(promiseNewPromise);
                return;
            }
            if (this.pendingAcquireCount >= this.maxPendingAcquires) {
                tooManyOutstanding(promise);
                return;
            }
            FixedChannelPool$AcquireTask fixedChannelPool$AcquireTask = new FixedChannelPool$AcquireTask(this, promise);
            if (!this.pendingAcquireQueue.offer(fixedChannelPool$AcquireTask)) {
                tooManyOutstanding(promise);
                return;
            }
            this.pendingAcquireCount++;
            Runnable runnable = this.timeoutTask;
            if (runnable != null) {
                fixedChannelPool$AcquireTask.timeoutFuture = this.executor.schedule(runnable, this.acquireTimeoutNanos, TimeUnit.NANOSECONDS);
            }
        } catch (Throwable th) {
            promise.tryFailure(th);
        }
    }

    private Future<Void> close0() {
        if (this.closed) {
            return GlobalEventExecutor.INSTANCE.newSucceededFuture((Object) null);
        }
        this.closed = true;
        while (true) {
            FixedChannelPool$AcquireTask fixedChannelPool$AcquireTaskPoll = this.pendingAcquireQueue.poll();
            if (fixedChannelPool$AcquireTaskPoll == null) {
                this.acquiredChannelCount.set(0);
                this.pendingAcquireCount = 0;
                return GlobalEventExecutor.INSTANCE.submit(new FixedChannelPool$6(this));
            }
            ScheduledFuture<?> scheduledFuture = fixedChannelPool$AcquireTaskPoll.timeoutFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            fixedChannelPool$AcquireTaskPoll.promise.setFailure(new ClosedChannelException());
        }
    }

    private void decrementAndRunTaskQueue() {
        this.acquiredChannelCount.decrementAndGet();
        runTaskQueue();
    }

    private void runTaskQueue() {
        FixedChannelPool$AcquireTask fixedChannelPool$AcquireTaskPoll;
        while (this.acquiredChannelCount.get() < this.maxConnections && (fixedChannelPool$AcquireTaskPoll = this.pendingAcquireQueue.poll()) != null) {
            ScheduledFuture<?> scheduledFuture = fixedChannelPool$AcquireTaskPoll.timeoutFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.pendingAcquireCount--;
            fixedChannelPool$AcquireTaskPoll.acquired();
            super.acquire(fixedChannelPool$AcquireTaskPoll.promise);
        }
    }

    private void tooManyOutstanding(Promise<?> promise) {
        promise.setFailure(new IllegalStateException("Too many outstanding acquire operations"));
    }

    @Override // io.netty.channel.pool.SimpleChannelPool, io.netty.channel.pool.ChannelPool
    public Future<Channel> acquire(Promise<Channel> promise) {
        try {
            if (this.executor.inEventLoop()) {
                acquire0(promise);
                return promise;
            }
            this.executor.execute(new FixedChannelPool$3(this, promise));
            return promise;
        } catch (Throwable th) {
            promise.tryFailure(th);
            return promise;
        }
    }

    public int acquiredChannelCount() {
        return this.acquiredChannelCount.get();
    }

    @Override // io.netty.channel.pool.SimpleChannelPool, io.netty.channel.pool.ChannelPool, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            closeAsync().await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            t42.a(e);
        }
    }

    @Override // io.netty.channel.pool.SimpleChannelPool
    public Future<Void> closeAsync() {
        if (this.executor.inEventLoop()) {
            return close0();
        }
        Promise promiseNewPromise = this.executor.newPromise();
        this.executor.execute(new FixedChannelPool$5(this, promiseNewPromise));
        return promiseNewPromise;
    }

    @Override // io.netty.channel.pool.SimpleChannelPool, io.netty.channel.pool.ChannelPool
    public Future<Void> release(Channel channel, Promise<Void> promise) {
        ObjectUtil.checkNotNull(promise, "promise");
        super.release(channel, this.executor.newPromise().addListener(new FixedChannelPool$4(this, channel, promise)));
        return promise;
    }

    public FixedChannelPool(Bootstrap bootstrap, ChannelPoolHandler channelPoolHandler, int i, int i2) {
        this(bootstrap, channelPoolHandler, ChannelHealthChecker.ACTIVE, null, -1L, i, i2);
    }

    public FixedChannelPool(Bootstrap bootstrap, ChannelPoolHandler channelPoolHandler, ChannelHealthChecker channelHealthChecker, FixedChannelPool$AcquireTimeoutAction fixedChannelPool$AcquireTimeoutAction, long j, int i, int i2) {
        this(bootstrap, channelPoolHandler, channelHealthChecker, fixedChannelPool$AcquireTimeoutAction, j, i, i2, true);
    }

    public FixedChannelPool(Bootstrap bootstrap, ChannelPoolHandler channelPoolHandler, ChannelHealthChecker channelHealthChecker, FixedChannelPool$AcquireTimeoutAction fixedChannelPool$AcquireTimeoutAction, long j, int i, int i2, boolean z) {
        this(bootstrap, channelPoolHandler, channelHealthChecker, fixedChannelPool$AcquireTimeoutAction, j, i, i2, z, true);
    }

    public FixedChannelPool(Bootstrap bootstrap, ChannelPoolHandler channelPoolHandler, int i) {
        this(bootstrap, channelPoolHandler, i, Integer.MAX_VALUE);
    }
}
