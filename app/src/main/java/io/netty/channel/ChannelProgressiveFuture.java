package io.netty.channel;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.ProgressiveFuture;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface ChannelProgressiveFuture extends ChannelFuture, ProgressiveFuture<Void> {
    @Override // io.netty.util.concurrent.ProgressiveFuture
    ProgressiveFuture<Void> addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener);

    @Override // io.netty.util.concurrent.ProgressiveFuture
    ProgressiveFuture<Void> addListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr);

    @Override // io.netty.util.concurrent.ProgressiveFuture
    ProgressiveFuture<Void> await() throws InterruptedException;

    @Override // io.netty.util.concurrent.ProgressiveFuture
    ProgressiveFuture<Void> awaitUninterruptibly();

    @Override // io.netty.util.concurrent.ProgressiveFuture
    ProgressiveFuture<Void> removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener);

    @Override // io.netty.util.concurrent.ProgressiveFuture
    ProgressiveFuture<Void> removeListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr);

    @Override // io.netty.util.concurrent.ProgressiveFuture
    ProgressiveFuture<Void> sync() throws InterruptedException;

    @Override // io.netty.util.concurrent.ProgressiveFuture
    ProgressiveFuture<Void> syncUninterruptibly();
}
