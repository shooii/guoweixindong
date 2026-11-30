package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ServerBootstrap$1 extends ChannelInitializer<Channel> {
    final /* synthetic */ ServerBootstrap this$0;
    final /* synthetic */ Map$Entry[] val$currentChildAttrs;
    final /* synthetic */ EventLoopGroup val$currentChildGroup;
    final /* synthetic */ ChannelHandler val$currentChildHandler;
    final /* synthetic */ Map$Entry[] val$currentChildOptions;

    public ServerBootstrap$1(ServerBootstrap serverBootstrap, EventLoopGroup eventLoopGroup, ChannelHandler channelHandler, Map$Entry[] map$EntryArr, Map$Entry[] map$EntryArr2) {
        this.this$0 = serverBootstrap;
        this.val$currentChildGroup = eventLoopGroup;
        this.val$currentChildHandler = channelHandler;
        this.val$currentChildOptions = map$EntryArr;
        this.val$currentChildAttrs = map$EntryArr2;
    }

    @Override // io.netty.channel.ChannelInitializer
    public void initChannel(Channel channel) {
        ChannelPipeline channelPipelinePipeline = channel.pipeline();
        ChannelHandler channelHandlerHandler = ServerBootstrap.access$000(this.this$0).handler();
        if (channelHandlerHandler != null) {
            channelPipelinePipeline.addLast(new ChannelHandler[]{channelHandlerHandler});
        }
        channel.eventLoop().execute(new ServerBootstrap$1$1(this, channelPipelinePipeline, channel));
    }
}
