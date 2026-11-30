package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultProgressivePromise<V> extends DefaultPromise<V> implements ProgressivePromise<V> {
    public DefaultProgressivePromise(EventExecutor eventExecutor) {
        super(eventExecutor);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Future addListener(GenericFutureListener genericFutureListener) {
        return addListener(genericFutureListener);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Future addListeners(GenericFutureListener[] genericFutureListenerArr) {
        return addListeners(genericFutureListenerArr);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Future await() throws InterruptedException {
        return await();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Future awaitUninterruptibly() {
        return awaitUninterruptibly();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Future removeListener(GenericFutureListener genericFutureListener) {
        return removeListener(genericFutureListener);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Future removeListeners(GenericFutureListener[] genericFutureListenerArr) {
        return removeListeners(genericFutureListenerArr);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise
    public /* bridge */ /* synthetic */ Promise setFailure(Throwable th) {
        return setFailure(th);
    }

    public ProgressivePromise<V> setProgress(long j, long j2) {
        if (j2 < 0) {
            ObjectUtil.checkPositiveOrZero(j, "progress");
            j2 = -1;
        } else if (j < 0 || j > j2) {
            throw new IllegalArgumentException("progress: " + j + " (expected: 0 <= progress <= total (" + j2 + "))");
        }
        if (isDone()) {
            uk5.a("complete already");
            return null;
        }
        notifyProgressiveListeners(j, j2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressivePromise
    public /* bridge */ /* synthetic */ Promise setSuccess(Object obj) {
        return setSuccess(obj);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Future sync() throws InterruptedException {
        return sync();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Future syncUninterruptibly() {
        return syncUninterruptibly();
    }

    @Override // io.netty.util.concurrent.ProgressivePromise
    public boolean tryProgress(long j, long j2) {
        if (j2 < 0) {
            if (j < 0 || isDone()) {
                return false;
            }
            j2 = -1;
        } else if (j < 0 || j > j2 || isDone()) {
            return false;
        }
        notifyProgressiveListeners(j, j2);
        return true;
    }

    public DefaultProgressivePromise() {
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ ProgressiveFuture addListener(GenericFutureListener genericFutureListener) {
        return addListener(genericFutureListener);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ ProgressiveFuture addListeners(GenericFutureListener[] genericFutureListenerArr) {
        return addListeners(genericFutureListenerArr);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ ProgressiveFuture await() throws InterruptedException {
        return await();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ ProgressiveFuture awaitUninterruptibly() {
        return awaitUninterruptibly();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ ProgressiveFuture removeListener(GenericFutureListener genericFutureListener) {
        return removeListener(genericFutureListener);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ ProgressiveFuture removeListeners(GenericFutureListener[] genericFutureListenerArr) {
        return removeListeners(genericFutureListenerArr);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise
    public ProgressivePromise<V> setFailure(Throwable th) {
        super.setFailure(th);
        return this;
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressivePromise
    public ProgressivePromise<V> setSuccess(V v) {
        super.setSuccess((Object) v);
        return this;
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ ProgressiveFuture sync() throws InterruptedException {
        return sync();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ ProgressiveFuture syncUninterruptibly() {
        return syncUninterruptibly();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Promise addListener(GenericFutureListener genericFutureListener) {
        return addListener(genericFutureListener);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Promise addListeners(GenericFutureListener[] genericFutureListenerArr) {
        return addListeners(genericFutureListenerArr);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Promise await() throws InterruptedException {
        return await();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Promise awaitUninterruptibly() {
        return awaitUninterruptibly();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Promise removeListener(GenericFutureListener genericFutureListener) {
        return removeListener(genericFutureListener);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Promise removeListeners(GenericFutureListener[] genericFutureListenerArr) {
        return removeListeners(genericFutureListenerArr);
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Promise sync() throws InterruptedException {
        return sync();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressiveFuture
    public /* bridge */ /* synthetic */ Promise syncUninterruptibly() {
        return syncUninterruptibly();
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public ProgressivePromise<V> addListener(GenericFutureListener<? extends Future<? super V>> genericFutureListener) {
        super.addListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public ProgressivePromise<V> addListeners(GenericFutureListener<? extends Future<? super V>>... genericFutureListenerArr) {
        super.addListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public ProgressivePromise<V> await() throws InterruptedException {
        super.await();
        return this;
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public ProgressivePromise<V> awaitUninterruptibly() {
        super.awaitUninterruptibly();
        return this;
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public ProgressivePromise<V> removeListener(GenericFutureListener<? extends Future<? super V>> genericFutureListener) {
        super.removeListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public ProgressivePromise<V> removeListeners(GenericFutureListener<? extends Future<? super V>>... genericFutureListenerArr) {
        super.removeListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public ProgressivePromise<V> sync() throws InterruptedException {
        super.sync();
        return this;
    }

    @Override // io.netty.util.concurrent.DefaultPromise, io.netty.util.concurrent.ProgressiveFuture
    public ProgressivePromise<V> syncUninterruptibly() {
        super.syncUninterruptibly();
        return this;
    }
}
