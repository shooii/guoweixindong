package io.netty.handler.address;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ResolveAddressHandler$1 implements FutureListener<SocketAddress> {
    final /* synthetic */ ResolveAddressHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ SocketAddress val$localAddress;
    final /* synthetic */ ChannelPromise val$promise;

    public ResolveAddressHandler$1(ResolveAddressHandler resolveAddressHandler, ChannelPromise channelPromise, ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress) {
        this.this$0 = resolveAddressHandler;
        this.val$promise = channelPromise;
        this.val$ctx = channelHandlerContext;
        this.val$localAddress = socketAddress;
    }

    public void operationComplete(Future<SocketAddress> future) {
        Throwable thCause = future.cause();
        if (thCause != null) {
            this.val$promise.setFailure(thCause);
        } else {
            this.val$ctx.connect(future.getNow(), this.val$localAddress, this.val$promise);
        }
        this.val$ctx.pipeline().remove(this.this$0);
    }
}
