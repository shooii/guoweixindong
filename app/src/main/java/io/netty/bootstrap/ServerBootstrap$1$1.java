package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ServerBootstrap$1$1 implements Runnable {
    final /* synthetic */ ServerBootstrap$1 this$1;
    final /* synthetic */ Channel val$ch;
    final /* synthetic */ ChannelPipeline val$pipeline;

    public ServerBootstrap$1$1(ServerBootstrap$1 serverBootstrap$1, ChannelPipeline channelPipeline, Channel channel) {
        this.this$1 = serverBootstrap$1;
        this.val$pipeline = channelPipeline;
        this.val$ch = channel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        ChannelPipeline channelPipeline = this.val$pipeline;
        Channel channel = this.val$ch;
        ServerBootstrap$1 serverBootstrap$1 = this.this$1;
        channelPipeline.addLast(new ChannelHandler[]{new ServerBootstrap$ServerBootstrapAcceptor(channel, serverBootstrap$1.val$currentChildGroup, serverBootstrap$1.val$currentChildHandler, serverBootstrap$1.val$currentChildOptions, serverBootstrap$1.val$currentChildAttrs)});
    }
}
