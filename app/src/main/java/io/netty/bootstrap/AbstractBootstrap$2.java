package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractBootstrap$2 implements Runnable {
    final /* synthetic */ Channel val$channel;
    final /* synthetic */ SocketAddress val$localAddress;
    final /* synthetic */ ChannelPromise val$promise;
    final /* synthetic */ ChannelFuture val$regFuture;

    public AbstractBootstrap$2(ChannelFuture channelFuture, Channel channel, SocketAddress socketAddress, ChannelPromise channelPromise) {
        this.val$regFuture = channelFuture;
        this.val$channel = channel;
        this.val$localAddress = socketAddress;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.val$regFuture.isSuccess()) {
            this.val$channel.bind(this.val$localAddress, this.val$promise).addListener((GenericFutureListener<? extends Future<? super Void>>) ChannelFutureListener.CLOSE_ON_FAILURE);
        } else {
            this.val$promise.setFailure(this.val$regFuture.cause());
        }
    }
}
