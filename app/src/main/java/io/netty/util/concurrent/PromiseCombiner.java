package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PromiseCombiner {
    private Promise<Void> aggregatePromise;
    private Throwable cause;
    private int doneCount;
    private final EventExecutor executor;
    private int expectedCount;
    private final GenericFutureListener<Future<?>> listener;

    public PromiseCombiner(EventExecutor eventExecutor) {
        this.listener = new PromiseCombiner$1(this);
        this.executor = (EventExecutor) ObjectUtil.checkNotNull(eventExecutor, "executor");
    }

    public static /* synthetic */ EventExecutor access$000(PromiseCombiner promiseCombiner) {
        return promiseCombiner.executor;
    }

    public static /* synthetic */ int access$200(PromiseCombiner promiseCombiner) {
        return promiseCombiner.doneCount;
    }

    public static /* synthetic */ int access$204(PromiseCombiner promiseCombiner) {
        int i = promiseCombiner.doneCount + 1;
        promiseCombiner.doneCount = i;
        return i;
    }

    public static /* synthetic */ Throwable access$300(PromiseCombiner promiseCombiner) {
        return promiseCombiner.cause;
    }

    public static /* synthetic */ Throwable access$302(PromiseCombiner promiseCombiner, Throwable th) {
        promiseCombiner.cause = th;
        return th;
    }

    public static /* synthetic */ int access$400(PromiseCombiner promiseCombiner) {
        return promiseCombiner.expectedCount;
    }

    public static /* synthetic */ Promise access$500(PromiseCombiner promiseCombiner) {
        return promiseCombiner.aggregatePromise;
    }

    public static /* synthetic */ boolean access$600(PromiseCombiner promiseCombiner) {
        return promiseCombiner.tryPromise();
    }

    private void checkAddAllowed() {
        if (this.aggregatePromise == null) {
            return;
        }
        uk5.a("Adding promises is not allowed after finished adding");
    }

    private void checkInEventLoop() {
        if (this.executor.inEventLoop()) {
            return;
        }
        uk5.a("Must be called from EventExecutor thread");
    }

    private boolean tryPromise() {
        Throwable th = this.cause;
        Promise<Void> promise = this.aggregatePromise;
        return th == null ? promise.trySuccess(null) : promise.tryFailure(th);
    }

    public void add(Future future) {
        checkAddAllowed();
        checkInEventLoop();
        this.expectedCount++;
        future.addListener(this.listener);
    }

    public void addAll(Future... futureArr) {
        for (Future future : futureArr) {
            add(future);
        }
    }

    public void finish(Promise<Void> promise) {
        ObjectUtil.checkNotNull(promise, "aggregatePromise");
        checkInEventLoop();
        if (this.aggregatePromise != null) {
            uk5.a("Already finished");
            return;
        }
        this.aggregatePromise = promise;
        if (this.doneCount == this.expectedCount) {
            tryPromise();
        }
    }

    @Deprecated
    public void addAll(Promise... promiseArr) {
        addAll((Future[]) promiseArr);
    }

    @Deprecated
    public void add(Promise promise) {
        add((Future) promise);
    }

    @Deprecated
    public PromiseCombiner() {
        this(ImmediateEventExecutor.INSTANCE);
    }
}
