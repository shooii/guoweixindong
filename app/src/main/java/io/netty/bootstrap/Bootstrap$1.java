package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Bootstrap$1 implements ChannelFutureListener {
    final /* synthetic */ Bootstrap this$0;
    final /* synthetic */ Channel val$channel;
    final /* synthetic */ SocketAddress val$localAddress;
    final /* synthetic */ AbstractBootstrap$PendingRegistrationPromise val$promise;
    final /* synthetic */ SocketAddress val$remoteAddress;

    public Bootstrap$1(Bootstrap bootstrap, AbstractBootstrap$PendingRegistrationPromise abstractBootstrap$PendingRegistrationPromise, Channel channel, SocketAddress socketAddress, SocketAddress socketAddress2) {
        this.this$0 = bootstrap;
        this.val$promise = abstractBootstrap$PendingRegistrationPromise;
        this.val$channel = channel;
        this.val$remoteAddress = socketAddress;
        this.val$localAddress = socketAddress2;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        Throwable thCause = channelFuture.cause();
        AbstractBootstrap$PendingRegistrationPromise abstractBootstrap$PendingRegistrationPromise = this.val$promise;
        if (thCause != null) {
            abstractBootstrap$PendingRegistrationPromise.setFailure(thCause);
        } else {
            abstractBootstrap$PendingRegistrationPromise.registered();
            Bootstrap.access$000(this.this$0, this.val$channel, this.val$remoteAddress, this.val$localAddress, this.val$promise);
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
