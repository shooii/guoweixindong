package io.netty.channel;

import io.netty.util.concurrent.CompleteFuture;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
abstract class CompleteChannelFuture extends CompleteFuture<Void> implements ChannelFuture {
    private final Channel channel;

    public CompleteChannelFuture(Channel channel, EventExecutor eventExecutor) {
        super(eventExecutor);
        this.channel = (Channel) ObjectUtil.checkNotNull(channel, "channel");
    }

    @Override // io.netty.util.concurrent.CompleteFuture
    public /* bridge */ /* synthetic */ Future<Void> addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        return addListener2(genericFutureListener);
    }

    @Override // io.netty.util.concurrent.CompleteFuture
    public /* bridge */ /* synthetic */ Future<Void> addListeners(GenericFutureListener<? extends Future<? super Void>>[] genericFutureListenerArr) {
        return addListeners2(genericFutureListenerArr);
    }

    @Override // io.netty.util.concurrent.CompleteFuture
    public /* bridge */ /* synthetic */ Future<Void> await() throws InterruptedException {
        return await2();
    }

    @Override // io.netty.util.concurrent.CompleteFuture
    public /* bridge */ /* synthetic */ Future<Void> awaitUninterruptibly() {
        return awaitUninterruptibly2();
    }

    public Channel channel() {
        return this.channel;
    }

    @Override // io.netty.util.concurrent.CompleteFuture
    public EventExecutor executor() {
        EventExecutor eventExecutorExecutor = super.executor();
        return eventExecutorExecutor == null ? channel().eventLoop() : eventExecutorExecutor;
    }

    public /* bridge */ /* synthetic */ Object getNow() {
        return m10getNow();
    }

    public boolean isVoid() {
        return false;
    }

    @Override // io.netty.util.concurrent.CompleteFuture
    public /* bridge */ /* synthetic */ Future<Void> removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        return removeListener2(genericFutureListener);
    }

    @Override // io.netty.util.concurrent.CompleteFuture
    public /* bridge */ /* synthetic */ Future<Void> removeListeners(GenericFutureListener<? extends Future<? super Void>>[] genericFutureListenerArr) {
        return removeListeners2(genericFutureListenerArr);
    }

    @Override // io.netty.util.concurrent.CompleteFuture
    public /* bridge */ /* synthetic */ Future<Void> sync() throws InterruptedException {
        return sync2();
    }

    @Override // io.netty.util.concurrent.CompleteFuture
    public /* bridge */ /* synthetic */ Future<Void> syncUninterruptibly() {
        return syncUninterruptibly2();
    }

    /* JADX INFO: renamed from: addListener, reason: avoid collision after fix types in other method */
    public ChannelFuture addListener2(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.addListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    /* JADX INFO: renamed from: addListeners, reason: avoid collision after fix types in other method */
    public ChannelFuture addListeners2(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.addListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    /* JADX INFO: renamed from: await, reason: avoid collision after fix types in other method */
    public ChannelFuture await2() throws InterruptedException {
        return this;
    }

    /* JADX INFO: renamed from: awaitUninterruptibly, reason: avoid collision after fix types in other method */
    public ChannelFuture awaitUninterruptibly2() {
        return this;
    }

    /* JADX INFO: renamed from: getNow, reason: collision with other method in class */
    public Void m10getNow() {
        return null;
    }

    /* JADX INFO: renamed from: removeListener, reason: avoid collision after fix types in other method */
    public ChannelFuture removeListener2(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.removeListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    /* JADX INFO: renamed from: removeListeners, reason: avoid collision after fix types in other method */
    public ChannelFuture removeListeners2(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.removeListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    /* JADX INFO: renamed from: sync, reason: avoid collision after fix types in other method */
    public ChannelFuture sync2() throws InterruptedException {
        return this;
    }

    /* JADX INFO: renamed from: syncUninterruptibly, reason: avoid collision after fix types in other method */
    public ChannelFuture syncUninterruptibly2() {
        return this;
    }
}
