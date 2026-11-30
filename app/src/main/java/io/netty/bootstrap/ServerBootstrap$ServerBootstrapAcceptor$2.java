package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ServerBootstrap$ServerBootstrapAcceptor$2 implements ChannelFutureListener {
    final /* synthetic */ ServerBootstrap$ServerBootstrapAcceptor this$0;
    final /* synthetic */ Channel val$child;

    public ServerBootstrap$ServerBootstrapAcceptor$2(ServerBootstrap$ServerBootstrapAcceptor serverBootstrap$ServerBootstrapAcceptor, Channel channel) {
        this.this$0 = serverBootstrap$ServerBootstrapAcceptor;
        this.val$child = channel;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (channelFuture.isSuccess()) {
            return;
        }
        ServerBootstrap$ServerBootstrapAcceptor.access$200(this.val$child, channelFuture.cause());
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
